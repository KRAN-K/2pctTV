package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class sp1 extends RuntimeException {
    public final int R;
    public final transient tl3 S;

    public sp1(tl3 tl3Var) {
        StringBuilder sb = new StringBuilder("HTTP ");
        ul3 ul3Var = tl3Var.a;
        int i = ul3Var.U;
        sb.append(i);
        sb.append(" ");
        sb.append(ul3Var.T);
        super(sb.toString());
        this.R = i;
        this.S = tl3Var;
    }
}
