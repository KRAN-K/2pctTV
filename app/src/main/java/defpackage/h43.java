package defpackage;

import java.io.File;
import java.util.IdentityHashMap;
import java.util.List;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class h43 extends v54 implements rf1 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ PlayerActivity T;
    public final /* synthetic */ m13 U;
    public final /* synthetic */ xh3 V;
    public final /* synthetic */ sk0 W;
    public final /* synthetic */ IdentityHashMap X;
    public final /* synthetic */ boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h43(PlayerActivity playerActivity, m13 m13Var, xh3 xh3Var, sk0 sk0Var, IdentityHashMap identityHashMap, boolean z, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = playerActivity;
        this.U = m13Var;
        this.V = xh3Var;
        this.W = sk0Var;
        this.X = identityHashMap;
        this.Y = z;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        h43 h43Var = new h43(this.T, this.U, this.V, this.W, this.X, this.Y, qj0Var);
        h43Var.S = obj;
        return h43Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((h43) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        h43 h43Var;
        tk0 tk0Var = tk0.R;
        int i = this.R;
        if (i == 0) {
            o56.d(obj);
            PlayerActivity playerActivity = this.T;
            try {
                objA = PlayerActivity.E(playerActivity, this.U.c);
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            this.R = 1;
            h43Var = this;
            obj = m43.o(this.V, playerActivity, this.X, this.Y, (File) objA, false, h43Var);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            h43Var = this;
        }
        String str = (String) obj;
        if (str == null) {
            return null;
        }
        List listN = m43.n(h43Var.X, str);
        if (listN.size() >= 20) {
            return listN;
        }
        return null;
    }
}
