package org.clipbox.player.tv;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import defpackage.a7;
import defpackage.ao4;
import defpackage.c24;
import defpackage.cr;
import defpackage.cu3;
import defpackage.df6;
import defpackage.dm3;
import defpackage.em3;
import defpackage.g62;
import defpackage.gj0;
import defpackage.go;
import defpackage.go4;
import defpackage.ho;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j93;
import defpackage.jc0;
import defpackage.ka4;
import defpackage.l46;
import defpackage.mi3;
import defpackage.mj3;
import defpackage.mx;
import defpackage.n66;
import defpackage.no;
import defpackage.o26;
import defpackage.o56;
import defpackage.on1;
import defpackage.pi5;
import defpackage.pl4;
import defpackage.pu4;
import defpackage.q3;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sq4;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tq4;
import defpackage.u86;
import defpackage.uc4;
import defpackage.uq4;
import defpackage.v5;
import defpackage.v66;
import defpackage.vn;
import defpackage.vq4;
import defpackage.w22;
import defpackage.w5;
import defpackage.wq4;
import defpackage.wx2;
import defpackage.xn4;
import defpackage.xq4;
import defpackage.xv1;
import defpackage.xx2;
import defpackage.yn;
import defpackage.zc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvPremiumActivity extends zc {
    public static final /* synthetic */ int g1 = 0;
    public TextView A0;
    public TextView B0;
    public View C0;
    public TextView D0;
    public TextView E0;
    public TextView F0;
    public View G0;
    public boolean H0;
    public ImageView I0;
    public go J0;
    public vn K0;
    public boolean L0;
    public boolean M0;
    public String N0;
    public String O0;
    public long P0;
    public boolean Q0;
    public boolean R0;
    public boolean T0;
    public String U0;
    public pl4 V0;
    public String X0;
    public String Y0;
    public String Z0;
    public String a1;
    public String b1;
    public boolean c1;
    public String d1;
    public String e1;
    public boolean f1;
    public TextView q0;
    public View r0;
    public View s0;
    public View t0;
    public TextView u0;
    public View v0;
    public ImageView w0;
    public ProgressBar x0;
    public ImageView y0;
    public TextView z0;
    public final mx S0 = n66.a(-1, null, 6);
    public String W0 = "vip";

    public static final void E(View view) {
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (!textView.isClickable()) {
                textView.setFocusable(false);
            }
        }
        boolean z = view instanceof ViewGroup;
        if (z && ((ViewGroup) view).isClickable()) {
            xn4.b(view, 12.0f, false, 8);
            view.post(new w5(16, view));
        }
        if (z) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                xv1.e(childAt, "getChildAt(...)");
                E(childAt);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00df  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:49:0x0101  */
    /* JADX WARN: Code duplicated, block: B:52:0x010b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0111  */
    /* JADX WARN: Code duplicated, block: B:56:0x0122  */
    /* JADX WARN: Code duplicated, block: B:58:0x0126  */
    /* JADX WARN: Code duplicated, block: B:59:0x0129  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:66:0x0156  */
    /* JADX WARN: Code duplicated, block: B:68:0x016b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0172  */
    /* JADX WARN: Code duplicated, block: B:74:0x017a A[PHI: r0 r1
  0x017a: PHI (r0v4 org.clipbox.player.tv.TvPremiumActivity) = (r0v2 org.clipbox.player.tv.TvPremiumActivity), (r0v7 org.clipbox.player.tv.TvPremiumActivity) binds: [B:45:0x00ef, B:73:0x0178] A[DONT_GENERATE, DONT_INLINE]
  0x017a: PHI (r1v9 java.lang.String) = (r1v7 java.lang.String), (r1v11 java.lang.String) binds: [B:45:0x00ef, B:73:0x0178] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x017e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0188  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0194  */
    public static final Object w(TvPremiumActivity tvPremiumActivity, sj0 sj0Var) throws Throwable {
        xq4 xq4Var;
        String strD;
        Object objF;
        Object objF2;
        TvPremiumActivity tvPremiumActivity2;
        SharedPreferences sharedPreferences;
        String string;
        Object objI;
        TvPremiumActivity tvPremiumActivity3;
        String str;
        Object obj;
        go goVar;
        go goVar2;
        boolean z;
        j93 j93Var;
        ho hoVar;
        go goVar3;
        go goVarA;
        int i;
        String str2;
        go goVar4;
        String str3;
        go goVar5;
        TvPremiumActivity tvPremiumActivity4 = tvPremiumActivity;
        if (sj0Var instanceof xq4) {
            xq4Var = (xq4) sj0Var;
            int i2 = xq4Var.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xq4Var.V = i2 - Integer.MIN_VALUE;
            } else {
                xq4Var = new xq4(tvPremiumActivity4, sj0Var);
            }
        } else {
            xq4Var = new xq4(tvPremiumActivity4, sj0Var);
        }
        Object obj2 = xq4Var.T;
        tk0 tk0Var = tk0.R;
        int i3 = xq4Var.V;
        pu4 pu4Var = pu4.a;
        if (i3 != 0) {
            if (i3 == 1) {
                tvPremiumActivity4 = (TvPremiumActivity) xq4Var.S;
                tvPremiumActivity2 = xq4Var.R;
                o56.d(obj2);
                objF2 = ((em3) obj2).R;
                tvPremiumActivity4.J0 = (go) (objF2 instanceof dm3 ? null : objF2);
                tvPremiumActivity2.B();
                return pu4Var;
            }
            if (i3 == 2) {
                String str4 = (String) xq4Var.S;
                TvPremiumActivity tvPremiumActivity5 = xq4Var.R;
                o56.d(obj2);
                Object obj3 = ((em3) obj2).R;
                strD = str4;
                tvPremiumActivity4 = tvPremiumActivity5;
                objF = obj3;
                if (!(objF instanceof dm3)) {
                    tvPremiumActivity4.J0 = (go) objF;
                }
                xv1.f(tvPremiumActivity4, "ctx");
                sharedPreferences = tvPremiumActivity4.getSharedPreferences("clipbox_premium", 0);
                string = sharedPreferences.getString("invoice", null);
                if (string == null) {
                    string = null;
                } else if (System.currentTimeMillis() - sharedPreferences.getLong("at", 0L) > 10800000) {
                    tvPremiumActivity4.getSharedPreferences("clipbox_premium", 0).edit().clear().apply();
                    string = null;
                }
                if (string != null) {
                    goVar = tvPremiumActivity4.J0;
                    if (goVar != null) {
                        z = goVar.c;
                        j93Var = j93.a;
                        if (z != j93Var.A(tvPremiumActivity4)) {
                            j93Var.Q(goVar.j, tvPremiumActivity4, z, false);
                        }
                    }
                    tvPremiumActivity4.B();
                    goVar2 = tvPremiumActivity4.J0;
                    if (goVar2 != null && y(goVar2) && tvPremiumActivity4.K0 == null && !tvPremiumActivity4.T0 && !xv1.a(tvPremiumActivity4.U0, tvPremiumActivity4.W0)) {
                        xq4Var.R = null;
                        xq4Var.S = null;
                        xq4Var.V = 4;
                        if (tvPremiumActivity4.z(strD, xq4Var) == tk0Var) {
                        }
                    }
                    return pu4Var;
                }
                cr crVar = cr.a;
                xq4Var.R = tvPremiumActivity4;
                xq4Var.S = strD;
                xq4Var.V = 3;
                objI = crVar.I(strD, string, xq4Var);
                if (objI != tk0Var) {
                    tvPremiumActivity3 = tvPremiumActivity4;
                    str = strD;
                    obj = objI;
                }
            } else {
                if (i3 != 3) {
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj2);
                    return pu4Var;
                }
                str = (String) xq4Var.S;
                tvPremiumActivity3 = xq4Var.R;
                o56.d(obj2);
                obj = ((em3) obj2).R;
            }
            if (!(obj instanceof dm3)) {
                hoVar = (ho) obj;
                goVar3 = tvPremiumActivity3.J0;
                if (goVar3 != null) {
                    boolean z2 = hoVar.b;
                    int i4 = hoVar.c;
                    double d = hoVar.d;
                    double d2 = hoVar.e;
                    str3 = hoVar.f;
                    if (c24.J(str3)) {
                        goVar5 = tvPremiumActivity3.J0;
                        if (goVar5 != null) {
                            str3 = goVar5.j;
                        } else {
                            str3 = "";
                        }
                    }
                    goVarA = go.a(goVar3, z2, i4, d, d2, 0.0d, str3, 130451);
                } else {
                    goVarA = null;
                }
                tvPremiumActivity3.J0 = goVarA;
                i = hoVar.c;
                str2 = hoVar.a;
                if (i != 2 || ic0.N(cu3.i("Settled", "Expired", "Invalid"), str2)) {
                    tvPremiumActivity3.getSharedPreferences("clipbox_premium", 0).edit().clear().apply();
                    if (xv1.a(str2, "Expired")) {
                        tvPremiumActivity3.K0 = null;
                        goVar4 = tvPremiumActivity3.J0;
                        if (goVar4 != null && !goVar4.n) {
                            tvPremiumActivity3.L0 = false;
                        }
                    }
                }
            }
            strD = str;
            tvPremiumActivity4 = tvPremiumActivity3;
            goVar = tvPremiumActivity4.J0;
            if (goVar != null) {
                z = goVar.c;
                j93Var = j93.a;
                if (z != j93Var.A(tvPremiumActivity4)) {
                    j93Var.Q(goVar.j, tvPremiumActivity4, z, false);
                }
            }
            tvPremiumActivity4.B();
            goVar2 = tvPremiumActivity4.J0;
            if (goVar2 != null) {
                xq4Var.R = null;
                xq4Var.S = null;
                xq4Var.V = 4;
                if (tvPremiumActivity4.z(strD, xq4Var) == tk0Var) {
                }
            }
            return pu4Var;
        }
        o56.d(obj2);
        strD = j93.a.d(tvPremiumActivity4);
        if (strD == null) {
            cr crVar2 = cr.a;
            xq4Var.R = tvPremiumActivity4;
            xq4Var.S = tvPremiumActivity4;
            xq4Var.V = 1;
            objF2 = crVar2.F(null, xq4Var);
            if (objF2 != tk0Var) {
                tvPremiumActivity2 = tvPremiumActivity4;
                tvPremiumActivity4.J0 = (go) (objF2 instanceof dm3 ? null : objF2);
                tvPremiumActivity2.B();
                return pu4Var;
            }
        } else {
            cr crVar3 = cr.a;
            xq4Var.R = tvPremiumActivity4;
            xq4Var.S = strD;
            xq4Var.V = 2;
            objF = crVar3.F(strD, xq4Var);
            if (objF != tk0Var) {
                if (!(objF instanceof dm3)) {
                    tvPremiumActivity4.J0 = (go) objF;
                }
                xv1.f(tvPremiumActivity4, "ctx");
                sharedPreferences = tvPremiumActivity4.getSharedPreferences("clipbox_premium", 0);
                string = sharedPreferences.getString("invoice", null);
                if (string == null) {
                    string = null;
                } else if (System.currentTimeMillis() - sharedPreferences.getLong("at", 0L) > 10800000) {
                    tvPremiumActivity4.getSharedPreferences("clipbox_premium", 0).edit().clear().apply();
                    string = null;
                }
                if (string != null) {
                    goVar = tvPremiumActivity4.J0;
                    if (goVar != null) {
                        z = goVar.c;
                        j93Var = j93.a;
                        if (z != j93Var.A(tvPremiumActivity4)) {
                            j93Var.Q(goVar.j, tvPremiumActivity4, z, false);
                        }
                    }
                    tvPremiumActivity4.B();
                    goVar2 = tvPremiumActivity4.J0;
                    if (goVar2 != null) {
                        xq4Var.R = null;
                        xq4Var.S = null;
                        xq4Var.V = 4;
                        if (tvPremiumActivity4.z(strD, xq4Var) == tk0Var) {
                        }
                    }
                    return pu4Var;
                }
                cr crVar4 = cr.a;
                xq4Var.R = tvPremiumActivity4;
                xq4Var.S = strD;
                xq4Var.V = 3;
                objI = crVar4.I(strD, string, xq4Var);
                if (objI != tk0Var) {
                    tvPremiumActivity3 = tvPremiumActivity4;
                    str = strD;
                    obj = objI;
                    if (!(obj instanceof dm3)) {
                        hoVar = (ho) obj;
                        goVar3 = tvPremiumActivity3.J0;
                        if (goVar3 != null) {
                            boolean z3 = hoVar.b;
                            int i5 = hoVar.c;
                            double d3 = hoVar.d;
                            double d4 = hoVar.e;
                            str3 = hoVar.f;
                            if (c24.J(str3)) {
                                goVar5 = tvPremiumActivity3.J0;
                                if (goVar5 != null) {
                                    str3 = goVar5.j;
                                } else {
                                    str3 = "";
                                }
                            }
                            goVarA = go.a(goVar3, z3, i5, d3, d4, 0.0d, str3, 130451);
                        } else {
                            goVarA = null;
                        }
                        tvPremiumActivity3.J0 = goVarA;
                        i = hoVar.c;
                        str2 = hoVar.a;
                        if (i != 2) {
                            tvPremiumActivity3.getSharedPreferences("clipbox_premium", 0).edit().clear().apply();
                            if (xv1.a(str2, "Expired")) {
                                tvPremiumActivity3.K0 = null;
                                goVar4 = tvPremiumActivity3.J0;
                                if (goVar4 != null) {
                                    tvPremiumActivity3.L0 = false;
                                }
                            }
                        } else {
                            tvPremiumActivity3.getSharedPreferences("clipbox_premium", 0).edit().clear().apply();
                            if (xv1.a(str2, "Expired")) {
                                tvPremiumActivity3.K0 = null;
                                goVar4 = tvPremiumActivity3.J0;
                                if (goVar4 != null) {
                                    tvPremiumActivity3.L0 = false;
                                }
                            }
                        }
                    }
                    strD = str;
                    tvPremiumActivity4 = tvPremiumActivity3;
                    goVar = tvPremiumActivity4.J0;
                    if (goVar != null) {
                        z = goVar.c;
                        j93Var = j93.a;
                        if (z != j93Var.A(tvPremiumActivity4)) {
                            j93Var.Q(goVar.j, tvPremiumActivity4, z, false);
                        }
                    }
                    tvPremiumActivity4.B();
                    goVar2 = tvPremiumActivity4.J0;
                    if (goVar2 != null) {
                        xq4Var.R = null;
                        xq4Var.S = null;
                        xq4Var.V = 4;
                        if (tvPremiumActivity4.z(strD, xq4Var) == tk0Var) {
                        }
                    }
                    return pu4Var;
                }
            }
        }
        return tk0Var;
    }

    public static boolean y(go goVar) {
        if (!goVar.a) {
            return false;
        }
        if (!goVar.c) {
            return true;
        }
        if (goVar.j.equals("founders")) {
            return false;
        }
        List list = goVar.i;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (xv1.a(((no) it.next()).a, "founders")) {
                return true;
            }
        }
        return false;
    }

    public final void A(TextView textView, boolean z, boolean z2) {
        textView.setBackgroundResource(z ? R.drawable.tv_pay_tile_chosen : R.drawable.tv_pay_tile_idle);
        textView.setTextColor(getColor(z ? R.color.tv_text_on_light : R.color.tv_text_primary));
        if (z2) {
            ka4.f(textView, textView.getTextColors());
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0206  */
    /* JADX WARN: Code duplicated, block: B:139:0x0208  */
    /* JADX WARN: Code duplicated, block: B:141:0x020c  */
    /* JADX WARN: Code duplicated, block: B:142:0x0212  */
    /* JADX WARN: Code duplicated, block: B:356:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:371:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:374:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:375:0x0514  */
    /* JADX WARN: Code duplicated, block: B:377:0x051b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:378:0x051d  */
    /* JADX WARN: Code duplicated, block: B:380:0x0521  */
    /* JADX WARN: Code duplicated, block: B:382:0x052b A[PHI: r0
  0x052b: PHI (r0v35 ??) = (r0v22 ??), (r0v33 ??), (r0v36 ??) binds: [B:400:0x055e, B:395:0x0550, B:381:0x0529] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:384:0x0532  */
    /* JADX WARN: Code duplicated, block: B:386:0x0536 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:396:0x0552  */
    /* JADX WARN: Code duplicated, block: B:399:0x055d  */
    /* JADX WARN: Code duplicated, block: B:401:0x0560  */
    /* JADX WARN: Code duplicated, block: B:407:0x0574  */
    /* JADX WARN: Code duplicated, block: B:412:0x0591 A[PHI: r2
  0x0591: PHI (r2v22 ??) = (r2v93 ??), (r2v24 ??), (r2v94 ??) binds: [B:414:0x0594, B:407:0x0574, B:411:0x057f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:413:0x0593  */
    /* JADX WARN: Code duplicated, block: B:415:0x0596  */
    /* JADX WARN: Code duplicated, block: B:418:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:420:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:422:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:423:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:425:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:427:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:429:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:431:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:442:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:445:0x05f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:446:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:447:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:451:0x0608 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:452:0x060a  */
    /* JADX WARN: Code duplicated, block: B:453:0x060e  */
    /* JADX WARN: Code duplicated, block: B:456:0x0618  */
    /* JADX WARN: Code duplicated, block: B:458:0x061c  */
    /* JADX WARN: Code duplicated, block: B:470:0x0643  */
    /* JADX WARN: Code duplicated, block: B:472:0x064b  */
    /* JADX WARN: Code duplicated, block: B:473:0x064d  */
    /* JADX WARN: Code duplicated, block: B:474:0x064f  */
    /* JADX WARN: Code duplicated, block: B:477:0x0655  */
    /* JADX WARN: Code duplicated, block: B:479:0x0658  */
    /* JADX WARN: Code duplicated, block: B:480:0x065e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:481:0x0660  */
    /* JADX WARN: Code duplicated, block: B:483:0x0668  */
    /* JADX WARN: Code duplicated, block: B:484:0x067c  */
    /* JADX WARN: Code duplicated, block: B:486:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:488:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:489:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:492:0x06de  */
    /* JADX WARN: Code duplicated, block: B:493:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:494:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:497:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:499:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:500:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:504:0x0701  */
    /* JADX WARN: Code duplicated, block: B:507:0x070a  */
    /* JADX WARN: Code duplicated, block: B:511:0x0723  */
    /* JADX WARN: Code duplicated, block: B:512:0x0725  */
    /* JADX WARN: Code duplicated, block: B:513:0x0728 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:514:0x072a  */
    /* JADX WARN: Code duplicated, block: B:516:0x0736  */
    /* JADX WARN: Code duplicated, block: B:517:0x074d  */
    /* JADX WARN: Code duplicated, block: B:518:0x074f  */
    /* JADX WARN: Code duplicated, block: B:521:0x0755  */
    /* JADX WARN: Code duplicated, block: B:524:0x0759  */
    /* JADX WARN: Code duplicated, block: B:525:0x075b  */
    /* JADX WARN: Code duplicated, block: B:528:0x0762  */
    /* JADX WARN: Code duplicated, block: B:530:0x0765  */
    /* JADX WARN: Code duplicated, block: B:531:0x076d  */
    /* JADX WARN: Code duplicated, block: B:534:0x077d  */
    /* JADX WARN: Code duplicated, block: B:538:0x0786  */
    /* JADX WARN: Code duplicated, block: B:540:0x0789  */
    /* JADX WARN: Code duplicated, block: B:541:0x078d  */
    /* JADX WARN: Code duplicated, block: B:544:0x0797  */
    /* JADX WARN: Code duplicated, block: B:546:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:551:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:554:0x07b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:555:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:558:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:560:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:561:0x07be  */
    /* JADX WARN: Code duplicated, block: B:580:0x0801  */
    /* JADX WARN: Code duplicated, block: B:583:0x0805  */
    /* JADX WARN: Code duplicated, block: B:586:0x080a  */
    /* JADX WARN: Code duplicated, block: B:589:0x0811  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:590:0x0813 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:591:0x0815  */
    /* JADX WARN: Code duplicated, block: B:592:0x0818  */
    /* JADX WARN: Code duplicated, block: B:597:0x0821  */
    /* JADX WARN: Code duplicated, block: B:603:0x082d  */
    /* JADX WARN: Code duplicated, block: B:605:0x0830  */
    /* JADX WARN: Code duplicated, block: B:608:0x0839  */
    /* JADX WARN: Code duplicated, block: B:612:0x0841  */
    /* JADX WARN: Code duplicated, block: B:614:0x0844  */
    /* JADX WARN: Code duplicated, block: B:615:0x0846  */
    /* JADX WARN: Code duplicated, block: B:618:0x084e  */
    /* JADX WARN: Code duplicated, block: B:624:0x0859  */
    /* JADX WARN: Code duplicated, block: B:627:0x0862  */
    /* JADX WARN: Code duplicated, block: B:629:0x086c  */
    /* JADX WARN: Code duplicated, block: B:631:0x0875  */
    /* JADX WARN: Code duplicated, block: B:634:0x0889 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:635:0x088b  */
    /* JADX WARN: Code duplicated, block: B:637:0x0892  */
    /* JADX WARN: Code duplicated, block: B:638:0x0894  */
    /* JADX WARN: Code duplicated, block: B:640:0x0897  */
    /* JADX WARN: Code duplicated, block: B:641:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:643:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:645:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:649:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:650:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:663:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:664:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:667:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:669:0x08ef  */
    /* JADX WARN: Code duplicated, block: B:672:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:674:0x0904  */
    /* JADX WARN: Code duplicated, block: B:676:0x090b  */
    /* JADX WARN: Code duplicated, block: B:678:0x0913  */
    /* JADX WARN: Code duplicated, block: B:680:0x093e  */
    /* JADX WARN: Code duplicated, block: B:681:0x0952  */
    /* JADX WARN: Code duplicated, block: B:683:0x0956  */
    /* JADX WARN: Code duplicated, block: B:685:0x095a  */
    /* JADX WARN: Code duplicated, block: B:687:0x095e  */
    /* JADX WARN: Code duplicated, block: B:689:0x0962  */
    /* JADX WARN: Code duplicated, block: B:696:0x096f  */
    /* JADX WARN: Code duplicated, block: B:698:0x0973  */
    /* JADX WARN: Code duplicated, block: B:700:0x0977  */
    /* JADX WARN: Code duplicated, block: B:702:0x097b  */
    /* JADX WARN: Code duplicated, block: B:704:0x097f  */
    /* JADX WARN: Code duplicated, block: B:706:0x0985  */
    /* JADX WARN: Code duplicated, block: B:708:0x0989  */
    /* JADX WARN: Code duplicated, block: B:710:0x098d  */
    /* JADX WARN: Code duplicated, block: B:712:0x0991  */
    /* JADX WARN: Code duplicated, block: B:714:0x0995  */
    /* JADX WARN: Code duplicated, block: B:716:0x0999  */
    /* JADX WARN: Code duplicated, block: B:718:0x099d  */
    /* JADX WARN: Code duplicated, block: B:720:0x09a1  */
    /* JADX WARN: Code duplicated, block: B:722:0x09a5  */
    /* JADX WARN: Code duplicated, block: B:724:0x09a9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v107, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v108 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [yn] */
    /* JADX WARN: Type inference failed for: r0v154 */
    /* JADX WARN: Type inference failed for: r0v155 */
    /* JADX WARN: Type inference failed for: r0v156 */
    /* JADX WARN: Type inference failed for: r0v157 */
    /* JADX WARN: Type inference failed for: r0v158 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v41, types: [android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r10v12, types: [j21] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [kk0] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v29, types: [android.graphics.drawable.Drawable, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v70, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r4v10, types: [kk0, qj0] */
    /* JADX WARN: Type inference failed for: r4v102 */
    /* JADX WARN: Type inference failed for: r4v103, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v119 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v120 */
    /* JADX WARN: Type inference failed for: r4v121 */
    /* JADX WARN: Type inference failed for: r4v122 */
    /* JADX WARN: Type inference failed for: r4v123 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v71, types: [kk0, qj0] */
    /* JADX WARN: Type inference failed for: r4v85 */
    /* JADX WARN: Type inference failed for: r4v86, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v41, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v58 */
    public final void B() throws Throwable {
        Throwable th;
        int i;
        String str;
        String str2;
        View view;
        vn vnVar;
        int i2;
        ?? r4;
        boolean z;
        ?? r2;
        ?? r3;
        ?? r5;
        ?? Concat;
        String strD;
        ?? r6;
        int i3;
        ?? r0;
        ProgressBar progressBar;
        boolean z2;
        TextView textView;
        boolean z3;
        int i4;
        TextView textView2;
        CharSequence charSequenceP;
        TextView textView3;
        boolean z4;
        boolean z5;
        String string;
        double d;
        double d2;
        TextView textView4;
        boolean z6;
        int i5;
        TextView textView5;
        View view2;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        List list;
        ?? next;
        TextView textView6;
        int i6;
        boolean z11;
        TextView textView7;
        boolean z12;
        int i7;
        TextView textView8;
        boolean z13;
        TextView textView9;
        int i8;
        TextView textView10;
        View view3;
        ?? r1;
        double d3;
        boolean z14;
        String str3;
        boolean z15;
        int i9;
        String strZ;
        String str4;
        boolean z16;
        String strConcat;
        ImageView imageView;
        ProgressBar progressBar2;
        ?? r11;
        String strD2;
        vn vnVar2;
        String strD3;
        ?? r7;
        int i10;
        View childAt;
        TextView textView11;
        TextView textView12;
        String str5;
        go goVar;
        ?? r8;
        int i11;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        ImageView imageView6;
        boolean z17;
        j93 j93Var = j93.a;
        boolean z18 = j93Var.z(this);
        go goVar2 = this.J0;
        boolean zA = (!z18 || goVar2 == null) ? j93Var.A(this) : goVar2.c;
        String strC = (!z18 || goVar2 == null) ? j93Var.c(this) : goVar2.j;
        boolean z19 = goVar2 != null && z18 && zA && y(goVar2);
        if (z19) {
            this.W0 = "founders";
        }
        x(goVar2, zA, strC);
        int i12 = (zA ? strC : "").equals("founders") ? R.drawable.ic_badge_founders : R.drawable.ic_crown;
        ImageView imageView7 = this.I0;
        if (imageView7 == null) {
            xv1.q("crown");
            throw null;
        }
        imageView7.setImageResource(i12);
        ImageView imageView8 = this.y0;
        if (imageView8 == null) {
            xv1.q("vipMark");
            throw null;
        }
        imageView8.setImageResource(i12);
        String str6 = "%.2f";
        String str7 = "%.0f";
        if (goVar2 != null) {
            TextView textView13 = this.q0;
            th = null;
            if (textView13 == null) {
                xv1.q("price");
                throw null;
            }
            double d4 = goVar2.b;
            textView13.setText(getString(R.string.premium_price_fmt, d4 == Math.floor(d4) ? String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d4)}, 1)) : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d4)}, 1))));
        } else {
            th = null;
        }
        View view4 = this.r0;
        if (view4 == null) {
            Throwable th2 = th;
            xv1.q("priceRow");
            throw th2;
        }
        if (zA) {
            i = 8;
        } else {
            ?? r9 = goVar2 != null ? goVar2.i : th;
            if (r9 == 0 || r9.isEmpty()) {
                i = 0;
            } else {
                i = 8;
            }
        }
        view4.setVisibility(i);
        View view5 = this.s0;
        if (view5 == null) {
            Throwable th3 = th;
            xv1.q("tagline");
            throw th3;
        }
        view5.setVisibility(zA ? 8 : 0);
        View view6 = this.s0;
        if (view6 == null) {
            Throwable th4 = th;
            xv1.q("tagline");
            throw th4;
        }
        ViewParent parent = view6.getParent();
        ?? r10 = parent instanceof ViewGroup ? (ViewGroup) parent : th;
        if (r10 == 0) {
            str = "%.2f";
            str2 = "%.0f";
        } else {
            View viewFindViewWithTag = r10.findViewWithTag("deal_banner");
            if (viewFindViewWithTag != null) {
                r10.removeView(viewFindViewWithTag);
            }
            ?? r12 = goVar2 != null ? goVar2.i : th;
            if (r12 == 0) {
                r12 = j21.R;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : r12) {
                String str8 = str6;
                String str9 = str7;
                if (zA ? xv1.a(((no) obj).a, "founders") : true) {
                    arrayList.add(obj);
                }
                str6 = str8;
                str7 = str9;
            }
            str = str6;
            str2 = str7;
            ?? r13 = goVar2 != null ? goVar2.p : th;
            if (r13 != 0 && !strC.equals("founders") && o26.f(goVar2, arrayList)) {
                View view7 = this.s0;
                if (view7 == null) {
                    xv1.q("tagline");
                    throw th;
                }
                view7.setVisibility(8);
                float f = getResources().getDisplayMetrics().density;
                LinearLayout linearLayoutE = o26.e(this, r13, true);
                linearLayoutE.setTag("deal_banner");
                View view8 = this.s0;
                if (view8 == null) {
                    xv1.q("tagline");
                    throw th;
                }
                int iIndexOfChild = r10.indexOfChild(view8) + 1;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = (int) (4 * f);
                r10.addView(linearLayoutE, iIndexOfChild, layoutParams);
            }
        }
        if (zA) {
            View view9 = this.t0;
            if (view9 == null) {
                xv1.q("vipPill");
                throw th;
            }
            if (view9.getVisibility() != 0) {
                View view10 = this.t0;
                if (view10 == null) {
                    xv1.q("vipPill");
                    throw th;
                }
                view10.setVisibility(0);
                View view11 = this.t0;
                if (view11 == null) {
                    xv1.q("vipPill");
                    throw th;
                }
                view11.setScaleX(0.6f);
                View view12 = this.t0;
                if (view12 == null) {
                    xv1.q("vipPill");
                    throw th;
                }
                view12.setScaleY(0.6f);
                View view13 = this.t0;
                if (view13 == null) {
                    xv1.q("vipPill");
                    throw th;
                }
                view13.setAlpha(0.0f);
                View view14 = this.t0;
                if (view14 == null) {
                    xv1.q("vipPill");
                    throw th;
                }
                view14.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(460L).setInterpolator(new OvershootInterpolator(2.0f)).start();
            } else if (!zA) {
                view = this.t0;
                if (view != null) {
                    xv1.q("vipPill");
                    throw th;
                }
                view.setVisibility(8);
            }
        } else if (!zA) {
            view = this.t0;
            if (view != null) {
                xv1.q("vipPill");
                throw th;
            }
            view.setVisibility(8);
        }
        TextView textView14 = this.u0;
        if (textView14 == null) {
            Throwable th5 = th;
            xv1.q("status");
            throw th5;
        }
        textView14.setVisibility(0);
        if (!(z18 && (!zA || z19) && (goVar2 == null || goVar2.a))) {
            View view15 = this.C0;
            if (view15 == null) {
                xv1.q("methods");
                throw th;
            }
            view15.setVisibility(8);
            View view16 = this.G0;
            if (view16 == null) {
                xv1.q("infoBtn");
                throw th;
            }
            view16.setVisibility(8);
        }
        if (z18) {
            if (!zA || z19) {
                if (xv1.a(this.U0, this.W0)) {
                    C(false);
                    View view17 = this.v0;
                    if (view17 == null) {
                        xv1.q("qrCard");
                        throw th;
                    }
                    view17.setVisibility(8);
                    View view18 = this.C0;
                    if (view18 == null) {
                        xv1.q("methods");
                        throw th;
                    }
                    view18.setVisibility(8);
                    View view19 = this.G0;
                    if (view19 == null) {
                        xv1.q("infoBtn");
                        throw th;
                    }
                    view19.setVisibility(8);
                    TextView textView15 = this.u0;
                    if (textView15 == null) {
                        xv1.q("status");
                        throw th;
                    }
                    textView15.setText(getString(R.string.premium_paid_but_off));
                    TextView textView16 = this.z0;
                    if (textView16 == null) {
                        xv1.q("caption");
                        throw th;
                    }
                    textView16.setText("");
                    TextView textView17 = this.A0;
                    if (textView17 == null) {
                        xv1.q("sub");
                        throw th;
                    }
                    textView17.setText("");
                    TextView textView18 = this.B0;
                    if (textView18 == null) {
                        xv1.q("toggle");
                        throw th;
                    }
                    textView18.setVisibility(8);
                } else if (goVar2 == null || goVar2.a) {
                    C(false);
                    View view20 = this.v0;
                    if (view20 == null) {
                        Throwable th6 = th;
                        xv1.q("qrCard");
                        throw th6;
                    }
                    view20.setVisibility(0);
                    vn vnVar3 = this.K0;
                    if (this.L0 && vnVar3 != null && vnVar3.d == null) {
                        this.L0 = false;
                    }
                    boolean z20 = (goVar2 != null && !goVar2.n) && goVar2.o && goVar2.m;
                    if (!this.L0 || vnVar3 == null || z20) {
                        vnVar = vnVar3;
                    } else {
                        if (this.N0 == null || !xv1.a(this.O0, this.W0)) {
                            vnVar2 = vnVar3;
                        } else {
                            vnVar2 = vnVar3;
                            if (System.currentTimeMillis() - this.P0 >= 7200000) {
                            }
                            vnVar = vnVar2;
                        }
                        if (this.Q0 || (strD3 = j93.a.d(this)) == null) {
                            vnVar = vnVar2;
                        } else {
                            String str10 = this.W0;
                            this.Q0 = true;
                            vnVar = vnVar2;
                            i2 = 3;
                            ?? r14 = th;
                            l46.c(pi5.a(this), r14, new uq4(strD3, str10, this, r14, 1), 3);
                            r4 = r14;
                        }
                        z = this.L0;
                        if (!z && z20) {
                            String str11 = this.d1;
                            if (str11 == null) {
                                r11 = r4;
                            } else if (xv1.a(this.e1, vnVar != null ? vnVar.a : r4)) {
                                r11 = str11;
                            } else {
                                r11 = r4;
                            }
                            if (r11 == 0 && vnVar != null) {
                                String str12 = vnVar.a;
                                String str13 = vnVar.d;
                                if (!this.f1 && !xv1.a(this.e1, str12)) {
                                    if (str13 != null) {
                                        boolean zEquals = str13.equals("on-request");
                                        ?? r15 = str13;
                                        if (zEquals) {
                                            r15 = r4;
                                        }
                                        if (r15 != 0) {
                                            this.d1 = r15;
                                            this.e1 = str12;
                                        } else {
                                            strD2 = j93.a.d(this);
                                            if (strD2 == null) {
                                                this.f1 = true;
                                                l46.c(pi5.a(this), r4, new uq4(strD2, str12, this, r4, 0), i2);
                                            }
                                        }
                                    } else {
                                        strD2 = j93.a.d(this);
                                        if (strD2 == null) {
                                            this.f1 = true;
                                            l46.c(pi5.a(this), r4, new uq4(strD2, str12, this, r4, 0), i2);
                                        }
                                    }
                                }
                            }
                            r6 = r4;
                            r5 = r11;
                        } else if (z) {
                            Concat = this.N0;
                            if (Concat == 0 && xv1.a(this.O0, this.W0)) {
                                r6 = r4;
                                r5 = Concat;
                            } else {
                                r6 = r4;
                                r5 = r4;
                            }
                        } else {
                            if (this.M0 || vnVar == null) {
                                r2 = r4;
                                r3 = r2;
                                if (vnVar != null) {
                                    r6 = r2;
                                    r5 = vnVar.b;
                                }
                            } else {
                                String str14 = vnVar.a;
                                String str15 = this.Z0;
                                if (str15 != null) {
                                    ?? r16 = str15;
                                    if (!xv1.a(this.a1, str14)) {
                                        r16 = r4;
                                    }
                                    if (r16 == 0 || (Concat = "lightning:".concat(r16)) == 0) {
                                        Concat = vnVar.b;
                                        if (!xv1.a(this.b1, str14)) {
                                            Concat = r4;
                                        }
                                        if (Concat != 0) {
                                            if (!this.c1 || xv1.a(this.a1, str14) || xv1.a(this.b1, str14) || (strD = j93.a.d(this)) == null) {
                                                r3 = r4;
                                            } else {
                                                this.c1 = true;
                                                w22 w22VarA = pi5.a(this);
                                                q3 q3Var = new q3(strD, (Object) str14, (Object) this, (qj0) r4, 25);
                                                ?? r17 = r4;
                                                l46.c(w22VarA, r17, q3Var, i2);
                                                r3 = r17;
                                            }
                                        }
                                    }
                                    r6 = r4;
                                    r5 = Concat;
                                } else {
                                    Concat = vnVar.b;
                                    if (!xv1.a(this.b1, str14)) {
                                        Concat = r4;
                                    }
                                    if (Concat != 0) {
                                        r6 = r4;
                                        r5 = Concat;
                                    } else if (this.c1) {
                                        r3 = r4;
                                    } else {
                                        r3 = r4;
                                    }
                                }
                            }
                            r5 = r3;
                            r6 = r3;
                        }
                        i3 = (int) (236 * getResources().getDisplayMetrics().density);
                        if (r5 != 0) {
                            imageView = this.w0;
                            if (imageView != null) {
                                xv1.q("qr");
                                throw r6;
                            }
                            imageView.setImageBitmap(o26.l(i3, r5));
                            progressBar2 = this.x0;
                            if (progressBar2 != null) {
                                xv1.q("qrLoading");
                                throw r6;
                            }
                            progressBar2.setVisibility(8);
                        } else {
                            r0 = this.w0;
                            if (r0 != 0) {
                                xv1.q("qr");
                                throw r6;
                            }
                            r0.setImageDrawable(r6);
                            progressBar = this.x0;
                            if (progressBar != null) {
                                xv1.q("qrLoading");
                                throw r6;
                            }
                            progressBar.setVisibility(0);
                        }
                        if (this.M0 || this.L0 || vnVar == null || !xv1.a(this.a1, vnVar.a) || this.Z0 == null) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        textView = this.z0;
                        if (textView != null) {
                            xv1.q("caption");
                            throw r6;
                        }
                        if (z2) {
                            i4 = R.string.premium_tv_cashapp_scan;
                        } else {
                            z3 = this.L0;
                            if (!z3 && z20) {
                                i4 = R.string.premium_tv_voucher_self_scan;
                            } else if (z3) {
                                i4 = R.string.premium_tv_voucher_scan;
                            } else {
                                i4 = R.string.premium_tv_scan;
                            }
                        }
                        textView.setText(i4);
                        textView2 = this.A0;
                        if (textView2 != null) {
                            xv1.q("sub");
                            throw r6;
                        }
                        if (vnVar != null) {
                            d3 = vnVar.c;
                            z14 = this.L0;
                            if (!z14 && z20) {
                                String string2 = getString(R.string.premium_tv_voucher_self_hint);
                                String str16 = this.d1;
                                if (str16 != null) {
                                    ?? r18 = str16;
                                    if (!xv1.a(this.e1, vnVar.a)) {
                                        r18 = r6;
                                    }
                                    if (r18 == 0 || (strConcat = "\n".concat(r18)) == null) {
                                        strConcat = "";
                                    }
                                } else {
                                    strConcat = "";
                                }
                                charSequenceP = t00.p(string2, strConcat);
                            } else if (z14) {
                                if (goVar2 != null || goVar2.l) {
                                    z16 = false;
                                } else {
                                    z16 = true;
                                }
                                if (z16) {
                                    charSequenceP = F();
                                } else if (z14) {
                                    if (d3 == Math.floor(d3)) {
                                        str4 = String.format(Locale.US, str2, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                    } else {
                                        str4 = String.format(Locale.US, str, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                    }
                                    charSequenceP = getString(R.string.voucher_buy_hint_fmt, str4);
                                    xv1.e(charSequenceP, "getString(...)");
                                } else {
                                    if (d3 == Math.floor(d3)) {
                                        str3 = String.format(Locale.US, str2, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                    } else {
                                        str3 = String.format(Locale.US, str, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                    }
                                    String string3 = getString(R.string.premium_scan_amount_fmt, str3);
                                    if (this.M0) {
                                        strZ = r14;
                                    } else {
                                        if (goVar2 != null) {
                                            z15 = false;
                                        } else {
                                            z15 = false;
                                        }
                                        if (z15) {
                                            i9 = R.string.premium_pay_crypto_sub_plain;
                                        } else {
                                            i9 = R.string.premium_pay_crypto_sub;
                                        }
                                        strZ = t00.z("\n", getString(i9));
                                    }
                                    charSequenceP = t00.p(string3, strZ);
                                }
                            } else if (z14) {
                                if (d3 == Math.floor(d3)) {
                                    str4 = String.format(Locale.US, str2, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                } else {
                                    str4 = String.format(Locale.US, str, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                }
                                charSequenceP = getString(R.string.voucher_buy_hint_fmt, str4);
                                xv1.e(charSequenceP, "getString(...)");
                            } else {
                                if (d3 == Math.floor(d3)) {
                                    str3 = String.format(Locale.US, str2, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                } else {
                                    str3 = String.format(Locale.US, str, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                }
                                String string4 = getString(R.string.premium_scan_amount_fmt, str3);
                                if (this.M0) {
                                    strZ = r14;
                                } else {
                                    if (goVar2 != null || goVar2.l) {
                                        z15 = false;
                                    } else {
                                        z15 = true;
                                    }
                                    if (z15) {
                                        i9 = R.string.premium_pay_crypto_sub_plain;
                                    } else {
                                        i9 = R.string.premium_pay_crypto_sub;
                                    }
                                    strZ = t00.z("\n", getString(i9));
                                }
                                charSequenceP = t00.p(string4, strZ);
                            }
                            if (charSequenceP == null) {
                                charSequenceP = r14;
                            }
                        } else {
                            charSequenceP = r14;
                        }
                        textView2.setText(charSequenceP);
                        textView3 = this.u0;
                        if (textView3 != null) {
                            xv1.q("status");
                            throw r6;
                        }
                        if (!this.L0 && z20) {
                            string = sc0.f(getString(R.string.voucher_self_once), "\n", getString(R.string.voucher_self_note));
                        } else if (z19) {
                            string = r14;
                        } else if (goVar2 != null) {
                            d = goVar2.f;
                            d2 = goVar2.g;
                            if (d2 + d > 0.0d) {
                                string = getString(R.string.premium_state_partial_body_fmt, o26.h(d2 + d), o26.h(goVar2.h));
                            } else {
                                if (goVar2 != null || goVar2.l) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                                if (z4) {
                                    string = r14;
                                } else {
                                    if (goVar2 == null && goVar2.l) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        string = getString(R.string.premium_tv_voucher_hint_ln);
                                    } else {
                                        string = getString(R.string.premium_tv_phone_hint);
                                    }
                                }
                            }
                        } else {
                            if (goVar2 != null) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                string = r14;
                            } else {
                                if (goVar2 == null) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    string = getString(R.string.premium_tv_voucher_hint_ln);
                                } else {
                                    string = getString(R.string.premium_tv_phone_hint);
                                }
                            }
                        }
                        textView3.setText(string);
                        textView4 = this.F0;
                        if (textView4 != null) {
                            xv1.q("methodVoucher");
                            throw r6;
                        }
                        if (goVar2 == null && goVar2.l) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            i5 = R.string.premium_tv_show_voucher_any;
                        } else {
                            i5 = R.string.premium_tv_show_voucher;
                        }
                        textView4.setText(i5);
                        textView5 = this.B0;
                        if (textView5 != null) {
                            xv1.q("toggle");
                            throw r6;
                        }
                        textView5.setVisibility(8);
                        view2 = this.C0;
                        if (view2 != null) {
                            xv1.q("methods");
                            throw r6;
                        }
                        view2.setVisibility(0);
                        if (goVar2 != null || goVar2.n) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        if (z7 || z20) {
                            if (goVar2 != null || goVar2.l) {
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                            if (z8) {
                                if (goVar2 != null || (list = goVar2.i) == null) {
                                    z10 = false;
                                } else {
                                    Iterator it = list.iterator();
                                    do {
                                        if (!it.hasNext()) {
                                            next = r6;
                                            break;
                                        }
                                        next = it.next();
                                    } while (!xv1.a(((no) next).a, "founders"));
                                    no noVar = (no) next;
                                    if (noVar == null) {
                                        z10 = false;
                                    } else {
                                        double d5 = noVar.b;
                                        Double d6 = (Double) goVar2.k.get("founders");
                                        if ((d6 != null ? d6.doubleValue() : d5) >= d5 - 0.01d) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                    }
                                }
                                if (!z10) {
                                    z9 = false;
                                }
                            }
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (!z9) {
                            this.L0 = false;
                        }
                        textView6 = this.F0;
                        if (textView6 != null) {
                            xv1.q("methodVoucher");
                            throw r6;
                        }
                        if (z9) {
                            if (vnVar != null) {
                                r1 = vnVar.d;
                            } else {
                                r1 = r6;
                            }
                            if (r1 == 0 || this.L0) {
                                i6 = 0;
                            } else {
                                i6 = 8;
                            }
                        } else {
                            i6 = 8;
                        }
                        textView6.setVisibility(i6);
                        if (goVar2 != null || goVar2.l) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (z11) {
                            this.M0 = false;
                        }
                        textView7 = this.E0;
                        if (textView7 != null) {
                            xv1.q("methodCashApp");
                            throw r6;
                        }
                        if (goVar2 != null || goVar2.l) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        if (z12) {
                            i7 = 8;
                        } else {
                            i7 = 0;
                        }
                        textView7.setVisibility(i7);
                        textView8 = this.D0;
                        if (textView8 != null) {
                            xv1.q("methodCrypto");
                            throw r6;
                        }
                        if (!this.L0 || this.M0) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        A(textView8, z13, true);
                        textView9 = this.E0;
                        if (textView9 != null) {
                            xv1.q("methodCashApp");
                            throw r6;
                        }
                        i8 = 0;
                        A(textView9, this.M0, false);
                        textView10 = this.F0;
                        if (textView10 != null) {
                            xv1.q("methodVoucher");
                            throw r6;
                        }
                        A(textView10, this.L0, true);
                        view3 = this.G0;
                        if (view3 != null) {
                            xv1.q("infoBtn");
                            throw r6;
                        }
                        view3.setVisibility(0);
                        r7 = r6;
                    }
                    i2 = 3;
                    r4 = th;
                    z = this.L0;
                    if (!z) {
                        if (z) {
                            Concat = this.N0;
                            if (Concat == 0) {
                            }
                            r6 = r4;
                            r5 = r4;
                        } else if (this.M0) {
                            r2 = r4;
                            r3 = r2;
                            if (vnVar != null) {
                                r6 = r2;
                                r5 = vnVar.b;
                            } else {
                                r5 = r3;
                                r6 = r3;
                            }
                        } else {
                            r2 = r4;
                            r3 = r2;
                            if (vnVar != null) {
                                r6 = r2;
                                r5 = vnVar.b;
                            } else {
                                r5 = r3;
                                r6 = r3;
                            }
                        }
                    } else if (z) {
                        Concat = this.N0;
                        if (Concat == 0) {
                        }
                        r6 = r4;
                        r5 = r4;
                    } else if (this.M0) {
                        r2 = r4;
                        r3 = r2;
                        if (vnVar != null) {
                            r6 = r2;
                            r5 = vnVar.b;
                        } else {
                            r5 = r3;
                            r6 = r3;
                        }
                    } else {
                        r2 = r4;
                        r3 = r2;
                        if (vnVar != null) {
                            r6 = r2;
                            r5 = vnVar.b;
                        } else {
                            r5 = r3;
                            r6 = r3;
                        }
                    }
                    i3 = (int) (236 * getResources().getDisplayMetrics().density);
                    if (r5 != 0) {
                        imageView = this.w0;
                        if (imageView != null) {
                            xv1.q("qr");
                            throw r6;
                        }
                        imageView.setImageBitmap(o26.l(i3, r5));
                        progressBar2 = this.x0;
                        if (progressBar2 != null) {
                            xv1.q("qrLoading");
                            throw r6;
                        }
                        progressBar2.setVisibility(8);
                    } else {
                        r0 = this.w0;
                        if (r0 != 0) {
                            xv1.q("qr");
                            throw r6;
                        }
                        r0.setImageDrawable(r6);
                        progressBar = this.x0;
                        if (progressBar != null) {
                            xv1.q("qrLoading");
                            throw r6;
                        }
                        progressBar.setVisibility(0);
                    }
                    if (this.M0) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    textView = this.z0;
                    if (textView != null) {
                        xv1.q("caption");
                        throw r6;
                    }
                    if (z2) {
                        i4 = R.string.premium_tv_cashapp_scan;
                    } else {
                        z3 = this.L0;
                        if (!z3) {
                            if (z3) {
                                i4 = R.string.premium_tv_voucher_scan;
                            } else {
                                i4 = R.string.premium_tv_scan;
                            }
                        } else if (z3) {
                            i4 = R.string.premium_tv_voucher_scan;
                        } else {
                            i4 = R.string.premium_tv_scan;
                        }
                    }
                    textView.setText(i4);
                    textView2 = this.A0;
                    if (textView2 != null) {
                        xv1.q("sub");
                        throw r6;
                    }
                    if (vnVar != null) {
                        d3 = vnVar.c;
                        z14 = this.L0;
                        if (!z14) {
                            if (z14) {
                                if (goVar2 != null) {
                                    z16 = false;
                                } else {
                                    z16 = false;
                                }
                                if (z16) {
                                    charSequenceP = F();
                                } else if (z14) {
                                    if (d3 == Math.floor(d3)) {
                                        str4 = String.format(Locale.US, str2, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                    } else {
                                        str4 = String.format(Locale.US, str, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                    }
                                    charSequenceP = getString(R.string.voucher_buy_hint_fmt, str4);
                                    xv1.e(charSequenceP, "getString(...)");
                                } else {
                                    if (d3 == Math.floor(d3)) {
                                        str3 = String.format(Locale.US, str2, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                    } else {
                                        str3 = String.format(Locale.US, str, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                    }
                                    String string5 = getString(R.string.premium_scan_amount_fmt, str3);
                                    if (this.M0) {
                                        strZ = r14;
                                    } else {
                                        if (goVar2 != null) {
                                            z15 = false;
                                        } else {
                                            z15 = false;
                                        }
                                        if (z15) {
                                            i9 = R.string.premium_pay_crypto_sub_plain;
                                        } else {
                                            i9 = R.string.premium_pay_crypto_sub;
                                        }
                                        strZ = t00.z("\n", getString(i9));
                                    }
                                    charSequenceP = t00.p(string5, strZ);
                                }
                            } else if (z14) {
                                if (d3 == Math.floor(d3)) {
                                    str4 = String.format(Locale.US, str2, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                } else {
                                    str4 = String.format(Locale.US, str, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                }
                                charSequenceP = getString(R.string.voucher_buy_hint_fmt, str4);
                                xv1.e(charSequenceP, "getString(...)");
                            } else {
                                if (d3 == Math.floor(d3)) {
                                    str3 = String.format(Locale.US, str2, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                } else {
                                    str3 = String.format(Locale.US, str, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                }
                                String string6 = getString(R.string.premium_scan_amount_fmt, str3);
                                if (this.M0) {
                                    strZ = r14;
                                } else {
                                    if (goVar2 != null) {
                                        z15 = false;
                                    } else {
                                        z15 = false;
                                    }
                                    if (z15) {
                                        i9 = R.string.premium_pay_crypto_sub_plain;
                                    } else {
                                        i9 = R.string.premium_pay_crypto_sub;
                                    }
                                    strZ = t00.z("\n", getString(i9));
                                }
                                charSequenceP = t00.p(string6, strZ);
                            }
                        } else if (z14) {
                            if (goVar2 != null) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (z16) {
                                charSequenceP = F();
                            } else if (z14) {
                                if (d3 == Math.floor(d3)) {
                                    str4 = String.format(Locale.US, str2, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                } else {
                                    str4 = String.format(Locale.US, str, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                }
                                charSequenceP = getString(R.string.voucher_buy_hint_fmt, str4);
                                xv1.e(charSequenceP, "getString(...)");
                            } else {
                                if (d3 == Math.floor(d3)) {
                                    str3 = String.format(Locale.US, str2, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                } else {
                                    str3 = String.format(Locale.US, str, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                }
                                String string7 = getString(R.string.premium_scan_amount_fmt, str3);
                                if (this.M0) {
                                    strZ = r14;
                                } else {
                                    if (goVar2 != null) {
                                        z15 = false;
                                    } else {
                                        z15 = false;
                                    }
                                    if (z15) {
                                        i9 = R.string.premium_pay_crypto_sub_plain;
                                    } else {
                                        i9 = R.string.premium_pay_crypto_sub;
                                    }
                                    strZ = t00.z("\n", getString(i9));
                                }
                                charSequenceP = t00.p(string7, strZ);
                            }
                        } else if (z14) {
                            if (d3 == Math.floor(d3)) {
                                str4 = String.format(Locale.US, str2, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                            } else {
                                str4 = String.format(Locale.US, str, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                            }
                            charSequenceP = getString(R.string.voucher_buy_hint_fmt, str4);
                            xv1.e(charSequenceP, "getString(...)");
                        } else {
                            if (d3 == Math.floor(d3)) {
                                str3 = String.format(Locale.US, str2, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                            } else {
                                str3 = String.format(Locale.US, str, Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                            }
                            String string8 = getString(R.string.premium_scan_amount_fmt, str3);
                            if (this.M0) {
                                strZ = r14;
                            } else {
                                if (goVar2 != null) {
                                    z15 = false;
                                } else {
                                    z15 = false;
                                }
                                if (z15) {
                                    i9 = R.string.premium_pay_crypto_sub_plain;
                                } else {
                                    i9 = R.string.premium_pay_crypto_sub;
                                }
                                strZ = t00.z("\n", getString(i9));
                            }
                            charSequenceP = t00.p(string8, strZ);
                        }
                        if (charSequenceP == null) {
                            charSequenceP = r14;
                        }
                    } else {
                        charSequenceP = r14;
                    }
                    textView2.setText(charSequenceP);
                    textView3 = this.u0;
                    if (textView3 != null) {
                        xv1.q("status");
                        throw r6;
                    }
                    if (!this.L0) {
                        if (z19) {
                            string = r14;
                        } else if (goVar2 != null) {
                            d = goVar2.f;
                            d2 = goVar2.g;
                            if (d2 + d > 0.0d) {
                                string = getString(R.string.premium_state_partial_body_fmt, o26.h(d2 + d), o26.h(goVar2.h));
                            } else {
                                if (goVar2 != null) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    string = r14;
                                } else {
                                    if (goVar2 == null) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        string = getString(R.string.premium_tv_voucher_hint_ln);
                                    } else {
                                        string = getString(R.string.premium_tv_phone_hint);
                                    }
                                }
                            }
                        } else {
                            if (goVar2 != null) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                string = r14;
                            } else {
                                if (goVar2 == null) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    string = getString(R.string.premium_tv_voucher_hint_ln);
                                } else {
                                    string = getString(R.string.premium_tv_phone_hint);
                                }
                            }
                        }
                    } else if (z19) {
                        string = r14;
                    } else if (goVar2 != null) {
                        d = goVar2.f;
                        d2 = goVar2.g;
                        if (d2 + d > 0.0d) {
                            string = getString(R.string.premium_state_partial_body_fmt, o26.h(d2 + d), o26.h(goVar2.h));
                        } else {
                            if (goVar2 != null) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                string = r14;
                            } else {
                                if (goVar2 == null) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    string = getString(R.string.premium_tv_voucher_hint_ln);
                                } else {
                                    string = getString(R.string.premium_tv_phone_hint);
                                }
                            }
                        }
                    } else {
                        if (goVar2 != null) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            string = r14;
                        } else {
                            if (goVar2 == null) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                string = getString(R.string.premium_tv_voucher_hint_ln);
                            } else {
                                string = getString(R.string.premium_tv_phone_hint);
                            }
                        }
                    }
                    textView3.setText(string);
                    textView4 = this.F0;
                    if (textView4 != null) {
                        xv1.q("methodVoucher");
                        throw r6;
                    }
                    if (goVar2 == null) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        i5 = R.string.premium_tv_show_voucher_any;
                    } else {
                        i5 = R.string.premium_tv_show_voucher;
                    }
                    textView4.setText(i5);
                    textView5 = this.B0;
                    if (textView5 != null) {
                        xv1.q("toggle");
                        throw r6;
                    }
                    textView5.setVisibility(8);
                    view2 = this.C0;
                    if (view2 != null) {
                        xv1.q("methods");
                        throw r6;
                    }
                    view2.setVisibility(0);
                    if (goVar2 != null) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        if (goVar2 != null) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            if (goVar2 != null) {
                                z10 = false;
                            } else {
                                z10 = false;
                            }
                            if (!z10) {
                                z9 = false;
                            }
                        }
                        z9 = true;
                    } else {
                        if (goVar2 != null) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            if (goVar2 != null) {
                                z10 = false;
                            } else {
                                z10 = false;
                            }
                            if (!z10) {
                                z9 = false;
                            }
                        }
                        z9 = true;
                    }
                    if (!z9) {
                        this.L0 = false;
                    }
                    textView6 = this.F0;
                    if (textView6 != null) {
                        xv1.q("methodVoucher");
                        throw r6;
                    }
                    if (z9) {
                        i6 = 8;
                    } else {
                        if (vnVar != null) {
                            r1 = vnVar.d;
                        } else {
                            r1 = r6;
                        }
                        if (r1 == 0) {
                        }
                        i6 = 0;
                    }
                    textView6.setVisibility(i6);
                    if (goVar2 != null) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        this.M0 = false;
                    }
                    textView7 = this.E0;
                    if (textView7 != null) {
                        xv1.q("methodCashApp");
                        throw r6;
                    }
                    if (goVar2 != null) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    textView7.setVisibility(i7);
                    textView8 = this.D0;
                    if (textView8 != null) {
                        xv1.q("methodCrypto");
                        throw r6;
                    }
                    if (this.L0) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    A(textView8, z13, true);
                    textView9 = this.E0;
                    if (textView9 != null) {
                        xv1.q("methodCashApp");
                        throw r6;
                    }
                    i8 = 0;
                    A(textView9, this.M0, false);
                    textView10 = this.F0;
                    if (textView10 != null) {
                        xv1.q("methodVoucher");
                        throw r6;
                    }
                    A(textView10, this.L0, true);
                    view3 = this.G0;
                    if (view3 != null) {
                        xv1.q("infoBtn");
                        throw r6;
                    }
                    view3.setVisibility(0);
                    r7 = r6;
                } else {
                    C(false);
                    View view21 = this.v0;
                    if (view21 == null) {
                        xv1.q("qrCard");
                        throw th;
                    }
                    view21.setVisibility(8);
                    TextView textView19 = this.u0;
                    if (textView19 == null) {
                        xv1.q("status");
                        throw th;
                    }
                    textView19.setText(getString(R.string.premium_not_open));
                    TextView textView20 = this.z0;
                    if (textView20 == null) {
                        xv1.q("caption");
                        throw th;
                    }
                    textView20.setText("");
                    TextView textView21 = this.A0;
                    if (textView21 == null) {
                        xv1.q("sub");
                        throw th;
                    }
                    textView21.setText("");
                    TextView textView22 = this.B0;
                    if (textView22 == null) {
                        xv1.q("toggle");
                        throw th;
                    }
                    textView22.setVisibility(8);
                }
                z18 = z18;
                r7 = th;
                i8 = 0;
            } else {
                C(true);
                TextView textView23 = this.z0;
                if (textView23 == null) {
                    xv1.q("caption");
                    throw th;
                }
                textView23.setText((goVar2 != null ? goVar2.d : 0) == 1 ? R.string.premium_state_confirming_title : strC.equals("founders") ? R.string.premium_state_founders_title : R.string.premium_state_vip_title);
                TextView textView24 = this.A0;
                if (textView24 == null) {
                    xv1.q("sub");
                    throw th;
                }
                textView24.setText("");
                TextView textView25 = this.u0;
                if (textView25 == null) {
                    xv1.q("status");
                    throw th;
                }
                textView25.setText(getString((goVar2 != null ? goVar2.d : 0) == 1 ? R.string.premium_state_confirming_body : (goVar2 != null && goVar2.e && goVar2.d == 0) ? R.string.premium_state_admin_body : R.string.premium_state_vip_body));
                TextView textView26 = this.B0;
                if (textView26 == null) {
                    xv1.q("toggle");
                    throw th;
                }
                textView26.setText(R.string.premium_devices);
                TextView textView27 = this.B0;
                if (textView27 == null) {
                    xv1.q("toggle");
                    throw th;
                }
                textView27.setOnClickListener(new sq4(this, 6));
                TextView textView28 = this.B0;
                if (textView28 == null) {
                    xv1.q("toggle");
                    throw th;
                }
                i10 = 0;
                textView28.setVisibility(0);
            }
            childAt = ((LinearLayout) findViewById(R.id.tvPremiumBenefits)).getChildAt(i8);
            if (this.H0) {
                textView11 = this.B0;
                if (textView11 != null) {
                    xv1.q("toggle");
                    throw r7;
                }
                if (textView11.getVisibility() == 0 && getCurrentFocus() == null) {
                    textView12 = this.B0;
                    if (textView12 != null) {
                        xv1.q("toggle");
                        throw r7;
                    }
                    textView12.post(new tq4(this, 0));
                }
            } else {
                if (childAt != null) {
                    z17 = true;
                    if (childAt.isFocusable()) {
                        i8 = 1;
                    }
                } else {
                    z17 = true;
                }
                if (i8 != 0) {
                    this.H0 = z17;
                    childAt.post(new w5(18, childAt));
                } else {
                    textView11 = this.B0;
                    if (textView11 != null) {
                        xv1.q("toggle");
                        throw r7;
                    }
                    if (textView11.getVisibility() == 0) {
                        textView12 = this.B0;
                        if (textView12 != null) {
                            xv1.q("toggle");
                            throw r7;
                        }
                        textView12.post(new tq4(this, 0));
                    }
                }
            }
            if ((zA && !this.R0) || (strC.equals("founders") && (str5 = this.Y0) != null && !str5.equals("founders"))) {
                goVar = this.J0;
                if (goVar != null) {
                    r8 = goVar.j;
                } else {
                    r8 = r7;
                }
                if (xv1.a(r8, "founders")) {
                    i11 = R.string.premium_now_founders;
                } else {
                    i11 = R.string.premium_now_vip;
                }
                df6.m(this, i11, true);
                imageView2 = this.y0;
                if (imageView2 == null) {
                    xv1.q("vipMark");
                    throw r7;
                }
                imageView2.setScaleX(0.6f);
                imageView3 = this.y0;
                if (imageView3 == null) {
                    xv1.q("vipMark");
                    throw r7;
                }
                imageView3.setScaleY(0.6f);
                imageView4 = this.y0;
                if (imageView4 == null) {
                    xv1.q("vipMark");
                    throw r7;
                }
                imageView4.setAlpha(0.0f);
                imageView5 = this.y0;
                if (imageView5 == null) {
                    xv1.q("vipMark");
                    throw r7;
                }
                imageView5.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(480L).setInterpolator(new OvershootInterpolator(1.8f)).start();
                imageView6 = this.I0;
                if (imageView6 == null) {
                    xv1.q("crown");
                    throw r7;
                }
                imageView6.animate().rotationBy(360.0f).setDuration(700L).start();
            }
            this.R0 = zA;
            if (goVar2 == null && z18) {
                this.Y0 = strC;
                return;
            }
        }
        C(false);
        TextView textView29 = this.u0;
        if (textView29 == null) {
            xv1.q("status");
            throw th;
        }
        textView29.setText(getString(R.string.premium_sign_in_needed));
        TextView textView30 = this.z0;
        if (textView30 == null) {
            xv1.q("caption");
            throw th;
        }
        textView30.setText("");
        TextView textView31 = this.A0;
        if (textView31 == null) {
            xv1.q("sub");
            throw th;
        }
        textView31.setText("");
        View view22 = this.v0;
        if (view22 == null) {
            xv1.q("qrCard");
            throw th;
        }
        view22.setVisibility(8);
        TextView textView32 = this.B0;
        if (textView32 == null) {
            xv1.q("toggle");
            throw th;
        }
        textView32.setText(R.string.account_sign_in);
        TextView textView33 = this.B0;
        if (textView33 == null) {
            xv1.q("toggle");
            throw th;
        }
        textView33.setOnClickListener(new sq4(this, 5));
        TextView textView34 = this.B0;
        if (textView34 == null) {
            xv1.q("toggle");
            throw th;
        }
        i10 = 0;
        textView34.setVisibility(0);
        i8 = i10;
        z18 = z18;
        r7 = th;
        childAt = ((LinearLayout) findViewById(R.id.tvPremiumBenefits)).getChildAt(i8);
        if (this.H0) {
            textView11 = this.B0;
            if (textView11 != null) {
                xv1.q("toggle");
                throw r7;
            }
            if (textView11.getVisibility() == 0) {
                textView12 = this.B0;
                if (textView12 != null) {
                    xv1.q("toggle");
                    throw r7;
                }
                textView12.post(new tq4(this, 0));
            }
        } else {
            if (childAt != null) {
                z17 = true;
                if (childAt.isFocusable()) {
                    i8 = 1;
                }
            } else {
                z17 = true;
            }
            if (i8 != 0) {
                this.H0 = z17;
                childAt.post(new w5(18, childAt));
            } else {
                textView11 = this.B0;
                if (textView11 != null) {
                    xv1.q("toggle");
                    throw r7;
                }
                if (textView11.getVisibility() == 0) {
                    textView12 = this.B0;
                    if (textView12 != null) {
                        xv1.q("toggle");
                        throw r7;
                    }
                    textView12.post(new tq4(this, 0));
                }
            }
        }
        if (zA) {
            goVar = this.J0;
            if (goVar != null) {
                r8 = goVar.j;
            } else {
                r8 = r7;
            }
            if (xv1.a(r8, "founders")) {
                i11 = R.string.premium_now_founders;
            } else {
                i11 = R.string.premium_now_vip;
            }
            df6.m(this, i11, true);
            imageView2 = this.y0;
            if (imageView2 == null) {
                xv1.q("vipMark");
                throw r7;
            }
            imageView2.setScaleX(0.6f);
            imageView3 = this.y0;
            if (imageView3 == null) {
                xv1.q("vipMark");
                throw r7;
            }
            imageView3.setScaleY(0.6f);
            imageView4 = this.y0;
            if (imageView4 == null) {
                xv1.q("vipMark");
                throw r7;
            }
            imageView4.setAlpha(0.0f);
            imageView5 = this.y0;
            if (imageView5 == null) {
                xv1.q("vipMark");
                throw r7;
            }
            imageView5.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(480L).setInterpolator(new OvershootInterpolator(1.8f)).start();
            imageView6 = this.I0;
            if (imageView6 == null) {
                xv1.q("crown");
                throw r7;
            }
            imageView6.animate().rotationBy(360.0f).setDuration(700L).start();
        } else {
            goVar = this.J0;
            if (goVar != null) {
                r8 = goVar.j;
            } else {
                r8 = r7;
            }
            if (xv1.a(r8, "founders")) {
                i11 = R.string.premium_now_founders;
            } else {
                i11 = R.string.premium_now_vip;
            }
            df6.m(this, i11, true);
            imageView2 = this.y0;
            if (imageView2 == null) {
                xv1.q("vipMark");
                throw r7;
            }
            imageView2.setScaleX(0.6f);
            imageView3 = this.y0;
            if (imageView3 == null) {
                xv1.q("vipMark");
                throw r7;
            }
            imageView3.setScaleY(0.6f);
            imageView4 = this.y0;
            if (imageView4 == null) {
                xv1.q("vipMark");
                throw r7;
            }
            imageView4.setAlpha(0.0f);
            imageView5 = this.y0;
            if (imageView5 == null) {
                xv1.q("vipMark");
                throw r7;
            }
            imageView5.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(480L).setInterpolator(new OvershootInterpolator(1.8f)).start();
            imageView6 = this.I0;
            if (imageView6 == null) {
                xv1.q("crown");
                throw r7;
            }
            imageView6.animate().rotationBy(360.0f).setDuration(700L).start();
        }
        this.R0 = zA;
        if (goVar2 == null) {
        }
    }

    public final void C(boolean z) {
        ImageView imageView = this.y0;
        if (imageView == null) {
            xv1.q("vipMark");
            throw null;
        }
        imageView.setVisibility(z ? 0 : 8);
        if (z) {
            View view = this.v0;
            if (view != null) {
                view.setVisibility(8);
            } else {
                xv1.q("qrCard");
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    public final void D() {
        String string;
        String str;
        int i;
        wx2 wx2VarF;
        View decorView;
        vn vnVar;
        go goVar;
        boolean z = this.L0;
        boolean z2 = false;
        boolean z3 = !z && this.M0;
        if (z) {
            go goVar2 = this.J0;
            if (goVar2 == null || !goVar2.l) {
                string = getString(R.string.premium_info_voucher_body_tv);
            } else {
                double d = goVar2.b;
                string = getString(R.string.premium_info_voucher_body_tv_ln, d == Math.floor(d) ? String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)) : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)));
            }
        } else {
            string = getString(R.string.premium_info_crypto_body_tv);
        }
        xv1.c(string);
        String string2 = null;
        Spanned spannedF = (!z || (goVar = this.J0) == null || goVar.l) ? null : F();
        if (this.L0) {
            str = this.N0;
            if (str == null || !xv1.a(this.O0, this.W0)) {
                str = null;
            }
        } else {
            vn vnVar2 = this.K0;
            if (vnVar2 != null) {
                str = vnVar2.b;
            } else {
                str = null;
            }
        }
        if (z3) {
            i = R.string.premium_info_cashapp_title;
        } else {
            i = !z ? R.string.premium_info_crypto_title : R.string.premium_info_voucher_title;
        }
        String string3 = getString(i);
        xv1.e(string3, "getString(...)");
        if (z3) {
            mi3 mi3Var = xx2.a;
            go goVar3 = this.J0;
            if (goVar3 != null && goVar3.l && (vnVar = this.K0) != null && (!xv1.a(this.b1, vnVar.a))) {
                z2 = true;
            }
            wx2VarF = xx2.b(this, true, z2);
        } else {
            mi3 mi3Var2 = xx2.a;
            wx2VarF = xx2.f(this, string, spannedF, true, null, this.L0 ? t00.p(getString(R.string.voucher_find_online), ": azte.co/buy") : null, 48);
        }
        wx2 wx2Var = wx2VarF;
        String string4 = getString(R.string.action_done);
        xv1.e(string4, "getString(...)");
        if (str != null && !c24.J(str)) {
            string2 = getString(R.string.action_open_in_browser);
        }
        Dialog dialogU = df6.u(this, string3, null, wx2Var, string4, null, false, string2, new a7(this, 24), null, null, false, 3684);
        dialogU.show();
        Window window = dialogU.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        E(decorView);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    public final Spanned F() {
        int i;
        List list;
        Object next;
        go goVar = this.J0;
        if (goVar == null || (list = goVar.i) == null) {
            i = 10;
        } else {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!xv1.a(((no) next).a, "founders"));
            no noVar = (no) next;
            if (noVar != null) {
                i = noVar.c;
            } else {
                i = 10;
            }
        }
        Spanned spannedA = on1.a(getString(R.string.voucher_founders_hint_fmt, Integer.valueOf(i)), 0);
        xv1.e(spannedA, "fromHtml(...)");
        return spannedA;
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new go4(1, this, TvPremiumActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 3));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        int i = 1;
        xn4.a = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        }
        setContentView(R.layout.tv_activity_premium);
        Window window = getWindow();
        qj0 qj0Var = null;
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
        ImageView imageView = (ImageView) findViewById(R.id.tvBackdrop);
        ao4 ao4Var = ao4.a;
        Bitmap bitmapE = ao4.e();
        if (bitmapE != null) {
            imageView.setImageBitmap(bitmapE);
        }
        int i2 = 4;
        pl4 pl4Var = new pl4(imageView, i2);
        ao4.a(pl4Var);
        this.V0 = pl4Var;
        View viewFindViewById = findViewById(R.id.tvPremiumPrice);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tvPremiumPriceRow);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.r0 = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tvPremiumTagline);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.s0 = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tvPremiumPriceVipPill);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.t0 = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.tvPremiumStatus);
        xv1.e(viewFindViewById5, "findViewById(...)");
        this.u0 = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.tvPremiumQrCard);
        xv1.e(viewFindViewById6, "findViewById(...)");
        this.v0 = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.tvPremiumQr);
        xv1.e(viewFindViewById7, "findViewById(...)");
        this.w0 = (ImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.tvPremiumQrLoading);
        xv1.e(viewFindViewById8, "findViewById(...)");
        this.x0 = (ProgressBar) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.tvPremiumVipMark);
        xv1.e(viewFindViewById9, "findViewById(...)");
        this.y0 = (ImageView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.tvPremiumQrCaption);
        xv1.e(viewFindViewById10, "findViewById(...)");
        this.z0 = (TextView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.tvPremiumQrSub);
        xv1.e(viewFindViewById11, "findViewById(...)");
        this.A0 = (TextView) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.tvPremiumToggle);
        xv1.e(viewFindViewById12, "findViewById(...)");
        this.B0 = (TextView) viewFindViewById12;
        TextView textView = (TextView) findViewById(R.id.tvPremiumTerms);
        boolean z = xn4.a;
        xv1.c(textView);
        xn4.b(textView, 10.0f, false, 8);
        textView.setText(u86.b(this));
        textView.setOnClickListener(new sq4(this, 0));
        View viewFindViewById13 = findViewById(R.id.tvPremiumMethods);
        xv1.e(viewFindViewById13, "findViewById(...)");
        this.C0 = viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.tvPremiumMethodCrypto);
        xv1.e(viewFindViewById14, "findViewById(...)");
        this.D0 = (TextView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.tvPremiumMethodCashApp);
        xv1.e(viewFindViewById15, "findViewById(...)");
        this.E0 = (TextView) viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id.tvPremiumMethodVoucher);
        xv1.e(viewFindViewById16, "findViewById(...)");
        this.F0 = (TextView) viewFindViewById16;
        View viewFindViewById17 = findViewById(R.id.tvPremiumInfo);
        xv1.e(viewFindViewById17, "findViewById(...)");
        this.G0 = viewFindViewById17;
        int i3 = (int) (26 * getResources().getDisplayMetrics().density);
        TextView textView2 = this.D0;
        if (textView2 == null) {
            xv1.q("methodCrypto");
            throw null;
        }
        qw2 qw2Var = new qw2(textView2, Integer.valueOf(R.drawable.ic_coins));
        TextView textView3 = this.E0;
        if (textView3 == null) {
            xv1.q("methodCashApp");
            throw null;
        }
        qw2 qw2Var2 = new qw2(textView3, Integer.valueOf(R.drawable.ic_pay_cashapp_strike));
        TextView textView4 = this.F0;
        if (textView4 == null) {
            xv1.q("methodVoucher");
            throw null;
        }
        for (qw2 qw2Var3 : jc0.v(qw2Var, qw2Var2, new qw2(textView4, Integer.valueOf(R.drawable.ic_voucher)))) {
            TextView textView5 = (TextView) qw2Var3.R;
            Drawable drawableB = gj0.b(this, ((Number) qw2Var3.S).intValue());
            Drawable drawableMutate = drawableB != null ? drawableB.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setBounds(0, 0, i3, i3);
            }
            textView5.setCompoundDrawablesRelative(null, drawableMutate, null, null);
        }
        View viewFindViewById18 = findViewById(R.id.tvPremiumCrown);
        xv1.e(viewFindViewById18, "findViewById(...)");
        this.I0 = (ImageView) viewFindViewById18;
        boolean z2 = xn4.a;
        TextView textView6 = this.B0;
        if (textView6 == null) {
            xv1.q("toggle");
            throw null;
        }
        xn4.b(textView6, 28.0f, false, 8);
        TextView textView7 = this.D0;
        if (textView7 == null) {
            xv1.q("methodCrypto");
            throw null;
        }
        xn4.b(textView7, 16.0f, false, 8);
        TextView textView8 = this.E0;
        if (textView8 == null) {
            xv1.q("methodCashApp");
            throw null;
        }
        xn4.b(textView8, 16.0f, false, 8);
        TextView textView9 = this.F0;
        if (textView9 == null) {
            xv1.q("methodVoucher");
            throw null;
        }
        xn4.b(textView9, 16.0f, false, 8);
        View view = this.G0;
        if (view == null) {
            xv1.q("infoBtn");
            throw null;
        }
        xn4.b(view, 22.0f, false, 8);
        TextView textView10 = this.D0;
        if (textView10 == null) {
            xv1.q("methodCrypto");
            throw null;
        }
        textView10.setOnClickListener(new sq4(this, i));
        TextView textView11 = this.E0;
        if (textView11 == null) {
            xv1.q("methodCashApp");
            throw null;
        }
        int i4 = 2;
        textView11.setOnClickListener(new sq4(this, i4));
        TextView textView12 = this.F0;
        if (textView12 == null) {
            xv1.q("methodVoucher");
            throw null;
        }
        textView12.setOnClickListener(new sq4(this, 3));
        View view2 = this.G0;
        if (view2 == null) {
            xv1.q("infoBtn");
            throw null;
        }
        view2.setOnClickListener(new sq4(this, i2));
        TextView textView13 = this.q0;
        if (textView13 == null) {
            xv1.q("price");
            throw null;
        }
        String str = mj3.d(this).X;
        if (c24.J(str)) {
            str = "10";
        }
        textView13.setText(getString(R.string.premium_price_fmt, str));
        this.R0 = j93.a.A(this);
        B();
        l46.c(pi5.a(this), null, new wq4(this, qj0Var, i4), 3);
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        pl4 pl4Var = this.V0;
        if (pl4Var != null) {
            ao4 ao4Var = ao4.a;
            ao4.i(pl4Var);
        }
        this.V0 = null;
        super.onDestroy();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0231  */
    /* JADX WARN: Code duplicated, block: B:102:0x024d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0253  */
    /* JADX WARN: Code duplicated, block: B:107:0x0277  */
    /* JADX WARN: Code duplicated, block: B:108:0x027a  */
    /* JADX WARN: Code duplicated, block: B:111:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:112:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:117:0x02cd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:127:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:130:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:131:0x0311  */
    /* JADX WARN: Code duplicated, block: B:133:0x0349  */
    /* JADX WARN: Code duplicated, block: B:136:0x0364 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x0366  */
    /* JADX WARN: Code duplicated, block: B:138:0x0369  */
    /* JADX WARN: Code duplicated, block: B:140:0x036c  */
    /* JADX WARN: Code duplicated, block: B:163:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:165:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:169:0x043b  */
    /* JADX WARN: Code duplicated, block: B:171:0x0449 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:174:0x0453  */
    /* JADX WARN: Code duplicated, block: B:180:0x0464  */
    /* JADX WARN: Code duplicated, block: B:182:0x0467  */
    /* JADX WARN: Code duplicated, block: B:197:0x04a2 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:199:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:202:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:204:0x04db  */
    /* JADX WARN: Code duplicated, block: B:206:0x04e3 A[PHI: r2
  0x04e3: PHI (r2v25 java.lang.String) = (r2v24 java.lang.String), (r2v26 java.lang.String) binds: [B:209:0x0501, B:205:0x04e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:207:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:208:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:211:0x0504  */
    /* JADX WARN: Code duplicated, block: B:213:0x0511  */
    /* JADX WARN: Code duplicated, block: B:214:0x0514  */
    /* JADX WARN: Code duplicated, block: B:216:0x0538  */
    /* JADX WARN: Code duplicated, block: B:218:0x0545  */
    /* JADX WARN: Code duplicated, block: B:219:0x054a  */
    /* JADX WARN: Code duplicated, block: B:220:0x0566  */
    /* JADX WARN: Code duplicated, block: B:222:0x0574  */
    /* JADX WARN: Code duplicated, block: B:223:0x0577  */
    /* JADX WARN: Code duplicated, block: B:224:0x0584  */
    /* JADX WARN: Code duplicated, block: B:226:0x0594 A[PHI: r1 r2 r5 r12 r27
  0x0594: PHI (r1v70 java.lang.String) = (r1v50 java.lang.String), (r1v51 java.lang.String), (r1v54 java.lang.String), (r36v2 java.lang.String) binds: [B:225:0x0592, B:222:0x0574, B:218:0x0545, B:198:0x04aa] A[DONT_GENERATE, DONT_INLINE]
  0x0594: PHI (r2v44 java.lang.String) = (r2v21 java.lang.String), (r2v22 java.lang.String), (r2v23 java.lang.String), (r2v45 java.lang.String) binds: [B:225:0x0592, B:222:0x0574, B:218:0x0545, B:198:0x04aa] A[DONT_GENERATE, DONT_INLINE]
  0x0594: PHI (r5v29 java.lang.String) = (r5v12 java.lang.String), (r5v14 java.lang.String), (r5v16 java.lang.String), (r35v6 java.lang.String) binds: [B:225:0x0592, B:222:0x0574, B:218:0x0545, B:198:0x04aa] A[DONT_GENERATE, DONT_INLINE]
  0x0594: PHI (r12v19 java.lang.String) = (r12v13 java.lang.String), (r12v14 java.lang.String), (r12v15 java.lang.String), (r12v20 java.lang.String) binds: [B:225:0x0592, B:222:0x0574, B:218:0x0545, B:198:0x04aa] A[DONT_GENERATE, DONT_INLINE]
  0x0594: PHI (r27v12 java.util.Iterator) = (r27v3 java.util.Iterator), (r27v4 java.util.Iterator), (r27v5 java.util.Iterator), (r1v45 java.util.Iterator) binds: [B:225:0x0592, B:222:0x0574, B:218:0x0545, B:198:0x04aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:227:0x059f  */
    /* JADX WARN: Code duplicated, block: B:230:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:231:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:233:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:237:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:240:0x05de  */
    /* JADX WARN: Code duplicated, block: B:241:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:244:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:245:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:248:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:251:0x0628  */
    /* JADX WARN: Code duplicated, block: B:252:0x062c  */
    /* JADX WARN: Code duplicated, block: B:256:0x0663  */
    /* JADX WARN: Code duplicated, block: B:259:0x066f  */
    /* JADX WARN: Code duplicated, block: B:263:0x068a  */
    /* JADX WARN: Code duplicated, block: B:266:0x0694  */
    /* JADX WARN: Code duplicated, block: B:269:0x06a6 A[LOOP:5: B:264:0x068e->B:269:0x06a6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:273:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:280:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x0676 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x044b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x0497 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:298:0x06a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x06a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:305:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x0091  */
    /* JADX WARN: Code duplicated, block: B:38:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8 A[EDGE_INSN: B:49:0x00d8->B:50:0x00e2 BREAK  A[LOOP:1: B:44:0x00c1->B:282:?]] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:56:0x0101  */
    /* JADX WARN: Code duplicated, block: B:57:0x0104  */
    /* JADX WARN: Code duplicated, block: B:59:0x0107  */
    /* JADX WARN: Code duplicated, block: B:60:0x010a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0141  */
    /* JADX WARN: Code duplicated, block: B:67:0x0181  */
    /* JADX WARN: Code duplicated, block: B:71:0x019d  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01db  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:99:0x022c A[PHI: r7 r9 r10 r24 r35 r36 r37 r44 r45
  0x022c: PHI (r7v40 java.lang.String) = (r7v17 java.lang.String), (r7v41 java.lang.String) binds: [B:164:0x03f9, B:98:0x021c] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r9v21 ??) = (r9v11 ??), (r9v22 ??) binds: [B:164:0x03f9, B:98:0x021c] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r10v8 no) = (r2v14 no), (r10v9 no) binds: [B:164:0x03f9, B:98:0x021c] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r24v7 java.lang.String) = (r24v1 java.lang.String), (r24v8 java.lang.String) binds: [B:164:0x03f9, B:98:0x021c] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r35v9 java.lang.String) = (r35v3 java.lang.String), (r35v10 java.lang.String) binds: [B:164:0x03f9, B:98:0x021c] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r36v7 java.lang.String) = (r36v0 java.lang.String), (r36v8 java.lang.String) binds: [B:164:0x03f9, B:98:0x021c] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r37v5 java.lang.String) = (r37v0 java.lang.String), (r37v6 java.lang.String) binds: [B:164:0x03f9, B:98:0x021c] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r44v8 java.lang.String) = (r44v1 java.lang.String), (r44v9 java.lang.String) binds: [B:164:0x03f9, B:98:0x021c] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r45v5 int) = (r3v12 int), (r45v6 int) binds: [B:164:0x03f9, B:98:0x021c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r31v0, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r4v14, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v16, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r9v19, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v4 */
    public final void x(go goVar, boolean z, String str) {
        ArrayList arrayList;
        String str2;
        String str3;
        String str4;
        List<no> list;
        int i;
        boolean z2;
        Map map;
        yn ynVar;
        String str5;
        float f;
        boolean zHasFocus;
        List listV;
        ?? r9;
        int i2;
        ?? r3;
        Iterator it;
        int i3;
        View childAt;
        String str6;
        int i4;
        float f2;
        boolean z3;
        boolean z4;
        double dDoubleValue;
        ?? linearLayout;
        boolean z5;
        int i5;
        int i6;
        int i7;
        ?? r31;
        LinearLayout linearLayout2;
        int i8;
        String str7;
        String str8;
        int i9;
        String str9;
        String str10;
        int i10;
        int i11;
        String str11;
        int i12;
        ?? r10;
        yn ynVar2;
        double dDoubleValue2;
        Double d;
        boolean z6;
        double dDoubleValue3;
        String str12;
        Map map2;
        ?? r11;
        Iterator it2;
        LinearLayout.LayoutParams layoutParams;
        String str13;
        boolean z7;
        String str14;
        String str15;
        CharSequence string;
        int i13;
        yn ynVar3;
        float f3;
        ImageView imageView;
        int i14;
        int i15;
        int i16;
        List list2;
        Iterator it3;
        String str16;
        double d2;
        List listV2;
        boolean z8 = z;
        List listP = goVar != null ? goVar.i : null;
        if (listP == null) {
            listP = j21.R;
        }
        String str17 = "founders";
        if (!xv1.a(str, "founders")) {
            if (z8) {
                arrayList = new ArrayList();
                for (Object obj : listP) {
                    if (xv1.a(((no) obj).a, "founders")) {
                        arrayList.add(obj);
                    }
                }
            }
            str2 = "support";
            str3 = "updates";
            str4 = "no_ads";
            if (listP.isEmpty()) {
                if (xv1.a(str, "founders")) {
                    str16 = "founders";
                } else {
                    str16 = "vip";
                }
                if (goVar != null) {
                    d2 = goVar.b;
                } else {
                    d2 = 10.0d;
                }
                double d3 = d2;
                if (xv1.a(str, "founders")) {
                    listV2 = jc0.v("no_ads", "devices", "updates", "support", "priority");
                } else {
                    listV2 = jc0.v("no_ads", "devices", "updates", "support");
                }
                listP = v66.p(new no(str16, d3, 5, listV2, 0, d3, 0));
            }
            list = listP;
            if (list.isEmpty()) {
                this.W0 = ((no) ic0.U(list)).a;
                break;
            }
            it3 = list.iterator();
            do {
                if (it3.hasNext()) {
                    this.W0 = ((no) ic0.U(list)).a;
                    break;
                }
            } while (!xv1.a(((no) it3.next()).a, this.W0));
            i = 0;
            if (list.size() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            String strA0 = ic0.a0(list, null, null, null, uc4.d0, 31);
            String str18 = this.W0;
            if (goVar != null) {
                map = goVar.k;
            } else {
                map = null;
            }
            if (goVar != null) {
                ynVar = goVar.p;
            } else {
                ynVar = null;
            }
            str5 = strA0 + "|" + z8 + "|" + str + "|" + str18 + "|" + map + "|" + ynVar;
            if (xv1.a(str5, this.X0)) {
                return;
            }
            this.X0 = str5;
            LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.tvPremiumBenefits);
            f = getResources().getDisplayMetrics().density;
            zHasFocus = linearLayout3.hasFocus();
            linearLayout3.removeAllViews();
            linearLayout3.setOrientation(0);
            listV = jc0.v("no_ads", "devices", "profiles", "status", "updates", "support", "priority");
            r9 = linearLayout3;
            for (no noVar : list) {
                str6 = noVar.a;
                i4 = noVar.e;
                double d4 = noVar.b;
                f2 = f;
                if (xv1.a(str6, this.W0) || z2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z2 || !z8 || xv1.a(str, str17) || !xv1.a(str6, str17)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                dDoubleValue = d4;
                linearLayout = new LinearLayout(this);
                linearLayout.setOrientation(1);
                z5 = z3;
                int i17 = (int) (16 * f2);
                i5 = (int) (12 * f2);
                i6 = (int) (10 * f2);
                linearLayout.setPadding(i17, i5, i17, i6);
                i7 = R.drawable.premium_tier_bg_selected;
                if (z4) {
                    linearLayout.setBackgroundResource(R.drawable.premium_tier_bg_selected);
                }
                if (z2) {
                    if (!z5) {
                        i7 = R.drawable.premium_tier_bg;
                    }
                    linearLayout.setBackgroundResource(i7);
                    linearLayout.setFocusable(true);
                    linearLayout.setClickable(true);
                    linearLayout.setOnClickListener(new v5(this, noVar, 28));
                }
                r31 = r9;
                if (z2 || !(goVar == null || (list2 = goVar.i) == null || !(!list2.isEmpty()))) {
                    linearLayout2 = new LinearLayout(this);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    ImageView imageView2 = new ImageView(this);
                    xv1.f(str6, "tier");
                    if (str6.equals(str17)) {
                        i8 = R.drawable.ic_badge_founders;
                    } else {
                        i8 = R.drawable.ic_crown;
                    }
                    imageView2.setImageResource(i8);
                    str7 = str2;
                    str8 = str4;
                    int i18 = (int) (22 * f2);
                    linearLayout2.addView(imageView2, new LinearLayout.LayoutParams(i18, i18));
                    TextView textView = new TextView(this);
                    if (str6.equals(str17)) {
                        i9 = R.string.premium_tier_founders;
                    } else {
                        i9 = R.string.premium_tier_vip;
                    }
                    textView.setText(getString(i9));
                    textView.setTextColor(getColor(R.color.tv_text_primary));
                    textView.setTextSize(19.0f);
                    textView.setTypeface(Typeface.create("sans-serif-medium", 1));
                    str9 = "tier";
                    str10 = str3;
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams2.setMarginStart((int) (8 * f2));
                    linearLayout2.addView(textView, layoutParams2);
                    if (xv1.a(str, str17)) {
                        i10 = 1;
                    } else {
                        if (goVar != null || (map2 = goVar.k) == null) {
                            d = null;
                        } else {
                            d = (Double) map2.get(str6);
                        }
                        if (z || d == null || d.doubleValue() <= 0.0d || d.doubleValue() >= dDoubleValue) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        TextView textView2 = new TextView(this);
                        if (z6) {
                            xv1.c(d);
                            dDoubleValue3 = d.doubleValue();
                        } else {
                            dDoubleValue3 = dDoubleValue;
                        }
                        if (dDoubleValue3 == Math.floor(dDoubleValue3)) {
                            i10 = 1;
                            str12 = String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue3)}, 1));
                        } else {
                            i10 = 1;
                            str12 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue3)}, 1));
                        }
                        textView2.setText(getString(R.string.premium_price_fmt, str12));
                        textView2.setTextColor(-11930);
                        textView2.setTextSize(21.0f);
                        textView2.setTypeface(Typeface.create("sans-serif-medium", i10));
                        linearLayout2.addView(textView2);
                    }
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                    i11 = (int) (4 * f2);
                    layoutParams3.bottomMargin = i11;
                    linearLayout.addView(linearLayout2, layoutParams3);
                    if (xv1.a(str, str17)) {
                        str11 = str6;
                        i12 = -1;
                        str17 = str17;
                        r10 = linearLayout;
                    } else {
                        if (goVar != null) {
                            ynVar2 = goVar.p;
                        } else {
                            ynVar2 = null;
                        }
                        if (ynVar2 != null || noVar.g <= 0) {
                            str11 = str6;
                            i12 = -1;
                            str17 = str17;
                            r10 = linearLayout;
                        } else {
                            Double d5 = (Double) goVar.k.get(str6);
                            int i19 = (!z || d5 == null || d5.doubleValue() <= 0.0d || d5.doubleValue() >= dDoubleValue) ? 0 : i10;
                            if (i19 != 0) {
                                Double d6 = (Double) goVar.q.get(str6);
                                dDoubleValue2 = d6 != null ? d6.doubleValue() : 0.0d;
                            } else {
                                dDoubleValue2 = noVar.f;
                            }
                            if (i19 != 0) {
                                xv1.c(d5);
                                dDoubleValue = d5.doubleValue();
                            }
                            if (dDoubleValue2 > dDoubleValue + 0.004d) {
                                str11 = str6;
                                i12 = -1;
                                ?? r12 = linearLayout;
                                LinearLayout linearLayoutI = o26.i(this, dDoubleValue2, noVar.g, true, true);
                                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                                layoutParams4.topMargin = -((int) (6 * f2));
                                layoutParams4.bottomMargin = (int) (2 * f2);
                                r12.addView(linearLayoutI, layoutParams4);
                                r10 = r12;
                            } else {
                                r10 = linearLayout;
                                str11 = str6;
                                i12 = -1;
                            }
                        }
                    }
                    if (z4) {
                        TextView textView3 = new TextView(this);
                        textView3.setText(getString(R.string.premium_upgrade_note));
                        textView3.setTextColor(getColor(R.color.tv_text_muted));
                        textView3.setTextSize(12.5f);
                        textView3.setGravity(8388613);
                        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(i12, -2);
                        layoutParams5.topMargin = -i11;
                        layoutParams5.bottomMargin = (int) (6 * f2);
                        r10.addView(textView3, layoutParams5);
                        r11 = r10;
                    }
                    it2 = listV.iterator();
                    while (it2.hasNext()) {
                        str13 = (String) it2.next();
                        if (xv1.a(str13, "profiles") || i4 > 0) {
                            if (!xv1.a(str13, "status") || noVar.d.contains(str13) || xv1.a(str13, "profiles")) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (z7 && xv1.a(str13, "priority")) {
                                if (!list.isEmpty()) {
                                    Iterator it4 = list.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            if (((no) it4.next()).d.contains("priority")) {
                                            }
                                        }
                                    }
                                }
                            }
                            switch (str13.hashCode()) {
                                case -1854767153:
                                    it2 = it2;
                                    str7 = str7;
                                    str8 = str8;
                                    str14 = str10;
                                    str15 = str11;
                                    if (str13.equals(str7)) {
                                        string = getString(R.string.premium_benefit_support);
                                        xv1.e(string, "getString(...)");
                                    } else {
                                        string = getString(R.string.premium_benefit_priority);
                                        xv1.e(string, "getString(...)");
                                    }
                                    break;
                                case -1040323278:
                                    it2 = it2;
                                    str8 = str8;
                                    str14 = str10;
                                    str15 = str11;
                                    if (str13.equals(str8)) {
                                        string = getString(R.string.premium_benefit_ads);
                                        xv1.e(string, "getString(...)");
                                        str7 = str7;
                                    } else {
                                        str7 = str7;
                                        string = getString(R.string.premium_benefit_priority);
                                        xv1.e(string, "getString(...)");
                                    }
                                    break;
                                case -1002263574:
                                    it2 = it2;
                                    str14 = str10;
                                    str15 = str11;
                                    if (str13.equals("profiles")) {
                                        Spanned spannedA = on1.a(getString(R.string.premium_benefit_profiles_fmt, Integer.valueOf(i4)), 0);
                                        xv1.e(spannedA, "fromHtml(...)");
                                        string = spannedA;
                                        str7 = str7;
                                        str8 = str8;
                                    } else {
                                        str7 = str7;
                                        str8 = str8;
                                        string = getString(R.string.premium_benefit_priority);
                                        xv1.e(string, "getString(...)");
                                    }
                                    break;
                                case -892481550:
                                    str14 = str10;
                                    if (str13.equals("status")) {
                                        String str19 = str9;
                                        str15 = str11;
                                        xv1.f(str15, str19);
                                        if (str15.equals(str17)) {
                                            i13 = R.string.premium_tier_founders;
                                        } else {
                                            i13 = R.string.premium_tier_vip;
                                        }
                                        Spanned spannedA2 = on1.a(getString(R.string.premium_benefit_status_fmt, getString(i13)), 0);
                                        xv1.e(spannedA2, "fromHtml(...)");
                                        it2 = it2;
                                        str9 = str19;
                                        str7 = str7;
                                        str8 = str8;
                                        string = spannedA2;
                                    } else {
                                        str15 = str11;
                                        string = getString(R.string.premium_benefit_priority);
                                        xv1.e(string, "getString(...)");
                                    }
                                    break;
                                case -234430262:
                                    str14 = str10;
                                    if (str13.equals(str14)) {
                                        string = getString(R.string.premium_benefit_lifetime);
                                        xv1.e(string, "getString(...)");
                                        str15 = str11;
                                    }
                                    str15 = str11;
                                    string = getString(R.string.premium_benefit_priority);
                                    xv1.e(string, "getString(...)");
                                    break;
                                case 1559801053:
                                    if (str13.equals("devices")) {
                                        Spanned spannedA3 = on1.a(getString(R.string.premium_benefit_devices_fmt, Integer.valueOf(noVar.c)), 0);
                                        xv1.e(spannedA3, "fromHtml(...)");
                                        string = spannedA3;
                                        str14 = str10;
                                        str15 = str11;
                                        break;
                                    }
                                default:
                                    str14 = str10;
                                    str15 = str11;
                                    string = getString(R.string.premium_benefit_priority);
                                    xv1.e(string, "getString(...)");
                                    break;
                            }
                            LinearLayout linearLayout4 = new LinearLayout(this);
                            linearLayout4.setOrientation(0);
                            linearLayout4.setGravity(16);
                            if (goVar != null) {
                                ynVar3 = goVar.p;
                            } else {
                                ynVar3 = null;
                            }
                            if (ynVar3 != null || xv1.a(str, str17)) {
                                f3 = 3;
                            } else {
                                f3 = 1;
                            }
                            int i20 = (int) (f3 * f2);
                            linearLayout4.setPadding(0, i20, 0, i20);
                            imageView = new ImageView(this);
                            if (z7) {
                                i14 = R.drawable.ic_check;
                            } else {
                                i14 = R.drawable.ic_close;
                            }
                            imageView.setImageResource(i14);
                            if (z7) {
                                i15 = -11930;
                            } else {
                                i15 = 1728053247;
                            }
                            imageView.setColorFilter(i15);
                            if (z7) {
                                imageView.setBackgroundResource(R.drawable.premium_check_bg);
                            }
                            str10 = str14;
                            int i21 = (int) (4 * f2);
                            imageView.setPadding(i21, i21, i21, i21);
                            str7 = str7;
                            int i22 = (int) (22 * f2);
                            linearLayout4.addView(imageView, new LinearLayout.LayoutParams(i22, i22));
                            TextView textView4 = new TextView(this);
                            textView4.setText(string);
                            textView4.setTextSize(14.5f);
                            textView4.setMaxLines(2);
                            if (z7) {
                                i16 = R.color.tv_text_primary;
                            } else {
                                i16 = R.color.tv_text_muted;
                            }
                            textView4.setTextColor(getColor(i16));
                            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                            layoutParams6.setMarginStart(i6);
                            linearLayout4.addView(textView4, layoutParams6);
                            r11.addView(linearLayout4);
                            str11 = str15;
                            it2 = it2;
                        }
                    }
                    layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    if (r31.getChildCount() > 0) {
                        layoutParams.setMarginStart(i5);
                    }
                    r31.addView(r11, layoutParams);
                    if (!z2) {
                        xn4.b(r11, 18.0f, false, 8);
                    }
                    r9 = r31;
                    str17 = str17;
                    f = f2;
                    str2 = str7;
                    str4 = str8;
                    str3 = str10;
                    z8 = z;
                    i = 0;
                } else {
                    str11 = str6;
                    str9 = "tier";
                    str17 = str17;
                    str7 = str2;
                    str10 = str3;
                    str8 = str4;
                    i5 = i5;
                    noVar = noVar;
                    r10 = linearLayout;
                }
                r11 = r10;
                it2 = listV.iterator();
                while (it2.hasNext()) {
                    str13 = (String) it2.next();
                    if (xv1.a(str13, "profiles")) {
                    }
                    if (xv1.a(str13, "status")) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                    }
                    switch (str13.hashCode()) {
                        case -1854767153:
                            it2 = it2;
                            str7 = str7;
                            str8 = str8;
                            str14 = str10;
                            str15 = str11;
                            if (str13.equals(str7)) {
                                string = getString(R.string.premium_benefit_priority);
                                xv1.e(string, "getString(...)");
                            } else {
                                string = getString(R.string.premium_benefit_support);
                                xv1.e(string, "getString(...)");
                            }
                            break;
                        case -1040323278:
                            it2 = it2;
                            str8 = str8;
                            str14 = str10;
                            str15 = str11;
                            if (str13.equals(str8)) {
                                str7 = str7;
                                string = getString(R.string.premium_benefit_priority);
                                xv1.e(string, "getString(...)");
                            } else {
                                string = getString(R.string.premium_benefit_ads);
                                xv1.e(string, "getString(...)");
                                str7 = str7;
                            }
                            break;
                        case -1002263574:
                            it2 = it2;
                            str14 = str10;
                            str15 = str11;
                            if (str13.equals("profiles")) {
                                str7 = str7;
                                str8 = str8;
                                string = getString(R.string.premium_benefit_priority);
                                xv1.e(string, "getString(...)");
                            } else {
                                Spanned spannedA4 = on1.a(getString(R.string.premium_benefit_profiles_fmt, Integer.valueOf(i4)), 0);
                                xv1.e(spannedA4, "fromHtml(...)");
                                string = spannedA4;
                                str7 = str7;
                                str8 = str8;
                            }
                            break;
                        case -892481550:
                            str14 = str10;
                            if (str13.equals("status")) {
                                str15 = str11;
                                string = getString(R.string.premium_benefit_priority);
                                xv1.e(string, "getString(...)");
                            } else {
                                String str110 = str9;
                                str15 = str11;
                                xv1.f(str15, str110);
                                if (str15.equals(str17)) {
                                    i13 = R.string.premium_tier_founders;
                                } else {
                                    i13 = R.string.premium_tier_vip;
                                }
                                Spanned spannedA5 = on1.a(getString(R.string.premium_benefit_status_fmt, getString(i13)), 0);
                                xv1.e(spannedA5, "fromHtml(...)");
                                it2 = it2;
                                str9 = str110;
                                str7 = str7;
                                str8 = str8;
                                string = spannedA5;
                            }
                            break;
                        case -234430262:
                            str14 = str10;
                            if (str13.equals(str14)) {
                                string = getString(R.string.premium_benefit_lifetime);
                                xv1.e(string, "getString(...)");
                                str15 = str11;
                            }
                            str15 = str11;
                            string = getString(R.string.premium_benefit_priority);
                            xv1.e(string, "getString(...)");
                            break;
                        case 1559801053:
                            if (str13.equals("devices")) {
                                Spanned spannedA6 = on1.a(getString(R.string.premium_benefit_devices_fmt, Integer.valueOf(noVar.c)), 0);
                                xv1.e(spannedA6, "fromHtml(...)");
                                string = spannedA6;
                                str14 = str10;
                                str15 = str11;
                                break;
                            }
                        default:
                            str14 = str10;
                            str15 = str11;
                            string = getString(R.string.premium_benefit_priority);
                            xv1.e(string, "getString(...)");
                            break;
                    }
                    LinearLayout linearLayout5 = new LinearLayout(this);
                    linearLayout5.setOrientation(0);
                    linearLayout5.setGravity(16);
                    if (goVar != null) {
                        ynVar3 = goVar.p;
                    } else {
                        ynVar3 = null;
                    }
                    if (ynVar3 != null) {
                        f3 = 3;
                    } else {
                        f3 = 3;
                    }
                    int i23 = (int) (f3 * f2);
                    linearLayout5.setPadding(0, i23, 0, i23);
                    imageView = new ImageView(this);
                    if (z7) {
                        i14 = R.drawable.ic_check;
                    } else {
                        i14 = R.drawable.ic_close;
                    }
                    imageView.setImageResource(i14);
                    if (z7) {
                        i15 = -11930;
                    } else {
                        i15 = 1728053247;
                    }
                    imageView.setColorFilter(i15);
                    if (z7) {
                        imageView.setBackgroundResource(R.drawable.premium_check_bg);
                    }
                    str10 = str14;
                    int i24 = (int) (4 * f2);
                    imageView.setPadding(i24, i24, i24, i24);
                    str7 = str7;
                    int i25 = (int) (22 * f2);
                    linearLayout5.addView(imageView, new LinearLayout.LayoutParams(i25, i25));
                    TextView textView5 = new TextView(this);
                    textView5.setText(string);
                    textView5.setTextSize(14.5f);
                    textView5.setMaxLines(2);
                    if (z7) {
                        i16 = R.color.tv_text_primary;
                    } else {
                        i16 = R.color.tv_text_muted;
                    }
                    textView5.setTextColor(getColor(i16));
                    LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams7.setMarginStart(i6);
                    linearLayout5.addView(textView5, layoutParams7);
                    r11.addView(linearLayout5);
                    str11 = str15;
                    it2 = it2;
                }
                layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                if (r31.getChildCount() > 0) {
                    layoutParams.setMarginStart(i5);
                }
                r31.addView(r11, layoutParams);
                if (!z2) {
                    xn4.b(r11, 18.0f, false, 8);
                }
                r9 = r31;
                str17 = str17;
                f = f2;
                str2 = str7;
                str4 = str8;
                str3 = str10;
                z8 = z;
                i = 0;
            }
            i2 = i;
            r3 = r9;
            if (zHasFocus) {
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        i3 = -1;
                    } else if (xv1.a(((no) it.next()).a, this.W0)) {
                        i3 = i2;
                    } else {
                        i2++;
                    }
                }
                childAt = r3.getChildAt(i3);
                if (childAt != null) {
                    childAt.post(new w5(17, childAt));
                }
            }
        }
        arrayList = new ArrayList();
        for (Object obj2 : listP) {
            if (xv1.a(((no) obj2).a, "founders")) {
                arrayList.add(obj2);
            }
        }
        listP = arrayList;
        str2 = "support";
        str3 = "updates";
        str4 = "no_ads";
        if (listP.isEmpty()) {
            if (xv1.a(str, "founders")) {
                str16 = "founders";
            } else {
                str16 = "vip";
            }
            if (goVar != null) {
                d2 = goVar.b;
            } else {
                d2 = 10.0d;
            }
            double d7 = d2;
            if (xv1.a(str, "founders")) {
                listV2 = jc0.v("no_ads", "devices", "updates", "support", "priority");
            } else {
                listV2 = jc0.v("no_ads", "devices", "updates", "support");
            }
            listP = v66.p(new no(str16, d7, 5, listV2, 0, d7, 0));
        }
        list = listP;
        if (list.isEmpty()) {
            this.W0 = ((no) ic0.U(list)).a;
            break;
        }
        it3 = list.iterator();
        do {
            if (it3.hasNext()) {
                this.W0 = ((no) ic0.U(list)).a;
                break;
            }
        } while (!xv1.a(((no) it3.next()).a, this.W0));
        i = 0;
        if (list.size() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        String strA1 = ic0.a0(list, null, null, null, uc4.d0, 31);
        String str111 = this.W0;
        if (goVar != null) {
            map = goVar.k;
        } else {
            map = null;
        }
        if (goVar != null) {
            ynVar = goVar.p;
        } else {
            ynVar = null;
        }
        str5 = strA1 + "|" + z8 + "|" + str + "|" + str111 + "|" + map + "|" + ynVar;
        if (xv1.a(str5, this.X0)) {
            return;
        }
        this.X0 = str5;
        LinearLayout linearLayout6 = (LinearLayout) findViewById(R.id.tvPremiumBenefits);
        f = getResources().getDisplayMetrics().density;
        zHasFocus = linearLayout6.hasFocus();
        linearLayout6.removeAllViews();
        linearLayout6.setOrientation(0);
        listV = jc0.v("no_ads", "devices", "profiles", "status", "updates", "support", "priority");
        r9 = linearLayout6;
        while (r21.hasNext()) {
            str6 = noVar.a;
            i4 = noVar.e;
            double d8 = noVar.b;
            f2 = f;
            if (xv1.a(str6, this.W0)) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (z2) {
                z4 = false;
            } else {
                z4 = false;
            }
            dDoubleValue = d8;
            linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            z5 = z3;
            int i110 = (int) (16 * f2);
            i5 = (int) (12 * f2);
            i6 = (int) (10 * f2);
            linearLayout.setPadding(i110, i5, i110, i6);
            i7 = R.drawable.premium_tier_bg_selected;
            if (z4) {
                linearLayout.setBackgroundResource(R.drawable.premium_tier_bg_selected);
            }
            if (z2) {
                if (!z5) {
                    i7 = R.drawable.premium_tier_bg;
                }
                linearLayout.setBackgroundResource(i7);
                linearLayout.setFocusable(true);
                linearLayout.setClickable(true);
                linearLayout.setOnClickListener(new v5(this, noVar, 28));
            }
            r31 = r9;
            if (z2) {
                linearLayout2 = new LinearLayout(this);
                linearLayout2.setOrientation(0);
                linearLayout2.setGravity(16);
                ImageView imageView3 = new ImageView(this);
                xv1.f(str6, "tier");
                if (str6.equals(str17)) {
                    i8 = R.drawable.ic_badge_founders;
                } else {
                    i8 = R.drawable.ic_crown;
                }
                imageView3.setImageResource(i8);
                str7 = str2;
                str8 = str4;
                int i111 = (int) (22 * f2);
                linearLayout2.addView(imageView3, new LinearLayout.LayoutParams(i111, i111));
                TextView textView6 = new TextView(this);
                if (str6.equals(str17)) {
                    i9 = R.string.premium_tier_founders;
                } else {
                    i9 = R.string.premium_tier_vip;
                }
                textView6.setText(getString(i9));
                textView6.setTextColor(getColor(R.color.tv_text_primary));
                textView6.setTextSize(19.0f);
                textView6.setTypeface(Typeface.create("sans-serif-medium", 1));
                str9 = "tier";
                str10 = str3;
                LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                layoutParams8.setMarginStart((int) (8 * f2));
                linearLayout2.addView(textView6, layoutParams8);
                if (xv1.a(str, str17)) {
                    if (goVar != null) {
                        d = null;
                    } else {
                        d = null;
                    }
                    if (z) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextView textView7 = new TextView(this);
                    if (z6) {
                        xv1.c(d);
                        dDoubleValue3 = d.doubleValue();
                    } else {
                        dDoubleValue3 = dDoubleValue;
                    }
                    if (dDoubleValue3 == Math.floor(dDoubleValue3)) {
                        i10 = 1;
                        str12 = String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue3)}, 1));
                    } else {
                        i10 = 1;
                        str12 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue3)}, 1));
                    }
                    textView7.setText(getString(R.string.premium_price_fmt, str12));
                    textView7.setTextColor(-11930);
                    textView7.setTextSize(21.0f);
                    textView7.setTypeface(Typeface.create("sans-serif-medium", i10));
                    linearLayout2.addView(textView7);
                } else {
                    i10 = 1;
                }
                LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
                i11 = (int) (4 * f2);
                layoutParams9.bottomMargin = i11;
                linearLayout.addView(linearLayout2, layoutParams9);
                if (xv1.a(str, str17)) {
                    str11 = str6;
                    i12 = -1;
                    str17 = str17;
                    r10 = linearLayout;
                } else {
                    if (goVar != null) {
                        ynVar2 = goVar.p;
                    } else {
                        ynVar2 = null;
                    }
                    if (ynVar2 != null) {
                        str11 = str6;
                        i12 = -1;
                        str17 = str17;
                        r10 = linearLayout;
                    } else {
                        str11 = str6;
                        i12 = -1;
                        str17 = str17;
                        r10 = linearLayout;
                    }
                }
                if (z4) {
                    TextView textView8 = new TextView(this);
                    textView8.setText(getString(R.string.premium_upgrade_note));
                    textView8.setTextColor(getColor(R.color.tv_text_muted));
                    textView8.setTextSize(12.5f);
                    textView8.setGravity(8388613);
                    LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(i12, -2);
                    layoutParams10.topMargin = -i11;
                    layoutParams10.bottomMargin = (int) (6 * f2);
                    r10.addView(textView8, layoutParams10);
                    r11 = r10;
                } else {
                    r11 = r10;
                }
            } else {
                linearLayout2 = new LinearLayout(this);
                linearLayout2.setOrientation(0);
                linearLayout2.setGravity(16);
                ImageView imageView4 = new ImageView(this);
                xv1.f(str6, "tier");
                if (str6.equals(str17)) {
                    i8 = R.drawable.ic_badge_founders;
                } else {
                    i8 = R.drawable.ic_crown;
                }
                imageView4.setImageResource(i8);
                str7 = str2;
                str8 = str4;
                int i112 = (int) (22 * f2);
                linearLayout2.addView(imageView4, new LinearLayout.LayoutParams(i112, i112));
                TextView textView9 = new TextView(this);
                if (str6.equals(str17)) {
                    i9 = R.string.premium_tier_founders;
                } else {
                    i9 = R.string.premium_tier_vip;
                }
                textView9.setText(getString(i9));
                textView9.setTextColor(getColor(R.color.tv_text_primary));
                textView9.setTextSize(19.0f);
                textView9.setTypeface(Typeface.create("sans-serif-medium", 1));
                str9 = "tier";
                str10 = str3;
                LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                layoutParams11.setMarginStart((int) (8 * f2));
                linearLayout2.addView(textView9, layoutParams11);
                if (xv1.a(str, str17)) {
                    if (goVar != null) {
                        d = null;
                    } else {
                        d = null;
                    }
                    if (z) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextView textView10 = new TextView(this);
                    if (z6) {
                        xv1.c(d);
                        dDoubleValue3 = d.doubleValue();
                    } else {
                        dDoubleValue3 = dDoubleValue;
                    }
                    if (dDoubleValue3 == Math.floor(dDoubleValue3)) {
                        i10 = 1;
                        str12 = String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue3)}, 1));
                    } else {
                        i10 = 1;
                        str12 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue3)}, 1));
                    }
                    textView10.setText(getString(R.string.premium_price_fmt, str12));
                    textView10.setTextColor(-11930);
                    textView10.setTextSize(21.0f);
                    textView10.setTypeface(Typeface.create("sans-serif-medium", i10));
                    linearLayout2.addView(textView10);
                } else {
                    i10 = 1;
                }
                LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-1, -2);
                i11 = (int) (4 * f2);
                layoutParams12.bottomMargin = i11;
                linearLayout.addView(linearLayout2, layoutParams12);
                if (xv1.a(str, str17)) {
                    str11 = str6;
                    i12 = -1;
                    str17 = str17;
                    r10 = linearLayout;
                } else {
                    if (goVar != null) {
                        ynVar2 = goVar.p;
                    } else {
                        ynVar2 = null;
                    }
                    if (ynVar2 != null) {
                        str11 = str6;
                        i12 = -1;
                        str17 = str17;
                        r10 = linearLayout;
                    } else {
                        str11 = str6;
                        i12 = -1;
                        str17 = str17;
                        r10 = linearLayout;
                    }
                }
                if (z4) {
                    TextView textView11 = new TextView(this);
                    textView11.setText(getString(R.string.premium_upgrade_note));
                    textView11.setTextColor(getColor(R.color.tv_text_muted));
                    textView11.setTextSize(12.5f);
                    textView11.setGravity(8388613);
                    LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(i12, -2);
                    layoutParams13.topMargin = -i11;
                    layoutParams13.bottomMargin = (int) (6 * f2);
                    r10.addView(textView11, layoutParams13);
                    r11 = r10;
                } else {
                    r11 = r10;
                }
            }
            it2 = listV.iterator();
            while (it2.hasNext()) {
                str13 = (String) it2.next();
                if (xv1.a(str13, "profiles")) {
                }
                if (xv1.a(str13, "status")) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (z7) {
                }
                switch (str13.hashCode()) {
                    case -1854767153:
                        it2 = it2;
                        str7 = str7;
                        str8 = str8;
                        str14 = str10;
                        str15 = str11;
                        if (str13.equals(str7)) {
                            string = getString(R.string.premium_benefit_priority);
                            xv1.e(string, "getString(...)");
                        } else {
                            string = getString(R.string.premium_benefit_support);
                            xv1.e(string, "getString(...)");
                        }
                        break;
                    case -1040323278:
                        it2 = it2;
                        str8 = str8;
                        str14 = str10;
                        str15 = str11;
                        if (str13.equals(str8)) {
                            str7 = str7;
                            string = getString(R.string.premium_benefit_priority);
                            xv1.e(string, "getString(...)");
                        } else {
                            string = getString(R.string.premium_benefit_ads);
                            xv1.e(string, "getString(...)");
                            str7 = str7;
                        }
                        break;
                    case -1002263574:
                        it2 = it2;
                        str14 = str10;
                        str15 = str11;
                        if (str13.equals("profiles")) {
                            str7 = str7;
                            str8 = str8;
                            string = getString(R.string.premium_benefit_priority);
                            xv1.e(string, "getString(...)");
                        } else {
                            Spanned spannedA7 = on1.a(getString(R.string.premium_benefit_profiles_fmt, Integer.valueOf(i4)), 0);
                            xv1.e(spannedA7, "fromHtml(...)");
                            string = spannedA7;
                            str7 = str7;
                            str8 = str8;
                        }
                        break;
                    case -892481550:
                        str14 = str10;
                        if (str13.equals("status")) {
                            str15 = str11;
                            string = getString(R.string.premium_benefit_priority);
                            xv1.e(string, "getString(...)");
                        } else {
                            String str112 = str9;
                            str15 = str11;
                            xv1.f(str15, str112);
                            if (str15.equals(str17)) {
                                i13 = R.string.premium_tier_founders;
                            } else {
                                i13 = R.string.premium_tier_vip;
                            }
                            Spanned spannedA8 = on1.a(getString(R.string.premium_benefit_status_fmt, getString(i13)), 0);
                            xv1.e(spannedA8, "fromHtml(...)");
                            it2 = it2;
                            str9 = str112;
                            str7 = str7;
                            str8 = str8;
                            string = spannedA8;
                        }
                        break;
                    case -234430262:
                        str14 = str10;
                        if (str13.equals(str14)) {
                            string = getString(R.string.premium_benefit_lifetime);
                            xv1.e(string, "getString(...)");
                            str15 = str11;
                        }
                        str15 = str11;
                        string = getString(R.string.premium_benefit_priority);
                        xv1.e(string, "getString(...)");
                        break;
                    case 1559801053:
                        if (str13.equals("devices")) {
                            Spanned spannedA9 = on1.a(getString(R.string.premium_benefit_devices_fmt, Integer.valueOf(noVar.c)), 0);
                            xv1.e(spannedA9, "fromHtml(...)");
                            string = spannedA9;
                            str14 = str10;
                            str15 = str11;
                            break;
                        }
                    default:
                        str14 = str10;
                        str15 = str11;
                        string = getString(R.string.premium_benefit_priority);
                        xv1.e(string, "getString(...)");
                        break;
                }
                LinearLayout linearLayout7 = new LinearLayout(this);
                linearLayout7.setOrientation(0);
                linearLayout7.setGravity(16);
                if (goVar != null) {
                    ynVar3 = goVar.p;
                } else {
                    ynVar3 = null;
                }
                if (ynVar3 != null) {
                    f3 = 3;
                } else {
                    f3 = 3;
                }
                int i26 = (int) (f3 * f2);
                linearLayout7.setPadding(0, i26, 0, i26);
                imageView = new ImageView(this);
                if (z7) {
                    i14 = R.drawable.ic_check;
                } else {
                    i14 = R.drawable.ic_close;
                }
                imageView.setImageResource(i14);
                if (z7) {
                    i15 = -11930;
                } else {
                    i15 = 1728053247;
                }
                imageView.setColorFilter(i15);
                if (z7) {
                    imageView.setBackgroundResource(R.drawable.premium_check_bg);
                }
                str10 = str14;
                int i27 = (int) (4 * f2);
                imageView.setPadding(i27, i27, i27, i27);
                str7 = str7;
                int i28 = (int) (22 * f2);
                linearLayout7.addView(imageView, new LinearLayout.LayoutParams(i28, i28));
                TextView textView12 = new TextView(this);
                textView12.setText(string);
                textView12.setTextSize(14.5f);
                textView12.setMaxLines(2);
                if (z7) {
                    i16 = R.color.tv_text_primary;
                } else {
                    i16 = R.color.tv_text_muted;
                }
                textView12.setTextColor(getColor(i16));
                LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                layoutParams14.setMarginStart(i6);
                linearLayout7.addView(textView12, layoutParams14);
                r11.addView(linearLayout7);
                str11 = str15;
                it2 = it2;
            }
            layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            if (r31.getChildCount() > 0) {
                layoutParams.setMarginStart(i5);
            }
            r31.addView(r11, layoutParams);
            if (!z2) {
                xn4.b(r11, 18.0f, false, 8);
            }
            r9 = r31;
            str17 = str17;
            f = f2;
            str2 = str7;
            str4 = str8;
            str3 = str10;
            z8 = z;
            i = 0;
        }
        i2 = i;
        r3 = r9;
        if (zHasFocus) {
            it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    i3 = -1;
                } else if (xv1.a(((no) it.next()).a, this.W0)) {
                    i3 = i2;
                } else {
                    i2++;
                }
            }
            childAt = r3.getChildAt(i3);
            if (childAt != null) {
                childAt.post(new w5(17, childAt));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0061 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002a, B:26:0x005d, B:28:0x0061, B:30:0x0068, B:32:0x0070, B:33:0x0097, B:35:0x009b, B:36:0x009d, B:38:0x00a3, B:42:0x00ad, B:44:0x00b8, B:45:0x00bc, B:46:0x00bf, B:47:0x00c0, B:48:0x00c3), top: B:63:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0097 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002a, B:26:0x005d, B:28:0x0061, B:30:0x0068, B:32:0x0070, B:33:0x0097, B:35:0x009b, B:36:0x009d, B:38:0x00a3, B:42:0x00ad, B:44:0x00b8, B:45:0x00bc, B:46:0x00bf, B:47:0x00c0, B:48:0x00c3), top: B:63:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:35:0x009b A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002a, B:26:0x005d, B:28:0x0061, B:30:0x0068, B:32:0x0070, B:33:0x0097, B:35:0x009b, B:36:0x009d, B:38:0x00a3, B:42:0x00ad, B:44:0x00b8, B:45:0x00bc, B:46:0x00bf, B:47:0x00c0, B:48:0x00c3), top: B:63:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3 A[Catch: all -> 0x0032, TRY_LEAVE, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002a, B:26:0x005d, B:28:0x0061, B:30:0x0068, B:32:0x0070, B:33:0x0097, B:35:0x009b, B:36:0x009d, B:38:0x00a3, B:42:0x00ad, B:44:0x00b8, B:45:0x00bc, B:46:0x00bf, B:47:0x00c0, B:48:0x00c3), top: B:63:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b8 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002a, B:26:0x005d, B:28:0x0061, B:30:0x0068, B:32:0x0070, B:33:0x0097, B:35:0x009b, B:36:0x009d, B:38:0x00a3, B:42:0x00ad, B:44:0x00b8, B:45:0x00bc, B:46:0x00bf, B:47:0x00c0, B:48:0x00c3), top: B:63:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00bc A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002a, B:26:0x005d, B:28:0x0061, B:30:0x0068, B:32:0x0070, B:33:0x0097, B:35:0x009b, B:36:0x009d, B:38:0x00a3, B:42:0x00ad, B:44:0x00b8, B:45:0x00bc, B:46:0x00bf, B:47:0x00c0, B:48:0x00c3), top: B:63:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c0 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002a, B:26:0x005d, B:28:0x0061, B:30:0x0068, B:32:0x0070, B:33:0x0097, B:35:0x009b, B:36:0x009d, B:38:0x00a3, B:42:0x00ad, B:44:0x00b8, B:45:0x00bc, B:46:0x00bf, B:47:0x00c0, B:48:0x00c3), top: B:63:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(String str, sj0 sj0Var) throws Throwable {
        vq4 vq4Var;
        TvPremiumActivity tvPremiumActivity;
        Object obj;
        String str2;
        go goVar;
        TextView textView;
        TextView textView2;
        vn vnVar;
        if (sj0Var instanceof vq4) {
            vq4Var = (vq4) sj0Var;
            int i = vq4Var.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                vq4Var.V = i - Integer.MIN_VALUE;
            } else {
                vq4Var = new vq4(this, sj0Var);
            }
        } else {
            vq4Var = new vq4(this, sj0Var);
        }
        Object obj2 = vq4Var.T;
        tk0 tk0Var = tk0.R;
        int i2 = vq4Var.V;
        pu4 pu4Var = pu4.a;
        if (i2 == 0) {
            o56.d(obj2);
            if (!this.T0) {
                this.T0 = true;
                try {
                    String str3 = this.W0;
                    cr crVar = cr.a;
                    vq4Var.R = this;
                    vq4Var.S = str3;
                    vq4Var.V = 1;
                    Object objE = crVar.E(str, str3, vq4Var);
                    if (objE == tk0Var) {
                        return tk0Var;
                    }
                    obj = objE;
                    str2 = str3;
                    tvPremiumActivity = this;
                    if (!(obj instanceof dm3)) {
                        vnVar = (vn) obj;
                        if (!vnVar.f) {
                            if (vnVar.g) {
                                tvPremiumActivity.U0 = str2;
                            }
                        } else if (vnVar.g) {
                            tvPremiumActivity.U0 = str2;
                        }
                    }
                    if (em3.a(obj) != null) {
                        textView = tvPremiumActivity.u0;
                        if (textView != null) {
                            xv1.q("status");
                            throw null;
                        }
                        textView.setText(tvPremiumActivity.getString(R.string.premium_unavailable));
                        textView2 = tvPremiumActivity.u0;
                        if (textView2 != null) {
                            xv1.q("status");
                            throw null;
                        }
                        textView2.setVisibility(0);
                    }
                    tvPremiumActivity.T0 = false;
                    tvPremiumActivity.B();
                    if (tvPremiumActivity.K0 == null) {
                        tvPremiumActivity.S0.j(pu4Var);
                    }
                } catch (Throwable th) {
                    th = th;
                    tvPremiumActivity = this;
                    tvPremiumActivity.T0 = false;
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = vq4Var.S;
            tvPremiumActivity = vq4Var.R;
            try {
                o56.d(obj2);
                obj = ((em3) obj2).R;
                if (!(obj instanceof dm3)) {
                    vnVar = (vn) obj;
                    if (!vnVar.f && xv1.a(str2, tvPremiumActivity.W0)) {
                        tvPremiumActivity.K0 = vnVar;
                        tvPremiumActivity.getSharedPreferences("clipbox_premium", 0).edit().putString("invoice", vnVar.a).putLong("at", System.currentTimeMillis()).apply();
                        tvPremiumActivity.S0.j(pu4Var);
                    } else if (vnVar.g) {
                        tvPremiumActivity.U0 = str2;
                    }
                }
                if (em3.a(obj) != null) {
                    textView = tvPremiumActivity.u0;
                    if (textView != null) {
                        xv1.q("status");
                        throw null;
                    }
                    textView.setText(tvPremiumActivity.getString(R.string.premium_unavailable));
                    textView2 = tvPremiumActivity.u0;
                    if (textView2 != null) {
                        xv1.q("status");
                        throw null;
                    }
                    textView2.setVisibility(0);
                }
                tvPremiumActivity.T0 = false;
                tvPremiumActivity.B();
                if (tvPremiumActivity.K0 == null && !xv1.a(tvPremiumActivity.U0, tvPremiumActivity.W0) && (goVar = tvPremiumActivity.J0) != null && y(goVar)) {
                    tvPremiumActivity.S0.j(pu4Var);
                }
            } catch (Throwable th2) {
                th = th2;
                tvPremiumActivity.T0 = false;
                throw th;
            }
        }
        return pu4Var;
    }
}
