package com.example.ashkicker.domain;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n\u00a8\u0006\u000b"}, d2 = {"Lcom/example/ashkicker/domain/ParadoxInterceptor;", "", "()V", "checkParadox", "Lcom/example/ashkicker/data/ParadoxReason;", "event", "Lcom/example/ashkicker/data/EventLog;", "currentCp", "", "profile", "Lcom/example/ashkicker/data/UserBioProfile;", "app_debug"})
public final class ParadoxInterceptor {
    
    @javax.inject.Inject()
    public ParadoxInterceptor() {
        super();
    }
    
    /**
     * Checks if an event is a Paradox.
     * IF Event.SMOKE logged AND Current_Cp > C_tox: Flag as Paradox.
     */
    @org.jetbrains.annotations.NotNull()
    public final com.example.ashkicker.data.ParadoxReason checkParadox(@org.jetbrains.annotations.NotNull()
    com.example.ashkicker.data.EventLog event, double currentCp, @org.jetbrains.annotations.NotNull()
    com.example.ashkicker.data.UserBioProfile profile) {
        return null;
    }
}