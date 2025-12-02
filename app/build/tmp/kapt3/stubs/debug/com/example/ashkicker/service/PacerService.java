package com.example.ashkicker.service;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010&\u001a\u00020\'2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0006H\u0002J\u0010\u0010*\u001a\u00020\'2\u0006\u0010(\u001a\u00020+H\u0002J\u0014\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u00100\u001a\u00020\'H\u0016J\b\u00101\u001a\u00020\'H\u0016J\"\u00102\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006H\u0016J\b\u00105\u001a\u00020\'H\u0002J\b\u00106\u001a\u00020\'H\u0002J\b\u00107\u001a\u00020\'H\u0002J\u0010\u00108\u001a\u00020\'2\u0006\u00109\u001a\u00020:H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006<"}, d2 = {"Lcom/example/ashkicker/service/PacerService;", "Landroid/app/Service;", "()V", "activityRecognitionClient", "Lcom/google/android/gms/location/ActivityRecognitionClient;", "currentActivityType", "", "currentEvents", "", "Lcom/example/ashkicker/data/EventLog;", "database", "Lcom/example/ashkicker/data/AppDatabase;", "getDatabase", "()Lcom/example/ashkicker/data/AppDatabase;", "setDatabase", "(Lcom/example/ashkicker/data/AppDatabase;)V", "engine", "Lcom/example/ashkicker/core/PharmacokineticEngine;", "getEngine", "()Lcom/example/ashkicker/core/PharmacokineticEngine;", "setEngine", "(Lcom/example/ashkicker/core/PharmacokineticEngine;)V", "hotspotManager", "Lcom/example/ashkicker/core/HotspotManager;", "getHotspotManager", "()Lcom/example/ashkicker/core/HotspotManager;", "setHotspotManager", "(Lcom/example/ashkicker/core/HotspotManager;)V", "isRunning", "", "protocol", "Lcom/example/ashkicker/domain/ProtocolEnforcer;", "getProtocol", "()Lcom/example/ashkicker/domain/ProtocolEnforcer;", "setProtocol", "(Lcom/example/ashkicker/domain/ProtocolEnforcer;)V", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "handleActivityTransition", "", "type", "transition", "logEvent", "Lcom/example/ashkicker/data/EventType;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", "flags", "startId", "setupActivityRecognition", "startForegroundService", "startPacingLoop", "updateNotification", "cp", "", "Companion", "app_debug"})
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
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_LOG_EVENT = "com.example.ashkicker.ACTION_LOG_EVENT";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_EVENT_TYPE = "com.example.ashkicker.EXTRA_EVENT_TYPE";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_REFRESH_HOTSPOTS = "com.example.ashkicker.ACTION_REFRESH_HOTSPOTS";
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.example.ashkicker.data.EventLog> currentEvents;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.ashkicker.service.PacerService.Companion Companion = null;
    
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
    
    private final void logEvent(com.example.ashkicker.data.EventType type) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/example/ashkicker/service/PacerService$Companion;", "", "()V", "ACTION_LOG_EVENT", "", "ACTION_REFRESH_HOTSPOTS", "EXTRA_EVENT_TYPE", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}