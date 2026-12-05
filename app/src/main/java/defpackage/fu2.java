package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fu2 implements d40 {
    public final yt2 R;
    public final /* synthetic */ hu2 S;

    public fu2(hu2 hu2Var, yt2 yt2Var) {
        xv1.f(yt2Var, "onBackPressedCallback");
        this.S = hu2Var;
        this.R = yt2Var;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [bf1, dg1] */
    @Override // defpackage.d40
    public final void cancel() {
        hu2 hu2Var = this.S;
        kg kgVar = hu2Var.b;
        yt2 yt2Var = this.R;
        kgVar.remove(yt2Var);
        if (xv1.a(hu2Var.c, yt2Var)) {
            yt2Var.getClass();
            hu2Var.c = null;
        }
        yt2Var.b.remove(this);
        ?? r0 = yt2Var.c;
        if (r0 != 0) {
            r0.invoke();
        }
        yt2Var.c = null;
    }
}
