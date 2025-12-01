package com.example.ashkicker.logic;

/**
 * Base class for any nicotine event.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B7\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u0082\u0001\u0002\u0017\u0018\u00a8\u0006\u0019"}, d2 = {"Lcom/example/ashkicker/logic/NicotineEvent;", "", "id", "", "timestamp", "Ljava/time/LocalDateTime;", "doseMg", "", "ka", "lagMin", "", "label", "(Ljava/lang/String;Ljava/time/LocalDateTime;DDJLjava/lang/String;)V", "getDoseMg", "()D", "getId", "()Ljava/lang/String;", "getKa", "getLabel", "getLagMin", "()J", "getTimestamp", "()Ljava/time/LocalDateTime;", "Lcom/example/ashkicker/logic/BuccalEvent;", "Lcom/example/ashkicker/logic/CombustionEvent;", "app_debug"})
public abstract class NicotineEvent {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String id = null;
    @org.jetbrains.annotations.NotNull()
    private final java.time.LocalDateTime timestamp = null;
    private final double doseMg = 0.0;
    private final double ka = 0.0;
    private final long lagMin = 0L;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String label = null;
    
    private NicotineEvent(java.lang.String id, java.time.LocalDateTime timestamp, double doseMg, double ka, long lagMin, java.lang.String label) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDateTime getTimestamp() {
        return null;
    }
    
    public final double getDoseMg() {
        return 0.0;
    }
    
    public final double getKa() {
        return 0.0;
    }
    
    public final long getLagMin() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLabel() {
        return null;
    }
}