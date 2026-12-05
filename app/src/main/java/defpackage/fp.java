package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.widget.TextView;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.tv.TvDevicesActivity;
import org.clipbox.player.tv.TvPluginsActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fp extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp(xn xnVar, TvDevicesActivity tvDevicesActivity, String str) {
        super(1);
        this.R = 11;
        this.T = xnVar;
        this.U = tvDevicesActivity;
        this.S = str;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r0v24, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r0v43, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r1v28, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r1v29, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v40, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r1v42, types: [bf1, u02] */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        String string;
        int i = 0;
        switch (this.R) {
            case 0:
                String str = (String) obj;
                xv1.f(str, "host");
                cr crVar = cr.a;
                ck3 ck3Var = new ck3();
                String str2 = (String) this.S;
                ck3Var.h(str + str2);
                ck3Var.d("Authorization", "Bearer " + ((String) this.T));
                cr.h(ck3Var, str2);
                ck3Var.c();
                ul3 ul3VarG = cr.f.b(ck3Var.b()).g();
                int i2 = ul3VarG.U;
                df1 df1Var = (df1) this.U;
                try {
                    wl3 wl3Var = ul3VarG.X;
                    if (wl3Var == null) {
                        throw new Exception("Empty response");
                    }
                    String strQ = wl3Var.q();
                    if (!ul3VarG.f()) {
                        cr.d(i2, str2);
                        throw cr.b(i2, strQ);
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
                String str3 = (String) obj;
                xv1.f(str3, "host");
                ck3 ck3Var2 = new ck3();
                ck3Var2.h(str3 + ((String) this.S));
                ck3Var2.c();
                String str4 = (String) this.T;
                if (str4 != null && !c24.J(str4)) {
                    ck3Var2.d("Authorization", "Bearer ".concat(str4));
                }
                ul3 ul3VarG2 = cr.f.b(ck3Var2.b()).g();
                ?? r0 = (u02) this.U;
                try {
                    wl3 wl3Var2 = ul3VarG2.X;
                    if (wl3Var2 == null) {
                        throw new Exception("Empty response");
                    }
                    String strQ2 = wl3Var2.q();
                    if (!ul3VarG2.f()) {
                        throw cr.b(ul3VarG2.U, strQ2);
                    }
                    Object objInvoke2 = r0.invoke(new tw1(strQ2));
                    ul3VarG2.close();
                    return objInvoke2;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        s66.a(ul3VarG2, th3);
                        throw th4;
                    }
                }
            case 2:
                String str5 = (String) obj;
                xv1.f(str5, "host");
                ck3 ck3Var3 = new ck3();
                ck3Var3.h(str5.concat((String) this.S));
                String string2 = ((tw1) this.T).toString();
                xv1.e(string2, "toString(...)");
                ck3Var3.f("POST", im0.n(string2, cr.g));
                ul3 ul3VarG3 = cr.f.b(ck3Var3.b()).g();
                ?? r1 = (u02) this.U;
                try {
                    wl3 wl3Var3 = ul3VarG3.X;
                    if (wl3Var3 == null) {
                        throw new Exception("Empty response");
                    }
                    String strQ3 = wl3Var3.q();
                    if (!ul3VarG3.f()) {
                        throw cr.b(ul3VarG3.U, strQ3);
                    }
                    Object objInvoke3 = r1.invoke(new tw1(strQ3));
                    ul3VarG3.close();
                    return objInvoke3;
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        s66.a(ul3VarG3, th5);
                        throw th6;
                    }
                }
            case 3:
                String str6 = (String) obj;
                xv1.f(str6, "name");
                CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
                Context context = (Context) this.S;
                bw4 bw4VarC = cw4.c(context, str6);
                if (bw4VarC == null) {
                    String string3 = context.getString(R.string.lists_full);
                    xv1.e(string3, "getString(...)");
                    df6.p(context, string3, false);
                } else {
                    int i3 = bw4VarC.a;
                    String str7 = bw4VarC.b;
                    Boolean boolL = cw4.l(context, i3, (mo2) this.T);
                    if (xv1.a(boolL, Boolean.TRUE)) {
                        string = context.getString(R.string.lists_added_fmt, str7);
                    } else if (xv1.a(boolL, Boolean.FALSE)) {
                        string = context.getString(R.string.lists_removed_fmt, str7);
                    } else {
                        if (boolL != null) {
                            throw new ke0();
                        }
                        string = context.getString(R.string.lists_full);
                    }
                    xv1.c(string);
                    df6.p(context, string, false);
                    bf1 bf1Var = (bf1) this.U;
                    if (bf1Var != null) {
                        bf1Var.invoke();
                    }
                }
                return pu4.a;
            case 4:
                int iIntValue = ((Number) obj).intValue();
                w22 w22VarA = pi5.a((PlayerActivity) this.S);
                yr0 yr0Var = jw0.a;
                l46.c(w22VarA, r72.a, new j3((bf1) this.T, (TextView) this.U, (PlayerActivity) this.S, iIntValue, null, 17), 2);
                return pu4.a;
            case 5:
                int iIntValue2 = ((Number) obj).intValue();
                PlayerActivity playerActivity = (PlayerActivity) this.T;
                wh3 wh3Var = (wh3) this.S;
                if (iIntValue2 != wh3Var.R) {
                    wh3Var.R = iIntValue2;
                    w22 w22VarA2 = pi5.a(playerActivity);
                    yr0 yr0Var2 = jw0.a;
                    l46.c(w22VarA2, r72.a, new rq(iIntValue2, (qj0) null, (df1) this.U, playerActivity), 2);
                }
                return pu4.a;
            case 6:
                String str8 = (String) obj;
                xv1.f(str8, "first");
                Activity activity = (Activity) this.S;
                String string4 = activity.getString(R.string.parental_confirm_pin);
                xv1.e(string4, "getString(...)");
                bf1 bf1Var2 = (bf1) this.T;
                oi1.y(activity, string4, null, null, null, bf1Var2, new tp((bf1) this.U, bf1Var2, activity, str8), 28);
                return pu4.a;
            case 7:
                xv1.f((String) obj, TranslateLanguage.ITALIAN);
                s26.a = SystemClock.elapsedRealtime() + 60000;
                v01.a((u02) this.U, (xb3) this.S, (Activity) this.T);
                return pu4.a;
            case 8:
                Map map = (Map) obj;
                xv1.f(map, "done");
                HashMap map2 = new HashMap();
                int i4 = 0;
                for (List list : this.S) {
                    int i5 = i4 + 1;
                    String str9 = (String) map.get(Integer.valueOf(i4));
                    if (str9 != null) {
                        i44 i44Var = i44.a;
                        ArrayList arrayList = (ArrayList) this.U;
                        ArrayList arrayList2 = new ArrayList(kc0.B(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList2.add((String) arrayList.get(((Number) it.next()).intValue()));
                        }
                        int i6 = 0;
                        for (Object obj2 : i44.e(str9, arrayList2)) {
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                jc0.A();
                                throw null;
                            }
                            map2.put(list.get(i6), (String) obj2);
                            i6 = i7;
                        }
                    }
                    i4 = i5;
                }
                ((fp) this.T).invoke(map2);
                return pu4.a;
            case 9:
                Map map3 = (Map) obj;
                xv1.f(map3, "done");
                a44 a44Var = (a44) this.S;
                ArrayList arrayListY0 = ic0.y0(a44Var.b);
                Iterator it2 = ((ArrayList) this.T).iterator();
                while (it2.hasNext()) {
                    int i8 = i + 1;
                    int i9 = ((du1) it2.next()).a;
                    String str10 = (String) map3.get(Integer.valueOf(i));
                    if (str10 == null) {
                        str10 = "";
                    }
                    arrayListY0.set(i9, str10);
                    i = i8;
                }
                ((df1) this.U).invoke(a44Var.a(arrayListY0));
                return pu4.a;
            case 10:
                int iIntValue3 = ((Number) obj).intValue();
                TvDetailActivity tvDetailActivity = (TvDetailActivity) this.S;
                tvDetailActivity.G0 = iIntValue3;
                ln4 ln4Var = (ln4) ((yh3) this.T).R;
                if (ln4Var != null) {
                    int iIndexOf = ((List) this.U).indexOf(Integer.valueOf(iIntValue3));
                    ln4Var.e = iIndexOf >= 0 ? iIndexOf : 0;
                }
                tvDetailActivity.L();
                return pu4.a;
            case 11:
                int iIntValue4 = ((Number) obj).intValue();
                xn xnVar = (xn) this.T;
                TvDevicesActivity tvDevicesActivity = (TvDevicesActivity) this.U;
                if (iIntValue4 == 1) {
                    qj0 qj0Var = null;
                    if (xnVar.f) {
                        x64.z(tvDevicesActivity, null);
                        tvDevicesActivity.finish();
                    } else {
                        l46.c(pi5.a(tvDevicesActivity), null, new le4((String) this.S, xnVar, tvDevicesActivity, qj0Var, 5), 3);
                    }
                }
                return pu4.a;
            case 12:
                String str11 = (String) obj;
                xv1.f(str11, "name");
                CopyOnWriteArrayList copyOnWriteArrayList2 = cw4.a;
                ye0 ye0Var = (ye0) this.S;
                bw4 bw4VarC2 = cw4.c(ye0Var, str11);
                if (bw4VarC2 == null) {
                    df6.m(ye0Var, R.string.lists_full, false);
                } else {
                    oi1.c(ye0Var, bw4VarC2.a, bw4VarC2.b, (mo2) this.T);
                    bf1 bf1Var3 = (bf1) this.U;
                    if (bf1Var3 != null) {
                        bf1Var3.invoke();
                    }
                }
                return pu4.a;
            case 13:
                String str12 = (String) obj;
                xv1.f(str12, "entered");
                List list2 = ix2.a;
                if (ix2.d((ye0) this.S, str12)) {
                    s26.a = SystemClock.elapsedRealtime() + 60000;
                    oi1.b((ye0) this.S, (u02) this.U, (xb3) this.T);
                } else {
                    ye0 ye0Var2 = (ye0) this.S;
                    xb3 xb3Var = (xb3) this.T;
                    ?? r2 = (u02) this.U;
                    String string5 = ye0Var2.getString(R.string.parental_pin_wrong);
                    xv1.e(string5, "getString(...)");
                    HashMap map4 = eq4.a;
                    String string6 = ye0Var2.getString(R.string.parental_enter_pin);
                    xv1.e(string6, "getString(...)");
                    eq4.a(ye0Var2, string6, string5, null, new fp(ye0Var2, (bf1) r2, xb3Var));
                }
                return pu4.a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                f74 f74Var = c83.a;
                c83.i((TvPluginsActivity) this.S, ((a83) this.T).a, ((b83) this.U).a, zBooleanValue);
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public fp(ye0 ye0Var, bf1 bf1Var, xb3 xb3Var) {
        super(1);
        this.R = 13;
        this.S = ye0Var;
        this.T = xb3Var;
        this.U = (u02) bf1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public fp(bf1 bf1Var, xb3 xb3Var, Activity activity) {
        super(1);
        this.R = 7;
        this.S = xb3Var;
        this.T = activity;
        this.U = (u02) bf1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public fp(Activity activity, bf1 bf1Var, bf1 bf1Var2) {
        super(1);
        this.R = 6;
        this.S = activity;
        this.T = bf1Var;
        this.U = (u02) bf1Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fp(Object obj, Object obj2, Object obj3, int i) {
        super(1);
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public fp(String str, tw1 tw1Var, df1 df1Var) {
        super(1);
        this.R = 2;
        this.S = str;
        this.T = tw1Var;
        this.U = (u02) df1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public fp(String str, String str2, df1 df1Var) {
        super(1);
        this.R = 1;
        this.S = str;
        this.T = str2;
        this.U = (u02) df1Var;
    }
}
