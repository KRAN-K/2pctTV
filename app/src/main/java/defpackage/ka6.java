package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ka6 implements zs2, a54 {
    public static final ka6 T;
    public static final ka6 U;
    public static final ka6 V;
    public static final ka6 W;
    public final /* synthetic */ int R;
    public final String S;

    static {
        int i = 0;
        T = new ka6("TINK", i);
        U = new ka6("CRUNCHY", i);
        V = new ka6("LEGACY", i);
        W = new ka6("NO_PREFIX", i);
    }

    public /* synthetic */ ka6(String str, int i) {
        this.R = i;
        this.S = str;
    }

    @Override // defpackage.a54
    public String a() {
        return this.S;
    }

    @Override // defpackage.zs2
    public Object i() {
        switch (this.R) {
            case 1:
                throw new ry1(this.S);
            default:
                throw new ry1(this.S);
        }
    }

    public String toString() {
        switch (this.R) {
            case 0:
                return this.S;
            default:
                return super.toString();
        }
    }

    public ka6(String str) {
        this.R = 3;
        xv1.f(str, "query");
        this.S = str;
    }

    @Override // defpackage.a54
    public void d(z44 z44Var) {
    }
}
