package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jx0 {
    public static final jx0 b = new jx0(1);
    public static final jx0 c;
    public static final jx0 d;
    public static final hv2 e;
    public static final boolean f;
    public final /* synthetic */ int a;

    static {
        jx0 jx0Var = new jx0(0);
        c = new jx0(2);
        d = jx0Var;
        e = hv2.a(jx0Var, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        f = true;
    }

    public /* synthetic */ jx0(int i) {
        this.a = i;
    }

    public final float a(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                return Math.max(i3 / i, i4 / i2);
            case 1:
                if (f) {
                    return Math.min(i3 / i, i4 / i2);
                }
                int iMax = Math.max(i2 / i4, i / i3);
                if (iMax == 0) {
                    return 1.0f;
                }
                return 1.0f / Integer.highestOneBit(iMax);
            default:
                return 1.0f;
        }
    }
}
