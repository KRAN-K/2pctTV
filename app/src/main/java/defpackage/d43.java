package defpackage;

import java.io.File;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class d43 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ m13 T;
    public final /* synthetic */ PlayerActivity U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d43(m13 m13Var, PlayerActivity playerActivity, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = m13Var;
        this.U = playerActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                d43 d43Var = new d43(this.T, this.U, qj0Var, 0);
                d43Var.S = obj;
                return d43Var;
            case 1:
                d43 d43Var2 = new d43(this.T, this.U, qj0Var, 1);
                d43Var2.S = obj;
                return d43Var2;
            default:
                d43 d43Var3 = new d43(this.U, this.T, qj0Var);
                d43Var3.S = obj;
                return d43Var3;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((d43) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objA2;
        Object objA3;
        int i = this.R;
        m13 m13Var = this.T;
        PlayerActivity playerActivity = this.U;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                try {
                    objA = PlayerActivity.E(playerActivity, m13Var.c);
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                return new qw2(m13Var, objA instanceof dm3 ? null : objA);
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                try {
                    objA2 = PlayerActivity.E(playerActivity, m13Var.c);
                    break;
                } catch (Throwable th2) {
                    objA2 = o56.a(th2);
                }
                return new qw2(m13Var, objA2 instanceof dm3 ? null : objA2);
            default:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                try {
                    File fileE = PlayerActivity.E(playerActivity, m13Var.c);
                    objA3 = fileE != null ? ka1.f(fileE, u80.a) : null;
                    break;
                } catch (Throwable th3) {
                    objA3 = o56.a(th3);
                }
                if (objA3 instanceof dm3) {
                    return null;
                }
                return objA3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d43(PlayerActivity playerActivity, m13 m13Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 2;
        this.U = playerActivity;
        this.T = m13Var;
    }
}
