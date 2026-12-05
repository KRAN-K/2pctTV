package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ml5 implements mo5 {
    public static final ml5 b = new ml5(0);
    public final /* synthetic */ int a;

    public /* synthetic */ ml5(int i) {
        this.a = i;
    }

    @Override // defpackage.mo5
    public final jp5 zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!rl5.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (jp5) rl5.g(cls.asSubclass(rl5.class)).d(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.mo5
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return rl5.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
