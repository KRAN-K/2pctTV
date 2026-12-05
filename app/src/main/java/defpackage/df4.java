package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class df4 extends zh {
    public final StringBuilder T;
    public String U;
    public final StringBuilder V;
    public final StringBuilder W;
    public boolean X;

    public df4() {
        super(1, 3);
        this.T = new StringBuilder();
        this.U = null;
        this.V = new StringBuilder();
        this.W = new StringBuilder();
        this.X = false;
    }

    @Override // defpackage.zh
    public final String toString() {
        return "<!doctype " + this.T.toString() + ">";
    }

    @Override // defpackage.zh
    public final void v() {
        zh.w(this.T);
        this.U = null;
        zh.w(this.V);
        zh.w(this.W);
        this.X = false;
    }
}
