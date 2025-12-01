package com.example.ashkicker

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View
import com.example.ashkicker.logic.NicotineEngine
import com.example.ashkicker.logic.SystemDecision
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

class GraphView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val linePaint = Paint().apply {
        isAntiAlias = true
        strokeWidth = 6f
        style = Paint.Style.STROKE
        color = Color.parseColor("#03DAC6") // Teal 200
    }

    private val fillPaint = Paint().apply {
        isAntiAlias = true
        style = Paint.Style.FILL
    }

    private val gridPaint = Paint().apply {
        isAntiAlias = true
        strokeWidth = 2f
        color = Color.parseColor("#33FFFFFF")
        style = Paint.Style.STROKE
    }

    private val thresholdPaint = Paint().apply {
        isAntiAlias = true
        strokeWidth = 4f
        style = Paint.Style.STROKE
        pathEffect = DashPathEffect(floatArrayOf(20f, 20f), 0f)
    }

    private val textPaint = Paint().apply {
        isAntiAlias = true
        textSize = 32f
        color = Color.LTGRAY
        textAlign = Paint.Align.RIGHT
    }

    private var decisions: List<SystemDecision> = emptyList()
    private var startTime: LocalDateTime? = null

    fun setData(data: List<SystemDecision>, start: LocalDateTime) {
        decisions = data
        startTime = start
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        if (decisions.isEmpty() || startTime == null) return

        val width = width.toFloat()
        val height = height.toFloat()
        val padding = 80f
        val chartWidth = width - 2 * padding
        val chartHeight = height - 2 * padding

        // Draw Axes
        canvas.drawLine(padding, height - padding, width - padding, height - padding, gridPaint) // X-axis
        canvas.drawLine(padding, padding, padding, height - padding, gridPaint) // Y-axis

        // Axis Labels
        textPaint.color = Color.LTGRAY
        textPaint.textAlign = Paint.Align.CENTER
        canvas.drawText("Time (+4h)", width / 2, height - 20f, textPaint)
        
        canvas.save()
        canvas.rotate(-90f, 40f, height / 2)
        canvas.drawText("Plasma Conc. (ng/mL)", 40f, height / 2, textPaint)
        canvas.restore()

        // Scales
        val maxCp = 30.0
        val yScale = chartHeight / maxCp
        val totalMinutes = 4 * 60 // 4 hours
        val xScale = chartWidth / totalMinutes

        // Y-Axis Ticks
        textPaint.textAlign = Paint.Align.RIGHT
        textPaint.textSize = 24f
        for (i in 0..30 step 10) {
            val y = height - padding - (i * yScale).toFloat()
            canvas.drawText(i.toString(), padding - 10f, y + 10f, textPaint)
            canvas.drawLine(padding - 5f, y, padding, y, gridPaint)
        }
        textPaint.textSize = 32f // Reset size

        // Draw Thresholds
        // Safety Ceiling
        val safetyY = height - padding - (NicotineEngine.SAFETY_CEILING * yScale).toFloat()
        thresholdPaint.color = Color.parseColor("#CF6679") // Error Red
        canvas.drawLine(padding, safetyY, width - padding, safetyY, thresholdPaint)
        textPaint.color = Color.parseColor("#CF6679")
        canvas.drawText("Safety", width - padding, safetyY - 10f, textPaint)

        // Prepare Path
        val path = Path()
        path.moveTo(padding, height - padding) // Start at bottom-left

        var firstPoint = true
        for (decision in decisions) {
            val minutes = ChronoUnit.MINUTES.between(startTime, decision.timestamp).toFloat()
            if (minutes < 0 || minutes > totalMinutes) continue

            val x = padding + minutes * xScale
            val y = height - padding - (decision.currentCp * yScale).toFloat()

            if (firstPoint) {
                path.lineTo(x, y) // Connect from bottom-left
                firstPoint = false
            } else {
                path.lineTo(x, y)
            }
        }

        // Close path for fill
        val lastDecision = decisions.lastOrNull { 
            ChronoUnit.MINUTES.between(startTime, it.timestamp) <= totalMinutes 
        }
        if (lastDecision != null) {
            val minutes = ChronoUnit.MINUTES.between(startTime, lastDecision.timestamp).toFloat()
            val x = padding + minutes * xScale
            path.lineTo(x, height - padding) // Down to axis
            path.close()
            
            // Draw Gradient Fill
            fillPaint.shader = LinearGradient(
                0f, padding, 0f, height - padding,
                Color.parseColor("#8003DAC6"), // Semi-transparent Teal
                Color.TRANSPARENT,
                Shader.TileMode.CLAMP
            )
            canvas.drawPath(path, fillPaint)

            // Draw Stroke (re-trace top line)
            val strokePath = Path()
            var isFirst = true
            for (decision in decisions) {
                 val minutes = ChronoUnit.MINUTES.between(startTime, decision.timestamp).toFloat()
                 if (minutes < 0 || minutes > totalMinutes) continue
                 val x = padding + minutes * xScale
                 val y = height - padding - (decision.currentCp * yScale).toFloat()
                 if (isFirst) {
                     strokePath.moveTo(x, y)
                     isFirst = false
                 } else {
                     strokePath.lineTo(x, y)
                 }
            }
            canvas.drawPath(strokePath, linePaint)
        }

        // Draw "Now" Indicator
        val now = LocalDateTime.now()
        val nowMinutes = ChronoUnit.MINUTES.between(startTime, now).toFloat()
        if (nowMinutes in 0f..totalMinutes.toFloat()) {
            // Find closest decision to "now" for accurate Y
            val currentDecision = decisions.minByOrNull { Math.abs(ChronoUnit.MINUTES.between(it.timestamp, now)) }
            if (currentDecision != null) {
                 val nowX = padding + nowMinutes * xScale
                 val nowY = height - padding - (currentDecision.currentCp * yScale).toFloat()
                 
                 val dotPaint = Paint().apply { isAntiAlias = true }
                 dotPaint.color = Color.parseColor("#2196F3") // Blue 500
                 dotPaint.style = Paint.Style.FILL
                 canvas.drawCircle(nowX, nowY, 12f, dotPaint)
                 
                 dotPaint.style = Paint.Style.STROKE
                 dotPaint.strokeWidth = 3f
                 dotPaint.color = Color.WHITE
                 canvas.drawCircle(nowX, nowY, 12f, dotPaint)
            }
        }
    }
}
