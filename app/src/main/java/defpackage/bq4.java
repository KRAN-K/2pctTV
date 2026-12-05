package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bq4 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ ye0 S;
    public final /* synthetic */ u02 T;
    public final /* synthetic */ bf1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public bq4(ye0 ye0Var, bf1 bf1Var, bf1 bf1Var2, int i) {
        super(1);
        this.R = i;
        switch (i) {
            case 1:
                this.S = ye0Var;
                this.T = (u02) bf1Var;
                this.U = bf1Var2;
                super(1);
                break;
            default:
                this.S = ye0Var;
                this.U = bf1Var;
                this.T = (u02) bf1Var2;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r4v0, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r7v8, types: [bf1, u02] */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                String str = (String) obj;
                xv1.f(str, "first");
                HashMap map = eq4.a;
                ye0 ye0Var = this.S;
                String string = ye0Var.getString(R.string.parental_confirm_pin);
                xv1.e(string, "getString(...)");
                bf1 bf1Var = this.U;
                eq4.a(ye0Var, string, null, bf1Var, new tp(ye0Var, bf1Var, (bf1) this.T, str));
                break;
            default:
                String str2 = (String) obj;
                xv1.f(str2, "entered");
                List list = ix2.a;
                if (ix2.d(this.S, str2)) {
                    s26.a = SystemClock.elapsedRealtime() + 60000;
                    this.T.invoke();
                } else {
                    ye0 ye0Var2 = this.S;
                    bf1 bf1Var2 = this.U;
                    ?? r2 = this.T;
                    String string2 = ye0Var2.getString(R.string.parental_pin_wrong);
                    HashMap map2 = eq4.a;
                    String string3 = ye0Var2.getString(R.string.parental_enter_pin);
                    xv1.e(string3, "getString(...)");
                    eq4.a(ye0Var2, string3, string2, bf1Var2, new bq4(ye0Var2, r2, bf1Var2, 1));
                }
                break;
        }
        return pu4.a;
    }
}
