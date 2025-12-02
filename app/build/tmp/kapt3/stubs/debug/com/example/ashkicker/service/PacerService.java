package com.example.ashkicker.service;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0002J\u0014\u0010\'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020$H\u0016J\b\u0010,\u001a\u00020$H\u0016J\"\u0010-\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0016J\b\u00100\u001a\u00020$H\u0002J\b\u00101\u001a\u00020$H\u0002J\b\u00102\u001a\u00020$H\u0002J\u0010\u00103\u001a\u00020$2\u0006\u00104\u001a\u000205H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00066"}, d2 = {"Lcom/example/ashkicker/service/PacerService;", "Landroid/app/Service;", "()V", "activityRecognitionClient", "Lcom/google/android/gms/location/ActivityRecognitionClient;", "currentActivityType", "", "database", "Lcom/example/ashkicker/data/AppDatabase;", "getDatabase", "()Lcom/example/ashkicker/data/AppDatabase;", "setDatabase", "(Lcom/example/ashkicker/data/AppDatabase;)V", "engine", "Lcom/example/ashkicker/core/PharmacokineticEngine;", "getEngine", "()Lcom/example/ashkicker/core/PharmacokineticEngine;", "setEngine", "(Lcom/example/ashkicker/core/PharmacokineticEngine;)V", "hotspotManager", "Lcom/example/ashkicker/core/HotspotManager;", "getHotspotManager", "()Lcom/example/ashkicker/core/HotspotManager;", "setHotspotManager", "(Lcom/example/ashkicker/core/HotspotManager;)V", "isRunning", "", "protocol", "Lcom/example/ashkicker/domain/ProtocolEnforcer;", "getProtocol", "()Lcom/example/ashkicker/domain/ProtocolEnforcer;", "setProtocol", "(Lcom/example/ashkicker/domain/ProtocolEnforcer;)V", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "handleActivityTransition", "", "type", "transition", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", "flags", "startId", "setupActivityRecognition", "startForegroundService", "startPacingLoop", "updateNotification", "cp", "", "app_debug"})
public final class PacerService extends android.app.Service {
    @javax.inject.Inject()
    public com.example.ashkicker.core.PharmacokineticEngine engine;
    @javax.inject.Inject()
    public com.example.ashkicker.domain.ProtocolEnforcer protocol;
    @javax.inject.Inject()
    public com.example.ashkicker.data.AppDatabase database;
    @javax.inject.Inject()
    public com.example.ashkicker.core.HotspotManager hotspotManager;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope serviceScope = null;
    private boolean isRunning = false;
    private com.google.android.gms.location.ActivityRecognitionClient activityRecognitionClient;
    private int currentActivityType = com.google.android.gms.location.DetectedActivity.STILL;
    
    public PacerService() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.ashkicker.core.PharmacokineticEngine getEngine() {
        return null;
    }
    
    public final void setEngine(@org.jetbrains.annotations.NotNull()
    com.example.ashkicker.core.PharmacokineticEngine p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.ashkicker.domain.ProtocolEnforcer getProtocol() {
        return null;
    }
    
    public final void setProtocol(@org.jetbrains.annotations.NotNull()
    com.example.ashkicker.domain.ProtocolEnforcer p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.ashkicker.data.AppDatabase getDatabase() {
        return null;
    }
    
    public final void setDatabase(@org.jetbrains.annotations.NotNull()
    com.example.ashkicker.data.AppDatabase p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.ashkicker.core.HotspotManager getHotspotManager() {
        return null;
    }
    
    public final void setHotspotManager(@org.jetbrains.annotations.NotNull()
    com.example.ashkicker.core.HotspotManager p0) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public android.os.IBinder onBind(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent) {
        return null;
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    private final void setupActivityRecognition() {
    }
    
    @java.lang.Override()
    public int onStartCommand(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent, int flags, int startId) {
        return 0;
    }
    
    private final void handleActivityTransition(int type, int transition) {
    }
    
    private final void startForegroundService() {
    }
    
    private final void startPacingLoop() {
    }
    
    private final void updateNotification(double cp) {
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
}