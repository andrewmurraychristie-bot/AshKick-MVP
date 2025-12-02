package com.example.ashkicker.core;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bJ\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002JH\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0017H\u0002J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/example/ashkicker/core/DBSCANClusterer;", "", "epsilonMeters", "", "minPoints", "", "(DI)V", "cluster", "", "Lcom/example/ashkicker/core/Cluster;", "events", "Lcom/example/ashkicker/data/EventLog;", "distanceMeters", "p1", "p2", "expandCluster", "", "point", "neighbors", "allPoints", "visited", "", "clusterPoints", "", "getNeighbors", "app_debug"})
public final class DBSCANClusterer {
    private final double epsilonMeters = 0.0;
    private final int minPoints = 0;
    
    public DBSCANClusterer(double epsilonMeters, int minPoints) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.ashkicker.core.Cluster> cluster(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.ashkicker.data.EventLog> events) {
        return null;
    }
    
    private final void expandCluster(com.example.ashkicker.data.EventLog point, java.util.List<com.example.ashkicker.data.EventLog> neighbors, java.util.List<com.example.ashkicker.data.EventLog> allPoints, java.util.Set<com.example.ashkicker.data.EventLog> visited, java.util.List<com.example.ashkicker.data.EventLog> clusterPoints) {
    }
    
    private final java.util.List<com.example.ashkicker.data.EventLog> getNeighbors(com.example.ashkicker.data.EventLog point, java.util.List<com.example.ashkicker.data.EventLog> allPoints) {
        return null;
    }
    
    private final double distanceMeters(com.example.ashkicker.data.EventLog p1, com.example.ashkicker.data.EventLog p2) {
        return 0.0;
    }
    
    public DBSCANClusterer() {
        super();
    }
}