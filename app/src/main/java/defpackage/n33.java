package defpackage;

import org.clipbox.player.R;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n33 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ df1 S;
    public final /* synthetic */ PlayerActivity T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n33(int i, qj0 qj0Var, df1 df1Var, PlayerActivity playerActivity) {
        super(2, qj0Var);
        this.R = i;
        this.S = df1Var;
        this.T = playerActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new n33(0, qj0Var, this.S, this.T);
            case 1:
                return new n33(1, qj0Var, this.S, this.T);
            case 2:
                return new n33(2, qj0Var, this.S, this.T);
            case 3:
                return new n33(3, qj0Var, this.S, this.T);
            default:
                return new n33(4, qj0Var, this.S, this.T);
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
            case 2:
                break;
            case 3:
                break;
        }
        return ((n33) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        PlayerActivity playerActivity = this.T;
        df1 df1Var = this.S;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                if (df1Var == null) {
                    return null;
                }
                String string = playerActivity.getString(R.string.subtitle_translating);
                xv1.e(string, "getString(...)");
                df1Var.invoke(string);
                return pu4Var;
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                if (df1Var == null) {
                    return null;
                }
                String string2 = playerActivity.getString(R.string.subtitle_translating);
                xv1.e(string2, "getString(...)");
                df1Var.invoke(string2);
                return pu4Var;
            case 2:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                if (df1Var == null) {
                    return null;
                }
                String string3 = playerActivity.getString(R.string.subtitle_translating);
                xv1.e(string3, "getString(...)");
                df1Var.invoke(string3);
                return pu4Var;
            case 3:
                tk0 tk0Var4 = tk0.R;
                o56.d(obj);
                if (df1Var == null) {
                    return null;
                }
                String string4 = playerActivity.getString(R.string.subtitle_translating);
                xv1.e(string4, "getString(...)");
                df1Var.invoke(string4);
                return pu4Var;
            default:
                tk0 tk0Var5 = tk0.R;
                o56.d(obj);
                if (df1Var == null) {
                    return null;
                }
                String string5 = playerActivity.getString(R.string.subtitle_translating);
                xv1.e(string5, "getString(...)");
                df1Var.invoke(string5);
                return pu4Var;
        }
    }
}
