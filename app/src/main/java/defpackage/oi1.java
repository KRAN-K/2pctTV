package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import fi.iki.elonen.NanoHTTPD;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Logger;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvMyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oi1 implements xj0, jk0, fx3, im2, lj3, vj4 {
    public static oi1 S;
    public static oi1 Z;
    public final /* synthetic */ int R;
    public static final oi1 T = new oi1(1);
    public static final oi1 U = new oi1(2);
    public static final oi1 V = new oi1(3);
    public static final /* synthetic */ oi1 W = new oi1(4);
    public static final oi1 X = new oi1(5);
    public static final oi1 Y = new oi1(6);
    public static final oi1 a0 = new oi1(9);
    public static final oi1 b0 = new oi1(10);
    public static final oi1 c0 = new oi1(12);
    public static final oi1 d0 = new oi1(13);
    public static final oi1 e0 = new oi1(14);
    public static final oi1 f0 = new oi1(15);
    public static final oi1 g0 = new oi1(17);
    public static final oi1 h0 = new oi1(21);
    public static final /* synthetic */ oi1 i0 = new oi1(22);
    public static final /* synthetic */ oi1 j0 = new oi1(23);
    public static final oi1 k0 = new oi1(24);
    public static final oi1 l0 = new oi1(25);
    public static final oi1 m0 = new oi1(26);
    public static final oi1 n0 = new oi1(27);
    public static final oi1 o0 = new oi1(28);
    public static final oi1 p0 = new oi1(29);

    public /* synthetic */ oi1(int i) {
        this.R = i;
    }

    public static final void A(LinearLayout linearLayout, StringBuilder sb) {
        int childCount = linearLayout.getChildCount();
        int i = 0;
        while (i < childCount) {
            linearLayout.getChildAt(i).setBackgroundResource(i < sb.length() ? R.drawable.pin_dot_filled : R.drawable.pin_dot_empty);
            i++;
        }
    }

    public static final void B(final th3 th3Var, final StringBuilder sb, final TextView textView, final View view, final LinearLayout linearLayout, final df1 df1Var, final th3 th3Var2, final Dialog dialog, final df1 df1Var2, final CharSequence charSequence, final Activity activity, char c) {
        if (th3Var.R || sb.length() >= 4) {
            return;
        }
        if (textView.getVisibility() == 0) {
            textView.setVisibility(4);
        }
        sb.append(c);
        A(linearLayout, sb);
        if (sb.length() < 4) {
            return;
        }
        th3Var.R = true;
        final String string = sb.toString();
        xv1.e(string, "toString(...)");
        view.postDelayed(new Runnable(string, th3Var2, dialog, df1Var2, textView, charSequence, activity, view, linearLayout, sb, th3Var) { // from class: ry2
            public final /* synthetic */ String S;
            public final /* synthetic */ th3 T;
            public final /* synthetic */ Dialog U;
            public final /* synthetic */ u02 V;
            public final /* synthetic */ TextView W;
            public final /* synthetic */ CharSequence X;
            public final /* synthetic */ Activity Y;
            public final /* synthetic */ View Z;
            public final /* synthetic */ LinearLayout a0;
            public final /* synthetic */ StringBuilder b0;
            public final /* synthetic */ th3 c0;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.V = (u02) df1Var2;
                this.W = textView;
                this.X = charSequence;
                this.Y = activity;
                this.Z = view;
                this.a0 = linearLayout;
                this.b0 = sb;
                this.c0 = th3Var;
            }

            /* JADX WARN: Type inference failed for: r0v4, types: [df1, u02] */
            @Override // java.lang.Runnable
            public final void run() {
                Activity activity2 = this.Y;
                xv1.f(activity2, "$activity");
                df1 df1Var3 = this.R;
                String str = this.S;
                if (df1Var3 == null || ((Boolean) df1Var3.invoke(str)).booleanValue()) {
                    this.T.R = true;
                    this.U.dismiss();
                    this.V.invoke(str);
                    return;
                }
                CharSequence string2 = this.X;
                if (string2 == null) {
                    string2 = activity2.getString(R.string.parental_pin_wrong);
                }
                TextView textView2 = this.W;
                textView2.setText(string2);
                textView2.setVisibility(0);
                this.Z.performHapticFeedback(0);
                LinearLayout linearLayout2 = this.a0;
                linearLayout2.animate().cancel();
                linearLayout2.setTranslationX(0.0f);
                oi1.C(activity2.getResources().getDisplayMetrics().density, 0, this.c0, linearLayout2, this.b0, new float[]{-10.0f, 10.0f, -7.0f, 7.0f, -3.0f, 0.0f});
            }
        }, 120L);
    }

    public static final void C(final float f, final int i, final th3 th3Var, final LinearLayout linearLayout, final StringBuilder sb, final float[] fArr) {
        if (i < fArr.length) {
            linearLayout.animate().translationX(fArr[i] * f).setDuration(45L).withEndAction(new Runnable() { // from class: sy2
                @Override // java.lang.Runnable
                public final void run() {
                    float[] fArr2 = fArr;
                    xv1.f(fArr2, "$steps");
                    StringBuilder sb2 = sb;
                    xv1.f(sb2, "$entered");
                    th3 th3Var2 = th3Var;
                    xv1.f(th3Var2, "$locked");
                    oi1.C(f, i + 1, th3Var2, linearLayout, sb2, fArr2);
                }
            }).start();
            return;
        }
        sb.setLength(0);
        A(linearLayout, sb);
        th3Var.R = false;
    }

    public static void D(Context context, String str, String str2, bf1 bf1Var) {
        Object objA;
        Activity activityC = pa.c(context);
        if (activityC == null) {
            return;
        }
        try {
            Object systemService = context.getSystemService("clipboard");
            ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText(str, str2));
            }
        } catch (Throwable th) {
            o56.a(th);
        }
        Intent intentAddFlags = new Intent("android.intent.action.VIEW", Uri.parse(str2)).addFlags(268435456);
        xv1.e(intentAddFlags, "addFlags(...)");
        try {
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intentAddFlags, 0);
            xv1.e(listQueryIntentActivities, "queryIntentActivities(...)");
            objA = Boolean.valueOf(!listQueryIntentActivities.isEmpty());
        } catch (Throwable th2) {
            objA = o56.a(th2);
        }
        Object obj = Boolean.FALSE;
        if (objA instanceof dm3) {
            objA = obj;
        }
        boolean zBooleanValue = ((Boolean) objA).booleanValue();
        s sVar = new s(context, intentAddFlags, 27);
        ye0 ye0Var = activityC instanceof ye0 ? (ye0) activityC : null;
        if (ye0Var == null || !c96.c(context)) {
            String string = activityC.getString(android.R.string.ok);
            xv1.e(string, "getString(...)");
            df6.u(activityC, str, str2, null, string, null, false, null, null, zBooleanValue ? activityC.getString(R.string.action_open_in_browser) : null, zBooleanValue ? sVar : null, false, 2536).show();
        } else {
            FrameLayout frameLayoutT = t(activityC, str2);
            String string2 = zBooleanValue ? context.getString(R.string.action_open_in_browser) : context.getString(android.R.string.ok);
            xv1.c(string2);
            df6.r(ye0Var, str, str2, frameLayoutT, string2, new r(3, sVar, bf1Var, zBooleanValue), zBooleanValue ? context.getString(android.R.string.ok) : null, new hv0(bf1Var, 3), null, null, null, 3840);
        }
    }

    public static void G(Context context, String str, String str2) {
        Object objA;
        Object objA2;
        xv1.f(context, "context");
        xv1.f(str, "title");
        xv1.f(str2, "url");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(NanoHTTPD.MIME_PLAINTEXT);
        intent.putExtra("android.intent.extra.SUBJECT", str);
        intent.putExtra("android.intent.extra.TEXT", context.getString(R.string.share_text_fmt, str, str2));
        if (c96.c(context)) {
            D(context, str, str2, null);
            return;
        }
        try {
            objA = context.getPackageManager().queryIntentActivities(intent, 0);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        Iterable iterable = (List) objA;
        if (iterable == null) {
            iterable = j21.R;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            ActivityInfo activityInfo = ((ResolveInfo) obj).activityInfo;
            String str3 = activityInfo != null ? activityInfo.packageName : null;
            if (str3 == null) {
                str3 = "";
            }
            if (!c24.w(str3, "frameworkpackagestubs", true) && !c24.w(str3, "bluetooth", true)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            D(context, str, str2, null);
            return;
        }
        try {
            context.startActivity(Intent.createChooser(intent, context.getString(R.string.share_via)).addFlags(268435456));
            objA2 = pu4.a;
        } catch (Throwable th2) {
            objA2 = o56.a(th2);
        }
        if (em3.a(objA2) != null) {
            D(context, str, str2, null);
        }
    }

    public static final ax5 H(PackageInfo packageInfo, ax5... ax5VarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        fz5 fz5Var = new fz5(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < ax5VarArr.length; i++) {
            if (ax5VarArr[i].equals(fz5Var)) {
                return ax5VarArr[i];
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b A[RETURN] */
    public static final boolean I(PackageInfo packageInfo) {
        PackageInfo packageInfo2;
        boolean z;
        ax5 ax5VarH;
        if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
                packageInfo2 = packageInfo;
            } else {
                packageInfo2 = packageInfo;
            }
            if (packageInfo != null && packageInfo2.signatures != null) {
                if (z) {
                    ax5VarH = H(packageInfo2, g26.a);
                } else {
                    ax5VarH = H(packageInfo2, g26.a[0]);
                }
                if (ax5VarH != null) {
                    return true;
                }
            }
            return false;
        }
        packageInfo2 = null;
        z = true;
        if (packageInfo != null) {
            if (z) {
                ax5VarH = H(packageInfo2, g26.a);
            } else {
                ax5VarH = H(packageInfo2, g26.a[0]);
            }
            if (ax5VarH != null) {
                return true;
            }
        }
        return false;
    }

    public static final void a(ye0 ye0Var, ls4 ls4Var) {
        try {
            j93 j93Var = j93.a;
            j93.j(ye0Var);
        } catch (Throwable th) {
            o56.a(th);
        }
        ls4Var.invoke();
    }

    public static final void b(ye0 ye0Var, bf1 bf1Var, xb3 xb3Var) {
        if (xb3Var.a()) {
            List list = ix2.a;
            if (!ix2.f(ye0Var)) {
                e(ye0Var, null, new bk1(bf1Var, 4), ye0Var.getString(R.string.profile_needs_pin));
                return;
            }
        }
        bf1Var.invoke();
    }

    public static final void c(ye0 ye0Var, int i, String str, mo2 mo2Var) {
        Boolean boolL = cw4.l(ye0Var, i, mo2Var);
        if (xv1.a(boolL, Boolean.TRUE)) {
            String string = ye0Var.getString(R.string.lists_added_fmt, str);
            xv1.e(string, "getString(...)");
            df6.n(ye0Var, string, false);
        } else if (xv1.a(boolL, Boolean.FALSE)) {
            String string2 = ye0Var.getString(R.string.lists_removed_fmt, str);
            xv1.e(string2, "getString(...)");
            df6.n(ye0Var, string2, false);
        } else if (boolL == null) {
            df6.m(ye0Var, R.string.lists_full, false);
        }
    }

    public static void d(ye0 ye0Var, ls4 ls4Var) {
        List list = ix2.a;
        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            List list2 = ix2.a;
            arrayList.add(ix2.i(ye0Var, iIntValue));
        }
        List list3 = ix2.a;
        boolean zF = ix2.f(ye0Var);
        if (zF) {
            String string = ye0Var.getString(R.string.parental_change_pin);
            xv1.e(string, "getString(...)");
            arrayList = ic0.j0(arrayList, string);
        }
        ArrayList arrayList2 = arrayList;
        int iIndexOf = list.indexOf(Integer.valueOf(ix2.j(ye0Var)));
        Integer numValueOf = Integer.valueOf(iIndexOf);
        if (iIndexOf < 0) {
            numValueOf = null;
        }
        int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 0;
        String string2 = ye0Var.getString(R.string.parental_title);
        xv1.e(string2, "getString(...)");
        v01.A(ye0Var, string2, arrayList2, iIntValue2, null, null, null, new aq4(zF, arrayList2, ye0Var, list, ls4Var), 240);
    }

    public static void e(ye0 ye0Var, bf1 bf1Var, bf1 bf1Var2, String str) {
        xv1.f(ye0Var, "activity");
        HashMap map = eq4.a;
        String string = ye0Var.getString(R.string.parental_new_pin);
        xv1.e(string, "getString(...)");
        eq4.a(ye0Var, string, str, bf1Var, new bq4(ye0Var, bf1Var, bf1Var2, 0));
    }

    public static void i(final zc zcVar, final bf1 bf1Var) {
        final l3 l3Var = l3.c0;
        if (Build.VERSION.SDK_INT < 26 || zcVar.getPackageManager().canRequestPackageInstalls()) {
            bf1Var.invoke();
            return;
        }
        final yh3 yh3Var = new yh3();
        final th3 th3Var = new th3();
        final th3 th3Var2 = new th3();
        final yh3 yh3Var2 = new yh3();
        z22 z22Var = new z22(zcVar, bf1Var, l3Var, th3Var, th3Var2, yh3Var2, yh3Var) { // from class: cv1
            public final /* synthetic */ th3 R;
            public final /* synthetic */ zc S;
            public final /* synthetic */ th3 T;
            public final /* synthetic */ yh3 U;
            public final /* synthetic */ u02 V;
            public final /* synthetic */ bf1 W;
            public final /* synthetic */ yh3 X;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.R = th3Var;
                this.T = th3Var2;
                this.U = yh3Var2;
                this.V = (u02) bf1Var;
                this.W = l3Var;
                this.X = yh3Var;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [bf1, u02] */
            @Override // defpackage.z22
            public final void d(d32 d32Var, q22 q22Var) {
                int i = fv1.a[q22Var.ordinal()];
                zc zcVar2 = this.S;
                th3 th3Var3 = this.T;
                yh3 yh3Var3 = this.U;
                if (i != 1) {
                    if (i != 2) {
                        return;
                    }
                    th3Var3.R = true;
                    f32 f32Var = zcVar2.R;
                    Object obj = yh3Var3.R;
                    if (obj != null) {
                        f32Var.f((z22) obj);
                        return;
                    } else {
                        xv1.q("observer");
                        throw null;
                    }
                }
                th3 th3Var4 = this.R;
                if (th3Var4.R) {
                    th3Var4.R = false;
                    int i2 = Build.VERSION.SDK_INT;
                    ?? r1 = this.V;
                    bf1 bf1Var2 = this.W;
                    yh3 yh3Var4 = this.X;
                    if (i2 < 26 || zcVar2.getPackageManager().canRequestPackageInstalls()) {
                        oi1.j(th3Var3, zcVar2, yh3Var3, r1, bf1Var2, yh3Var4, true);
                    } else {
                        oi1.k(zcVar2, r1, bf1Var2, th3Var3, th3Var4, yh3Var4, yh3Var3);
                    }
                }
            }
        };
        yh3Var2.R = z22Var;
        zcVar.R.a(z22Var);
        k(zcVar, bf1Var, l3Var, th3Var2, th3Var, yh3Var, yh3Var2);
    }

    public static final void j(th3 th3Var, zc zcVar, yh3 yh3Var, bf1 bf1Var, bf1 bf1Var2, yh3 yh3Var2, boolean z) {
        if (th3Var.R) {
            return;
        }
        th3Var.R = true;
        f32 f32Var = zcVar.R;
        Object obj = yh3Var.R;
        if (obj == null) {
            xv1.q("observer");
            throw null;
        }
        f32Var.f((z22) obj);
        try {
            k9 k9Var = (k9) yh3Var2.R;
            if (k9Var != null) {
                k9Var.dismiss();
            }
        } catch (Throwable th) {
            o56.a(th);
        }
        if (z) {
            bf1Var.invoke();
        } else {
            bf1Var2.invoke();
        }
    }

    public static final void k(final zc zcVar, final bf1 bf1Var, final bf1 bf1Var2, final th3 th3Var, th3 th3Var2, final yh3 yh3Var, final yh3 yh3Var2) {
        int i;
        Window window;
        View decorView;
        if (th3Var.R || zcVar.isFinishing() || zcVar.isDestroyed()) {
            return;
        }
        j9 j9Var = new j9(zcVar);
        j9Var.l(R.string.update_permission_title);
        if (c96.a(zcVar)) {
            i = R.string.update_permission_msg_firetv;
        } else {
            i = c96.c(zcVar) ? R.string.update_permission_msg_tv : R.string.update_permission_msg_phone;
        }
        j9Var.c(i);
        k9 k9VarCreate = j9Var.setPositiveButton(R.string.update_permission_open, null).setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener(zcVar, yh3Var2, bf1Var, bf1Var2, yh3Var) { // from class: dv1
            public final /* synthetic */ zc S;
            public final /* synthetic */ yh3 T;
            public final /* synthetic */ u02 U;
            public final /* synthetic */ bf1 V;
            public final /* synthetic */ yh3 W;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.U = (u02) bf1Var;
                this.V = bf1Var2;
                this.W = yh3Var;
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [bf1, u02] */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                oi1.j(this.R, this.S, this.T, this.U, this.V, this.W, false);
            }
        }).a(false).create();
        xv1.e(k9VarCreate, "create(...)");
        k9VarCreate.setOnShowListener(new q01(k9VarCreate, zcVar, th3Var2));
        yh3Var.R = k9VarCreate;
        k9VarCreate.show();
        int i2 = gv0.a;
        gv0.m(k9VarCreate);
        if (!c96.c(zcVar) || (window = k9VarCreate.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.post(new mz0(decorView, k9VarCreate, 6));
    }

    public static void l(ye0 ye0Var, bf1 bf1Var, xb3 xb3Var) {
        ic3 ic3Var = ic3.a;
        if (!ic3.j(ye0Var, xb3Var) || SystemClock.elapsedRealtime() < s26.a) {
            p(ye0Var, null, new m3(ye0Var, bf1Var, xb3Var), 4);
            return;
        }
        String string = ye0Var.getString(R.string.profile_locked_why, xb3Var.b);
        xv1.e(string, "getString(...)");
        HashMap map = eq4.a;
        String string2 = ye0Var.getString(R.string.parental_enter_pin);
        xv1.e(string2, "getString(...)");
        eq4.a(ye0Var, string2, string, null, new fp(ye0Var, bf1Var, xb3Var));
    }

    public static int n(int i) {
        if (i == 20) {
            return 63750;
        }
        if (i == 30) {
            return 2250000;
        }
        switch (i) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }

    public static void o(ye0 ye0Var, bf1 bf1Var, boolean z, bf1 bf1Var2) {
        boolean zC;
        xv1.f(ye0Var, "activity");
        if (z) {
            zC = s26.c(ye0Var);
        } else {
            ic3 ic3Var = ic3.a;
            zC = ic3.b(ye0Var) >= 0 && SystemClock.elapsedRealtime() >= s26.a;
        }
        if (!zC) {
            bf1Var2.invoke();
            return;
        }
        List list = ix2.a;
        if (!ix2.f(ye0Var)) {
            e(ye0Var, bf1Var, new bk1(bf1Var2, 5), ye0Var.getString(R.string.profile_needs_pin));
            return;
        }
        ic3 ic3Var2 = ic3.a;
        String string = ic3.b(ye0Var) >= 0 ? ye0Var.getString(R.string.profile_lock_why) : null;
        HashMap map = eq4.a;
        String string2 = ye0Var.getString(R.string.parental_enter_pin);
        xv1.e(string2, "getString(...)");
        eq4.a(ye0Var, string2, string, bf1Var, new bq4(ye0Var, bf1Var2, bf1Var, 1));
    }

    public static /* synthetic */ void p(ye0 ye0Var, bf1 bf1Var, bf1 bf1Var2, int i) {
        if ((i & 2) != 0) {
            bf1Var = null;
        }
        o(ye0Var, bf1Var, (i & 4) == 0, bf1Var2);
    }

    public static boolean q(Context context, String str, String str2, bf1 bf1Var) {
        xv1.f(context, "context");
        xv1.f(str, "title");
        xv1.f(str2, "url");
        if (!c96.c(context) || !(pa.c(context) instanceof ye0)) {
            return false;
        }
        D(context, str, str2, bf1Var);
        return true;
    }

    public static void r(TvMyListActivity tvMyListActivity, int i, bf1 bf1Var) {
        bw4 bw4VarE = cw4.e(tvMyListActivity, i);
        if (bw4VarE == null) {
            return;
        }
        List listV = jc0.v(tvMyListActivity.getString(bw4VarE.c ? R.string.lists_hide_from_home : R.string.lists_show_on_home), tvMyListActivity.getString(R.string.lists_rename), tvMyListActivity.getString(R.string.lists_delete));
        String string = tvMyListActivity.getString(R.string.lists_settings_fmt, bw4VarE.b);
        xv1.e(string, "getString(...)");
        v01.A(tvMyListActivity, string, listV, -1, null, jc0.v(Integer.valueOf(R.drawable.ic_home), Integer.valueOf(R.drawable.ic_edit), Integer.valueOf(R.drawable.ic_trash)), null, new cp4(tvMyListActivity, i, bw4VarE, bf1Var), 176);
    }

    public static void s(ye0 ye0Var, mo2 mo2Var, bk1 bk1Var) {
        List<bw4> listA = cw4.a(ye0Var);
        ArrayList arrayList = new ArrayList(kc0.B(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(((bw4) it.next()).b);
        }
        String string = ye0Var.getString(R.string.lists_new);
        xv1.e(string, "getString(...)");
        ArrayList arrayListJ0 = ic0.j0(arrayList, string);
        ArrayList arrayList2 = new ArrayList(kc0.B(listA, 10));
        for (bw4 bw4Var : listA) {
            CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
            arrayList2.add(Integer.valueOf(cw4.b(ye0Var, bw4Var.a, mo2Var.a, mo2Var.b) ? R.drawable.ic_check : R.drawable.ic_user_list));
        }
        ArrayList arrayListJ1 = ic0.j0(arrayList2, Integer.valueOf(R.drawable.ic_plus));
        String string2 = ye0Var.getString(R.string.lists_add_to);
        xv1.e(string2, "getString(...)");
        v01.A(ye0Var, string2, arrayListJ0, -1, null, arrayListJ1, null, new tp(listA, ye0Var, mo2Var, bk1Var, 4), 176);
    }

    public static FrameLayout t(Activity activity, String str) {
        xv1.f(str, "url");
        float f = activity.getResources().getDisplayMetrics().density;
        Bitmap bitmapL = o26.l((int) (200 * f), str);
        if (bitmapL == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(activity);
        imageView.setImageBitmap(bitmapL);
        imageView.setBackgroundResource(R.drawable.tv_qr_card_bg);
        int i = (int) (10 * f);
        imageView.setPadding(i, i, i, i);
        imageView.setImportantForAccessibility(2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 1);
        layoutParams.topMargin = (int) (12 * f);
        frameLayout.addView(imageView, layoutParams);
        return frameLayout;
    }

    public static void v(ye0 ye0Var, String str, String str2, List list, String str3, boolean z, df1 df1Var) {
        xv1.f(ye0Var, "activity");
        float f = ye0Var.getResources().getDisplayMetrics().density;
        ArrayList arrayList = new ArrayList(list.size());
        LinearLayout linearLayout = new LinearLayout(ye0Var);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        int i = 0;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                jc0.A();
                throw null;
            }
            yn4 yn4Var = (yn4) obj;
            EditText editText = new EditText(ye0Var);
            String str4 = yn4Var.a;
            String str5 = yn4Var.c;
            editText.setHint(str4);
            editText.setSingleLine();
            if (str5.length() > 0) {
                editText.setText(str5);
                editText.setSelection(str5.length());
            }
            editText.setInputType(yn4Var.b ? 129 : 1);
            editText.setTypeface(Typeface.DEFAULT);
            editText.setBackground(gj0.b(ye0Var, R.drawable.tv_field_bg));
            editText.setTextColor(hj0.a(ye0Var, R.color.tv_text_primary));
            editText.setHintTextColor(hj0.a(ye0Var, R.color.tv_text_muted));
            editText.setTextSize(18.0f);
            int i4 = (int) (18 * f);
            editText.setPadding(i4, i4, i4, i4);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            if (i2 > 0) {
                layoutParams.topMargin = (int) (12 * f);
            }
            editText.setLayoutParams(layoutParams);
            boolean z2 = xn4.a;
            xn4.f(editText, 12.0f);
            arrayList.add(editText);
            linearLayout.addView(editText);
            i2 = i3;
        }
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj2 = arrayList.get(i5);
            i5++;
            int i6 = i + 1;
            if (i < 0) {
                jc0.A();
                throw null;
            }
            EditText editText2 = (EditText) obj2;
            ru3 ru3Var = new ru3(i, arrayList);
            b33 b33Var = new b33(linearLayout, z);
            xv1.f(editText2, "field");
            editText2.setImeOptions((editText2.getImeOptions() & (-256)) | (ru3Var.invoke() != null ? 5 : 6));
            editText2.setOnFocusChangeListener(new vn4(editText2.getOnFocusChangeListener(), ru3Var, editText2));
            editText2.setOnEditorActionListener(new ap4(ru3Var, b33Var));
            i = i6;
        }
        df6.r(ye0Var, str, str2, linearLayout, str3, new s(df1Var, arrayList), ye0Var.getString(android.R.string.cancel), null, null, null, (View) ic0.V(arrayList), 1920);
    }

    public static void w(Activity activity, String str, final CharSequence charSequence, final df1 df1Var, CharSequence charSequence2, bf1 bf1Var, final df1 df1Var2) {
        final Activity activity2 = activity;
        xv1.f(activity2, "activity");
        final Dialog dialog = new Dialog(activity2);
        View viewInflate = activity2.getLayoutInflater().inflate(R.layout.dialog_pin_pad, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(Math.min((int) (340 * activity2.getResources().getDisplayMetrics().density), (int) (activity2.getResources().getDisplayMetrics().widthPixels * 0.88f)), -2);
            window.setGravity(17);
        }
        ((TextView) viewInflate.findViewById(R.id.pinTitle)).setText(str);
        if (charSequence2 != null && !c24.J(charSequence2)) {
            TextView textView = (TextView) viewInflate.findViewById(R.id.pinMessage);
            textView.setText(charSequence2);
            textView.setVisibility(0);
        }
        final th3 th3Var = new th3();
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.pinDots);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.pinError);
        GridLayout gridLayout = (GridLayout) viewInflate.findViewById(R.id.pinGrid);
        StringBuilder sb = new StringBuilder();
        th3 th3Var2 = new th3();
        float f = activity2.getResources().getDisplayMetrics().density;
        LinearLayout linearLayout2 = linearLayout;
        View view = viewInflate;
        TextView textView3 = textView2;
        StringBuilder sb2 = sb;
        th3 th3Var3 = th3Var2;
        int i = 1;
        while (i < 10) {
            String strValueOf = String.valueOf(i);
            float f2 = f;
            Dialog dialog2 = dialog;
            GridLayout gridLayout2 = gridLayout;
            th3 th3Var4 = th3Var;
            Activity activity3 = activity2;
            n63 n63Var = new n63(i, th3Var3, sb2, textView3, view, linearLayout2, df1Var, th3Var4, dialog2, df1Var2, charSequence, activity3);
            LinearLayout linearLayout3 = linearLayout2;
            int i2 = i;
            th3 th3Var5 = th3Var3;
            th3Var = th3Var4;
            dialog = dialog2;
            activity2 = activity3;
            gridLayout2.addView(z(activity2, f2, strValueOf, false, n63Var));
            int i3 = i2 + 1;
            linearLayout2 = linearLayout3;
            gridLayout = gridLayout2;
            view = view;
            textView3 = textView3;
            sb2 = sb2;
            th3Var3 = th3Var5;
            i = i3;
            f = f2;
        }
        float f3 = f;
        final th3 th3Var6 = th3Var3;
        final StringBuilder sb3 = sb2;
        final TextView textView4 = textView3;
        final View view2 = view;
        final LinearLayout linearLayout4 = linearLayout2;
        GridLayout gridLayout3 = gridLayout;
        View view3 = new View(activity2);
        GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
        int i4 = (int) (70 * f3);
        layoutParams.width = i4;
        layoutParams.height = i4;
        int i5 = (int) (11 * f3);
        int i6 = (int) (7 * f3);
        layoutParams.setMargins(i5, i6, i5, i6);
        view3.setLayoutParams(layoutParams);
        gridLayout3.addView(view3);
        gridLayout3.addView(z(activity2, f3, "0", false, new ty2(th3Var6, sb3, textView4, view2, linearLayout4, df1Var, th3Var, dialog, df1Var2, charSequence, activity2)));
        TextView textViewZ = z(activity2, f3, "⌫", true, new m3(th3Var6, sb3, linearLayout4, 8));
        textViewZ.setOnLongClickListener(new hl1(th3Var6, sb3, linearLayout4, 1));
        gridLayout3.addView(textViewZ);
        view2.findViewById(R.id.pinCancel).setOnClickListener(new z2(dialog, 5));
        if (bf1Var != null) {
            dialog.setOnDismissListener(new r01(th3Var, bf1Var, 1));
        }
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener(sb3, textView4, view2, linearLayout4, df1Var, th3Var, dialog, df1Var2, charSequence, activity2) { // from class: py2
            public final /* synthetic */ StringBuilder S;
            public final /* synthetic */ TextView T;
            public final /* synthetic */ View U;
            public final /* synthetic */ LinearLayout V;
            public final /* synthetic */ df1 W;
            public final /* synthetic */ th3 X;
            public final /* synthetic */ Dialog Y;
            public final /* synthetic */ u02 Z;
            public final /* synthetic */ CharSequence a0;
            public final /* synthetic */ Activity b0;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.Z = (u02) df1Var2;
                this.a0 = charSequence;
                this.b0 = activity2;
            }

            /* JADX WARN: Type inference failed for: r8v0, types: [df1, u02] */
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i7, KeyEvent keyEvent) {
                Activity activity4 = this.b0;
                xv1.f(activity4, "$activity");
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                th3 th3Var7 = this.R;
                StringBuilder sb4 = this.S;
                TextView textView5 = this.T;
                View view4 = this.U;
                LinearLayout linearLayout5 = this.V;
                df1 df1Var3 = this.W;
                th3 th3Var8 = this.X;
                Dialog dialog3 = this.Y;
                ?? r8 = this.Z;
                CharSequence charSequence3 = this.a0;
                if (7 <= i7 && i7 < 17) {
                    oi1.B(th3Var7, sb4, textView5, view4, linearLayout5, df1Var3, th3Var8, dialog3, r8, charSequence3, activity4, (char) (i7 + 41));
                    return true;
                }
                if (144 <= i7 && i7 < 154) {
                    oi1.B(th3Var7, sb4, textView5, view4, linearLayout5, df1Var3, th3Var8, dialog3, r8, charSequence3, activity4, (char) (i7 - 96));
                    return true;
                }
                if (i7 != 67) {
                    return false;
                }
                if (!th3Var7.R && sb4.length() != 0) {
                    sb4.setLength(sb4.length() - 1);
                    oi1.A(linearLayout5, sb4);
                }
                return true;
            }
        });
        A(linearLayout4, sb3);
        dialog.show();
        if (c96.c(activity)) {
            view2.post(new qy2(gridLayout3, 0));
        }
    }

    public static /* synthetic */ void x(ye0 ye0Var, String str, String str2, List list, String str3, df1 df1Var, int i) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        v(ye0Var, str, str2, list, str3, true, df1Var);
    }

    public static /* synthetic */ void y(Activity activity, String str, String str2, qu3 qu3Var, String str3, bf1 bf1Var, df1 df1Var, int i) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            qu3Var = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            bf1Var = null;
        }
        w(activity, str, str2, qu3Var, str3, bf1Var, df1Var);
    }

    public static final TextView z(Activity activity, float f, String str, boolean z, bf1 bf1Var) {
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setGravity(17);
        textView.setTextSize(z ? 22.0f : 26.0f);
        textView.setTextColor(hj0.a(activity, R.color.text_primary));
        textView.setBackgroundResource(z ? R.drawable.pin_key_ghost_bg : R.drawable.pin_key_bg);
        textView.setClickable(true);
        textView.setFocusable(true);
        textView.setOnClickListener(new yv(bf1Var, 3));
        GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
        int i = (int) (70 * f);
        layoutParams.width = i;
        layoutParams.height = i;
        int i2 = (int) (11 * f);
        int i3 = (int) (7 * f);
        layoutParams.setMargins(i2, i3, i2, i3);
        textView.setLayoutParams(layoutParams);
        if (c96.c(activity)) {
            xn4.b(textView, 35.0f, false, 8);
        }
        return textView;
    }

    public mh E(File file) {
        xv1.f(file, "file");
        int i = 1;
        try {
            Logger logger = wt2.a;
            return new mh(new FileOutputStream(file, false), new sb4(), i);
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            Logger logger2 = wt2.a;
            return new mh(new FileOutputStream(file, false), new sb4(), i);
        }
    }

    public boolean F(mc1 mc1Var) {
        String str = mc1Var.m;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return qu4.b;
    }

    @Override // defpackage.lj3
    public void accept(Object obj, Object obj2) {
        a72 a72Var = mi5.w;
        md5 md5Var = (md5) ((nj6) obj).getService();
        md5Var.D0(19, md5Var.A0());
        ((i94) obj2).b(Boolean.TRUE);
    }

    @Override // defpackage.vj4
    public Object apply(Object obj) {
        p46 p46Var = (p46) obj;
        try {
            int i = p46Var.i();
            byte[] bArr = new byte[i];
            hf6 hf6Var = new hf6(bArr, i);
            ci6 ci6VarA = xh6.c.a(p46.class);
            j85 j85Var = hf6Var.b;
            if (j85Var == null) {
                j85Var = new j85(hf6Var);
            }
            ci6VarA.g(p46Var, j85Var);
            if (i - hf6Var.e == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(cd2.p("Serializing ", p46Var.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
        }
    }

    @Override // defpackage.xj0
    public Object convert(Object obj) {
        switch (this.R) {
            case 2:
                return (hk3) obj;
            case 3:
                ((wl3) obj).close();
                return pu4.a;
            case 13:
                return Byte.valueOf(((wl3) obj).q());
            case 14:
                return Float.valueOf(((wl3) obj).q());
            default:
                return Short.valueOf(((wl3) obj).q());
        }
    }

    public w66 f(mc1 mc1Var) {
        String str = mc1Var.m;
        if (str != null) {
            int i = 1;
            int i2 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new tf(i2);
                case "application/x-icy":
                    return new ir1();
                case "application/id3":
                    return new nr1(null);
                case "application/x-emsg":
                    return new tf(i);
                case "application/x-scte35":
                    return new qy3();
            }
        }
        throw new IllegalArgumentException(t00.z("Attempted to create decoder for unsupported MIME type: ", str));
    }

    public void g(File file) throws IOException {
        xv1.f(file, "file");
        if (file.delete() || !file.exists()) {
            return;
        }
        throw new IOException("failed to delete " + file);
    }

    public void h(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("not a readable directory: " + file);
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                h(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete " + file2);
            }
        }
    }

    public boolean m(File file) {
        xv1.f(file, "file");
        return file.exists();
    }

    public String toString() {
        switch (this.R) {
            case 6:
                return "FileSystem.SYSTEM";
            default:
                return super.toString();
        }
    }

    public void u(File file, File file2) throws IOException {
        xv1.f(file, "from");
        xv1.f(file2, "to");
        g(file2);
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException("failed to rename " + file + " to " + file2);
    }
}
