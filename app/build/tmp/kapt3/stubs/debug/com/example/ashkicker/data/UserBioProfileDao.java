package com.example.ashkicker.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\'J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u00a7@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/example/ashkicker/data/UserBioProfileDao;", "", "getProfile", "Lkotlinx/coroutines/flow/Flow;", "Lcom/example/ashkicker/data/UserBioProfile;", "getProfileSnapshot", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "", "profile", "(Lcom/example/ashkicker/data/UserBioProfile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao()
public abstract interface UserBioProfileDao {
    
    @androidx.room.Query(value = "SELECT * FROM user_bio_profile WHERE id = 1")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.example.ashkicker.data.UserBioProfile> getProfile();
    
    @androidx.room.Query(value = "SELECT * FROM user_bio_profile WHERE id = 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getProfileSnapshot(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.ashkicker.data.UserBioProfile> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.example.ashkicker.data.UserBioProfile profile, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}