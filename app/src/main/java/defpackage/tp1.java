package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tp1 implements hm2 {
    public static final hv2 b = hv2.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");
    public final qd1 a;

    public tp1(qd1 qd1Var) {
        this.a = qd1Var;
    }

    @Override // defpackage.hm2
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    @Override // defpackage.hm2
    public final gm2 b(Object obj, int i, int i2, lv2 lv2Var) {
        wh1 wh1Var = (wh1) obj;
        qd1 qd1Var = this.a;
        if (qd1Var != null) {
            em2 em2Var = (em2) qd1Var.S;
            fm2 fm2VarA = fm2.a(wh1Var);
            Object objA = em2Var.a(fm2VarA);
            ArrayDeque arrayDeque = fm2.b;
            synchronized (arrayDeque) {
                arrayDeque.offer(fm2VarA);
            }
            wh1 wh1Var2 = (wh1) objA;
            if (wh1Var2 == null) {
                em2Var.f(fm2.a(wh1Var), wh1Var);
            } else {
                wh1Var = wh1Var2;
            }
        }
        return new gm2(wh1Var, new dq1(wh1Var, ((Integer) lv2Var.c(b)).intValue()));
    }
}
