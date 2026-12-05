package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.widget.LinearLayout;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tp extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public tp(ye0 ye0Var, bf1 bf1Var, bf1 bf1Var2, String str) {
        super(1);
        this.R = 5;
        this.S = str;
        this.T = ye0Var;
        this.U = bf1Var;
        this.V = (u02) bf1Var2;
    }

    /* JADX WARN: Type inference failed for: r7v7, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r8v3, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.List] */
    @Override // defpackage.df1
    public final Object invoke(Object obj) throws Exception {
        int i = this.R;
        qj0 qj0Var = null;
        int i2 = 1;
        pu4 pu4Var = pu4.a;
        Object obj2 = this.V;
        Object obj3 = this.U;
        ?? r9 = this.S;
        Object obj4 = this.T;
        switch (i) {
            case 0:
                String str = (String) obj;
                xv1.f(str, "host");
                cr crVar = cr.a;
                ck3 ck3Var = new ck3();
                String str2 = (String) r9;
                ck3Var.h(str + str2);
                StringBuilder sb = new StringBuilder("Bearer ");
                sb.append((String) obj4);
                ck3Var.d("Authorization", sb.toString());
                cr.h(ck3Var, str2);
                String string = ((tw1) obj3).toString();
                xv1.e(string, "toString(...)");
                ck3Var.f("POST", im0.n(string, cr.g));
                ul3 ul3VarG = cr.f.b(ck3Var.b()).g();
                int i3 = ul3VarG.U;
                df1 df1Var = (df1) obj2;
                try {
                    wl3 wl3Var = ul3VarG.X;
                    if (wl3Var == null) {
                        throw new Exception("Empty response");
                    }
                    String strQ = wl3Var.q();
                    if (!ul3VarG.f()) {
                        cr.d(i3, str2);
                        throw cr.b(i3, strQ);
                    }
                    Object objInvoke = df1Var.invoke(new tw1(strQ));
                    ul3VarG.close();
                    return objInvoke;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        s66.a(ul3VarG, th);
                        throw th2;
                    }
                }
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    ((LinearLayout) r9).setAlpha(1.0f);
                } else {
                    BrowseActivity browseActivity = (BrowseActivity) obj4;
                    browseActivity.Z(browseActivity.W0);
                    ((LinearLayout) obj3).setAlpha(0.75f);
                    ((LinearLayout) obj2).setAlpha(0.75f);
                }
                return pu4Var;
            case 2:
                String str3 = (String) obj;
                Activity activity = (Activity) obj4;
                xv1.f(str3, "second");
                String str4 = (String) r9;
                if (xv1.a(str4, str3)) {
                    List list = ix2.a;
                    ix2.m(activity, str4);
                    ((u02) obj3).invoke();
                } else {
                    j9 j9Var = new j9(activity);
                    j9Var.c(R.string.parental_pin_mismatch);
                    k9 k9VarM = j9Var.setPositiveButton(android.R.string.ok, null).i(new zt0((bf1) obj2, 1)).m();
                    int i4 = gv0.a;
                    gv0.g(k9VarM);
                }
                return pu4Var;
            case 3:
                String str5 = (String) ((a42) obj4).get(((Number) obj).intValue());
                TvAccountActivity tvAccountActivity = (TvAccountActivity) obj3;
                if (xv1.a(str5, tvAccountActivity.getString(R.string.tv_account_choose_image))) {
                    tvAccountActivity.S0.a((Intent) obj2);
                } else if (xv1.a(str5, tvAccountActivity.getString(R.string.avatar_remove_title))) {
                    tvAccountActivity.I(new n64(i2, qj0Var, tvAccountActivity, (String) r9));
                }
                return pu4Var;
            case 4:
                int iIntValue = ((Number) obj).intValue();
                bf1 bf1Var = (bf1) obj2;
                mo2 mo2Var = (mo2) obj3;
                ye0 ye0Var = (ye0) obj4;
                if (iIntValue == r9.size()) {
                    String string2 = ye0Var.getString(R.string.lists_new);
                    xv1.e(string2, "getString(...)");
                    fp fpVar = new fp(ye0Var, mo2Var, bf1Var, 12);
                    String string3 = ye0Var.getString(R.string.lists_name_hint);
                    xv1.e(string3, "getString(...)");
                    List listP = v66.p(new yn4(string3, "", 2));
                    String string4 = ye0Var.getString(R.string.lists_create);
                    xv1.e(string4, "getString(...)");
                    oi1.x(ye0Var, string2, null, listP, string4, new f62(3, fpVar), 36);
                } else {
                    oi1.c(ye0Var, ((bw4) r9.get(iIntValue)).a, ((bw4) r9.get(iIntValue)).b, mo2Var);
                    if (bf1Var != null) {
                        bf1Var.invoke();
                    }
                }
                return pu4Var;
            default:
                String str6 = (String) obj;
                ye0 ye0Var2 = (ye0) obj4;
                xv1.f(str6, "second");
                String str7 = (String) r9;
                if (xv1.a(str7, str6)) {
                    List list2 = ix2.a;
                    ix2.m(ye0Var2, str7);
                    ((u02) obj2).invoke();
                } else {
                    df6.m(ye0Var2, R.string.parental_pin_mismatch, true);
                    bf1 bf1Var2 = (bf1) obj3;
                    if (bf1Var2 != null) {
                        bf1Var2.invoke();
                    }
                }
                return pu4Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public tp(bf1 bf1Var, bf1 bf1Var2, Activity activity, String str) {
        super(1);
        this.R = 2;
        this.S = str;
        this.T = activity;
        this.U = (u02) bf1Var;
        this.V = bf1Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tp(a42 a42Var, TvAccountActivity tvAccountActivity, Intent intent, String str) {
        super(1);
        this.R = 3;
        this.T = a42Var;
        this.U = tvAccountActivity;
        this.V = intent;
        this.S = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tp(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(1);
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
        this.V = obj4;
    }
}
