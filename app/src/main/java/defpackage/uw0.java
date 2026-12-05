package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class uw0 implements vr3 {
    public final /* synthetic */ int a;
    public final vr3 b;
    public final df1 c;

    public uw0(vr3 vr3Var, df1 df1Var, int i) {
        this.a = i;
        switch (i) {
            case 1:
                xv1.f(df1Var, "predicate");
                this.b = vr3Var;
                this.c = df1Var;
                break;
            default:
                xv1.f(df1Var, "keySelector");
                this.b = vr3Var;
                this.c = df1Var;
                break;
        }
    }

    @Override // defpackage.vr3
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new tw0(this.b.iterator(), this.c);
            default:
                return new ma1(this);
        }
    }
}
