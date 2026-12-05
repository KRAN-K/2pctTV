package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uf6 implements ih6 {
    public static final uf6 b = new uf6(0);
    public final /* synthetic */ int a;

    public /* synthetic */ uf6(int i) {
        this.a = i;
    }

    @Override // defpackage.ih6
    public final ai6 zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!xf6.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (ai6) xf6.k(cls.asSubclass(xf6.class)).h(3, null);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.ih6
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return xf6.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
