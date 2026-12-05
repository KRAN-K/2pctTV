package defpackage;

import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i54 implements kh {
    public final /* synthetic */ k54 R;
    public final /* synthetic */ j54 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ qm U;
    public final /* synthetic */ qm V;

    public /* synthetic */ i54(k54 k54Var, j54 j54Var, int i, qm qmVar, qm qmVar2) {
        this.R = k54Var;
        this.S = j54Var;
        this.T = i;
        this.U = qmVar;
        this.V = qmVar2;
    }

    @Override // defpackage.kh
    /* JADX INFO: renamed from: apply */
    public final s42 mo0apply(Object obj) {
        j54 j54Var = this.S;
        Surface surface = (Surface) obj;
        k54 k54Var = this.R;
        k54Var.getClass();
        surface.getClass();
        try {
            j54Var.d();
            l54 l54Var = new l54(surface, this.T, k54Var.g.a, this.U, this.V);
            l54Var.a0.S.a(new g54(j54Var, 1), a66.a());
            n26.f("Consumer can only be linked once.", j54Var.r == null);
            j54Var.r = l54Var;
            return di5.c(l54Var);
        } catch (ys0 e) {
            return new gt1(e, 1);
        }
    }
}
