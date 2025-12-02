package com.example.ashkicker.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0011"}, d2 = {"Lcom/example/ashkicker/ui/SetupViewModel;", "Landroidx/lifecycle/ViewModel;", "database", "Lcom/example/ashkicker/data/AppDatabase;", "(Lcom/example/ashkicker/data/AppDatabase;)V", "profile", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/example/ashkicker/data/UserBioProfile;", "getProfile", "()Lkotlinx/coroutines/flow/StateFlow;", "saveProfile", "", "weightKg", "", "ke", "isCalibration", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class SetupViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.ashkicker.data.AppDatabase database = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.ashkicker.data.UserBioProfile> profile = null;
    
    @javax.inject.Inject()
    public SetupViewModel(@org.jetbrains.annotations.NotNull()
    com.example.ashkicker.data.AppDatabase database) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.ashkicker.data.UserBioProfile> getProfile() {
        return null;
    }
    
    public final void saveProfile(double weightKg, double ke, boolean isCalibration) {
    }
}