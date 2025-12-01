package com.example.ashkicker.logic;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J&\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/example/ashkicker/logic/PharmacokineticMath;", "", "userConfig", "Lcom/example/ashkicker/logic/UserConfig;", "(Lcom/example/ashkicker/logic/UserConfig;)V", "volumeDistributionLiters", "", "batemanFunction", "timeSinceDoseHours", "doseMg", "ka", "ke", "Companion", "app_debug"})
public final class PharmacokineticMath {
    @org.jetbrains.annotations.NotNull()
    private final com.example.ashkicker.logic.UserConfig userConfig = null;
    private static final double VD_L_PER_KG = 3.0;
    private final double volumeDistributionLiters = 0.0;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.ashkicker.logic.PharmacokineticMath.Companion Companion = null;
    
    public PharmacokineticMath(@org.jetbrains.annotations.NotNull()
    com.example.ashkicker.logic.UserConfig userConfig) {
        super();
    }
    
    /**
     * Calculates Plasma Concentration (Cp) in ng/mL.
     */
    public final double batemanFunction(double timeSinceDoseHours, double doseMg, double ka, double ke) {
        return 0.0;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/example/ashkicker/logic/PharmacokineticMath$Companion;", "", "()V", "VD_L_PER_KG", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}