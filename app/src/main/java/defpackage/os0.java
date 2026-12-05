package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class os0 implements Comparable {
    public final boolean R;
    public final boolean S;

    public os0(mc1 mc1Var, int i) {
        this.R = (mc1Var.e & 1) != 0;
        this.S = ms.m(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        os0 os0Var = (os0) obj;
        return zd0.a.c(this.S, os0Var.S).c(this.R, os0Var.R).e();
    }
}
