package com.example.ashkicker.domain;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/example/ashkicker/domain/MaverickLogic;", "", "()V", "shouldSuppressPrompt", "", "cluster", "Lcom/example/ashkicker/data/SpatioTemporalCluster;", "app_debug"})
public final class MaverickLogic {
    
    @javax.inject.Inject()
    public MaverickLogic() {
        super();
    }
    
    /**
     * Maverick Logic:
     * IF Cluster.maverick_score > 0.8: Suppress NRT_PROMPT. Show HARM_REDUCTION_WARNING.
     */
    public final boolean shouldSuppressPrompt(@org.jetbrains.annotations.Nullable()
    com.example.ashkicker.data.SpatioTemporalCluster cluster) {
        return false;
    }
}