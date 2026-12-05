package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fb5 implements hc5 {
    public static final fb5 b = new fb5(0);
    public final /* synthetic */ int a;

    public /* synthetic */ fb5(int i) {
        this.a = i;
    }

    @Override // defpackage.hc5
    public final pc5 zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!hb5.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (pc5) hb5.i(cls.asSubclass(hb5.class)).l(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.hc5
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return hb5.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
