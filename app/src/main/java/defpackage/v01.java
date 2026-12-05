package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.InputFilter;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.leanback.widget.VerticalGridView;
import com.google.android.material.button.MaterialButton;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.ScanQrActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class v01 implements xj0, fx3, lj3, vj4 {
    public static volatile String X = "";
    public static final v01 Z;
    public static final v01 a0;
    public static qw2 i0;
    public static boolean j0;
    public static boolean k0;
    public static volatile qw2 l0;
    public final /* synthetic */ int R;
    public static final v01 S = new v01(1);
    public static final v01 T = new v01(2);
    public static final v01 U = new v01(3);
    public static final v01 V = new v01(4);
    public static final v01 W = new v01(5);
    public static final v01 Y = new v01(6);
    public static final v01 b0 = new v01(8);
    public static final v01 c0 = new v01(9);
    public static final v01 d0 = new v01(10);
    public static final v01 e0 = new v01(11);
    public static final v01 f0 = new v01(13);
    public static final v01 g0 = new v01(14);
    public static final v01 h0 = new v01(15);
    public static final v01 m0 = new v01(21);
    public static final /* synthetic */ v01 n0 = new v01(22);
    public static final /* synthetic */ v01 o0 = new v01(23);
    public static final v01 p0 = new v01(24);
    public static final v01 q0 = new v01(25);
    public static final v01 r0 = new v01(26);
    public static final v01 s0 = new v01(27);
    public static final v01 t0 = new v01(28);
    public static final v01 u0 = new v01(29);

    static {
        int i = 7;
        Z = new v01(i);
        a0 = new v01(i);
    }

    public /* synthetic */ v01(int i) {
        this.R = i;
    }

    public static void A(ye0 ye0Var, String str, List list, int i, ArrayList arrayList, List list2, String str2, df1 df1Var, int i2) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        int i3 = 0;
        int i4 = 1;
        boolean z = (i2 & 16) != 0 && list.size() >= 12;
        ArrayList arrayList2 = (i2 & 32) != 0 ? null : arrayList;
        List list3 = (i2 & 64) != 0 ? null : list2;
        String str3 = (i2 & 128) == 0 ? str2 : null;
        xv1.f(ye0Var, "activity");
        xv1.f(str, "title");
        if (list.isEmpty() || (viewGroup = (ViewGroup) ye0Var.findViewById(R.id.content)) == null) {
            return;
        }
        View currentFocus = ye0Var.getCurrentFocus();
        if (currentFocus == null) {
            WeakHashMap weakHashMap = cm4.a;
            currentFocus = cm4.a(ye0Var);
        }
        View viewInflate = LayoutInflater.from(ye0Var).inflate(org.clipbox.player.R.layout.tv_chooser, viewGroup, false);
        xv1.c(viewInflate);
        if (ye0Var instanceof PlayerActivity) {
            la6.b(hj0.a(ye0Var, org.clipbox.player.R.color.tv_dialog_surface), viewInflate);
        }
        ((TextView) viewInflate.findViewById(org.clipbox.player.R.id.tvChooserTitle)).setText(str);
        if (str3 != null && !c24.J(str3)) {
            TextView textView = (TextView) viewInflate.findViewById(org.clipbox.player.R.id.tvChooserSubtitle);
            textView.setText(str3);
            textView.setVisibility(0);
        }
        VerticalGridView verticalGridView = (VerticalGridView) viewInflate.findViewById(org.clipbox.player.R.id.tvChooserList);
        vm4 vm4Var = new vm4(viewGroup, viewInflate, currentFocus, i3);
        hu2 hu2VarI = ye0Var.i();
        hu2VarI.getClass();
        hu2VarI.b(vm4Var);
        long jUptimeMillis = SystemClock.uptimeMillis();
        yh3 yh3Var = new yh3();
        List listW0 = ic0.w0(jc0.t(list));
        yh3Var.R = listW0;
        View view = currentFocus;
        yh3 yh3Var2 = yh3Var;
        y(yh3Var2, verticalGridView, i, arrayList2, list3, list, jUptimeMillis, viewGroup, viewInflate, vm4Var, view, df1Var, listW0);
        EditText editText = (EditText) viewInflate.findViewById(org.clipbox.player.R.id.tvChooserSearch);
        if (z) {
            editText.setVisibility(0);
            boolean z2 = xn4.a;
            xn4.f(editText, 12.0f);
            um4 um4Var = new um4(list, yh3Var2, verticalGridView, i, arrayList2, list3, jUptimeMillis, viewGroup, viewInflate, vm4Var, view, df1Var);
            yh3Var2 = yh3Var2;
            verticalGridView = verticalGridView;
            viewGroup2 = viewGroup;
            editText.addTextChangedListener(um4Var);
            editText.setOnEditorActionListener(new y2(verticalGridView, 7));
            verticalGridView.setOnKeyInterceptListener(new p00(verticalGridView, editText, 29));
        } else {
            viewGroup2 = viewGroup;
        }
        verticalGridView.setWindowAlignment(3);
        verticalGridView.setWindowAlignmentOffsetPercent(40.0f);
        verticalGridView.setItemAlignmentOffsetPercent(0.0f);
        verticalGridView.setFocusable(false);
        verticalGridView.setDescendantFocusability(262144);
        viewGroup2.addView(viewInflate);
        int size = ((List) yh3Var2.R).size();
        if (size > 0) {
            verticalGridView.post(new u53(verticalGridView, size, i4));
        }
        ha6.i(viewGroup2, viewInflate);
        int iIndexOf = ((List) yh3Var2.R).indexOf(Integer.valueOf(i));
        int size2 = ((List) yh3Var2.R).size() - 1;
        if (size2 < 0) {
            size2 = 0;
        }
        int iD = q46.d(iIndexOf, 0, size2);
        verticalGridView.setSelectedPosition(iD);
        oa6.c(viewInflate, new g53(viewInflate, viewGroup2, verticalGridView, iD, 2));
    }

    public static final void C(ProgressBar progressBar, th3 th3Var, float f, MaterialButton materialButton, Activity activity) {
        progressBar.setVisibility((th3Var.R || f > 0.0f) ? 0 : 8);
        progressBar.setProgress(th3Var.R ? 1000 : (int) (f * 1000));
        materialButton.setText(th3Var.R ? org.clipbox.player.R.string.episode_mark_unwatched : org.clipbox.player.R.string.episode_mark_watched);
        materialButton.setIconResource(th3Var.R ? org.clipbox.player.R.drawable.ic_episode_watched : org.clipbox.player.R.drawable.ic_episode_unwatched);
        materialButton.setIconTint(th3Var.R ? null : ColorStateList.valueOf(hj0.a(activity, org.clipbox.player.R.color.text_secondary)));
    }

    public static void D(zc zcVar) {
        WeakReference weakReference;
        xv1.f(zcVar, "activity");
        nj3 nj3VarD = mj3.d(zcVar);
        String str = nj3VarD.k;
        if (c24.J(str)) {
            return;
        }
        SharedPreferences sharedPreferences = zcVar.getSharedPreferences("clipbox_alert_prefs", 0);
        if (xv1.a(sharedPreferences.getString("last_alert_shown", ""), str)) {
            return;
        }
        qj0 qj0Var = null;
        if (xv1.a(sharedPreferences.getString("alert_dismissed_fp", null), String.valueOf(yg.w(62, new String[]{nj3VarD.l, str, nj3VarD.q, nj3VarD.s}).hashCode()))) {
            return;
        }
        qw2 qw2Var = i0;
        if (xv1.a(qw2Var != null ? (String) qw2Var.R : null, str)) {
            qw2 qw2Var2 = i0;
            if (((qw2Var2 == null || (weakReference = (WeakReference) qw2Var2.S) == null) ? null : (zc) weakReference.get()) == zcVar) {
                return;
            }
        }
        i0 = new qw2(str, new WeakReference(zcVar));
        l46.c(pi5.a(zcVar), null, new ms3(nj3VarD, zcVar, new ns3(sharedPreferences, str, 0), qj0Var, 0), 3);
    }

    public static void E(zc zcVar, String str, bf1 bf1Var) {
        String string;
        xv1.f(bf1Var, "onDone");
        String strD = j93.a.d(zcVar);
        int i = 0;
        if (strD == null || c24.J(strD)) {
            if (str != null) {
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                while (i < length) {
                    char cCharAt = str.charAt(i);
                    if (Character.isLetterOrDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                    i++;
                }
                String string2 = sb.toString();
                xv1.e(string2, "toString(...)");
                String str2 = string2.length() >= 6 ? string2 : null;
                if (str2 != null) {
                    l0 = new qw2(str2, Long.valueOf(System.currentTimeMillis()));
                }
            }
            df6.o(zcVar, org.clipbox.player.R.string.pair_phone_sign_in_first, true);
            zcVar.startActivity(new Intent(zcVar, (Class<?>) AccountActivity.class));
            bf1Var.invoke();
            return;
        }
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            xv1.e(upperCase, "toUpperCase(...)");
            StringBuilder sb2 = new StringBuilder();
            int length2 = upperCase.length();
            while (i < length2) {
                char cCharAt2 = upperCase.charAt(i);
                if (Character.isLetterOrDigit(cCharAt2)) {
                    sb2.append(cCharAt2);
                }
                i++;
            }
            string = sb2.toString();
            xv1.e(string, "toString(...)");
        } else {
            string = null;
        }
        if (string == null) {
            string = "";
        }
        String str3 = string;
        if (str3.length() >= 6) {
            l46.c(pi5.a(zcVar), null, new q3(strD, str3, zcVar, bf1Var, (qj0) null, 24), 3);
        } else {
            f(zcVar, strD, bf1Var);
        }
    }

    public static final void a(bf1 bf1Var, xb3 xb3Var, Activity activity) {
        if (xb3Var.a()) {
            List list = ix2.a;
            if (!ix2.f(activity)) {
                h(null, new bk1(bf1Var, 1), activity, activity.getString(org.clipbox.player.R.string.profile_needs_pin));
                return;
            }
        }
        bf1Var.invoke();
    }

    public static final mo2 b(TmdbMovie tmdbMovie) {
        return new mo2(tmdbMovie.getId(), tmdbMovie.getMediaType(), tmdbMovie.getTitle(), tmdbMovie.getPosterPath(), tmdbMovie.getBackdropPath(), tmdbMovie.getYear(), tmdbMovie.getVoteAverage());
    }

    public static final void c(zc zcVar, bf1 bf1Var) {
        if (zcVar.isFinishing() || zcVar.isDestroyed()) {
            return;
        }
        String string = zcVar.getString(org.clipbox.player.R.string.pair_phone_row);
        xv1.e(string, "getString(...)");
        String string2 = zcVar.getString(org.clipbox.player.R.string.pair_phone_not_found);
        String string3 = zcVar.getString(R.string.ok);
        xv1.e(string3, "getString(...)");
        Dialog dialogU = df6.u(zcVar, string, string2, null, string3, bf1Var, false, null, null, null, null, false, 4040);
        dialogU.setOnCancelListener(new um3(bf1Var, 3));
        dialogU.show();
    }

    public static final void d(ViewGroup viewGroup, View view, yt2 yt2Var, View view2) {
        yt2Var.b();
        ha6.e(view);
        oa6.a(view, new tm4(0, view, viewGroup));
        if (view2 != null) {
            if (!view2.isAttachedToWindow() || !view2.isShown()) {
                view2 = null;
            }
            if (view2 != null) {
                view2.requestFocus();
            }
        }
    }

    public static final void e(zc zcVar, int i) {
        String string = zcVar.getString(i);
        xv1.e(string, "getString(...)");
        df6.n(zcVar, string, false);
    }

    public static void f(zc zcVar, String str, bf1 bf1Var) {
        Drawable drawableMutate;
        zc zcVar2 = zcVar;
        float f = zcVar2.getResources().getDisplayMetrics().density;
        EditText editText = new EditText(zcVar2);
        editText.setHint("ABC 123");
        editText.setInputType(528385);
        int i = 2;
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(8), new InputFilter.AllCaps()});
        editText.setGravity(17);
        editText.setTextSize(26.0f);
        editText.setLetterSpacing(0.12f);
        editText.setTypeface(Typeface.MONOSPACE);
        editText.setTextColor(zcVar2.getColor(org.clipbox.player.R.color.text_primary));
        editText.setHintTextColor(zcVar2.getColor(org.clipbox.player.R.color.text_tertiary));
        yh3 yh3Var = new yh3();
        LinearLayout linearLayout = new LinearLayout(zcVar2);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, (int) (4 * f), 0, 0);
        int i2 = ScanQrActivity.E0;
        if (zcVar2.getPackageManager().hasSystemFeature("android.hardware.camera.any") && !c96.c(zcVar2)) {
            TextView textView = new TextView(zcVar2);
            textView.setText(org.clipbox.player.R.string.pair_scan_button);
            textView.setTextColor(zcVar2.getColor(org.clipbox.player.R.color.text_primary));
            textView.setTextSize(15.0f);
            textView.setTypeface(Typeface.create("sans-serif-medium", 0));
            textView.setGravity(17);
            Drawable drawable = zcVar2.getDrawable(org.clipbox.player.R.drawable.ic_qr_scan);
            if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
                drawableMutate = null;
            } else {
                drawableMutate.setTint(zcVar2.getColor(org.clipbox.player.R.color.text_primary));
                int i3 = (int) (22 * f);
                drawableMutate.setBounds(0, 0, i3, i3);
            }
            textView.setCompoundDrawablesRelative(drawableMutate, null, null, null);
            textView.setCompoundDrawablePadding((int) (10 * f));
            textView.setBackgroundResource(org.clipbox.player.R.drawable.search_box_bg);
            textView.setForeground(zcVar2.getDrawable(org.clipbox.player.R.drawable.ripple_rounded_10));
            int i4 = (int) (14 * f);
            textView.setPadding(i4, i4, i4, i4);
            textView.setClickable(true);
            textView.setFocusable(true);
            zcVar2 = zcVar;
            textView.setOnClickListener(new m60(yh3Var, zcVar, str, bf1Var, 7));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = i4;
            linearLayout.addView(textView, layoutParams);
        }
        linearLayout.addView(editText, new LinearLayout.LayoutParams(-1, -2));
        String string = zcVar2.getString(org.clipbox.player.R.string.pair_phone_enter_title);
        xv1.e(string, "getString(...)");
        String string2 = zcVar2.getString(org.clipbox.player.R.string.account_sign_in);
        xv1.e(string2, "getString(...)");
        zc zcVar3 = zcVar2;
        Dialog dialogU = df6.u(zcVar3, string, null, linearLayout, string2, new s3(editText, yh3Var, zcVar3, str, bf1Var), false, zcVar3.getString(R.string.cancel), bf1Var, null, null, false, 3588);
        dialogU.setOnCancelListener(new um3(bf1Var, i));
        dialogU.show();
        yh3Var.R = dialogU;
        editText.requestFocus();
        Window window = ((Dialog) yh3Var.R).getWindow();
        if (window != null) {
            window.setSoftInputMode(4);
        }
    }

    public static void h(bf1 bf1Var, bf1 bf1Var2, Activity activity, String str) {
        xv1.f(activity, "activity");
        String string = activity.getString(org.clipbox.player.R.string.parental_new_pin);
        xv1.e(string, "getString(...)");
        oi1.y(activity, string, null, null, str, bf1Var, new fp(activity, bf1Var, bf1Var2), 12);
    }

    public static void i(bf1 bf1Var, xb3 xb3Var, Activity activity) {
        ic3 ic3Var = ic3.a;
        if (!ic3.j(activity, xb3Var) || SystemClock.elapsedRealtime() < s26.a) {
            o(activity, null, new m3(bf1Var, xb3Var, activity), 4);
            return;
        }
        String string = activity.getString(org.clipbox.player.R.string.parental_enter_pin);
        xv1.e(string, "getString(...)");
        oi1.w(activity, string, activity.getString(org.clipbox.player.R.string.parental_pin_wrong), new nb3(activity, 0), activity.getString(org.clipbox.player.R.string.profile_locked_why, xb3Var.b), null, new fp(bf1Var, xb3Var, activity));
    }

    public static void j(zc zcVar) {
        if (j0) {
            t(zcVar);
            return;
        }
        j0 = true;
        nj3 nj3VarD = mj3.d(zcVar);
        String str = nj3VarD.o;
        if (!nj3VarD.m || c24.J(str)) {
            t(zcVar);
            return;
        }
        String strValueOf = String.valueOf(yg.w(62, new String[]{nj3VarD.n, str, nj3VarD.w, nj3VarD.y}).hashCode());
        j93 j93Var = j93.a;
        SharedPreferences sharedPreferencesV = j93.v(zcVar);
        qj0 qj0Var = null;
        if (xv1.a(sharedPreferencesV.getString("welcome_dismissed_fp", null), strValueOf)) {
            t(zcVar);
        } else {
            l46.c(pi5.a(zcVar), null, new ms3(nj3VarD, zcVar, new ns3(sharedPreferencesV, strValueOf, 1), qj0Var, 1), 3);
        }
    }

    public static void n(Activity activity, bf1 bf1Var, boolean z, bf1 bf1Var2) {
        boolean zC;
        xv1.f(activity, "activity");
        int i = 1;
        if (z) {
            zC = s26.c(activity);
        } else {
            ic3 ic3Var = ic3.a;
            zC = ic3.b(activity) >= 0 && SystemClock.elapsedRealtime() >= s26.a;
        }
        if (!zC) {
            bf1Var2.invoke();
            return;
        }
        List list = ix2.a;
        if (!ix2.f(activity)) {
            h(bf1Var, new bk1(bf1Var2, 2), activity, activity.getString(org.clipbox.player.R.string.profile_needs_pin));
            return;
        }
        String string = activity.getString(org.clipbox.player.R.string.parental_enter_pin);
        xv1.e(string, "getString(...)");
        String string2 = activity.getString(org.clipbox.player.R.string.parental_pin_wrong);
        nb3 nb3Var = new nb3(activity, i);
        ic3 ic3Var2 = ic3.a;
        oi1.w(activity, string, string2, nb3Var, ic3.b(activity) >= 0 ? activity.getString(org.clipbox.player.R.string.profile_lock_why) : null, bf1Var, new f62(bf1Var2));
    }

    public static /* synthetic */ void o(Activity activity, bf1 bf1Var, bf1 bf1Var2, int i) {
        if ((i & 2) != 0) {
            bf1Var = null;
        }
        n(activity, bf1Var, (i & 4) == 0, bf1Var2);
    }

    public static boolean q(String str) {
        if (str == null) {
            return false;
        }
        Pattern patternCompile = Pattern.compile("^\\[[A-Z]{2}] CineX-");
        xv1.e(patternCompile, "compile(...)");
        return patternCompile.matcher(str).find();
    }

    public static tz3 r(v01 v01Var, ImageView imageView, String str, int i, Bitmap bitmap, boolean z, int i2) {
        if ((i2 & 8) != 0) {
            bitmap = null;
        }
        if ((i2 & 16) != 0) {
            z = false;
        }
        boolean z2 = z;
        if (bitmap != null) {
            x(imageView, bitmap, z2);
        } else {
            imageView.setImageDrawable(null);
        }
        if (str == null) {
            return null;
        }
        x83 x83Var = x83.a;
        Bitmap bitmapB = x83.b(str);
        if (bitmapB != null) {
            x(imageView, bitmapB, z2);
            return null;
        }
        imageView.setTag(str);
        yr0 yr0Var = jw0.a;
        tz3 tz3VarC = l46.c(e86.a(r72.a), null, new o41(str, imageView, z2, i, (qj0) null), 3);
        imageView.addOnAttachStateChangeListener(new i6(tz3VarC, 4));
        return tz3VarC;
    }

    public static void s(zc zcVar) {
        int i;
        String strJ;
        Object objA;
        if (zcVar.isFinishing() || zcVar.isDestroyed()) {
            return;
        }
        SharedPreferences sharedPreferences = zcVar.getSharedPreferences("clipbox_prefs", 0);
        if (!sharedPreferences.getBoolean("lang_hint_settled", false) && (i = sharedPreferences.getInt("lang_hint_count", 0)) < 2) {
            if ((i > 0 && System.currentTimeMillis() - sharedPreferences.getLong("lang_hint_last_ms", 0L) < 1209600000) || df6.j(zcVar) == null || (strJ = df6.j(zcVar)) == null) {
                return;
            }
            String strC = g62.c(strJ);
            String strC2 = g62.c(g62.b(zcVar));
            Configuration configuration = new Configuration(zcVar.getResources().getConfiguration());
            configuration.setLocale(g62.e(strJ));
            try {
                objA = zcVar.createConfigurationContext(configuration);
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = zcVar;
            }
            Context context = (Context) objA;
            k9 k9VarM = new j9(zcVar).setTitle(context.getString(org.clipbox.player.R.string.lang_available_title, strC)).d(context.getString(org.clipbox.player.R.string.lang_available_body, strC2)).j(context.getString(org.clipbox.player.R.string.lang_available_switch, strC), new j60(zcVar, strJ, 13)).f(context.getString(org.clipbox.player.R.string.lang_available_keep, strC2), new c04(zcVar, 1)).a(true).m();
            int i2 = gv0.a;
            gv0.g(k9VarM);
            gv0.m(k9VarM);
            SharedPreferences sharedPreferences2 = zcVar.getSharedPreferences("clipbox_prefs", 0);
            sharedPreferences2.edit().putInt("lang_hint_count", sharedPreferences2.getInt("lang_hint_count", 0) + 1).putLong("lang_hint_last_ms", System.currentTimeMillis()).apply();
        }
    }

    public static void t(zc zcVar) {
        String strC;
        int iMin;
        Pattern patternCompile;
        StringBuilder sb;
        xj4 xj4VarM;
        Iterator it;
        boolean z;
        int i;
        String str;
        if (k0) {
            return;
        }
        int i2 = 1;
        k0 = true;
        j93 j93Var = j93.a;
        String str2 = "last_version_code";
        int i3 = 0;
        int i4 = j93.v(zcVar).getInt("last_version_code", 0);
        if (!j93.v(zcVar).getBoolean("first_launch_seen", false)) {
            j93.v(zcVar).edit().putBoolean("first_launch_seen", true).apply();
            j93.v(zcVar).edit().putInt("last_version_code", 1632).apply();
            return;
        }
        if (i4 >= 1632) {
            s(zcVar);
            return;
        }
        try {
            InputStream inputStreamOpen = zcVar.getAssets().open("changelog.md");
            xv1.e(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, u80.a), 8192);
            try {
                strC = x86.c(bufferedReader);
                bufferedReader.close();
                while (true) {
                    if (!it.hasNext()) {
                        str = str2;
                        break;
                    }
                    String str3 = (String) xj4VarM.b.invoke(it.next());
                    String string = c24.p0(str3).toString();
                    xv1.f(string, "input");
                    if (patternCompile.matcher(string).matches()) {
                        String strZ = c24.z(i2, string);
                        char[] cArr = new char[i2];
                        cArr[0] = '.';
                        List listZ = c24.Z(strZ, cArr, 6);
                        if (listZ.size() == 3) {
                            listZ = ic0.j0(listZ, "0");
                        }
                        Long l = j24.l(ic0.a0(listZ, "", null, null, null, 62));
                        str = str2;
                        if ((l != null ? l.longValue() : -1L) <= iMin) {
                            break;
                        }
                        i++;
                        if (sb.length() > 0) {
                            sb.append("\n");
                        }
                        sb.append(string);
                        sb.append("\n");
                        str2 = str;
                        i2 = 1;
                        z = true;
                    } else {
                        String str4 = str2;
                        if (z && string.length() > 0 && !k24.u(string, "#", false)) {
                            sb.append(str3);
                            sb.append("\n");
                        }
                        str2 = str4;
                        i2 = 1;
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable unused) {
            strC = "";
        }
        iMin = i4 > 0 ? Math.min(i4, 1630) : 1630;
        patternCompile = Pattern.compile("^v\\d+(\\.\\d+)+$");
        xv1.e(patternCompile, "compile(...)");
        sb = new StringBuilder();
        xj4VarM = c24.M(strC);
        it = xj4VarM.a.iterator();
        z = false;
        i = 0;
        String strU = null;
        if (i != 0) {
            if (i == 1) {
                String string2 = sb.toString();
                xv1.e(string2, "toString(...)");
                strU = c24.p0(as3.j(as3.d(c24.M(string2), 1), "\n", null, 62)).toString();
            } else {
                String string3 = sb.toString();
                xv1.e(string3, "toString(...)");
                strU = c24.p0(string3).toString();
            }
        }
        if (strU == null && (strU = u(strC)) == null) {
            String string4 = zcVar.getString(org.clipbox.player.R.string.about_changelog_body);
            xv1.e(string4, "getString(...)");
            strU = u(string4);
            if (strU == null) {
                strU = "• Stability and performance improvements.";
            }
        }
        boolean zC = c96.c(zcVar);
        j9 title = new j9(zcVar).setTitle(zcVar.getString(org.clipbox.player.R.string.about_changelog_title) + " (v1.6.3.2)");
        if (zC) {
            title.d(strU);
        } else {
            int i5 = gv0.a;
            title.setView(gv0.f(zcVar, strU));
        }
        k9 k9VarM = title.setPositiveButton(org.clipbox.player.R.string.dismiss, new c04(zcVar, i3)).a(true).m();
        int i6 = gv0.a;
        gv0.g(k9VarM);
        gv0.o(k9VarM);
        j93 j93Var2 = j93.a;
        j93.v(zcVar).edit().putInt(str, 1632).apply();
    }

    public static String u(String str) {
        StringBuilder sb = new StringBuilder();
        xj4 xj4VarM = c24.M(str);
        Iterator it = xj4VarM.a.iterator();
        String str2 = null;
        boolean z = false;
        while (it.hasNext()) {
            String str3 = (String) xj4VarM.b.invoke(it.next());
            if (z) {
                break;
            }
            String string = c24.p0(str3).toString();
            if (k24.u(string, "v", false)) {
                if (str2 == null) {
                    str2 = string;
                } else {
                    z = true;
                }
            } else if (str2 != null && string.length() > 0 && !k24.u(string, "#", false)) {
                sb.append(str3);
                sb.append("\n");
            }
        }
        if (str2 == null || sb.length() <= 0) {
            return null;
        }
        String string2 = sb.toString();
        xv1.e(string2, "toString(...)");
        return c24.p0(string2).toString();
    }

    public static void v(Context context, List list) {
        xv1.f(list, "eps");
        if (o86.a) {
            return;
        }
        int i = (int) (112 * context.getResources().getDisplayMetrics().density);
        yr0 yr0Var = jw0.a;
        l46.c(e86.a(r72.a), null, new s60(i, (qj0) null, list), 3);
    }

    public static void w(zc zcVar, TmdbMovie tmdbMovie, boolean z, bf1 bf1Var, ko4 ko4Var, List list, bf1 bf1Var2) {
        xv1.f(tmdbMovie, "movie");
        xv1.f(list, "extra");
        String mediaType = tmdbMovie.getMediaType();
        oo2 oo2Var = oo2.a;
        boolean zD = oo2.d(zcVar, tmdbMovie.getId(), mediaType);
        f91 f91Var = f91.a;
        boolean zB = f91.b(zcVar, tmdbMovie.getId(), mediaType);
        int i = 0;
        int i2 = 1;
        boolean z2 = z && d24.b(zcVar, tmdbMovie.getId(), mediaType);
        ArrayList arrayList = new ArrayList();
        oc0.F(list, arrayList);
        String string = zcVar.getString(zD ? org.clipbox.player.R.string.remove_from_my_list : org.clipbox.player.R.string.save_to_my_list);
        xv1.e(string, "getString(...)");
        arrayList.add(new sp4(zD ? org.clipbox.player.R.drawable.ic_check : org.clipbox.player.R.drawable.ic_plus, new tp4(zcVar, tmdbMovie, i), string));
        String string2 = zcVar.getString(zB ? org.clipbox.player.R.string.remove_from_favourites : org.clipbox.player.R.string.add_to_favourites);
        xv1.e(string2, "getString(...)");
        arrayList.add(new sp4(zB ? org.clipbox.player.R.drawable.ic_star : org.clipbox.player.R.drawable.ic_star_outline, new tp4(zcVar, tmdbMovie, i2), string2));
        String string3 = zcVar.getString(org.clipbox.player.R.string.lists_add_to);
        xv1.e(string3, "getString(...)");
        arrayList.add(new sp4(org.clipbox.player.R.drawable.ic_playlist_add, new m3(zcVar, tmdbMovie, bf1Var2), string3));
        String string4 = zcVar.getString(org.clipbox.player.R.string.share);
        xv1.e(string4, "getString(...)");
        arrayList.add(new sp4(org.clipbox.player.R.drawable.ic_share, new up4(mediaType, zcVar, tmdbMovie), string4));
        if (z2) {
            String string5 = zcVar.getString(org.clipbox.player.R.string.tv_remove_from_continue);
            xv1.e(string5, "getString(...)");
            arrayList.add(new sp4(org.clipbox.player.R.drawable.ic_trash, new up4(zcVar, tmdbMovie, mediaType), string5));
        }
        if (bf1Var != null) {
            String string6 = zcVar.getString(org.clipbox.player.R.string.tv_remove_from_history);
            xv1.e(string6, "getString(...)");
            arrayList.add(new sp4(org.clipbox.player.R.drawable.ic_trash, new hv0(bf1Var, 4), string6));
        }
        if (ko4Var != null) {
            String string7 = zcVar.getString(org.clipbox.player.R.string.tv_select_more);
            xv1.e(string7, "getString(...)");
            arrayList.add(new sp4(org.clipbox.player.R.drawable.ic_select_all, new hv0(ko4Var, 5), string7));
        }
        String title = tmdbMovie.getTitle();
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            arrayList2.add(((sp4) obj).a);
        }
        ArrayList arrayList3 = new ArrayList(kc0.B(arrayList, 10));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList3.add(Integer.valueOf(((sp4) obj2).b));
        }
        A(zcVar, title, arrayList2, -1, null, arrayList3, null, new z5(arrayList, bf1Var2), 176);
    }

    public static void x(ImageView imageView, Bitmap bitmap, boolean z) {
        if (!z) {
            imageView.setImageBitmap(bitmap);
            return;
        }
        ao4 ao4Var = ao4.a;
        Bitmap bitmapK = ao4.k(bitmap, 96, 9);
        if (bitmapK == null) {
            imageView.setImageBitmap(bitmap);
            return;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(imageView.getResources(), bitmapK);
        bitmapDrawable.setFilterBitmap(true);
        imageView.setImageDrawable(bitmapDrawable);
    }

    public static final void y(yh3 yh3Var, VerticalGridView verticalGridView, int i, List list, List list2, List list3, long j, ViewGroup viewGroup, View view, vm4 vm4Var, View view2, df1 df1Var, List list4) {
        ArrayList arrayList;
        yh3Var.R = list4;
        ArrayList arrayList2 = new ArrayList(kc0.B(list4, 10));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) list3.get(((Number) it.next()).intValue()));
        }
        int iIndexOf = list4.indexOf(Integer.valueOf(i));
        ArrayList arrayList3 = null;
        if (list != null) {
            ArrayList arrayList4 = new ArrayList(kc0.B(list4, 10));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList4.add((Drawable) ic0.W(((Number) it2.next()).intValue(), list));
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        if (list2 != null) {
            arrayList3 = new ArrayList(kc0.B(list4, 10));
            Iterator it3 = list4.iterator();
            while (it3.hasNext()) {
                Integer num = (Integer) ic0.W(((Number) it3.next()).intValue(), list2);
                arrayList3.add(Integer.valueOf(num != null ? num.intValue() : 0));
            }
        }
        verticalGridView.setAdapter(new sm4(arrayList2, iIndexOf, arrayList, arrayList3, new wm4(j, viewGroup, view, vm4Var, view2, df1Var, yh3Var)));
    }

    public static /* synthetic */ void z(zc zcVar, TmdbMovie tmdbMovie, boolean z, bf1 bf1Var, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        w(zcVar, tmdbMovie, z, null, null, j21.R, bf1Var);
    }

    public void B(Activity activity, TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode, int i, boolean z, float f, bf1 bf1Var, ku0 ku0Var, df1 df1Var) {
        xv1.f(tmdbApi$TmdbEpisode, "ep");
        Bitmap bitmapB = null;
        View viewInflate = activity.getLayoutInflater().inflate(org.clipbox.player.R.layout.dialog_episode, (ViewGroup) null);
        k9 k9VarCreate = new j9(activity).setView(viewInflate).create();
        xv1.e(k9VarCreate, "create(...)");
        Window window = k9VarCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(org.clipbox.player.R.id.epDlgStill);
        ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(org.clipbox.player.R.id.epDlgProgress);
        TextView textView = (TextView) viewInflate.findViewById(org.clipbox.player.R.id.epDlgTitle);
        TextView textView2 = (TextView) viewInflate.findViewById(org.clipbox.player.R.id.epDlgMeta);
        TextView textView3 = (TextView) viewInflate.findViewById(org.clipbox.player.R.id.epDlgOverview);
        MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(org.clipbox.player.R.id.epDlgPlay);
        MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(org.clipbox.player.R.id.epDlgWatched);
        textView.setText(tmdbApi$TmdbEpisode.getName());
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(activity.getString(org.clipbox.player.R.string.season_episode_fmt, Integer.valueOf(i), Integer.valueOf(tmdbApi$TmdbEpisode.getNumber())));
        String strPrettyDate = tmdbApi$TmdbEpisode.prettyDate();
        if (strPrettyDate != null) {
            arrayList.add(strPrettyDate);
        }
        if (tmdbApi$TmdbEpisode.getRuntime() > 0) {
            arrayList.add(activity.getString(org.clipbox.player.R.string.episode_runtime_fmt, Integer.valueOf(tmdbApi$TmdbEpisode.getRuntime())));
        }
        int i2 = 1;
        if (TmdbApi$TmdbEpisode.isUpcoming$default(tmdbApi$TmdbEpisode, null, 1, null)) {
            arrayList.add(activity.getString(org.clipbox.player.R.string.episode_upcoming));
        }
        textView2.setText(ic0.a0(arrayList, "  •  ", null, null, null, 62));
        String overview = tmdbApi$TmdbEpisode.getOverview();
        if (c24.J(overview)) {
            overview = activity.getString(org.clipbox.player.R.string.episode_no_overview);
            xv1.e(overview, "getString(...)");
        }
        textView3.setText(overview);
        th3 th3Var = new th3();
        th3Var.R = z;
        C(progressBar, th3Var, f, materialButton2, activity);
        materialButton.setText(org.clipbox.player.R.string.episode_play_this);
        materialButton.setOnClickListener(new v5(k9VarCreate, bf1Var));
        MaterialButton materialButton3 = (MaterialButton) viewInflate.findViewById(org.clipbox.player.R.id.epDlgSelect);
        if (ku0Var == null) {
            materialButton3.setVisibility(8);
        } else {
            materialButton3.setText(org.clipbox.player.R.string.episode_select_this);
            materialButton3.setOnClickListener(new tg0(k9VarCreate, ku0Var, i2));
        }
        if (df1Var == null) {
            materialButton2.setVisibility(8);
        } else {
            materialButton2.setOnClickListener(new vc0(th3Var, df1Var, progressBar, f, materialButton2, activity));
        }
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        int iMin = Math.min((int) (displayMetrics.widthPixels * 0.92f), (int) (560 * displayMetrics.density));
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.height = Math.min((iMin * 9) / 16, (int) (displayMetrics.heightPixels * 0.42f));
        imageView.setLayoutParams(layoutParams);
        String strStillUrl = tmdbApi$TmdbEpisode.stillUrl((int) (112 * displayMetrics.density));
        if (strStillUrl != null) {
            x83 x83Var = x83.a;
            bitmapB = x83.b(strStillUrl);
        }
        r(this, imageView, tmdbApi$TmdbEpisode.stillUrl(iMin), iMin, bitmapB, false, 16);
        viewInflate.setAlpha(0.0f);
        k9VarCreate.show();
        try {
            Window window2 = k9VarCreate.getWindow();
            if (window2 != null) {
                window2.setLayout(iMin, -2);
            }
        } catch (Throwable th) {
            o56.a(th);
        }
        wu2.a(viewInflate, new w5(6, viewInflate));
        gv0.n(k9VarCreate, viewInflate, false, 12);
    }

    @Override // defpackage.lj3
    public void accept(Object obj, Object obj2) {
        a72 a72Var = mi5.w;
        md5 md5Var = (md5) ((nj6) obj).getService();
        md5Var.D0(1, md5Var.A0());
        ((i94) obj2).b(null);
    }

    @Override // defpackage.vj4
    public Object apply(Object obj) {
        xa5 xa5Var = (xa5) obj;
        try {
            int iE = xa5Var.e();
            byte[] bArr = new byte[iE];
            ek5 ek5Var = new ek5(bArr, iE);
            mp5 mp5VarA = gp5.c.a(xa5.class);
            j85 j85Var = ek5Var.M;
            if (j85Var == null) {
                j85Var = new j85(ek5Var);
            }
            mp5VarA.e(xa5Var, j85Var);
            if (iE - ek5Var.P == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(cd2.p("Serializing ", xa5Var.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
        }
    }

    @Override // defpackage.xj0
    public Object convert(Object obj) {
        switch (this.R) {
            case 2:
                wl3 wl3Var = (wl3) obj;
                try {
                    hx hxVar = new hx();
                    wl3Var.n().N(hxVar);
                    return new lg3(wl3Var.k(), wl3Var.f(), hxVar, 1);
                } finally {
                    wl3Var.close();
                }
            case 3:
                return obj.toString();
            case 13:
                return Boolean.valueOf(((wl3) obj).q());
            case 14:
                return Double.valueOf(((wl3) obj).q());
            default:
                return Long.valueOf(((wl3) obj).q());
        }
    }

    public void g(m41 m41Var, TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode, boolean z, boolean z2, float f, bf1 bf1Var, bf1 bf1Var2, df1 df1Var) {
        ProgressBar progressBar = (ProgressBar) m41Var.i;
        TextView textView = (TextView) m41Var.h;
        TextView textView2 = (TextView) m41Var.g;
        ImageView imageView = (ImageView) m41Var.d;
        xv1.f(tmdbApi$TmdbEpisode, "ep");
        View view = (View) m41Var.a;
        Context context = view.getContext();
        ((TextView) m41Var.e).setText(context.getString(org.clipbox.player.R.string.episode_number_short_fmt, Integer.valueOf(tmdbApi$TmdbEpisode.getNumber())));
        TextView textView3 = (TextView) m41Var.f;
        textView3.setText(tmdbApi$TmdbEpisode.getName());
        textView3.setTextColor(hj0.a(context, z ? org.clipbox.player.R.color.clipbox_red : org.clipbox.player.R.color.text_primary));
        ArrayList arrayList = new ArrayList(2);
        String strPrettyDate = tmdbApi$TmdbEpisode.prettyDate();
        if (strPrettyDate != null) {
            arrayList.add(strPrettyDate);
        }
        if (tmdbApi$TmdbEpisode.getRuntime() > 0) {
            arrayList.add(context.getString(org.clipbox.player.R.string.episode_runtime_fmt, Integer.valueOf(tmdbApi$TmdbEpisode.getRuntime())));
        }
        if (TmdbApi$TmdbEpisode.isUpcoming$default(tmdbApi$TmdbEpisode, null, 1, null)) {
            arrayList.add(context.getString(org.clipbox.player.R.string.episode_upcoming));
        }
        textView2.setText(ic0.a0(arrayList, "  •  ", null, null, null, 62));
        textView2.setVisibility(arrayList.isEmpty() ? 8 : 0);
        textView.setText(tmdbApi$TmdbEpisode.getOverview());
        textView.setVisibility(c24.J(tmdbApi$TmdbEpisode.getOverview()) ? 8 : 0);
        progressBar.setVisibility((z2 || f > 0.0f) ? 0 : 8);
        progressBar.setProgress(z2 ? 1000 : (int) (1000 * f));
        ((View) m41Var.b).setVisibility(z2 ? 0 : 8);
        n41 n41Var = new n41(context, tmdbApi$TmdbEpisode, bf1Var, bf1Var2, z2, df1Var);
        imageView.setVisibility(0);
        imageView.setOnClickListener(new i(n41Var, 8));
        if (view.getId() == -1) {
            view.setId(View.generateViewId());
        }
        view.setNextFocusRightId(imageView.getId());
        imageView.setNextFocusLeftId(view.getId());
        view.setOnLongClickListener(new l41(n41Var, 0));
        view.setLongClickable(true);
        tz3 tz3Var = (tz3) m41Var.j;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        m41Var.j = null;
        ImageView imageView2 = (ImageView) m41Var.c;
        int width = imageView2.getWidth();
        Integer numValueOf = Integer.valueOf(width);
        if (width <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : (int) (112 * imageView2.getResources().getDisplayMetrics().density);
        m41Var.j = r(this, (ImageView) m41Var.c, tmdbApi$TmdbEpisode.stillUrl(iIntValue), iIntValue, null, z2, 8);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ad, code lost:
    
        if (r14 == r2) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object k(android.content.Context r13, defpackage.sj0 r14) {
        /*
            r12 = this;
            java.lang.String r0 = "[crash]\n"
            boolean r1 = r14 instanceof defpackage.yk0
            if (r1 == 0) goto L15
            r1 = r14
            yk0 r1 = (defpackage.yk0) r1
            int r2 = r1.U
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.U = r2
            goto L1a
        L15:
            yk0 r1 = new yk0
            r1.<init>(r12, r14)
        L1a:
            java.lang.Object r14 = r1.S
            tk0 r2 = defpackage.tk0.R
            int r3 = r1.U
            r4 = 2
            r5 = 1
            java.lang.String r6 = "pending_trace"
            pu4 r7 = defpackage.pu4.a
            if (r3 == 0) goto L42
            if (r3 == r5) goto L3c
            if (r3 != r4) goto L34
            defpackage.o56.d(r14)     // Catch: java.lang.Throwable -> L31
            goto Lb0
        L31:
            r13 = move-exception
            goto Lb6
        L34:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3c:
            android.content.SharedPreferences r13 = r1.R
            defpackage.o56.d(r14)
            goto L64
        L42:
            defpackage.o56.d(r14)
            android.content.Context r13 = r13.getApplicationContext()
            java.lang.String r14 = "clipbox_crash"
            r3 = 0
            android.content.SharedPreferences r13 = r13.getSharedPreferences(r14, r3)
            boolean r14 = r13.contains(r6)
            if (r14 != 0) goto L57
            goto L93
        L57:
            r1.R = r13
            r1.U = r5
            r8 = 8000(0x1f40, double:3.9525E-320)
            java.lang.Object r14 = defpackage.x86.a(r8, r1)
            if (r14 != r2) goto L64
            goto Laf
        L64:
            r14 = 0
            java.lang.String r3 = r13.getString(r6, r14)
            if (r3 != 0) goto L6c
            goto L93
        L6c:
            java.lang.String r5 = "pending_at"
            r8 = 0
            long r10 = r13.getLong(r5, r8)
            android.content.SharedPreferences$Editor r13 = r13.edit()
            android.content.SharedPreferences$Editor r13 = r13.remove(r6)
            android.content.SharedPreferences$Editor r13 = r13.remove(r5)
            r13.apply()
            int r13 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r13 <= 0) goto L94
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r10
            r8 = 604800000(0x240c8400, double:2.988109026E-315)
            int r13 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r13 <= 0) goto L94
        L93:
            return r7
        L94:
            ut2 r13 = defpackage.tx.a     // Catch: java.lang.Throwable -> L31
            java.lang.String r13 = r0.concat(r3)     // Catch: java.lang.Throwable -> L31
            r1.R = r14     // Catch: java.lang.Throwable -> L31
            r1.U = r4     // Catch: java.lang.Throwable -> L31
            java.lang.String r0 = ""
            zq0 r3 = defpackage.jw0.b     // Catch: java.lang.Throwable -> L31
            so r4 = new so     // Catch: java.lang.Throwable -> L31
            r5 = 13
            r4.<init>(r5, r13, r0, r14)     // Catch: java.lang.Throwable -> L31
            java.lang.Object r14 = defpackage.l46.g(r3, r4, r1)     // Catch: java.lang.Throwable -> L31
            if (r14 != r2) goto Lb0
        Laf:
            return r2
        Lb0:
            java.lang.Boolean r14 = (java.lang.Boolean) r14     // Catch: java.lang.Throwable -> L31
            r14.getClass()     // Catch: java.lang.Throwable -> L31
            goto Lba
        Lb6:
            dm3 r14 = defpackage.o56.a(r13)
        Lba:
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            boolean r0 = r14 instanceof defpackage.dm3
            if (r0 == 0) goto Lc1
            r14 = r13
        Lc1:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v01.k(android.content.Context, sj0):java.lang.Object");
    }

    public boolean l() {
        return this instanceof s82;
    }

    public void m(float f, float f2, float f3, dv3 dv3Var) {
        dv3Var.c(f, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object p(MovieInfo movieInfo, String str, boolean z, sj0 sj0Var) {
        x90 x90Var;
        if (sj0Var instanceof x90) {
            x90Var = (x90) sj0Var;
            int i = x90Var.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                x90Var.T = i - Integer.MIN_VALUE;
            } else {
                x90Var = new x90(this, sj0Var);
            }
        } else {
            x90Var = new x90(this, sj0Var);
        }
        Object objF = x90Var.R;
        tk0 tk0Var = tk0.R;
        int i2 = x90Var.T;
        boolean z2 = false;
        if (i2 == 0) {
            o56.d(objF);
            b41 b41VarD = c41.d();
            v90 v90VarU = b41VarD != null ? b41VarD.u() : null;
            if (v90VarU != null) {
                x90Var.T = 1;
                objF = v90VarU.f(movieInfo, str, z, x90Var);
                if (objF == tk0Var) {
                    return tk0Var;
                }
            }
            return Boolean.valueOf(z2);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        o56.d(objF);
        if (((Boolean) objF).booleanValue()) {
            z2 = true;
        }
        return Boolean.valueOf(z2);
    }
}
