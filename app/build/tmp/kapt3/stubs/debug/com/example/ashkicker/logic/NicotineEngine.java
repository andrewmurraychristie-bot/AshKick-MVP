package com.example.ashkicker.logic;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/example/ashkicker/logic/NicotineEngine;", "", "config", "Lcom/example/ashkicker/logic/UserConfig;", "(Lcom/example/ashkicker/logic/UserConfig;)V", "<set-?>", "", "currentKe", "getCurrentKe", "()D", "events", "", "Lcom/example/ashkicker/logic/NicotineEvent;", "math", "Lcom/example/ashkicker/logic/PharmacokineticMath;", "addCraving", "", "craving", "Lcom/example/ashkicker/logic/CravingEvent;", "addEvent", "event", "calculateTotalCp", "atTime", "Ljava/time/LocalDateTime;", "evaluateState", "Lcom/example/ashkicker/logic/SystemDecision;", "Companion", "app_debug"})
public final class NicotineEngine {
    @org.jetbrains.annotations.NotNull()
    private final com.example.ashkicker.logic.UserConfig config = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.example.ashkicker.logic.NicotineEvent> events = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.ashkicker.logic.PharmacokineticMath math = null;
    private double currentKe;
    public static final double SAFETY_CEILING = 25.0;
    public static final double WITHDRAWAL_FLOOR = 10.0;
    public static final double HIGH_CP_THRESHOLD = 15.0;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.ashkicker.logic.NicotineEngine.Companion Companion = null;
    
    public NicotineEngine(@org.jetbrains.annotations.NotNull()
    com.example.ashkicker.logic.UserConfig config) {
        super();
    }
    
    public final double getCurrentKe() {
        return 0.0;
    }
    
    public final void addEvent(@org.jetbrains.annotations.NotNull()
    com.example.ashkicker.logic.NicotineEvent event) {
    }
    
    public final void addCraving(@org.jetbrains.annotations.NotNull()
    com.example.ashkicker.logic.CravingEvent craving) {
    }
    
    public final double calculateTotalCp(@org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime atTime) {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.ashkicker.logic.SystemDecision evaluateState(@org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime atTime) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/example/ashkicker/logic/NicotineEngine$Companion;", "", "()V", "HIGH_CP_THRESHOLD", "", "SAFETY_CEILING", "WITHDRAWAL_FLOOR", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}