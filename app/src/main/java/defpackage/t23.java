package defpackage;

import android.util.Log;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class t23 extends v54 implements rf1 {
    public final /* synthetic */ int R = 1;
    public final /* synthetic */ PlayerActivity S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t23(k45 k45Var, PlayerActivity playerActivity, PlayerActivity playerActivity2, bf1 bf1Var, TextView textView, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = k45Var;
        this.S = playerActivity;
        this.U = playerActivity2;
        this.V = bf1Var;
        this.W = textView;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                t23 t23Var = new t23(this.S, (String) this.U, (String) this.V, (String) this.W, qj0Var);
                t23Var.T = obj;
                return t23Var;
            case 1:
                return new t23((k45) this.T, this.S, (PlayerActivity) this.U, (bf1) this.V, (TextView) this.W, qj0Var);
            default:
                return new t23(this.S, (n13) this.T, (xh3) this.U, (ArrayList) this.V, (b34) this.W, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                t23 t23Var = (t23) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                t23Var.invokeSuspend(pu4Var);
                return pu4Var;
            case 1:
                return ((t23) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            default:
                t23 t23Var2 = (t23) create(sk0Var, qj0Var);
                pu4 pu4Var2 = pu4.a;
                t23Var2.invokeSuspend(pu4Var2);
                return pu4Var2;
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        String str;
        int i = this.R;
        pu4 pu4Var = pu4.a;
        PlayerActivity playerActivity = this.S;
        Object obj2 = this.W;
        Object obj3 = this.V;
        Object obj4 = this.U;
        switch (i) {
            case 0:
                String str2 = (String) obj3;
                PlayerActivity playerActivity2 = this.S;
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                try {
                    File fileE = PlayerActivity.E(playerActivity2, (String) obj4);
                    String str3 = null;
                    if (fileE != null) {
                        try {
                            objA = ka1.f(fileE, u80.a);
                        } catch (Throwable th) {
                            objA = o56.a(th);
                        }
                        if (objA instanceof dm3) {
                            objA = null;
                        }
                        str = (String) objA;
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        mi3 mi3Var = b34.k;
                        if (w76.d(str).size() > 3) {
                            str3 = str;
                        }
                    }
                    if (str3 == null) {
                        playerActivity2.runOnUiThread(new s23(0, PlayerActivity.x2(str2), playerActivity2));
                    } else {
                        playerActivity2.runOnUiThread(new p7(playerActivity2, str3, str2, (String) obj2, 13));
                    }
                    break;
                } catch (Exception e) {
                    Log.e("PlayerActivity", "Sub download error: " + e.getMessage());
                    playerActivity2.runOnUiThread(new vz2(17, playerActivity2));
                }
                return pu4Var;
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                k45 k45Var = (k45) this.T;
                bf1 bf1Var = (bf1) obj3;
                fp fpVar = new fp((PlayerActivity) obj4, bf1Var, (TextView) obj2, 4);
                hv0 hv0Var = new hv0(bf1Var, 1);
                k45Var.getClass();
                return k45.a(playerActivity, fpVar, hv0Var);
            default:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                n13 n13Var = (n13) this.T;
                mi3 mi3Var2 = PlayerActivity.b9;
                playerActivity.B0(n13Var);
                playerActivity.O7 = false;
                playerActivity.R7 = 0;
                playerActivity.S7 = 0;
                playerActivity.T7 = 60000L;
                xh3 xh3Var = (xh3) obj4;
                Long lO0 = playerActivity.O0((ArrayList) obj3, ((b34) obj2).e());
                xh3Var.R = lO0 != null ? lO0.longValue() : Long.MIN_VALUE;
                return pu4Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t23(PlayerActivity playerActivity, n13 n13Var, xh3 xh3Var, ArrayList arrayList, b34 b34Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = playerActivity;
        this.T = n13Var;
        this.U = xh3Var;
        this.V = arrayList;
        this.W = b34Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t23(PlayerActivity playerActivity, String str, String str2, String str3, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = playerActivity;
        this.U = str;
        this.V = str2;
        this.W = str3;
    }
}
