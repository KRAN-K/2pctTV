package defpackage;

import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i53 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ y50 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i53(int i, y50 y50Var, PlayerActivity playerActivity) {
        super(1);
        this.R = i;
        this.S = y50Var;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                try {
                    this.S.e(((double) ((Number) obj).intValue()) / 100.0d);
                } catch (Throwable th) {
                    o56.a(th);
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                y50 y50Var = this.S;
                try {
                    y50Var.getClass();
                    k26.c();
                    mi5 mi5Var = y50Var.i;
                    if (mi5Var != null && mi5Var.g()) {
                        cv cvVarA = h94.a();
                        cvVarA.d = new ka(mi5Var, zBooleanValue);
                        cvVarA.b = 8412;
                        mi5Var.doWrite(cvVarA.a());
                    }
                } catch (Throwable th2) {
                    o56.a(th2);
                }
                break;
        }
        return pu4.a;
    }
}
