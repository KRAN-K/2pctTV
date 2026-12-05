package org.clipbox.player.ui;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.media3.ui.DefaultTimeBar;
import com.google.android.material.appbar.MaterialToolbar;
import defpackage.b56;
import defpackage.b92;
import defpackage.bc6;
import defpackage.bf1;
import defpackage.c24;
import defpackage.c96;
import defpackage.d5;
import defpackage.df6;
import defpackage.di5;
import defpackage.dm3;
import defpackage.dq3;
import defpackage.eq3;
import defpackage.f74;
import defpackage.g62;
import defpackage.go;
import defpackage.gv0;
import defpackage.h3;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j3;
import defpackage.j5;
import defpackage.j93;
import defpackage.jc0;
import defpackage.jl2;
import defpackage.k24;
import defpackage.l46;
import defpackage.l93;
import defpackage.li2;
import defpackage.m3;
import defpackage.mi3;
import defpackage.mj3;
import defpackage.mx;
import defpackage.n;
import defpackage.n66;
import defpackage.n93;
import defpackage.nj3;
import defpackage.no;
import defpackage.o26;
import defpackage.o56;
import defpackage.o93;
import defpackage.on1;
import defpackage.os3;
import defpackage.p;
import defpackage.p00;
import defpackage.pa;
import defpackage.pi5;
import defpackage.pn;
import defpackage.q5;
import defpackage.q93;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.r93;
import defpackage.rq;
import defpackage.s;
import defpackage.s93;
import defpackage.t00;
import defpackage.u86;
import defpackage.u93;
import defpackage.v5;
import defpackage.v66;
import defpackage.wx2;
import defpackage.xn4;
import defpackage.xv1;
import defpackage.xx2;
import defpackage.y03;
import defpackage.y5;
import defpackage.yh3;
import defpackage.yn;
import defpackage.yv;
import defpackage.z16;
import defpackage.zc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvPremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class PremiumActivity extends zc {
    public static final /* synthetic */ int G0 = 0;
    public String A0;
    public q93 B0;
    public String C0;
    public boolean D0;
    public String E0;
    public int F0;
    public d5 q0;
    public go s0;
    public boolean u0;
    public boolean w0;
    public boolean x0;
    public final f74 r0 = di5.e(new r93(this, 3));
    public final q5 t0 = k(new li2(this, 4), new j5(4));
    public final mx v0 = n66.a(-1, null, 6);
    public int y0 = 3;
    public String z0 = "vip";

    public static final void A(PremiumActivity premiumActivity) {
        String string = premiumActivity.getString(R.string.premium_title);
        xv1.e(string, "getString(...)");
        String string2 = premiumActivity.getString(R.string.premium_paid_but_off);
        String string3 = premiumActivity.getString(R.string.action_done);
        xv1.e(string3, "getString(...)");
        df6.u(premiumActivity, string, string2, null, string3, null, false, null, null, null, null, false, 4072).show();
    }

    public static final void B(PremiumActivity premiumActivity, String str) {
        float f = premiumActivity.getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(premiumActivity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        int i = (int) (220 * f);
        Bitmap bitmapL = o26.l(i, str);
        if (bitmapL != null) {
            ImageView imageView = new ImageView(premiumActivity);
            imageView.setImageBitmap(bitmapL);
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(i, i));
        }
        TextView textView = new TextView(premiumActivity);
        textView.setText(c24.S(str, "https://"));
        textView.setTextColor(premiumActivity.getColor(R.color.text_secondary));
        textView.setTextSize(14.0f);
        textView.setGravity(17);
        textView.setPadding(0, (int) (12 * f), 0, 0);
        linearLayout.addView(textView);
        String string = premiumActivity.getString(R.string.premium_scan_open_title);
        xv1.e(string, "getString(...)");
        String string2 = premiumActivity.getString(R.string.action_done);
        xv1.e(string2, "getString(...)");
        df6.u(premiumActivity, string, null, linearLayout, string2, null, false, null, null, null, null, false, 4068).show();
    }

    public static final void C(PremiumActivity premiumActivity, String str) {
        int i;
        Bitmap bitmapL;
        float f = premiumActivity.getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(premiumActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(premiumActivity);
        textView.setText(R.string.voucher_self_steps);
        textView.setTextColor(premiumActivity.getColor(R.color.text_secondary));
        textView.setTextSize(14.0f);
        textView.setLineSpacing(0.0f, 1.3f);
        linearLayout.addView(textView);
        if (premiumActivity.K() && str != null && (bitmapL = o26.l((i = (int) (200 * f)), str)) != null) {
            ImageView imageView = new ImageView(premiumActivity);
            imageView.setImageBitmap(bitmapL);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
            layoutParams.gravity = 1;
            layoutParams.topMargin = (int) (14 * f);
            linearLayout.addView(imageView, layoutParams);
        }
        if (str != null) {
            TextView textView2 = new TextView(premiumActivity);
            textView2.setText(str);
            textView2.setTextIsSelectable(true);
            textView2.setTypeface(Typeface.MONOSPACE);
            textView2.setTextSize(13.0f);
            textView2.setBackgroundResource(R.drawable.search_box_bg);
            textView2.setTextColor(premiumActivity.getColor(R.color.text_primary));
            int i2 = (int) (14 * f);
            int i3 = (int) (12 * f);
            textView2.setPadding(i2, i3, i2, i3);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = i2;
            linearLayout.addView(textView2, layoutParams2);
        }
        LinearLayout linearLayout2 = new LinearLayout(premiumActivity);
        linearLayout2.setOrientation(0);
        if (str != null) {
            linearLayout2.addView(X(premiumActivity, f, R.string.voucher_self_copy, new s93(premiumActivity, str, 1)));
        }
        TextView textViewX = X(premiumActivity, f, R.string.voucher_open_azteco, new r93(premiumActivity, 17));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (str != null) {
            layoutParams3.setMarginStart((int) (10 * f));
        }
        linearLayout2.addView(textViewX, layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = (int) (10 * f);
        linearLayout.addView(linearLayout2, layoutParams4);
        if (str != null) {
            TextView textView3 = new TextView(premiumActivity);
            textView3.setText(R.string.voucher_self_once);
            textView3.setTextColor(premiumActivity.getColor(R.color.text_secondary));
            textView3.setTextSize(12.5f);
            textView3.setLineSpacing(0.0f, 1.25f);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams5.topMargin = (int) (14 * f);
            linearLayout.addView(textView3, layoutParams5);
        }
        TextView textView4 = new TextView(premiumActivity);
        textView4.setText(R.string.voucher_self_note);
        textView4.setTextColor(premiumActivity.getColor(R.color.text_tertiary));
        textView4.setTextSize(12.5f);
        textView4.setLineSpacing(0.0f, 1.25f);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.topMargin = (int) (14 * f);
        linearLayout.addView(textView4, layoutParams6);
        TextView textView5 = new TextView(premiumActivity);
        textView5.setText(R.string.voucher_self_vpn);
        textView5.setTextColor(premiumActivity.getColor(R.color.text_tertiary));
        textView5.setTextSize(12.5f);
        textView5.setLineSpacing(0.0f, 1.25f);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams7.topMargin = (int) (8 * f);
        linearLayout.addView(textView5, layoutParams7);
        String string = premiumActivity.getString(R.string.voucher_self_title);
        xv1.e(string, "getString(...)");
        String string2 = premiumActivity.getString(R.string.action_done);
        xv1.e(string2, "getString(...)");
        df6.u(premiumActivity, string, null, linearLayout, string2, null, false, null, null, null, null, false, 4068).show();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0021  */
    public static final void D(PremiumActivity premiumActivity, Throwable th) {
        String string;
        pn pnVar = th instanceof pn ? (pn) th : null;
        if (pnVar == null) {
            string = premiumActivity.getString(R.string.premium_unavailable);
            xv1.e(string, "getString(...)");
        } else {
            pn pnVar2 = pnVar.S ? pnVar : null;
            if (pnVar2 == null || (string = pnVar2.getMessage()) == null) {
                string = premiumActivity.getString(R.string.premium_unavailable);
                xv1.e(string, "getString(...)");
            } else {
                String strA = os3.a(premiumActivity, string);
                if (strA != null) {
                    string = strA;
                }
            }
        }
        df6.p(premiumActivity, string, true);
    }

    public static final void G(PremiumActivity premiumActivity, LinearLayout linearLayout, yh3 yh3Var, int i, int i2, int i3, bf1 bf1Var) {
        jl2 jl2VarD = jl2.d(premiumActivity.getLayoutInflater().inflate(R.layout.item_premium_action, (ViewGroup) linearLayout, false));
        ((ImageView) jl2VarD.c).setImageResource(i);
        ((TextView) jl2VarD.f).setText(i2);
        ((TextView) jl2VarD.e).setText(i3);
        LinearLayout linearLayout2 = (LinearLayout) jl2VarD.a;
        linearLayout2.setOnClickListener(new y03(yh3Var, bf1Var));
        linearLayout.addView(linearLayout2);
    }

    public static boolean I(PremiumActivity premiumActivity) {
        go goVar = premiumActivity.s0;
        return (goVar == null || goVar.l) ? false : true;
    }

    public static final TextView M(PremiumActivity premiumActivity, float f, int i, bf1 bf1Var) {
        TextView textView = new TextView(premiumActivity);
        textView.setText(i);
        textView.setTextColor(premiumActivity.getColor(R.color.text_primary));
        textView.setTextSize(13.5f);
        textView.setBackgroundResource(R.drawable.search_box_bg);
        textView.setForeground(premiumActivity.getDrawable(R.drawable.ripple_rounded_10));
        int i2 = (int) (14 * f);
        int i3 = (int) (9 * f);
        textView.setPadding(i2, i3, i2, i3);
        textView.setClickable(true);
        textView.setFocusable(true);
        textView.setOnClickListener(new yv(bf1Var, 6));
        return textView;
    }

    public static void O(PremiumActivity premiumActivity, String str, String str2, int i) {
        String str3;
        String string;
        if ((i & 1) != 0) {
            str = null;
        }
        String str4 = (i & 2) != 0 ? null : str2;
        String strD = j93.a.d(premiumActivity);
        if (strD == null) {
            return;
        }
        if (I(premiumActivity) && !xv1.a(premiumActivity.z0, "founders")) {
            premiumActivity.z0 = "founders";
            premiumActivity.A0 = null;
            premiumActivity.Q();
        }
        String str5 = I(premiumActivity) ? "founders" : premiumActivity.z0;
        if (premiumActivity.D0) {
            return;
        }
        premiumActivity.D0 = true;
        if (str != null) {
            str3 = str;
        } else if (premiumActivity.K() || str4 != null) {
            str3 = null;
        } else {
            CharSequence charSequenceH = premiumActivity.H();
            String string2 = (charSequenceH == null || (string = charSequenceH.toString()) == null) ? null : c24.p0(string).toString();
            if (string2 == null) {
                string2 = "";
            }
            if (string2.length() != 0) {
                int i2 = 0;
                while (true) {
                    if (i2 >= string2.length()) {
                        StringBuilder sb = new StringBuilder();
                        int length = string2.length();
                        for (int i3 = 0; i3 < length; i3++) {
                            char cCharAt = string2.charAt(i3);
                            if (Character.isDigit(cCharAt)) {
                                sb.append(cCharAt);
                            }
                        }
                        str = sb.toString();
                        xv1.e(str, "toString(...)");
                        if (str.length() != 16) {
                            break;
                        } else {
                            break;
                        }
                    }
                    char cCharAt2 = string2.charAt(i2);
                    if (Character.isDigit(cCharAt2) || cCharAt2 == ' ' || cCharAt2 == '-') {
                        i2++;
                    }
                    str = null;
                    break;
                }
            }
            str = null;
            break;
            str3 = str;
        }
        l46.c(pi5.a(premiumActivity), null, new h3(strD, str5, premiumActivity, str3, premiumActivity.getResources().getConfiguration().getLocales().get(0).getLanguage(), str4, (qj0) null), 3);
    }

    public static boolean R(go goVar) {
        return goVar != null && !goVar.n && goVar.o && goVar.m;
    }

    public static void S(jl2 jl2Var, int i, String str, String str2, boolean z, View view, bf1 bf1Var, bf1 bf1Var2) {
        ImageView imageView = (ImageView) jl2Var.c;
        LinearLayout linearLayout = (LinearLayout) jl2Var.a;
        imageView.setImageResource(i);
        ((TextView) jl2Var.f).setText(str);
        TextView textView = (TextView) jl2Var.e;
        textView.setText(str2 == null ? "" : str2);
        textView.setVisibility((str2 == null || c24.J(str2)) ? 8 : 0);
        if (z) {
            linearLayout.setBackgroundResource(R.drawable.card_bg_red);
            textView.setTextColor(DefaultTimeBar.DEFAULT_BUFFERED_COLOR);
            ((ImageView) jl2Var.b).setColorFilter(-1);
            ((ImageView) jl2Var.d).setColorFilter(-1);
        }
        linearLayout.setOnClickListener(new yv(bf1Var2, 7));
        if (bf1Var == null || view == null) {
            return;
        }
        view.setOnClickListener(new o93(bf1Var, 0));
    }

    public static /* synthetic */ void T(jl2 jl2Var, int i, String str, String str2, View view, bf1 bf1Var, bf1 bf1Var2, int i2) {
        boolean z = (i2 & 16) == 0;
        if ((i2 & 32) != 0) {
            view = null;
        }
        S(jl2Var, i, str, str2, z, view, (i2 & 64) != 0 ? null : bf1Var, bf1Var2);
    }

    public static /* synthetic */ void W(PremiumActivity premiumActivity, boolean z, bf1 bf1Var, int i) {
        boolean z2 = (i & 2) == 0;
        if ((i & 4) != 0) {
            bf1Var = null;
        }
        premiumActivity.V(z, z2, bf1Var);
    }

    public static final TextView X(PremiumActivity premiumActivity, float f, int i, bf1 bf1Var) {
        TextView textView = new TextView(premiumActivity);
        textView.setText(i);
        textView.setTextColor(premiumActivity.getColor(R.color.text_primary));
        textView.setTextSize(13.5f);
        textView.setBackgroundResource(R.drawable.search_box_bg);
        textView.setForeground(premiumActivity.getDrawable(R.drawable.ripple_rounded_10));
        int i2 = (int) (14 * f);
        int i3 = (int) (9 * f);
        textView.setPadding(i2, i3, i2, i3);
        textView.setClickable(true);
        textView.setFocusable(true);
        textView.setOnClickListener(new yv(bf1Var, 5));
        return textView;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0117  */
    /* JADX WARN: Code duplicated, block: B:57:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0146  */
    /* JADX WARN: Code duplicated, block: B:59:0x0149  */
    public static final void w(PremiumActivity premiumActivity) {
        double dDoubleValue;
        List list;
        Object next;
        Map map;
        Double d;
        go goVar;
        go goVar2;
        float f = premiumActivity.getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(premiumActivity);
        linearLayout.setOrientation(1);
        yh3 yh3Var = new yh3();
        if (!premiumActivity.K() && premiumActivity.getPackageManager().hasSystemFeature("android.hardware.camera.any") && ((goVar2 = premiumActivity.s0) == null || goVar2.l || goVar2.m)) {
            G(premiumActivity, linearLayout, yh3Var, R.drawable.ic_qr_scan, R.string.voucher_scan, R.string.voucher_scan_sub, new r93(premiumActivity, 0));
        }
        if (!premiumActivity.K() && ((goVar = premiumActivity.s0) == null || goVar.l)) {
            G(premiumActivity, linearLayout, yh3Var, R.drawable.ic_bolt, R.string.voucher_lightning, R.string.voucher_lightning_sub, new r93(premiumActivity, 1));
        }
        go goVar3 = premiumActivity.s0;
        if (goVar3 == null || goVar3.m) {
            G(premiumActivity, linearLayout, yh3Var, R.drawable.ic_coins, R.string.voucher_onchain, R.string.voucher_onchain_sub, new r93(premiumActivity, 2));
        }
        if (I(premiumActivity)) {
            TextView textView = new TextView(premiumActivity);
            textView.setText(premiumActivity.a0());
            textView.setTextColor(premiumActivity.getColor(R.color.text_primary));
            textView.setTextSize(14.0f);
            textView.setLineSpacing(0.0f, 1.25f);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(12.0f * f);
            gradientDrawable.setColor(536858982);
            gradientDrawable.setStroke((int) (1.5f * f), -1711287962);
            textView.setBackground(gradientDrawable);
            int i = (int) (12 * f);
            textView.setPadding(i, i, i, i);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = i;
            linearLayout.addView(textView, 0, layoutParams);
        } else {
            TextView textView2 = new TextView(premiumActivity);
            go goVar4 = premiumActivity.s0;
            if (goVar4 != null && (map = goVar4.k) != null && (d = (Double) map.get(premiumActivity.z0)) != null) {
                if (d.doubleValue() <= 0.0d) {
                    d = null;
                }
                if (d != null) {
                    dDoubleValue = d.doubleValue();
                } else if (goVar4 == null) {
                    if (goVar4 != null) {
                        dDoubleValue = goVar4.b;
                    } else {
                        dDoubleValue = 10.0d;
                    }
                } else if (goVar4 != null) {
                    dDoubleValue = goVar4.b;
                } else {
                    dDoubleValue = 10.0d;
                }
            } else if (goVar4 == null && (list = goVar4.i) != null) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!xv1.a(((no) next).a, premiumActivity.z0));
                no noVar = (no) next;
                if (noVar != null) {
                    dDoubleValue = noVar.b;
                } else if (goVar4 != null) {
                    dDoubleValue = goVar4.b;
                } else {
                    dDoubleValue = 10.0d;
                }
            } else if (goVar4 != null) {
                dDoubleValue = goVar4.b;
            } else {
                dDoubleValue = 10.0d;
            }
            textView2.setText(premiumActivity.getString(R.string.voucher_buy_hint_fmt, dDoubleValue == Math.floor(dDoubleValue) ? String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1)) : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1))));
            textView2.setTextColor(premiumActivity.getColor(R.color.text_tertiary));
            textView2.setTextSize(12.5f);
            textView2.setLineSpacing(0.0f, 1.25f);
            textView2.setPadding(0, (int) (6 * f), 0, 0);
            linearLayout.addView(textView2);
        }
        TextView textView3 = new TextView(premiumActivity);
        textView3.setText(R.string.voucher_where_to_buy);
        textView3.setTextColor(premiumActivity.getColor(R.color.text_primary));
        textView3.setTextSize(13.5f);
        textView3.setBackgroundResource(R.drawable.search_box_bg);
        textView3.setForeground(premiumActivity.getDrawable(R.drawable.ripple_rounded_10));
        int i2 = (int) (14 * f);
        int i3 = (int) (9 * f);
        textView3.setPadding(i2, i3, i2, i3);
        textView3.setClickable(true);
        textView3.setFocusable(true);
        textView3.setOnClickListener(new n93(premiumActivity, 2));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = (int) (10 * f);
        linearLayout.addView(textView3, layoutParams2);
        TextView textView4 = new TextView(premiumActivity);
        textView4.setText(R.string.voucher_other_shops);
        textView4.setTextColor(premiumActivity.getColor(R.color.text_tertiary));
        textView4.setTextSize(12.5f);
        textView4.setLineSpacing(0.0f, 1.2f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = (int) (6 * f);
        linearLayout.addView(textView4, layoutParams3);
        String string = premiumActivity.getString(R.string.voucher_choose_title);
        xv1.e(string, "getString(...)");
        String string2 = premiumActivity.getString(android.R.string.cancel);
        xv1.e(string2, "getString(...)");
        Dialog dialogU = df6.u(premiumActivity, string, null, linearLayout, string2, null, false, null, null, null, null, false, 4068);
        yh3Var.R = dialogU;
        dialogU.show();
        xn4.h(linearLayout, 0.0f, 6);
    }

    public static final boolean x(PremiumActivity premiumActivity, String str) {
        if (c24.J(str)) {
            return false;
        }
        try {
            premiumActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            return true;
        } catch (RuntimeException unused) {
            return false;
        }
    }

    public static final void y(PremiumActivity premiumActivity) {
        String strD = j93.a.d(premiumActivity);
        if (strD == null || premiumActivity.w0) {
            return;
        }
        premiumActivity.w0 = true;
        l46.c(pi5.a(premiumActivity), null, new rq(strD, premiumActivity, (qj0) null, 22), 3);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0211  */
    /* JADX WARN: Code duplicated, block: B:104:0x0217  */
    /* JADX WARN: Code duplicated, block: B:57:0x0107  */
    /* JADX WARN: Code duplicated, block: B:59:0x010e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0149  */
    /* JADX WARN: Code duplicated, block: B:65:0x0160  */
    /* JADX WARN: Code duplicated, block: B:66:0x0163  */
    /* JADX WARN: Code duplicated, block: B:71:0x018f  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01da  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e8  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0084, code lost:
    
        if (r0.N(null, r2) == r3) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01f4, code lost:
    
        if (r0.N(r1, r2) == r3) goto L98;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object z(org.clipbox.player.ui.PremiumActivity r40, defpackage.sj0 r41) {
        /*
            Method dump skipped, instruction units count: 548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.ui.PremiumActivity.z(org.clipbox.player.ui.PremiumActivity, sj0):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0252  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:51:0x0101  */
    /* JADX WARN: Code duplicated, block: B:52:0x011c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0126  */
    /* JADX WARN: Code duplicated, block: B:56:0x0132  */
    /* JADX WARN: Code duplicated, block: B:59:0x013a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0149  */
    /* JADX WARN: Code duplicated, block: B:62:0x014d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0168  */
    /* JADX WARN: Code duplicated, block: B:69:0x0189  */
    /* JADX WARN: Code duplicated, block: B:70:0x018c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0195  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:92:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:95:0x022d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0235  */
    /*  JADX ERROR: UnsupportedOperationException in pass: SwitchBreakVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$BaseSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:210)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$IterativeSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:177)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.runSwitchTraverse(SwitchBreakVisitor.java:52)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.visit(SwitchBreakVisitor.java:45)
        */
    public final void E(java.util.List r20, java.util.List r21) {
        /*
            Method dump skipped, instruction units count: 908
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.ui.PremiumActivity.E(java.util.List, java.util.List):void");
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0201  */
    /* JADX WARN: Code duplicated, block: B:110:0x0244  */
    /* JADX WARN: Code duplicated, block: B:112:0x029f  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:116:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:120:0x0309  */
    /* JADX WARN: Code duplicated, block: B:121:0x030c  */
    /* JADX WARN: Code duplicated, block: B:129:0x03af  */
    /* JADX WARN: Code duplicated, block: B:132:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:136:0x0413  */
    /* JADX WARN: Code duplicated, block: B:145:0x0446  */
    /* JADX WARN: Code duplicated, block: B:149:0x0454  */
    /* JADX WARN: Code duplicated, block: B:151:0x0480  */
    /* JADX WARN: Code duplicated, block: B:153:0x048a  */
    /* JADX WARN: Code duplicated, block: B:154:0x048e  */
    /* JADX WARN: Code duplicated, block: B:157:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:159:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:160:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:163:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:164:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:170:0x0540  */
    /* JADX WARN: Code duplicated, block: B:179:0x0559  */
    /* JADX WARN: Code duplicated, block: B:182:0x0574  */
    /* JADX WARN: Code duplicated, block: B:183:0x057c  */
    /* JADX WARN: Code duplicated, block: B:186:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:194:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:196:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:197:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:199:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:206:0x0605  */
    /* JADX WARN: Code duplicated, block: B:207:0x0611  */
    /* JADX WARN: Code duplicated, block: B:209:0x0634  */
    /* JADX WARN: Code duplicated, block: B:213:0x064a  */
    /* JADX WARN: Code duplicated, block: B:223:0x066f  */
    /* JADX WARN: Code duplicated, block: B:240:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:241:0x06ab A[PHI: r2 r37
  0x06ab: PHI (r2v42 java.lang.String) = 
  (r2v26 java.lang.String)
  (r2v28 java.lang.String)
  (r2v29 java.lang.String)
  (r2v32 java.lang.String)
  (r2v39 java.lang.String)
  (r2v43 java.lang.String)
 binds: [B:274:0x0771, B:269:0x075a, B:261:0x072b, B:249:0x06df, B:243:0x06b5, B:240:0x06a9] A[DONT_GENERATE, DONT_INLINE]
  0x06ab: PHI (r37v10 java.lang.String) = 
  (r37v2 java.lang.String)
  (r37v2 java.lang.String)
  (r37v2 java.lang.String)
  (r37v5 java.lang.String)
  (r37v2 java.lang.String)
  (r37v2 java.lang.String)
 binds: [B:274:0x0771, B:269:0x075a, B:261:0x072b, B:249:0x06df, B:243:0x06b5, B:240:0x06a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:242:0x06af  */
    /* JADX WARN: Code duplicated, block: B:245:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:247:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:250:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:252:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:255:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:257:0x0708  */
    /* JADX WARN: Code duplicated, block: B:258:0x070b  */
    /* JADX WARN: Code duplicated, block: B:260:0x0725  */
    /* JADX WARN: Code duplicated, block: B:263:0x072e  */
    /* JADX WARN: Code duplicated, block: B:265:0x0732  */
    /* JADX WARN: Code duplicated, block: B:266:0x074a  */
    /* JADX WARN: Code duplicated, block: B:268:0x0754  */
    /* JADX WARN: Code duplicated, block: B:271:0x075e  */
    /* JADX WARN: Code duplicated, block: B:273:0x076b  */
    /* JADX WARN: Code duplicated, block: B:276:0x0775  */
    /* JADX WARN: Code duplicated, block: B:277:0x0780  */
    /* JADX WARN: Code duplicated, block: B:279:0x078a A[PHI: r2 r6 r37
  0x078a: PHI (r2v41 java.lang.String) = (r2v25 java.lang.String), (r2v42 java.lang.String) binds: [B:278:0x0788, B:241:0x06ab] A[DONT_GENERATE, DONT_INLINE]
  0x078a: PHI (r6v19 java.lang.String) = (r6v5 java.lang.String), (r6v20 java.lang.String) binds: [B:278:0x0788, B:241:0x06ab] A[DONT_GENERATE, DONT_INLINE]
  0x078a: PHI (r37v9 java.lang.String) = (r37v2 java.lang.String), (r37v10 java.lang.String) binds: [B:278:0x0788, B:241:0x06ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:280:0x0791  */
    /* JADX WARN: Code duplicated, block: B:283:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:284:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:287:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:288:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:291:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:294:0x0803  */
    /* JADX WARN: Code duplicated, block: B:295:0x080f  */
    /* JADX WARN: Code duplicated, block: B:299:0x084e  */
    /* JADX WARN: Code duplicated, block: B:303:0x0869  */
    /* JADX WARN: Code duplicated, block: B:305:0x0870  */
    /* JADX WARN: Code duplicated, block: B:312:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x03c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x0850 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:50:0x0111 A[LOOP:1: B:45:0x00f8->B:50:0x0111, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x0114  */
    /* JADX WARN: Code duplicated, block: B:53:0x011c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0120  */
    /* JADX WARN: Code duplicated, block: B:59:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0145  */
    /* JADX WARN: Code duplicated, block: B:61:0x0148  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:68:0x0158  */
    /* JADX WARN: Code duplicated, block: B:69:0x015a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0163  */
    /* JADX WARN: Code duplicated, block: B:74:0x0166  */
    /* JADX WARN: Code duplicated, block: B:89:0x019d A[PHI: r2
  0x019d: PHI (r2v8 java.util.List) = (r2v7 java.util.List), (r2v7 java.util.List), (r2v7 java.util.List), (r2v90 java.util.List) binds: [B:71:0x015f, B:75:0x0167, B:77:0x016d, B:314:0x019d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:99:0x01db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r33v0, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r33v1 */
    /* JADX WARN: Type inference failed for: r34v0, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r3v19, types: [android.view.View, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v26, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r4v11, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v15, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r53v0, types: [android.content.Context, java.lang.Object, org.clipbox.player.ui.PremiumActivity, zc] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final void F(go goVar, boolean z, String str) {
        ?? arrayList;
        String str2;
        float f;
        d5 d5Var;
        no noVar;
        String str3;
        List listV;
        boolean z2;
        List list;
        boolean z3;
        boolean z4;
        List<String> list2;
        float f2;
        Iterator it;
        ?? r13;
        ?? r5;
        ?? r2;
        no noVar2;
        ?? linearLayout;
        ?? r34;
        int i;
        boolean z5;
        LinearLayout.LayoutParams layoutParams;
        boolean z6;
        String str4;
        String str5;
        CharSequence charSequenceA;
        String string;
        int i2;
        String str6;
        String str7;
        int i3;
        ImageView imageView;
        int i4;
        int i5;
        int color;
        String str8;
        double d;
        int i6;
        int i7;
        Double d2;
        boolean z7;
        LinearLayout linearLayout2;
        double dDoubleValue;
        Double d3;
        double dDoubleValue2;
        double d4;
        double dDoubleValue3;
        String string2;
        Map map;
        Double d5;
        Map map2;
        int i8;
        yn ynVar;
        float f3;
        d5 d5Var2;
        ?? r4;
        go goVar2;
        yn ynVar2;
        float f4;
        String str9;
        Iterator it2;
        int i9;
        ?? r3;
        String str10;
        float f5;
        yn ynVar3;
        int i10;
        int i11;
        int i12;
        int i13;
        LinearLayout.LayoutParams layoutParams2;
        yn ynVar4;
        List list3;
        Iterator it3;
        go goVar3 = goVar;
        List listP = goVar3 != null ? goVar3.i : null;
        if (listP == null) {
            listP = j21.R;
        }
        String str11 = "support";
        String str12 = "updates";
        String str13 = "devices";
        if (listP.isEmpty()) {
            double d6 = goVar3 != null ? goVar3.b : 10.0d;
            listP = v66.p(new no("vip", d6, this.y0, jc0.v("no_ads", "devices", "updates", "support"), 0, d6, 0));
        }
        if (!xv1.a(str, "founders")) {
            if (z) {
                arrayList = new ArrayList();
                for (Object obj : listP) {
                    if (xv1.a(((no) obj).a, "founders")) {
                        arrayList.add(obj);
                    }
                }
            }
            q93 q93Var = new q93(arrayList, z, str, goVar3);
            this.B0 = q93Var;
            str2 = (String) q93Var.invoke(this.z0);
            if (xv1.a(str2, this.A0)) {
                return;
            }
            this.A0 = str2;
            f = getResources().getDisplayMetrics().density;
            d5Var = this.q0;
            if (d5Var != null) {
                xv1.q("binding");
                throw null;
            }
            LinearLayout linearLayout3 = d5Var.b;
            linearLayout3.removeAllViews();
            if (arrayList.isEmpty()) {
                noVar = (no) ic0.V(arrayList);
                if (noVar != null || (str3 = noVar.a) == null) {
                    str3 = "vip";
                }
                this.z0 = str3;
            } else {
                it3 = arrayList.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        noVar = (no) ic0.V(arrayList);
                        if (noVar != null) {
                            str3 = "vip";
                        } else {
                            str3 = "vip";
                        }
                        this.z0 = str3;
                    } else if (xv1.a(((no) it3.next()).a, this.z0)) {
                    }
                }
            }
            listV = jc0.v("no_ads", "devices", "profiles", "status", "updates", "support", "priority");
            if (arrayList.size() != 1) {
                if (goVar3 != null) {
                    list3 = goVar3.i;
                } else {
                    list3 = null;
                }
                if (list3 != null || list3.isEmpty()) {
                    z2 = true;
                } else if (xv1.a(str, "founders")) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else if (xv1.a(str, "founders")) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!xv1.a(str, "founders")) {
                list = listV;
                z3 = false;
                break;
            }
            if (goVar3 != null) {
                ynVar4 = goVar3.p;
            } else {
                ynVar4 = null;
            }
            if (ynVar4 == null || arrayList.isEmpty()) {
                list = listV;
                z3 = false;
                break;
            }
            Iterator it4 = arrayList.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    list = listV;
                    z3 = false;
                    break;
                }
                no noVar3 = (no) it4.next();
                if (noVar3.g > 0) {
                    list = listV;
                    if (noVar3.f > noVar3.b) {
                        z3 = true;
                        break;
                    }
                } else {
                    list = listV;
                }
                it4 = it4;
                listV = list;
            }
            z4 = z2;
            if (!z4 && arrayList.size() >= 2) {
                f3 = getResources().getDisplayMetrics().density;
                d5Var2 = this.q0;
                if (d5Var2 != null) {
                    xv1.q("binding");
                    throw null;
                }
                r4 = d5Var2.b;
                goVar2 = this.s0;
                if (goVar2 != null) {
                    ynVar2 = goVar2.p;
                } else {
                    ynVar2 = null;
                }
                f4 = 14.0f;
                if (ynVar2 == null && o26.f(goVar2, arrayList)) {
                    LinearLayout linearLayoutE = o26.e(this, ynVar2, K());
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams3.bottomMargin = (int) (14.0f * f3);
                    r4.addView(linearLayoutE, layoutParams3);
                } else {
                    TextView textView = new TextView(this);
                    textView.setText(R.string.premium_tagline);
                    textView.setTextColor(getColor(R.color.text_secondary));
                    textView.setTextSize(14.0f);
                    textView.setGravity(17);
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams4.bottomMargin = (int) (14.0f * f3);
                    r4.addView(textView, layoutParams4);
                }
                str9 = "getContext(...)";
                LinearLayout linearLayout4 = new LinearLayout(this);
                linearLayout4.setOrientation(0);
                it2 = arrayList.iterator();
                i9 = 0;
                r3 = linearLayout4;
                while (it2.hasNext()) {
                    int i14 = i9 + 1;
                    no noVar4 = (no) it2.next();
                    float f6 = f4;
                    ?? linearLayout5 = new LinearLayout(this);
                    linearLayout5.setOrientation(1);
                    linearLayout5.setGravity(1);
                    str10 = noVar4.a;
                    f5 = f3;
                    ynVar3 = ynVar2;
                    double d7 = noVar4.b;
                    linearLayout5.setTag(str10);
                    int i15 = (int) (12.0f * f5);
                    String str14 = str9;
                    int i16 = (int) (f6 * f5);
                    linearLayout5.setPadding(i15, i16, i15, i16);
                    ColorStateList colorStateListValueOf = ColorStateList.valueOf(1090507110);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(f5 * 18.0f);
                    gradientDrawable.setColor(-1);
                    ?? r33 = r3;
                    linearLayout5.setForeground(new RippleDrawable(colorStateListValueOf, null, gradientDrawable));
                    linearLayout5.setClickable(true);
                    linearLayout5.setFocusable(true);
                    if (xv1.a(str10, "founders")) {
                        i10 = R.string.premium_tier_founders;
                    } else {
                        i10 = R.string.premium_tier_vip;
                    }
                    linearLayout5.setContentDescription(getString(i10));
                    List list4 = list;
                    ?? r6 = r33;
                    linearLayout5.setOnClickListener(new y5((PremiumActivity) this, noVar4, (LinearLayout) r6, (LinearLayout) r4, (List) arrayList, list4));
                    LinearLayout linearLayout6 = new LinearLayout(linearLayout5.getContext());
                    linearLayout6.setOrientation(0);
                    linearLayout6.setGravity(16);
                    ImageView imageView2 = new ImageView(linearLayout6.getContext());
                    if (xv1.a(str10, "founders")) {
                        i11 = R.drawable.ic_badge_founders;
                    } else {
                        i11 = R.drawable.ic_crown;
                    }
                    imageView2.setImageResource(i11);
                    Iterator it5 = it2;
                    int i17 = (int) (20.0f * f5);
                    linearLayout6.addView(imageView2, new LinearLayout.LayoutParams(i17, i17));
                    TextView textView2 = new TextView(linearLayout6.getContext());
                    if (xv1.a(str10, "founders")) {
                        i12 = R.string.premium_tier_founders;
                    } else {
                        i12 = R.string.premium_tier_vip;
                    }
                    textView2.setText(getString(i12));
                    textView2.setTextColor(getColor(R.color.text_primary));
                    textView2.setTextSize(16.0f);
                    textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                    int i18 = (int) (8.0f * f5);
                    layoutParams5.setMarginStart(i18);
                    linearLayout6.addView(textView2, layoutParams5);
                    linearLayout5.addView(linearLayout6);
                    TextView textView3 = new TextView(linearLayout5.getContext());
                    textView3.setText(getString(R.string.premium_price_fmt, o26.h(d7)));
                    textView3.setTextSize(26.0f);
                    textView3.setTypeface(Typeface.create("sans-serif-medium", 1));
                    textView3.setIncludeFontPadding(false);
                    LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams6.topMargin = i18;
                    linearLayout5.addView(textView3, layoutParams6);
                    if (ynVar3 != null || noVar4.g <= 0 || noVar4.f <= d7 + 0.004d) {
                        i13 = -2;
                    } else {
                        Context context = linearLayout5.getContext();
                        xv1.e(context, str14);
                        LinearLayout linearLayoutI = o26.i(context, noVar4.f, noVar4.g, K(), false);
                        i13 = -2;
                        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams7.topMargin = (int) (4.0f * f5);
                        linearLayout5.addView(linearLayoutI, layoutParams7);
                    }
                    layoutParams2 = new LinearLayout.LayoutParams(0, i13, 1.0f);
                    if (i9 > 0) {
                        layoutParams2.setMarginStart((int) (10.0f * f5));
                    }
                    r6.addView(linearLayout5, layoutParams2);
                    f4 = f6;
                    str9 = str14;
                    i9 = i14;
                    f3 = f5;
                    ynVar2 = ynVar3;
                    it2 = it5;
                    list = list4;
                    r3 = r6;
                }
                Z(r3);
                r4.addView(r3, new LinearLayout.LayoutParams(-1, -2));
                TextView textView4 = new TextView(this);
                textView4.setText(R.string.premium_price_note);
                textView4.setTextColor(getColor(R.color.text_tertiary));
                textView4.setTextSize(12.0f);
                textView4.setGravity(17);
                LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams8.topMargin = (int) (8.0f * f3);
                r4.addView(textView4, layoutParams8);
                E(arrayList, list);
                return;
            }
            list2 = list;
            if (z3 != 0 || goVar3 == null || (ynVar = goVar3.p) == null) {
                f2 = f;
            } else {
                LinearLayout linearLayoutE2 = o26.e(this, ynVar, K());
                f2 = f;
                LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams9.bottomMargin = (int) (12 * f2);
                linearLayout3.addView(linearLayoutE2, layoutParams9);
            }
            it = arrayList.iterator();
            r5 = arrayList;
            r13 = linearLayout3;
            while (it.hasNext()) {
                noVar2 = (no) it.next();
                linearLayout = new LinearLayout(this);
                linearLayout.setOrientation(1);
                int i19 = (int) (18 * f2);
                Iterator it6 = it;
                ?? r35 = r5;
                r34 = r13;
                i = (int) (12 * f2);
                linearLayout.setPadding(i19, (int) (16 * f2), i19, i);
                if (!z4) {
                    if (xv1.a(noVar2.a, this.z0)) {
                        i8 = R.drawable.premium_tier_bg_selected;
                    } else {
                        i8 = R.drawable.premium_tier_bg;
                    }
                    linearLayout.setBackgroundResource(i8);
                    linearLayout.setForeground(getDrawable(R.drawable.ripple_rounded_10));
                    linearLayout.setClickable(true);
                    linearLayout.setFocusable(true);
                    linearLayout.setOnClickListener(new v5(this, noVar2, 13));
                }
                if (z4) {
                    z5 = true;
                } else {
                    ?? linearLayout7 = new LinearLayout(this);
                    linearLayout7.setOrientation(0);
                    linearLayout7.setGravity(16);
                    ImageView imageView3 = new ImageView(this);
                    str8 = noVar2.a;
                    d = noVar2.b;
                    if (xv1.a(str8, "founders")) {
                        i6 = R.drawable.ic_badge_founders;
                    } else {
                        i6 = R.drawable.ic_crown;
                    }
                    imageView3.setImageResource(i6);
                    int i20 = (int) (24 * f2);
                    linearLayout7.addView(imageView3, new LinearLayout.LayoutParams(i20, i20));
                    TextView textView5 = new TextView(this);
                    if (xv1.a(str8, "founders")) {
                        i7 = R.string.premium_tier_founders;
                    } else {
                        i7 = R.string.premium_tier_vip;
                    }
                    textView5.setText(getString(i7));
                    textView5.setTextColor(getColor(R.color.text_primary));
                    textView5.setTextSize(19.0f);
                    textView5.setTypeface(Typeface.create("sans-serif-medium", 1));
                    LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams10.setMarginStart((int) (10 * f2));
                    linearLayout7.addView(textView5, layoutParams10);
                    if (goVar3 != null || (map2 = goVar3.k) == null) {
                        d2 = null;
                    } else {
                        d2 = (Double) map2.get(str8);
                    }
                    if (z || d2 == null || d2.doubleValue() <= 0.0d || d2.doubleValue() >= d) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    linearLayout2 = new LinearLayout(this);
                    linearLayout2.setOrientation(1);
                    linearLayout2.setGravity(8388613);
                    TextView textView6 = new TextView(linearLayout2.getContext());
                    if (z7) {
                        xv1.c(d2);
                        dDoubleValue = d2.doubleValue();
                    } else {
                        dDoubleValue = d;
                    }
                    Object[] objArr = {o26.h(dDoubleValue)};
                    d3 = d2;
                    textView6.setText(getString(R.string.premium_price_fmt, objArr));
                    textView6.setTextColor(-11930);
                    textView6.setTextSize(24.0f);
                    z5 = true;
                    textView6.setTypeface(Typeface.create("sans-serif-medium", 1));
                    textView6.setIncludeFontPadding(false);
                    linearLayout2.addView(textView6);
                    if (z7) {
                        if (goVar3 != null || (map = goVar3.q) == null || (d5 = (Double) map.get(str8)) == null) {
                            d4 = 0.0d;
                        } else {
                            dDoubleValue2 = d5.doubleValue();
                        }
                        if (z7) {
                            xv1.c(d3);
                            dDoubleValue3 = d3.doubleValue();
                        } else {
                            dDoubleValue3 = d;
                        }
                        if (z3 && noVar2.g > 0 && d4 > dDoubleValue3 + 0.004d) {
                            Context context2 = linearLayout2.getContext();
                            xv1.e(context2, "getContext(...)");
                            linearLayout2.addView(o26.i(context2, d4, noVar2.g, K(), true));
                        }
                        TextView textView7 = new TextView(linearLayout2.getContext());
                        if (z7) {
                            string2 = getString(R.string.premium_upgrade_note);
                        } else {
                            string2 = getString(R.string.premium_price_note);
                        }
                        textView7.setText(string2);
                        textView7.setTextColor(getColor(R.color.text_tertiary));
                        textView7.setTextSize(11.5f);
                        linearLayout2.addView(textView7);
                        linearLayout7.addView(linearLayout2);
                        linearLayout.addView(linearLayout7);
                    } else {
                        dDoubleValue2 = noVar2.f;
                    }
                    d4 = dDoubleValue2;
                    if (z7) {
                        xv1.c(d3);
                        dDoubleValue3 = d3.doubleValue();
                    } else {
                        dDoubleValue3 = d;
                    }
                    if (z3) {
                        Context context3 = linearLayout2.getContext();
                        xv1.e(context3, "getContext(...)");
                        linearLayout2.addView(o26.i(context3, d4, noVar2.g, K(), true));
                    }
                    TextView textView8 = new TextView(linearLayout2.getContext());
                    if (z7) {
                        string2 = getString(R.string.premium_upgrade_note);
                    } else {
                        string2 = getString(R.string.premium_price_note);
                    }
                    textView8.setText(string2);
                    textView8.setTextColor(getColor(R.color.text_tertiary));
                    textView8.setTextSize(11.5f);
                    linearLayout2.addView(textView8);
                    linearLayout7.addView(linearLayout2);
                    linearLayout.addView(linearLayout7);
                }
                for (String str15 : list2) {
                    if (!xv1.a(str15, "status") || noVar2.d.contains(str15) || (xv1.a(str15, "profiles") && noVar2.e > 0)) {
                        z6 = z5;
                    } else {
                        z6 = false;
                    }
                    if (z6 && xv1.a(str15, "priority")) {
                        if (!r35.isEmpty()) {
                            Iterator it7 = r35.iterator();
                            while (true) {
                                if (it7.hasNext()) {
                                    if (((no) it7.next()).d.contains("priority")) {
                                    }
                                }
                            }
                        }
                        z5 = true;
                    }
                    switch (str15.hashCode()) {
                        case -1854767153:
                            str4 = str13;
                            str5 = str11;
                            if (str15.equals(str5)) {
                                String string3 = getString(R.string.premium_benefit_support);
                                xv1.e(string3, "getString(...)");
                                charSequenceA = string3;
                                LinearLayout linearLayout8 = new LinearLayout(this);
                                linearLayout8.setOrientation(0);
                                linearLayout8.setGravity(16);
                                int i21 = (int) (6 * f2);
                                linearLayout8.setPadding(0, i21, 0, i21);
                                imageView = new ImageView(this);
                                if (z6) {
                                    i4 = R.drawable.ic_check;
                                } else {
                                    i4 = R.drawable.ic_close;
                                }
                                imageView.setImageResource(i4);
                                if (z6) {
                                    i5 = -11930;
                                } else {
                                    i5 = 1728053247;
                                }
                                imageView.setColorFilter(i5);
                                if (z6) {
                                    imageView.setBackgroundResource(R.drawable.premium_check_bg);
                                }
                                int i22 = (int) (5 * f2);
                                imageView.setPadding(i22, i22, i22, i22);
                                imageView.setContentDescription(null);
                                str13 = str4;
                                no noVar5 = noVar2;
                                int i23 = (int) (24 * f2);
                                linearLayout8.addView(imageView, new LinearLayout.LayoutParams(i23, i23));
                                TextView textView9 = new TextView(this);
                                textView9.setText(charSequenceA);
                                textView9.setTextSize(14.5f);
                                if (z6) {
                                    color = getColor(R.color.text_primary);
                                } else {
                                    color = getColor(R.color.text_tertiary);
                                }
                                textView9.setTextColor(color);
                                LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                layoutParams11.setMarginStart(i);
                                linearLayout8.addView(textView9, layoutParams11);
                                linearLayout.addView(linearLayout8);
                                str11 = str5;
                                noVar2 = noVar5;
                            } else {
                                str13 = str4;
                                str11 = str5;
                            }
                            break;
                        case -1165461084:
                            str4 = str13;
                            if (str15.equals("priority")) {
                                string = getString(R.string.premium_benefit_priority);
                                xv1.e(string, "getString(...)");
                                charSequenceA = string;
                                str5 = str11;
                                LinearLayout linearLayout9 = new LinearLayout(this);
                                linearLayout9.setOrientation(0);
                                linearLayout9.setGravity(16);
                                int i24 = (int) (6 * f2);
                                linearLayout9.setPadding(0, i24, 0, i24);
                                imageView = new ImageView(this);
                                if (z6) {
                                    i4 = R.drawable.ic_check;
                                } else {
                                    i4 = R.drawable.ic_close;
                                }
                                imageView.setImageResource(i4);
                                if (z6) {
                                    i5 = -11930;
                                } else {
                                    i5 = 1728053247;
                                }
                                imageView.setColorFilter(i5);
                                if (z6) {
                                    imageView.setBackgroundResource(R.drawable.premium_check_bg);
                                }
                                int i25 = (int) (5 * f2);
                                imageView.setPadding(i25, i25, i25, i25);
                                imageView.setContentDescription(null);
                                str13 = str4;
                                no noVar6 = noVar2;
                                int i26 = (int) (24 * f2);
                                linearLayout9.addView(imageView, new LinearLayout.LayoutParams(i26, i26));
                                TextView textView10 = new TextView(this);
                                textView10.setText(charSequenceA);
                                textView10.setTextSize(14.5f);
                                if (z6) {
                                    color = getColor(R.color.text_primary);
                                } else {
                                    color = getColor(R.color.text_tertiary);
                                }
                                textView10.setTextColor(color);
                                LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                layoutParams12.setMarginStart(i);
                                linearLayout9.addView(textView10, layoutParams12);
                                linearLayout.addView(linearLayout9);
                                str11 = str5;
                                noVar2 = noVar6;
                            }
                            str5 = str11;
                            str13 = str4;
                            str11 = str5;
                            break;
                        case -1040323278:
                            str4 = str13;
                            if (str15.equals("no_ads")) {
                                string = getString(R.string.premium_benefit_ads);
                                xv1.e(string, "getString(...)");
                                charSequenceA = string;
                                str5 = str11;
                                LinearLayout linearLayout10 = new LinearLayout(this);
                                linearLayout10.setOrientation(0);
                                linearLayout10.setGravity(16);
                                int i27 = (int) (6 * f2);
                                linearLayout10.setPadding(0, i27, 0, i27);
                                imageView = new ImageView(this);
                                if (z6) {
                                    i4 = R.drawable.ic_check;
                                } else {
                                    i4 = R.drawable.ic_close;
                                }
                                imageView.setImageResource(i4);
                                if (z6) {
                                    i5 = -11930;
                                } else {
                                    i5 = 1728053247;
                                }
                                imageView.setColorFilter(i5);
                                if (z6) {
                                    imageView.setBackgroundResource(R.drawable.premium_check_bg);
                                }
                                int i28 = (int) (5 * f2);
                                imageView.setPadding(i28, i28, i28, i28);
                                imageView.setContentDescription(null);
                                str13 = str4;
                                no noVar7 = noVar2;
                                int i29 = (int) (24 * f2);
                                linearLayout10.addView(imageView, new LinearLayout.LayoutParams(i29, i29));
                                TextView textView11 = new TextView(this);
                                textView11.setText(charSequenceA);
                                textView11.setTextSize(14.5f);
                                if (z6) {
                                    color = getColor(R.color.text_primary);
                                } else {
                                    color = getColor(R.color.text_tertiary);
                                }
                                textView11.setTextColor(color);
                                LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                layoutParams13.setMarginStart(i);
                                linearLayout10.addView(textView11, layoutParams13);
                                linearLayout.addView(linearLayout10);
                                str11 = str5;
                                noVar2 = noVar7;
                            }
                            str5 = str11;
                            str13 = str4;
                            str11 = str5;
                            break;
                        case -1002263574:
                            str4 = str13;
                            if (str15.equals("profiles")) {
                                i2 = noVar2.e;
                                if (i2 > 0) {
                                    charSequenceA = on1.a(getString(R.string.premium_benefit_profiles_fmt, Integer.valueOf(i2)), 0);
                                    xv1.e(charSequenceA, "fromHtml(...)");
                                    str5 = str11;
                                    LinearLayout linearLayout11 = new LinearLayout(this);
                                    linearLayout11.setOrientation(0);
                                    linearLayout11.setGravity(16);
                                    int i210 = (int) (6 * f2);
                                    linearLayout11.setPadding(0, i210, 0, i210);
                                    imageView = new ImageView(this);
                                    if (z6) {
                                        i4 = R.drawable.ic_check;
                                    } else {
                                        i4 = R.drawable.ic_close;
                                    }
                                    imageView.setImageResource(i4);
                                    if (z6) {
                                        i5 = -11930;
                                    } else {
                                        i5 = 1728053247;
                                    }
                                    imageView.setColorFilter(i5);
                                    if (z6) {
                                        imageView.setBackgroundResource(R.drawable.premium_check_bg);
                                    }
                                    int i211 = (int) (5 * f2);
                                    imageView.setPadding(i211, i211, i211, i211);
                                    imageView.setContentDescription(null);
                                    str13 = str4;
                                    no noVar8 = noVar2;
                                    int i212 = (int) (24 * f2);
                                    linearLayout11.addView(imageView, new LinearLayout.LayoutParams(i212, i212));
                                    TextView textView12 = new TextView(this);
                                    textView12.setText(charSequenceA);
                                    textView12.setTextSize(14.5f);
                                    if (z6) {
                                        color = getColor(R.color.text_primary);
                                    } else {
                                        color = getColor(R.color.text_tertiary);
                                    }
                                    textView12.setTextColor(color);
                                    LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                    layoutParams14.setMarginStart(i);
                                    linearLayout11.addView(textView12, layoutParams14);
                                    linearLayout.addView(linearLayout11);
                                    str11 = str5;
                                    noVar2 = noVar8;
                                } else {
                                    str13 = str4;
                                }
                            } else {
                                str5 = str11;
                                str13 = str4;
                                str11 = str5;
                            }
                            break;
                        case -892481550:
                            str6 = str12;
                            str4 = str13;
                            if (str15.equals("status")) {
                                str7 = noVar2.a;
                                xv1.f(str7, "tier");
                                if (str7.equals("founders")) {
                                    i3 = R.string.premium_tier_founders;
                                } else {
                                    i3 = R.string.premium_tier_vip;
                                }
                                charSequenceA = on1.a(getString(R.string.premium_benefit_status_fmt, getString(i3)), 0);
                                xv1.e(charSequenceA, "fromHtml(...)");
                                str12 = str6;
                                str5 = str11;
                                LinearLayout linearLayout12 = new LinearLayout(this);
                                linearLayout12.setOrientation(0);
                                linearLayout12.setGravity(16);
                                int i213 = (int) (6 * f2);
                                linearLayout12.setPadding(0, i213, 0, i213);
                                imageView = new ImageView(this);
                                if (z6) {
                                    i4 = R.drawable.ic_check;
                                } else {
                                    i4 = R.drawable.ic_close;
                                }
                                imageView.setImageResource(i4);
                                if (z6) {
                                    i5 = -11930;
                                } else {
                                    i5 = 1728053247;
                                }
                                imageView.setColorFilter(i5);
                                if (z6) {
                                    imageView.setBackgroundResource(R.drawable.premium_check_bg);
                                }
                                int i214 = (int) (5 * f2);
                                imageView.setPadding(i214, i214, i214, i214);
                                imageView.setContentDescription(null);
                                str13 = str4;
                                no noVar9 = noVar2;
                                int i215 = (int) (24 * f2);
                                linearLayout12.addView(imageView, new LinearLayout.LayoutParams(i215, i215));
                                TextView textView13 = new TextView(this);
                                textView13.setText(charSequenceA);
                                textView13.setTextSize(14.5f);
                                if (z6) {
                                    color = getColor(R.color.text_primary);
                                } else {
                                    color = getColor(R.color.text_tertiary);
                                }
                                textView13.setTextColor(color);
                                LinearLayout.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                layoutParams15.setMarginStart(i);
                                linearLayout12.addView(textView13, layoutParams15);
                                linearLayout.addView(linearLayout12);
                                str11 = str5;
                                noVar2 = noVar9;
                            }
                            str12 = str6;
                            str5 = str11;
                            str13 = str4;
                            str11 = str5;
                            break;
                        case -234430262:
                            str6 = str12;
                            str4 = str13;
                            if (str15.equals(str6)) {
                                String string4 = getString(R.string.premium_benefit_lifetime);
                                xv1.e(string4, "getString(...)");
                                charSequenceA = string4;
                                str12 = str6;
                                str5 = str11;
                                LinearLayout linearLayout13 = new LinearLayout(this);
                                linearLayout13.setOrientation(0);
                                linearLayout13.setGravity(16);
                                int i216 = (int) (6 * f2);
                                linearLayout13.setPadding(0, i216, 0, i216);
                                imageView = new ImageView(this);
                                if (z6) {
                                    i4 = R.drawable.ic_check;
                                } else {
                                    i4 = R.drawable.ic_close;
                                }
                                imageView.setImageResource(i4);
                                if (z6) {
                                    i5 = -11930;
                                } else {
                                    i5 = 1728053247;
                                }
                                imageView.setColorFilter(i5);
                                if (z6) {
                                    imageView.setBackgroundResource(R.drawable.premium_check_bg);
                                }
                                int i217 = (int) (5 * f2);
                                imageView.setPadding(i217, i217, i217, i217);
                                imageView.setContentDescription(null);
                                str13 = str4;
                                no noVar10 = noVar2;
                                int i218 = (int) (24 * f2);
                                linearLayout13.addView(imageView, new LinearLayout.LayoutParams(i218, i218));
                                TextView textView14 = new TextView(this);
                                textView14.setText(charSequenceA);
                                textView14.setTextSize(14.5f);
                                if (z6) {
                                    color = getColor(R.color.text_primary);
                                } else {
                                    color = getColor(R.color.text_tertiary);
                                }
                                textView14.setTextColor(color);
                                LinearLayout.LayoutParams layoutParams16 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                layoutParams16.setMarginStart(i);
                                linearLayout13.addView(textView14, layoutParams16);
                                linearLayout.addView(linearLayout13);
                                str11 = str5;
                                noVar2 = noVar10;
                            }
                            str12 = str6;
                            str5 = str11;
                            str13 = str4;
                            str11 = str5;
                            break;
                        case 1559801053:
                            str4 = str13;
                            if (str15.equals(str4)) {
                                charSequenceA = on1.a(getString(R.string.premium_benefit_devices_fmt, Integer.valueOf(noVar2.c)), 0);
                                xv1.e(charSequenceA, "fromHtml(...)");
                                str5 = str11;
                                LinearLayout linearLayout14 = new LinearLayout(this);
                                linearLayout14.setOrientation(0);
                                linearLayout14.setGravity(16);
                                int i219 = (int) (6 * f2);
                                linearLayout14.setPadding(0, i219, 0, i219);
                                imageView = new ImageView(this);
                                if (z6) {
                                    i4 = R.drawable.ic_check;
                                } else {
                                    i4 = R.drawable.ic_close;
                                }
                                imageView.setImageResource(i4);
                                if (z6) {
                                    i5 = -11930;
                                } else {
                                    i5 = 1728053247;
                                }
                                imageView.setColorFilter(i5);
                                if (z6) {
                                    imageView.setBackgroundResource(R.drawable.premium_check_bg);
                                }
                                int i2110 = (int) (5 * f2);
                                imageView.setPadding(i2110, i2110, i2110, i2110);
                                imageView.setContentDescription(null);
                                str13 = str4;
                                no noVar11 = noVar2;
                                int i2111 = (int) (24 * f2);
                                linearLayout14.addView(imageView, new LinearLayout.LayoutParams(i2111, i2111));
                                TextView textView15 = new TextView(this);
                                textView15.setText(charSequenceA);
                                textView15.setTextSize(14.5f);
                                if (z6) {
                                    color = getColor(R.color.text_primary);
                                } else {
                                    color = getColor(R.color.text_tertiary);
                                }
                                textView15.setTextColor(color);
                                LinearLayout.LayoutParams layoutParams17 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                layoutParams17.setMarginStart(i);
                                linearLayout14.addView(textView15, layoutParams17);
                                linearLayout.addView(linearLayout14);
                                str11 = str5;
                                noVar2 = noVar11;
                            }
                            str5 = str11;
                            str13 = str4;
                            str11 = str5;
                            break;
                        default:
                            str4 = str13;
                            str5 = str11;
                            str13 = str4;
                            str11 = str5;
                            break;
                    }
                    z5 = true;
                }
                str11 = str11;
                layoutParams = new LinearLayout.LayoutParams(-1, -2);
                if (r34.getChildCount() > 0) {
                    layoutParams.topMargin = i;
                }
                r34.addView(linearLayout, layoutParams);
                goVar3 = goVar;
                r13 = r34;
                it = it6;
                r5 = r35;
                str12 = str12;
                str13 = str13;
            }
            r2 = r13;
            if (K()) {
                xn4.h(r2, 18.0f, 4);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listP) {
            if (xv1.a(((no) obj2).a, "founders")) {
                arrayList2.add(obj2);
            }
        }
        listP = arrayList2.isEmpty() ? v66.p(new no("founders", 0.0d, this.y0, jc0.v("no_ads", "devices", "updates", "support", "priority"), 0, 0.0d, 0)) : arrayList2;
        arrayList = listP;
        q93 q93Var2 = new q93(arrayList, z, str, goVar3);
        this.B0 = q93Var2;
        str2 = (String) q93Var2.invoke(this.z0);
        if (xv1.a(str2, this.A0)) {
            return;
        }
        this.A0 = str2;
        f = getResources().getDisplayMetrics().density;
        d5Var = this.q0;
        if (d5Var != null) {
            xv1.q("binding");
            throw null;
        }
        LinearLayout linearLayout15 = d5Var.b;
        linearLayout15.removeAllViews();
        if (arrayList.isEmpty()) {
            noVar = (no) ic0.V(arrayList);
            if (noVar != null) {
                str3 = "vip";
            } else {
                str3 = "vip";
            }
            this.z0 = str3;
        } else {
            it3 = arrayList.iterator();
            while (true) {
                if (it3.hasNext()) {
                    noVar = (no) ic0.V(arrayList);
                    if (noVar != null) {
                        str3 = "vip";
                    } else {
                        str3 = "vip";
                    }
                    this.z0 = str3;
                } else if (xv1.a(((no) it3.next()).a, this.z0)) {
                }
            }
        }
        listV = jc0.v("no_ads", "devices", "profiles", "status", "updates", "support", "priority");
        if (arrayList.size() != 1) {
            if (goVar3 != null) {
                list3 = goVar3.i;
            } else {
                list3 = null;
            }
            if (list3 != null) {
            }
            z2 = true;
        } else if (xv1.a(str, "founders")) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!xv1.a(str, "founders")) {
            if (goVar3 != null) {
                ynVar4 = goVar3.p;
            } else {
                ynVar4 = null;
            }
            if (ynVar4 == null) {
                list = listV;
                z3 = false;
                break;
            } else {
                list = listV;
                z3 = false;
                break;
            }
        }
        list = listV;
        z3 = false;
        break;
        z4 = z2;
        if (!z4) {
            f3 = getResources().getDisplayMetrics().density;
            d5Var2 = this.q0;
            if (d5Var2 != null) {
                xv1.q("binding");
                throw null;
            }
            r4 = d5Var2.b;
            goVar2 = this.s0;
            if (goVar2 != null) {
                ynVar2 = goVar2.p;
            } else {
                ynVar2 = null;
            }
            f4 = 14.0f;
            if (ynVar2 == null) {
                TextView textView16 = new TextView(this);
                textView16.setText(R.string.premium_tagline);
                textView16.setTextColor(getColor(R.color.text_secondary));
                textView16.setTextSize(14.0f);
                textView16.setGravity(17);
                LinearLayout.LayoutParams layoutParams18 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams18.bottomMargin = (int) (14.0f * f3);
                r4.addView(textView16, layoutParams18);
            } else {
                TextView textView17 = new TextView(this);
                textView17.setText(R.string.premium_tagline);
                textView17.setTextColor(getColor(R.color.text_secondary));
                textView17.setTextSize(14.0f);
                textView17.setGravity(17);
                LinearLayout.LayoutParams layoutParams19 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams19.bottomMargin = (int) (14.0f * f3);
                r4.addView(textView17, layoutParams19);
            }
            str9 = "getContext(...)";
            LinearLayout linearLayout16 = new LinearLayout(this);
            linearLayout16.setOrientation(0);
            it2 = arrayList.iterator();
            i9 = 0;
            r3 = linearLayout16;
            while (it2.hasNext()) {
                int i110 = i9 + 1;
                no noVar12 = (no) it2.next();
                float f7 = f4;
                ?? linearLayout17 = new LinearLayout(this);
                linearLayout17.setOrientation(1);
                linearLayout17.setGravity(1);
                str10 = noVar12.a;
                f5 = f3;
                ynVar3 = ynVar2;
                double d8 = noVar12.b;
                linearLayout17.setTag(str10);
                int i111 = (int) (12.0f * f5);
                String str16 = str9;
                int i112 = (int) (f7 * f5);
                linearLayout17.setPadding(i111, i112, i111, i112);
                ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(1090507110);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(f5 * 18.0f);
                gradientDrawable2.setColor(-1);
                ?? r36 = r3;
                linearLayout17.setForeground(new RippleDrawable(colorStateListValueOf2, null, gradientDrawable2));
                linearLayout17.setClickable(true);
                linearLayout17.setFocusable(true);
                if (xv1.a(str10, "founders")) {
                    i10 = R.string.premium_tier_founders;
                } else {
                    i10 = R.string.premium_tier_vip;
                }
                linearLayout17.setContentDescription(getString(i10));
                List list5 = list;
                ?? r7 = r36;
                linearLayout17.setOnClickListener(new y5((PremiumActivity) this, noVar12, (LinearLayout) r7, (LinearLayout) r4, (List) arrayList, list5));
                LinearLayout linearLayout18 = new LinearLayout(linearLayout17.getContext());
                linearLayout18.setOrientation(0);
                linearLayout18.setGravity(16);
                ImageView imageView4 = new ImageView(linearLayout18.getContext());
                if (xv1.a(str10, "founders")) {
                    i11 = R.drawable.ic_badge_founders;
                } else {
                    i11 = R.drawable.ic_crown;
                }
                imageView4.setImageResource(i11);
                Iterator it8 = it2;
                int i113 = (int) (20.0f * f5);
                linearLayout18.addView(imageView4, new LinearLayout.LayoutParams(i113, i113));
                TextView textView18 = new TextView(linearLayout18.getContext());
                if (xv1.a(str10, "founders")) {
                    i12 = R.string.premium_tier_founders;
                } else {
                    i12 = R.string.premium_tier_vip;
                }
                textView18.setText(getString(i12));
                textView18.setTextColor(getColor(R.color.text_primary));
                textView18.setTextSize(16.0f);
                textView18.setTypeface(Typeface.create("sans-serif-medium", 1));
                LinearLayout.LayoutParams layoutParams20 = new LinearLayout.LayoutParams(-2, -2);
                int i114 = (int) (8.0f * f5);
                layoutParams20.setMarginStart(i114);
                linearLayout18.addView(textView18, layoutParams20);
                linearLayout17.addView(linearLayout18);
                TextView textView19 = new TextView(linearLayout17.getContext());
                textView19.setText(getString(R.string.premium_price_fmt, o26.h(d8)));
                textView19.setTextSize(26.0f);
                textView19.setTypeface(Typeface.create("sans-serif-medium", 1));
                textView19.setIncludeFontPadding(false);
                LinearLayout.LayoutParams layoutParams21 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams21.topMargin = i114;
                linearLayout17.addView(textView19, layoutParams21);
                if (ynVar3 != null) {
                    i13 = -2;
                } else {
                    i13 = -2;
                }
                layoutParams2 = new LinearLayout.LayoutParams(0, i13, 1.0f);
                if (i9 > 0) {
                    layoutParams2.setMarginStart((int) (10.0f * f5));
                }
                r7.addView(linearLayout17, layoutParams2);
                f4 = f7;
                str9 = str16;
                i9 = i110;
                f3 = f5;
                ynVar2 = ynVar3;
                it2 = it8;
                list = list5;
                r3 = r7;
            }
            Z(r3);
            r4.addView(r3, new LinearLayout.LayoutParams(-1, -2));
            TextView textView20 = new TextView(this);
            textView20.setText(R.string.premium_price_note);
            textView20.setTextColor(getColor(R.color.text_tertiary));
            textView20.setTextSize(12.0f);
            textView20.setGravity(17);
            LinearLayout.LayoutParams layoutParams22 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams22.topMargin = (int) (8.0f * f3);
            r4.addView(textView20, layoutParams22);
            E(arrayList, list);
            return;
        }
        list2 = list;
        if (z3 != 0) {
            f2 = f;
        } else {
            f2 = f;
        }
        it = arrayList.iterator();
        r5 = arrayList;
        r13 = linearLayout15;
        while (it.hasNext()) {
            noVar2 = (no) it.next();
            linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            int i115 = (int) (18 * f2);
            Iterator it9 = it;
            ?? r37 = r5;
            r34 = r13;
            i = (int) (12 * f2);
            linearLayout.setPadding(i115, (int) (16 * f2), i115, i);
            if (!z4) {
                if (xv1.a(noVar2.a, this.z0)) {
                    i8 = R.drawable.premium_tier_bg_selected;
                } else {
                    i8 = R.drawable.premium_tier_bg;
                }
                linearLayout.setBackgroundResource(i8);
                linearLayout.setForeground(getDrawable(R.drawable.ripple_rounded_10));
                linearLayout.setClickable(true);
                linearLayout.setFocusable(true);
                linearLayout.setOnClickListener(new v5(this, noVar2, 13));
            }
            if (z4) {
                ?? linearLayout19 = new LinearLayout(this);
                linearLayout19.setOrientation(0);
                linearLayout19.setGravity(16);
                ImageView imageView5 = new ImageView(this);
                str8 = noVar2.a;
                d = noVar2.b;
                if (xv1.a(str8, "founders")) {
                    i6 = R.drawable.ic_badge_founders;
                } else {
                    i6 = R.drawable.ic_crown;
                }
                imageView5.setImageResource(i6);
                int i220 = (int) (24 * f2);
                linearLayout19.addView(imageView5, new LinearLayout.LayoutParams(i220, i220));
                TextView textView21 = new TextView(this);
                if (xv1.a(str8, "founders")) {
                    i7 = R.string.premium_tier_founders;
                } else {
                    i7 = R.string.premium_tier_vip;
                }
                textView21.setText(getString(i7));
                textView21.setTextColor(getColor(R.color.text_primary));
                textView21.setTextSize(19.0f);
                textView21.setTypeface(Typeface.create("sans-serif-medium", 1));
                LinearLayout.LayoutParams layoutParams110 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                layoutParams110.setMarginStart((int) (10 * f2));
                linearLayout19.addView(textView21, layoutParams110);
                if (goVar3 != null) {
                    d2 = null;
                } else {
                    d2 = null;
                }
                if (z) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                linearLayout2 = new LinearLayout(this);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(8388613);
                TextView textView22 = new TextView(linearLayout2.getContext());
                if (z7) {
                    xv1.c(d2);
                    dDoubleValue = d2.doubleValue();
                } else {
                    dDoubleValue = d;
                }
                Object[] objArr2 = {o26.h(dDoubleValue)};
                d3 = d2;
                textView22.setText(getString(R.string.premium_price_fmt, objArr2));
                textView22.setTextColor(-11930);
                textView22.setTextSize(24.0f);
                z5 = true;
                textView22.setTypeface(Typeface.create("sans-serif-medium", 1));
                textView22.setIncludeFontPadding(false);
                linearLayout2.addView(textView22);
                if (z7) {
                    if (goVar3 != null) {
                    }
                    d4 = 0.0d;
                    if (z7) {
                        xv1.c(d3);
                        dDoubleValue3 = d3.doubleValue();
                    } else {
                        dDoubleValue3 = d;
                    }
                    if (z3) {
                        Context context4 = linearLayout2.getContext();
                        xv1.e(context4, "getContext(...)");
                        linearLayout2.addView(o26.i(context4, d4, noVar2.g, K(), true));
                    }
                    TextView textView23 = new TextView(linearLayout2.getContext());
                    if (z7) {
                        string2 = getString(R.string.premium_upgrade_note);
                    } else {
                        string2 = getString(R.string.premium_price_note);
                    }
                    textView23.setText(string2);
                    textView23.setTextColor(getColor(R.color.text_tertiary));
                    textView23.setTextSize(11.5f);
                    linearLayout2.addView(textView23);
                    linearLayout19.addView(linearLayout2);
                    linearLayout.addView(linearLayout19);
                } else {
                    dDoubleValue2 = noVar2.f;
                }
                d4 = dDoubleValue2;
                if (z7) {
                    xv1.c(d3);
                    dDoubleValue3 = d3.doubleValue();
                } else {
                    dDoubleValue3 = d;
                }
                if (z3) {
                    Context context5 = linearLayout2.getContext();
                    xv1.e(context5, "getContext(...)");
                    linearLayout2.addView(o26.i(context5, d4, noVar2.g, K(), true));
                }
                TextView textView24 = new TextView(linearLayout2.getContext());
                if (z7) {
                    string2 = getString(R.string.premium_upgrade_note);
                } else {
                    string2 = getString(R.string.premium_price_note);
                }
                textView24.setText(string2);
                textView24.setTextColor(getColor(R.color.text_tertiary));
                textView24.setTextSize(11.5f);
                linearLayout2.addView(textView24);
                linearLayout19.addView(linearLayout2);
                linearLayout.addView(linearLayout19);
            } else {
                z5 = true;
            }
            while (r5.hasNext()) {
                if (xv1.a(str15, "status")) {
                    z6 = z5;
                } else {
                    z6 = z5;
                }
                if (z6) {
                }
                switch (str15.hashCode()) {
                    case -1854767153:
                        str4 = str13;
                        str5 = str11;
                        if (str15.equals(str5)) {
                            str13 = str4;
                            str11 = str5;
                        } else {
                            String string5 = getString(R.string.premium_benefit_support);
                            xv1.e(string5, "getString(...)");
                            charSequenceA = string5;
                            LinearLayout linearLayout110 = new LinearLayout(this);
                            linearLayout110.setOrientation(0);
                            linearLayout110.setGravity(16);
                            int i2112 = (int) (6 * f2);
                            linearLayout110.setPadding(0, i2112, 0, i2112);
                            imageView = new ImageView(this);
                            if (z6) {
                                i4 = R.drawable.ic_check;
                            } else {
                                i4 = R.drawable.ic_close;
                            }
                            imageView.setImageResource(i4);
                            if (z6) {
                                i5 = -11930;
                            } else {
                                i5 = 1728053247;
                            }
                            imageView.setColorFilter(i5);
                            if (z6) {
                                imageView.setBackgroundResource(R.drawable.premium_check_bg);
                            }
                            int i2113 = (int) (5 * f2);
                            imageView.setPadding(i2113, i2113, i2113, i2113);
                            imageView.setContentDescription(null);
                            str13 = str4;
                            no noVar13 = noVar2;
                            int i2114 = (int) (24 * f2);
                            linearLayout110.addView(imageView, new LinearLayout.LayoutParams(i2114, i2114));
                            TextView textView110 = new TextView(this);
                            textView110.setText(charSequenceA);
                            textView110.setTextSize(14.5f);
                            if (z6) {
                                color = getColor(R.color.text_primary);
                            } else {
                                color = getColor(R.color.text_tertiary);
                            }
                            textView110.setTextColor(color);
                            LinearLayout.LayoutParams layoutParams111 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                            layoutParams111.setMarginStart(i);
                            linearLayout110.addView(textView110, layoutParams111);
                            linearLayout.addView(linearLayout110);
                            str11 = str5;
                            noVar2 = noVar13;
                        }
                        break;
                    case -1165461084:
                        str4 = str13;
                        if (str15.equals("priority")) {
                            string = getString(R.string.premium_benefit_priority);
                            xv1.e(string, "getString(...)");
                            charSequenceA = string;
                            str5 = str11;
                            LinearLayout linearLayout111 = new LinearLayout(this);
                            linearLayout111.setOrientation(0);
                            linearLayout111.setGravity(16);
                            int i2115 = (int) (6 * f2);
                            linearLayout111.setPadding(0, i2115, 0, i2115);
                            imageView = new ImageView(this);
                            if (z6) {
                                i4 = R.drawable.ic_check;
                            } else {
                                i4 = R.drawable.ic_close;
                            }
                            imageView.setImageResource(i4);
                            if (z6) {
                                i5 = -11930;
                            } else {
                                i5 = 1728053247;
                            }
                            imageView.setColorFilter(i5);
                            if (z6) {
                                imageView.setBackgroundResource(R.drawable.premium_check_bg);
                            }
                            int i2116 = (int) (5 * f2);
                            imageView.setPadding(i2116, i2116, i2116, i2116);
                            imageView.setContentDescription(null);
                            str13 = str4;
                            no noVar14 = noVar2;
                            int i2117 = (int) (24 * f2);
                            linearLayout111.addView(imageView, new LinearLayout.LayoutParams(i2117, i2117));
                            TextView textView111 = new TextView(this);
                            textView111.setText(charSequenceA);
                            textView111.setTextSize(14.5f);
                            if (z6) {
                                color = getColor(R.color.text_primary);
                            } else {
                                color = getColor(R.color.text_tertiary);
                            }
                            textView111.setTextColor(color);
                            LinearLayout.LayoutParams layoutParams112 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                            layoutParams112.setMarginStart(i);
                            linearLayout111.addView(textView111, layoutParams112);
                            linearLayout.addView(linearLayout111);
                            str11 = str5;
                            noVar2 = noVar14;
                        }
                        str5 = str11;
                        str13 = str4;
                        str11 = str5;
                        break;
                    case -1040323278:
                        str4 = str13;
                        if (str15.equals("no_ads")) {
                            string = getString(R.string.premium_benefit_ads);
                            xv1.e(string, "getString(...)");
                            charSequenceA = string;
                            str5 = str11;
                            LinearLayout linearLayout112 = new LinearLayout(this);
                            linearLayout112.setOrientation(0);
                            linearLayout112.setGravity(16);
                            int i2118 = (int) (6 * f2);
                            linearLayout112.setPadding(0, i2118, 0, i2118);
                            imageView = new ImageView(this);
                            if (z6) {
                                i4 = R.drawable.ic_check;
                            } else {
                                i4 = R.drawable.ic_close;
                            }
                            imageView.setImageResource(i4);
                            if (z6) {
                                i5 = -11930;
                            } else {
                                i5 = 1728053247;
                            }
                            imageView.setColorFilter(i5);
                            if (z6) {
                                imageView.setBackgroundResource(R.drawable.premium_check_bg);
                            }
                            int i2119 = (int) (5 * f2);
                            imageView.setPadding(i2119, i2119, i2119, i2119);
                            imageView.setContentDescription(null);
                            str13 = str4;
                            no noVar15 = noVar2;
                            int i21110 = (int) (24 * f2);
                            linearLayout112.addView(imageView, new LinearLayout.LayoutParams(i21110, i21110));
                            TextView textView112 = new TextView(this);
                            textView112.setText(charSequenceA);
                            textView112.setTextSize(14.5f);
                            if (z6) {
                                color = getColor(R.color.text_primary);
                            } else {
                                color = getColor(R.color.text_tertiary);
                            }
                            textView112.setTextColor(color);
                            LinearLayout.LayoutParams layoutParams113 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                            layoutParams113.setMarginStart(i);
                            linearLayout112.addView(textView112, layoutParams113);
                            linearLayout.addView(linearLayout112);
                            str11 = str5;
                            noVar2 = noVar15;
                        }
                        str5 = str11;
                        str13 = str4;
                        str11 = str5;
                        break;
                    case -1002263574:
                        str4 = str13;
                        if (str15.equals("profiles")) {
                            str5 = str11;
                            str13 = str4;
                            str11 = str5;
                        } else {
                            i2 = noVar2.e;
                            if (i2 > 0) {
                                charSequenceA = on1.a(getString(R.string.premium_benefit_profiles_fmt, Integer.valueOf(i2)), 0);
                                xv1.e(charSequenceA, "fromHtml(...)");
                                str5 = str11;
                                LinearLayout linearLayout113 = new LinearLayout(this);
                                linearLayout113.setOrientation(0);
                                linearLayout113.setGravity(16);
                                int i21111 = (int) (6 * f2);
                                linearLayout113.setPadding(0, i21111, 0, i21111);
                                imageView = new ImageView(this);
                                if (z6) {
                                    i4 = R.drawable.ic_check;
                                } else {
                                    i4 = R.drawable.ic_close;
                                }
                                imageView.setImageResource(i4);
                                if (z6) {
                                    i5 = -11930;
                                } else {
                                    i5 = 1728053247;
                                }
                                imageView.setColorFilter(i5);
                                if (z6) {
                                    imageView.setBackgroundResource(R.drawable.premium_check_bg);
                                }
                                int i21112 = (int) (5 * f2);
                                imageView.setPadding(i21112, i21112, i21112, i21112);
                                imageView.setContentDescription(null);
                                str13 = str4;
                                no noVar16 = noVar2;
                                int i21113 = (int) (24 * f2);
                                linearLayout113.addView(imageView, new LinearLayout.LayoutParams(i21113, i21113));
                                TextView textView113 = new TextView(this);
                                textView113.setText(charSequenceA);
                                textView113.setTextSize(14.5f);
                                if (z6) {
                                    color = getColor(R.color.text_primary);
                                } else {
                                    color = getColor(R.color.text_tertiary);
                                }
                                textView113.setTextColor(color);
                                LinearLayout.LayoutParams layoutParams114 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                layoutParams114.setMarginStart(i);
                                linearLayout113.addView(textView113, layoutParams114);
                                linearLayout.addView(linearLayout113);
                                str11 = str5;
                                noVar2 = noVar16;
                            } else {
                                str13 = str4;
                            }
                        }
                        break;
                    case -892481550:
                        str6 = str12;
                        str4 = str13;
                        if (str15.equals("status")) {
                            str7 = noVar2.a;
                            xv1.f(str7, "tier");
                            if (str7.equals("founders")) {
                                i3 = R.string.premium_tier_founders;
                            } else {
                                i3 = R.string.premium_tier_vip;
                            }
                            charSequenceA = on1.a(getString(R.string.premium_benefit_status_fmt, getString(i3)), 0);
                            xv1.e(charSequenceA, "fromHtml(...)");
                            str12 = str6;
                            str5 = str11;
                            LinearLayout linearLayout114 = new LinearLayout(this);
                            linearLayout114.setOrientation(0);
                            linearLayout114.setGravity(16);
                            int i21114 = (int) (6 * f2);
                            linearLayout114.setPadding(0, i21114, 0, i21114);
                            imageView = new ImageView(this);
                            if (z6) {
                                i4 = R.drawable.ic_check;
                            } else {
                                i4 = R.drawable.ic_close;
                            }
                            imageView.setImageResource(i4);
                            if (z6) {
                                i5 = -11930;
                            } else {
                                i5 = 1728053247;
                            }
                            imageView.setColorFilter(i5);
                            if (z6) {
                                imageView.setBackgroundResource(R.drawable.premium_check_bg);
                            }
                            int i21115 = (int) (5 * f2);
                            imageView.setPadding(i21115, i21115, i21115, i21115);
                            imageView.setContentDescription(null);
                            str13 = str4;
                            no noVar17 = noVar2;
                            int i21116 = (int) (24 * f2);
                            linearLayout114.addView(imageView, new LinearLayout.LayoutParams(i21116, i21116));
                            TextView textView114 = new TextView(this);
                            textView114.setText(charSequenceA);
                            textView114.setTextSize(14.5f);
                            if (z6) {
                                color = getColor(R.color.text_primary);
                            } else {
                                color = getColor(R.color.text_tertiary);
                            }
                            textView114.setTextColor(color);
                            LinearLayout.LayoutParams layoutParams115 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                            layoutParams115.setMarginStart(i);
                            linearLayout114.addView(textView114, layoutParams115);
                            linearLayout.addView(linearLayout114);
                            str11 = str5;
                            noVar2 = noVar17;
                        }
                        str12 = str6;
                        str5 = str11;
                        str13 = str4;
                        str11 = str5;
                        break;
                    case -234430262:
                        str6 = str12;
                        str4 = str13;
                        if (str15.equals(str6)) {
                            String string6 = getString(R.string.premium_benefit_lifetime);
                            xv1.e(string6, "getString(...)");
                            charSequenceA = string6;
                            str12 = str6;
                            str5 = str11;
                            LinearLayout linearLayout115 = new LinearLayout(this);
                            linearLayout115.setOrientation(0);
                            linearLayout115.setGravity(16);
                            int i21117 = (int) (6 * f2);
                            linearLayout115.setPadding(0, i21117, 0, i21117);
                            imageView = new ImageView(this);
                            if (z6) {
                                i4 = R.drawable.ic_check;
                            } else {
                                i4 = R.drawable.ic_close;
                            }
                            imageView.setImageResource(i4);
                            if (z6) {
                                i5 = -11930;
                            } else {
                                i5 = 1728053247;
                            }
                            imageView.setColorFilter(i5);
                            if (z6) {
                                imageView.setBackgroundResource(R.drawable.premium_check_bg);
                            }
                            int i21118 = (int) (5 * f2);
                            imageView.setPadding(i21118, i21118, i21118, i21118);
                            imageView.setContentDescription(null);
                            str13 = str4;
                            no noVar18 = noVar2;
                            int i21119 = (int) (24 * f2);
                            linearLayout115.addView(imageView, new LinearLayout.LayoutParams(i21119, i21119));
                            TextView textView115 = new TextView(this);
                            textView115.setText(charSequenceA);
                            textView115.setTextSize(14.5f);
                            if (z6) {
                                color = getColor(R.color.text_primary);
                            } else {
                                color = getColor(R.color.text_tertiary);
                            }
                            textView115.setTextColor(color);
                            LinearLayout.LayoutParams layoutParams116 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                            layoutParams116.setMarginStart(i);
                            linearLayout115.addView(textView115, layoutParams116);
                            linearLayout.addView(linearLayout115);
                            str11 = str5;
                            noVar2 = noVar18;
                        }
                        str12 = str6;
                        str5 = str11;
                        str13 = str4;
                        str11 = str5;
                        break;
                    case 1559801053:
                        str4 = str13;
                        if (str15.equals(str4)) {
                            charSequenceA = on1.a(getString(R.string.premium_benefit_devices_fmt, Integer.valueOf(noVar2.c)), 0);
                            xv1.e(charSequenceA, "fromHtml(...)");
                            str5 = str11;
                            LinearLayout linearLayout116 = new LinearLayout(this);
                            linearLayout116.setOrientation(0);
                            linearLayout116.setGravity(16);
                            int i211110 = (int) (6 * f2);
                            linearLayout116.setPadding(0, i211110, 0, i211110);
                            imageView = new ImageView(this);
                            if (z6) {
                                i4 = R.drawable.ic_check;
                            } else {
                                i4 = R.drawable.ic_close;
                            }
                            imageView.setImageResource(i4);
                            if (z6) {
                                i5 = -11930;
                            } else {
                                i5 = 1728053247;
                            }
                            imageView.setColorFilter(i5);
                            if (z6) {
                                imageView.setBackgroundResource(R.drawable.premium_check_bg);
                            }
                            int i211111 = (int) (5 * f2);
                            imageView.setPadding(i211111, i211111, i211111, i211111);
                            imageView.setContentDescription(null);
                            str13 = str4;
                            no noVar19 = noVar2;
                            int i211112 = (int) (24 * f2);
                            linearLayout116.addView(imageView, new LinearLayout.LayoutParams(i211112, i211112));
                            TextView textView116 = new TextView(this);
                            textView116.setText(charSequenceA);
                            textView116.setTextSize(14.5f);
                            if (z6) {
                                color = getColor(R.color.text_primary);
                            } else {
                                color = getColor(R.color.text_tertiary);
                            }
                            textView116.setTextColor(color);
                            LinearLayout.LayoutParams layoutParams117 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                            layoutParams117.setMarginStart(i);
                            linearLayout116.addView(textView116, layoutParams117);
                            linearLayout.addView(linearLayout116);
                            str11 = str5;
                            noVar2 = noVar19;
                        }
                        str5 = str11;
                        str13 = str4;
                        str11 = str5;
                        break;
                    default:
                        str4 = str13;
                        str5 = str11;
                        str13 = str4;
                        str11 = str5;
                        break;
                }
                z5 = true;
            }
            str11 = str11;
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
            if (r34.getChildCount() > 0) {
                layoutParams.topMargin = i;
            }
            r34.addView(linearLayout, layoutParams);
            goVar3 = goVar;
            r13 = r34;
            it = it9;
            r5 = r37;
            str12 = str12;
            str13 = str13;
        }
        r2 = r13;
        if (K()) {
            xn4.h(r2, 18.0f, 4);
        }
    }

    public final CharSequence H() {
        Object objA;
        ClipData.Item itemAt;
        try {
            Object systemService = getSystemService("clipboard");
            xv1.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
            objA = (primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null) ? null : itemAt.coerceToText(this);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        return (CharSequence) (objA instanceof dm3 ? null : objA);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    public final void J(Intent intent) {
        Uri data;
        String string;
        String string2;
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        if (k24.n(data.getScheme(), "lightning") || k24.n(data.getScheme(), "lnurlw")) {
            String string3 = data.toString();
            if (string3 == null || (string2 = string3.toString()) == null || (string = c24.p0(string2).toString()) == null) {
                string = null;
            } else {
                b92 b92VarA = b56.a(t00.x("(?i)lnurl1[0-9a-z]{20,}", "compile(...)", string, "matcher(...)"), 0, string);
                if (b92VarA != null) {
                    string = b92VarA.c();
                } else if (!k24.u(string, "lnurlw://", true)) {
                    string = null;
                }
            }
            if (string == null) {
                return;
            }
            intent.setData(null);
            if (!j93.a.z(this)) {
                df6.o(this, R.string.premium_sign_in_needed, true);
                return;
            }
            go goVar = this.s0;
            if (goVar == null) {
                this.E0 = string;
            } else if (goVar == null || goVar.m) {
                O(this, null, string, 1);
            } else {
                L(string);
            }
        }
    }

    public final boolean K() {
        return ((Boolean) this.r0.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00b9  */
    public final void L(String str) {
        String string;
        float f = getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(this);
        textView.setText(R.string.voucher_ln_steps);
        textView.setTextColor(getColor(R.color.text_secondary));
        textView.setTextSize(14.0f);
        textView.setLineSpacing(0.0f, 1.3f);
        linearLayout.addView(textView);
        EditText editText = new EditText(this);
        editText.setHint(getString(R.string.voucher_ln_hint));
        editText.setSingleLine();
        editText.setInputType(524289);
        editText.setTypeface(Typeface.MONOSPACE);
        editText.setTextSize(13.0f);
        editText.setBackgroundResource(R.drawable.search_box_bg);
        editText.setTextColor(getColor(R.color.text_primary));
        editText.setHintTextColor(getColor(R.color.text_tertiary));
        int i = (int) (14 * f);
        int i2 = (int) (12 * f);
        editText.setPadding(i, i2, i, i2);
        if (str == null) {
            CharSequence charSequenceH = H();
            if (charSequenceH == null || (string = charSequenceH.toString()) == null || (str = c24.p0(string).toString()) == null) {
                str = null;
            } else {
                b92 b92VarA = b56.a(t00.x("(?i)lnurl1[0-9a-z]{20,}", "compile(...)", str, "matcher(...)"), 0, str);
                if (b92VarA != null) {
                    str = b92VarA.c();
                } else if (!k24.u(str, "lnurlw://", true)) {
                    str = null;
                }
            }
            if (str == null) {
                str = "";
            }
        }
        editText.setText(str);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = i;
        linearLayout.addView(editText, layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.addView(M(this, f, R.string.voucher_paste, new s(this, editText, 20)));
        TextView textViewM = M(this, f, R.string.voucher_open_azteco, new r93(this, 4));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        int i3 = (int) (10 * f);
        layoutParams2.setMarginStart(i3);
        linearLayout2.addView(textViewM, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = i3;
        linearLayout.addView(linearLayout2, layoutParams3);
        yh3 yh3Var = new yh3();
        String string2 = getString(R.string.voucher_lightning);
        String string3 = getString(R.string.voucher_redeem);
        String string4 = getString(android.R.string.cancel);
        xv1.c(string2);
        xv1.c(string3);
        Dialog dialogU = df6.u(this, string2, null, linearLayout, string3, new m3(editText, (zc) this, yh3Var, 11), false, string4, null, null, null, false, 3844);
        yh3Var.R = dialogU;
        dialogU.show();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0086, code lost:
    
        if (r10 == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object N(java.lang.String r9, defpackage.sj0 r10) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.ui.PremiumActivity.N(java.lang.String, sj0):java.lang.Object");
    }

    public final void P(String str) {
        String strD = j93.a.d(this);
        if (strD == null) {
            return;
        }
        df6.o(this, R.string.voucher_ln_redeeming, false);
        l46.c(pi5.a(this), null, new j3(strD, str, this, null, 19), 3);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015b  */
    /* JADX WARN: Code duplicated, block: B:101:0x015d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0164  */
    /* JADX WARN: Code duplicated, block: B:108:0x0169  */
    /* JADX WARN: Code duplicated, block: B:110:0x016d  */
    /* JADX WARN: Code duplicated, block: B:111:0x016f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0177  */
    /* JADX WARN: Code duplicated, block: B:116:0x0181  */
    /* JADX WARN: Code duplicated, block: B:117:0x0184  */
    /* JADX WARN: Code duplicated, block: B:119:0x0187 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x018a  */
    /* JADX WARN: Code duplicated, block: B:124:0x019d  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:130:0x01af  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:135:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:140:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:144:0x01de  */
    /* JADX WARN: Code duplicated, block: B:145:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:148:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:154:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:156:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:157:0x0200  */
    /* JADX WARN: Code duplicated, block: B:160:0x0208  */
    /* JADX WARN: Code duplicated, block: B:162:0x020c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0214  */
    /* JADX WARN: Code duplicated, block: B:168:0x0217  */
    /* JADX WARN: Code duplicated, block: B:169:0x0219  */
    /* JADX WARN: Code duplicated, block: B:172:0x0221  */
    /* JADX WARN: Code duplicated, block: B:174:0x0225  */
    /* JADX WARN: Code duplicated, block: B:178:0x022e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0234 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:185:0x023d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0240  */
    /* JADX WARN: Code duplicated, block: B:190:0x0245 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x0247  */
    /* JADX WARN: Code duplicated, block: B:194:0x024d  */
    /* JADX WARN: Code duplicated, block: B:196:0x0250  */
    /* JADX WARN: Code duplicated, block: B:197:0x0252  */
    /* JADX WARN: Code duplicated, block: B:216:0x0296  */
    /* JADX WARN: Code duplicated, block: B:219:0x029a  */
    /* JADX WARN: Code duplicated, block: B:226:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:229:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:231:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:232:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:235:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:240:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:242:0x02db  */
    /* JADX WARN: Code duplicated, block: B:243:0x02df  */
    /* JADX WARN: Code duplicated, block: B:246:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:248:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:249:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:252:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:254:0x0300  */
    /* JADX WARN: Code duplicated, block: B:255:0x030e  */
    /* JADX WARN: Code duplicated, block: B:261:0x0325 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:262:0x0327  */
    /* JADX WARN: Code duplicated, block: B:264:0x032b  */
    /* JADX WARN: Code duplicated, block: B:266:0x032f  */
    /* JADX WARN: Code duplicated, block: B:267:0x0341 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:268:0x0343  */
    /* JADX WARN: Code duplicated, block: B:270:0x0349  */
    /* JADX WARN: Code duplicated, block: B:271:0x034d  */
    /* JADX WARN: Code duplicated, block: B:273:0x0352  */
    /* JADX WARN: Code duplicated, block: B:278:0x035e  */
    /* JADX WARN: Code duplicated, block: B:280:0x036c  */
    /* JADX WARN: Code duplicated, block: B:281:0x036e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:283:0x0382 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:284:0x0384 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:288:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:290:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:298:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:299:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:312:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:313:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:316:0x0404  */
    /* JADX WARN: Code duplicated, block: B:321:0x0416  */
    /* JADX WARN: Code duplicated, block: B:324:0x0421  */
    /* JADX WARN: Code duplicated, block: B:326:0x045b  */
    /* JADX WARN: Code duplicated, block: B:328:0x0497  */
    /* JADX WARN: Code duplicated, block: B:331:0x04b9 A[Catch: all -> 0x04c1, TryCatch #0 {all -> 0x04c1, blocks: (B:329:0x04b5, B:331:0x04b9, B:334:0x04c3, B:335:0x04c6), top: B:430:0x04b5 }] */
    /* JADX WARN: Code duplicated, block: B:334:0x04c3 A[Catch: all -> 0x04c1, TryCatch #0 {all -> 0x04c1, blocks: (B:329:0x04b5, B:331:0x04b9, B:334:0x04c3, B:335:0x04c6), top: B:430:0x04b5 }] */
    /* JADX WARN: Code duplicated, block: B:337:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:339:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:341:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:348:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:350:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:351:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:354:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:356:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:359:0x050c  */
    /* JADX WARN: Code duplicated, block: B:361:0x0510  */
    /* JADX WARN: Code duplicated, block: B:363:0x0518  */
    /* JADX WARN: Code duplicated, block: B:365:0x051c  */
    /* JADX WARN: Code duplicated, block: B:366:0x051f  */
    /* JADX WARN: Code duplicated, block: B:368:0x0523  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:370:0x0527  */
    /* JADX WARN: Code duplicated, block: B:373:0x053e  */
    /* JADX WARN: Code duplicated, block: B:376:0x0552  */
    /* JADX WARN: Code duplicated, block: B:377:0x0555  */
    /* JADX WARN: Code duplicated, block: B:379:0x0558  */
    /* JADX WARN: Code duplicated, block: B:381:0x055c  */
    /* JADX WARN: Code duplicated, block: B:383:0x0564  */
    /* JADX WARN: Code duplicated, block: B:385:0x0579  */
    /* JADX WARN: Code duplicated, block: B:387:0x057d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:388:0x057e  */
    /* JADX WARN: Code duplicated, block: B:390:0x0582  */
    /* JADX WARN: Code duplicated, block: B:392:0x0586  */
    /* JADX WARN: Code duplicated, block: B:394:0x058a  */
    /* JADX WARN: Code duplicated, block: B:396:0x058e  */
    /* JADX WARN: Code duplicated, block: B:398:0x0592  */
    /* JADX WARN: Code duplicated, block: B:400:0x0596  */
    /* JADX WARN: Code duplicated, block: B:402:0x059a  */
    /* JADX WARN: Code duplicated, block: B:404:0x059e  */
    /* JADX WARN: Code duplicated, block: B:406:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:408:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:410:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:412:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:414:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:416:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:418:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:420:0x05be  */
    /* JADX WARN: Code duplicated, block: B:422:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:438:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:77:0x0126 A[EDGE_INSN: B:77:0x0126->B:78:0x0127 BREAK  A[LOOP:0: B:72:0x0110->B:433:?]] */
    /* JADX WARN: Code duplicated, block: B:87:0x013c  */
    /* JADX WARN: Code duplicated, block: B:94:0x014d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0158  */
    public final void Q() {
        int i;
        String str;
        boolean z;
        String strC;
        String str2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        d5 d5Var;
        int i2;
        d5 d5Var2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String str3;
        int i3;
        d5 d5Var3;
        d5 d5Var4;
        d5 d5Var5;
        int i4;
        d5 d5Var6;
        int i5;
        d5 d5Var7;
        int i6;
        d5 d5Var8;
        int i7;
        d5 d5Var9;
        int i8;
        d5 d5Var10;
        int i9;
        d5 d5Var11;
        boolean z6;
        int i10;
        d5 d5Var12;
        int i11;
        d5 d5Var13;
        d5 d5Var14;
        int i12;
        int i13;
        String str4;
        d5 d5Var15;
        ViewParent parent;
        ViewGroup viewGroup;
        d5 d5Var16;
        View view;
        d5 d5Var17;
        d5 d5Var18;
        LinearLayout linearLayout;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        d5 d5Var19;
        d5 d5Var20;
        go goVar;
        String str5;
        int i14;
        d5 d5Var21;
        d5 d5Var22;
        d5 d5Var23;
        d5 d5Var24;
        d5 d5Var25;
        int i15;
        int i16;
        boolean z7;
        int i17;
        boolean z8;
        List list;
        Object next;
        int i18;
        boolean z9;
        int i19;
        d5 d5Var26;
        int size;
        List list2;
        List list3;
        j93 j93Var = j93.a;
        boolean z10 = j93Var.z(this);
        go goVar2 = this.s0;
        boolean zA = (goVar2 == null || !z10) ? j93Var.A(this) : goVar2.c;
        if (goVar2 != null) {
            boolean z11 = goVar2.c;
            if (z10 && z11 != j93Var.A(this)) {
                j93Var.Q(goVar2.j, this, z11, false);
            }
        }
        if (goVar2 != null) {
            d5 d5Var27 = this.q0;
            if (d5Var27 == null) {
                xv1.q("binding");
                throw null;
            }
            TextView textView = d5Var27.s;
            double d = goVar2.b;
            textView.setText(getString(R.string.premium_price_fmt, d == Math.floor(d) ? String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)) : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1))));
        }
        d5 d5Var28 = this.q0;
        if (d5Var28 == null) {
            xv1.q("binding");
            throw null;
        }
        LinearLayout linearLayout2 = d5Var28.t;
        if (zA) {
            i = 8;
        } else {
            List list4 = goVar2 != null ? goVar2.i : null;
            if (list4 == null || list4.isEmpty()) {
                i = 0;
            } else {
                i = 8;
            }
        }
        linearLayout2.setVisibility(i);
        d5 d5Var29 = this.q0;
        if (d5Var29 == null) {
            xv1.q("binding");
            throw null;
        }
        d5Var29.C.setVisibility(zA ? 8 : 0);
        d5 d5Var30 = this.q0;
        if (d5Var30 == null) {
            xv1.q("binding");
            throw null;
        }
        d5Var30.u.setVisibility(zA ? 0 : 8);
        SharedPreferences sharedPreferences = getSharedPreferences("clipbox_premium", 0);
        String string = sharedPreferences.getString("invoice", null);
        if (string != null) {
            str = "binding";
            if (System.currentTimeMillis() - sharedPreferences.getLong("at", 0L) > 10800000) {
                getSharedPreferences("clipbox_premium", 0).edit().clear().apply();
            }
            if (string != null) {
                z = true;
            } else {
                z = false;
            }
            if (goVar2 == null && z10) {
                strC = goVar2.j;
            } else {
                strC = j93Var.c(this);
            }
            str2 = strC;
            if (goVar2 != null && (list3 = goVar2.i) != null && !list3.isEmpty()) {
                Iterator it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = false;
                        break;
                    } else if (xv1.a(((no) it.next()).a, "founders")) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
            if (z10 || goVar2 == null || !goVar2.a || (zA && (!z2 || str2.equals("founders")))) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (zA && !str2.equals("founders")) {
                this.z0 = "founders";
            }
            F(goVar2, zA, str2);
            if (zA) {
                z4 = false;
            } else {
                if (goVar2 != null || (list2 = goVar2.i) == null) {
                    size = 0;
                } else {
                    size = list2.size();
                }
                if (size >= 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            if (!z4 || zA) {
                z5 = false;
            } else {
                z5 = true;
            }
            d5Var = this.q0;
            if (d5Var != null) {
                xv1.q(str);
                throw null;
            }
            LinearLayout linearLayout3 = d5Var.c;
            if (z5) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            linearLayout3.setVisibility(i2);
            d5Var2 = this.q0;
            if (d5Var2 != null) {
                xv1.q(str);
                throw null;
            }
            layoutParams = d5Var2.b.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                i19 = (int) ((z5 ? 22 : 2) * getResources().getDisplayMetrics().density);
                if (marginLayoutParams.topMargin != i19) {
                    marginLayoutParams.topMargin = i19;
                    d5Var26 = this.q0;
                    if (d5Var26 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    d5Var26.b.setLayoutParams(marginLayoutParams);
                }
            }
            if (zA) {
                str3 = str2;
            } else {
                str3 = "";
            }
            if (str3.equals("founders")) {
                i3 = R.drawable.ic_badge_founders;
            } else {
                i3 = R.drawable.ic_crown;
            }
            d5Var3 = this.q0;
            if (d5Var3 != null) {
                xv1.q(str);
                throw null;
            }
            d5Var3.d.setImageResource(i3);
            d5Var4 = this.q0;
            if (d5Var4 != null) {
                xv1.q(str);
                throw null;
            }
            d5Var4.z.setImageResource(i3);
            d5Var5 = this.q0;
            if (d5Var5 != null) {
                xv1.q(str);
                throw null;
            }
            LinearLayout linearLayout4 = (LinearLayout) d5Var5.w.a;
            if (z10) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            linearLayout4.setVisibility(i4);
            d5Var6 = this.q0;
            if (d5Var6 != null) {
                xv1.q(str);
                throw null;
            }
            LinearLayout linearLayout5 = (LinearLayout) d5Var6.e.a;
            if (z10) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            linearLayout5.setVisibility(i5);
            d5Var7 = this.q0;
            if (d5Var7 != null) {
                xv1.q(str);
                throw null;
            }
            LinearLayout linearLayout6 = d5Var7.l;
            if (z3) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            linearLayout6.setVisibility(i6);
            d5Var8 = this.q0;
            if (d5Var8 != null) {
                xv1.q(str);
                throw null;
            }
            LinearLayout linearLayout7 = d5Var8.i;
            if (z3) {
                if (goVar2 != null || goVar2.l) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                if (z9) {
                    i7 = 8;
                } else {
                    i7 = 0;
                }
            } else {
                i7 = 8;
            }
            linearLayout7.setVisibility(i7);
            d5Var9 = this.q0;
            if (d5Var9 != null) {
                xv1.q(str);
                throw null;
            }
            LinearLayout linearLayout8 = d5Var9.p;
            if (z3) {
                if (goVar2 != null || goVar2.n) {
                    if (K() && (goVar2 == null || goVar2.l)) {
                        i16 = 1;
                    } else {
                        i16 = 0;
                    }
                    if (goVar2 != null || goVar2.m) {
                        if (goVar2 != null || goVar2.l) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        if (z7) {
                            if (goVar2 != null || (list = goVar2.i) == null) {
                                z8 = false;
                            } else {
                                Iterator it2 = list.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it2.next();
                                } while (!xv1.a(((no) next).a, "founders"));
                                no noVar = (no) next;
                                if (noVar == null) {
                                    z8 = false;
                                } else {
                                    double d2 = noVar.b;
                                    Double d3 = (Double) goVar2.k.get("founders");
                                    if ((d3 != null ? d3.doubleValue() : d2) >= d2 - 0.01d) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                }
                            }
                            if (!z8) {
                                i17 = 0;
                            }
                        }
                        i17 = 1;
                    } else {
                        i17 = 0;
                    }
                    i18 = i16 + i17;
                } else {
                    i18 = 0;
                }
                if (i18 <= 0 || R(goVar2)) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
            } else {
                i8 = 8;
            }
            linearLayout8.setVisibility(i8);
            d5Var10 = this.q0;
            if (d5Var10 != null) {
                xv1.q(str);
                throw null;
            }
            TextView textView2 = (TextView) d5Var10.n.e;
            if (R(goVar2)) {
                i9 = R.string.voucher_self_sub;
            } else {
                i9 = R.string.premium_voucher_sub;
            }
            textView2.setText(i9);
            d5Var11 = this.q0;
            if (d5Var11 != null) {
                xv1.q(str);
                throw null;
            }
            TextView textView3 = (TextView) d5Var11.j.e;
            if (goVar2 != null || goVar2.l) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (z6) {
                i10 = R.string.premium_pay_crypto_sub_plain;
            } else {
                i10 = R.string.premium_pay_crypto_sub;
            }
            textView3.setText(i10);
            d5Var12 = this.q0;
            if (d5Var12 != null) {
                xv1.q(str);
                throw null;
            }
            TextView textView4 = d5Var12.m;
            if (z3) {
                i11 = 0;
            } else {
                i11 = 4;
            }
            textView4.setVisibility(i11);
            d5Var13 = this.q0;
            if (d5Var13 != null) {
                xv1.q(str);
                throw null;
            }
            d5Var13.f.setVisibility(8);
            if (!z10) {
                String string2 = getString(R.string.premium_sign_in_hint);
                xv1.e(string2, "getString(...)");
                U(string2);
            } else if (!zA && goVar2 != null && !goVar2.a) {
                String string3 = getString(R.string.premium_not_open);
                xv1.e(string3, "getString(...)");
                U(string3);
            }
            if (!zA) {
                if (goVar2 != null) {
                    i15 = goVar2.d;
                } else {
                    i15 = 0;
                }
                if (i15 == 1) {
                    String string4 = getString(R.string.premium_state_confirming_body);
                    xv1.e(string4, "getString(...)");
                    Y(string4, R.string.premium_state_confirming_title, false);
                } else if (zA) {
                    if (str2.equals("founders")) {
                        i12 = R.string.premium_state_founders_title;
                    } else {
                        i12 = R.string.premium_state_vip_title;
                    }
                    if (goVar2 == null) {
                        i13 = R.string.premium_state_vip_body;
                    } else {
                        i13 = R.string.premium_state_vip_body;
                    }
                    String string5 = getString(i13);
                    xv1.e(string5, "getString(...)");
                    Y(string5, i12, false);
                } else if (!z) {
                    if (goVar2 == null) {
                        d5Var14 = this.q0;
                        if (d5Var14 != null) {
                            xv1.q(str);
                            throw null;
                        }
                        d5Var14.y.setVisibility(8);
                    } else {
                        d5Var14 = this.q0;
                        if (d5Var14 != null) {
                            xv1.q(str);
                            throw null;
                        }
                        d5Var14.y.setVisibility(8);
                    }
                } else if (goVar2 == null) {
                    d5Var14 = this.q0;
                    if (d5Var14 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    d5Var14.y.setVisibility(8);
                } else {
                    d5Var14 = this.q0;
                    if (d5Var14 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    d5Var14.y.setVisibility(8);
                }
            } else if (zA) {
                if (str2.equals("founders")) {
                    i12 = R.string.premium_state_founders_title;
                } else {
                    i12 = R.string.premium_state_vip_title;
                }
                if (goVar2 == null && goVar2.e && goVar2.d == 0) {
                    i13 = R.string.premium_state_admin_body;
                } else {
                    i13 = R.string.premium_state_vip_body;
                }
                String string6 = getString(i13);
                xv1.e(string6, "getString(...)");
                Y(string6, i12, false);
            } else if (!z && z3) {
                String string7 = getString(R.string.premium_state_waiting_body);
                xv1.e(string7, "getString(...)");
                Y(string7, R.string.premium_state_waiting_title, true);
            } else if (goVar2 == null && z10) {
                double d4 = goVar2.f + goVar2.g;
                if (d4 > 0.0d) {
                    String string8 = getString(R.string.premium_state_partial_body_fmt, o26.h(d4), o26.h(goVar2.h));
                    xv1.e(string8, "getString(...)");
                    Y(string8, R.string.premium_state_partial_title, false);
                } else {
                    d5Var14 = this.q0;
                    if (d5Var14 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    d5Var14.y.setVisibility(8);
                }
            } else {
                d5Var14 = this.q0;
                if (d5Var14 != null) {
                    xv1.q(str);
                    throw null;
                }
                d5Var14.y.setVisibility(8);
            }
            if (K() && z3 && !this.x0) {
                this.x0 = true;
                d5Var25 = this.q0;
                if (d5Var25 != null) {
                    xv1.q(str);
                    throw null;
                }
                ((LinearLayout) d5Var25.j.a).post(new l93(this, 0));
            }
            if ((zA && !this.u0) || (str2.equals("founders") && (str4 = this.C0) != null && !str4.equals("founders"))) {
                goVar = this.s0;
                if (goVar != null) {
                    str5 = goVar.j;
                } else {
                    str5 = null;
                }
                if (!xv1.a(str5, "founders") || j93.a.c(this).equals("founders")) {
                    i14 = R.string.premium_now_founders;
                } else {
                    i14 = R.string.premium_now_vip;
                }
                df6.o(this, i14, true);
                d5Var21 = this.q0;
                if (d5Var21 == null) {
                    xv1.q(str);
                    throw null;
                }
                LinearLayout linearLayout9 = d5Var21.y;
                linearLayout9.setScaleX(0.92f);
                linearLayout9.setScaleY(0.92f);
                linearLayout9.setAlpha(0.0f);
                linearLayout9.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(new OvershootInterpolator(1.6f)).start();
                d5Var22 = this.q0;
                if (d5Var22 == null) {
                    xv1.q(str);
                    throw null;
                }
                LinearLayout linearLayout10 = d5Var22.u;
                linearLayout10.setScaleX(0.6f);
                linearLayout10.setScaleY(0.6f);
                linearLayout10.setAlpha(0.0f);
                linearLayout10.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setStartDelay(180L).setDuration(460L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                d5Var23 = this.q0;
                if (d5Var23 == null) {
                    xv1.q(str);
                    throw null;
                }
                d5Var23.d.animate().rotationBy(360.0f).setDuration(700L).setInterpolator(new DecelerateInterpolator()).start();
                try {
                    d5Var24 = this.q0;
                    if (d5Var24 == null) {
                        xv1.q(str);
                        throw null;
                    }
                    d5Var24.a.performHapticFeedback(16);
                } catch (Throwable th) {
                    o56.a(th);
                }
            }
            if (goVar2 != null && z10) {
                this.C0 = str2;
            }
            this.u0 = zA;
            d5Var15 = this.q0;
            if (d5Var15 != null) {
                xv1.q(str);
                throw null;
            }
            parent = d5Var15.y.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup == null) {
                return;
            }
            d5Var16 = this.q0;
            if (d5Var16 != null) {
                xv1.q(str);
                throw null;
            }
            view = (LinearLayout) d5Var16.e.a;
            xv1.e(view, "getRoot(...)");
            if (view.getParent() != viewGroup) {
                return;
            }
            d5Var17 = this.q0;
            if (d5Var17 != null) {
                xv1.q(str);
                throw null;
            }
            if (d5Var17.y.getVisibility() == 0) {
                d5Var20 = this.q0;
                if (d5Var20 != null) {
                    xv1.q(str);
                    throw null;
                }
                linearLayout = d5Var20.y;
            } else {
                d5Var18 = this.q0;
                if (d5Var18 != null) {
                    xv1.q(str);
                    throw null;
                }
                linearLayout = (LinearLayout) d5Var18.w.a;
            }
            xv1.c(linearLayout);
            if (viewGroup.indexOfChild(view) != viewGroup.indexOfChild(linearLayout) + 1) {
                viewGroup.removeView(view);
                viewGroup.addView(view, viewGroup.indexOfChild(linearLayout) + 1);
            }
            layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            } else {
                marginLayoutParams2 = null;
            }
            if (marginLayoutParams2 != null) {
                d5Var19 = this.q0;
                if (d5Var19 != null) {
                    xv1.q(str);
                    throw null;
                }
                marginLayoutParams2.topMargin = d5Var19.y.getVisibility() == 0 ? (int) (10 * getResources().getDisplayMetrics().density) : 0;
                view.setLayoutParams(marginLayoutParams2);
            }
        }
        str = "binding";
        string = null;
        if (string != null) {
            z = true;
        } else {
            z = false;
        }
        if (goVar2 == null) {
            strC = j93Var.c(this);
        } else {
            strC = j93Var.c(this);
        }
        str2 = strC;
        if (goVar2 != null) {
            z2 = false;
            break;
        } else {
            z2 = false;
            break;
        }
        if (z10) {
            z3 = false;
        } else {
            z3 = false;
        }
        if (zA) {
            this.z0 = "founders";
        }
        F(goVar2, zA, str2);
        if (zA) {
            z4 = false;
        } else {
            if (goVar2 != null) {
                size = 0;
            } else {
                size = 0;
            }
            if (size >= 2) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        if (z4) {
            z5 = false;
        } else {
            z5 = false;
        }
        d5Var = this.q0;
        if (d5Var != null) {
            xv1.q(str);
            throw null;
        }
        LinearLayout linearLayout11 = d5Var.c;
        if (z5) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout11.setVisibility(i2);
        d5Var2 = this.q0;
        if (d5Var2 != null) {
            xv1.q(str);
            throw null;
        }
        layoutParams = d5Var2.b.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            i19 = (int) ((z5 ? 22 : 2) * getResources().getDisplayMetrics().density);
            if (marginLayoutParams.topMargin != i19) {
                marginLayoutParams.topMargin = i19;
                d5Var26 = this.q0;
                if (d5Var26 != null) {
                    xv1.q(str);
                    throw null;
                }
                d5Var26.b.setLayoutParams(marginLayoutParams);
            }
        }
        if (zA) {
            str3 = str2;
        } else {
            str3 = "";
        }
        if (str3.equals("founders")) {
            i3 = R.drawable.ic_badge_founders;
        } else {
            i3 = R.drawable.ic_crown;
        }
        d5Var3 = this.q0;
        if (d5Var3 != null) {
            xv1.q(str);
            throw null;
        }
        d5Var3.d.setImageResource(i3);
        d5Var4 = this.q0;
        if (d5Var4 != null) {
            xv1.q(str);
            throw null;
        }
        d5Var4.z.setImageResource(i3);
        d5Var5 = this.q0;
        if (d5Var5 != null) {
            xv1.q(str);
            throw null;
        }
        LinearLayout linearLayout12 = (LinearLayout) d5Var5.w.a;
        if (z10) {
            i4 = 8;
        } else {
            i4 = 0;
        }
        linearLayout12.setVisibility(i4);
        d5Var6 = this.q0;
        if (d5Var6 != null) {
            xv1.q(str);
            throw null;
        }
        LinearLayout linearLayout13 = (LinearLayout) d5Var6.e.a;
        if (z10) {
            i5 = 0;
        } else {
            i5 = 8;
        }
        linearLayout13.setVisibility(i5);
        d5Var7 = this.q0;
        if (d5Var7 != null) {
            xv1.q(str);
            throw null;
        }
        LinearLayout linearLayout14 = d5Var7.l;
        if (z3) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        linearLayout14.setVisibility(i6);
        d5Var8 = this.q0;
        if (d5Var8 != null) {
            xv1.q(str);
            throw null;
        }
        LinearLayout linearLayout15 = d5Var8.i;
        if (z3) {
            i7 = 8;
        } else {
            if (goVar2 != null) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (z9) {
                i7 = 0;
            } else {
                i7 = 8;
            }
        }
        linearLayout15.setVisibility(i7);
        d5Var9 = this.q0;
        if (d5Var9 != null) {
            xv1.q(str);
            throw null;
        }
        LinearLayout linearLayout16 = d5Var9.p;
        if (z3) {
            i8 = 8;
        } else {
            if (goVar2 != null) {
                if (K()) {
                    i16 = 0;
                } else {
                    i16 = 0;
                }
                if (goVar2 != null) {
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
                        if (!z8) {
                            i17 = 0;
                        }
                    }
                    i17 = 1;
                } else {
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
                        if (!z8) {
                            i17 = 0;
                        }
                    }
                    i17 = 1;
                }
                i18 = i16 + i17;
            } else {
                if (K()) {
                    i16 = 0;
                } else {
                    i16 = 0;
                }
                if (goVar2 != null) {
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
                        if (!z8) {
                            i17 = 0;
                        }
                    }
                    i17 = 1;
                } else {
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
                        if (!z8) {
                            i17 = 0;
                        }
                    }
                    i17 = 1;
                }
                i18 = i16 + i17;
            }
            if (i18 <= 0) {
            }
            i8 = 0;
        }
        linearLayout16.setVisibility(i8);
        d5Var10 = this.q0;
        if (d5Var10 != null) {
            xv1.q(str);
            throw null;
        }
        TextView textView5 = (TextView) d5Var10.n.e;
        if (R(goVar2)) {
            i9 = R.string.voucher_self_sub;
        } else {
            i9 = R.string.premium_voucher_sub;
        }
        textView5.setText(i9);
        d5Var11 = this.q0;
        if (d5Var11 != null) {
            xv1.q(str);
            throw null;
        }
        TextView textView6 = (TextView) d5Var11.j.e;
        if (goVar2 != null) {
            z6 = false;
        } else {
            z6 = false;
        }
        if (z6) {
            i10 = R.string.premium_pay_crypto_sub_plain;
        } else {
            i10 = R.string.premium_pay_crypto_sub;
        }
        textView6.setText(i10);
        d5Var12 = this.q0;
        if (d5Var12 != null) {
            xv1.q(str);
            throw null;
        }
        TextView textView7 = d5Var12.m;
        if (z3) {
            i11 = 0;
        } else {
            i11 = 4;
        }
        textView7.setVisibility(i11);
        d5Var13 = this.q0;
        if (d5Var13 != null) {
            xv1.q(str);
            throw null;
        }
        d5Var13.f.setVisibility(8);
        if (!z10) {
            String string9 = getString(R.string.premium_sign_in_hint);
            xv1.e(string9, "getString(...)");
            U(string9);
        } else if (!zA) {
            String string10 = getString(R.string.premium_not_open);
            xv1.e(string10, "getString(...)");
            U(string10);
        }
        if (!zA) {
            if (goVar2 != null) {
                i15 = goVar2.d;
            } else {
                i15 = 0;
            }
            if (i15 == 1) {
                String string11 = getString(R.string.premium_state_confirming_body);
                xv1.e(string11, "getString(...)");
                Y(string11, R.string.premium_state_confirming_title, false);
            } else if (zA) {
                if (str2.equals("founders")) {
                    i12 = R.string.premium_state_founders_title;
                } else {
                    i12 = R.string.premium_state_vip_title;
                }
                if (goVar2 == null) {
                    i13 = R.string.premium_state_vip_body;
                } else {
                    i13 = R.string.premium_state_vip_body;
                }
                String string12 = getString(i13);
                xv1.e(string12, "getString(...)");
                Y(string12, i12, false);
            } else if (!z) {
                if (goVar2 == null) {
                    d5Var14 = this.q0;
                    if (d5Var14 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    d5Var14.y.setVisibility(8);
                } else {
                    d5Var14 = this.q0;
                    if (d5Var14 != null) {
                        xv1.q(str);
                        throw null;
                    }
                    d5Var14.y.setVisibility(8);
                }
            } else if (goVar2 == null) {
                d5Var14 = this.q0;
                if (d5Var14 != null) {
                    xv1.q(str);
                    throw null;
                }
                d5Var14.y.setVisibility(8);
            } else {
                d5Var14 = this.q0;
                if (d5Var14 != null) {
                    xv1.q(str);
                    throw null;
                }
                d5Var14.y.setVisibility(8);
            }
        } else if (zA) {
            if (str2.equals("founders")) {
                i12 = R.string.premium_state_founders_title;
            } else {
                i12 = R.string.premium_state_vip_title;
            }
            if (goVar2 == null) {
                i13 = R.string.premium_state_vip_body;
            } else {
                i13 = R.string.premium_state_vip_body;
            }
            String string13 = getString(i13);
            xv1.e(string13, "getString(...)");
            Y(string13, i12, false);
        } else if (!z) {
            if (goVar2 == null) {
                d5Var14 = this.q0;
                if (d5Var14 != null) {
                    xv1.q(str);
                    throw null;
                }
                d5Var14.y.setVisibility(8);
            } else {
                d5Var14 = this.q0;
                if (d5Var14 != null) {
                    xv1.q(str);
                    throw null;
                }
                d5Var14.y.setVisibility(8);
            }
        } else if (goVar2 == null) {
            d5Var14 = this.q0;
            if (d5Var14 != null) {
                xv1.q(str);
                throw null;
            }
            d5Var14.y.setVisibility(8);
        } else {
            d5Var14 = this.q0;
            if (d5Var14 != null) {
                xv1.q(str);
                throw null;
            }
            d5Var14.y.setVisibility(8);
        }
        if (K()) {
            this.x0 = true;
            d5Var25 = this.q0;
            if (d5Var25 != null) {
                xv1.q(str);
                throw null;
            }
            ((LinearLayout) d5Var25.j.a).post(new l93(this, 0));
        }
        if (zA) {
            goVar = this.s0;
            if (goVar != null) {
                str5 = goVar.j;
            } else {
                str5 = null;
            }
            if (xv1.a(str5, "founders")) {
                i14 = R.string.premium_now_founders;
            } else {
                i14 = R.string.premium_now_founders;
            }
            df6.o(this, i14, true);
            d5Var21 = this.q0;
            if (d5Var21 == null) {
                xv1.q(str);
                throw null;
            }
            LinearLayout linearLayout17 = d5Var21.y;
            linearLayout17.setScaleX(0.92f);
            linearLayout17.setScaleY(0.92f);
            linearLayout17.setAlpha(0.0f);
            linearLayout17.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(new OvershootInterpolator(1.6f)).start();
            d5Var22 = this.q0;
            if (d5Var22 == null) {
                xv1.q(str);
                throw null;
            }
            LinearLayout linearLayout18 = d5Var22.u;
            linearLayout18.setScaleX(0.6f);
            linearLayout18.setScaleY(0.6f);
            linearLayout18.setAlpha(0.0f);
            linearLayout18.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setStartDelay(180L).setDuration(460L).setInterpolator(new OvershootInterpolator(2.0f)).start();
            d5Var23 = this.q0;
            if (d5Var23 == null) {
                xv1.q(str);
                throw null;
            }
            d5Var23.d.animate().rotationBy(360.0f).setDuration(700L).setInterpolator(new DecelerateInterpolator()).start();
            d5Var24 = this.q0;
            if (d5Var24 == null) {
                xv1.q(str);
                throw null;
            }
            d5Var24.a.performHapticFeedback(16);
        } else {
            goVar = this.s0;
            if (goVar != null) {
                str5 = goVar.j;
            } else {
                str5 = null;
            }
            if (xv1.a(str5, "founders")) {
                i14 = R.string.premium_now_founders;
            } else {
                i14 = R.string.premium_now_founders;
            }
            df6.o(this, i14, true);
            d5Var21 = this.q0;
            if (d5Var21 == null) {
                xv1.q(str);
                throw null;
            }
            LinearLayout linearLayout19 = d5Var21.y;
            linearLayout19.setScaleX(0.92f);
            linearLayout19.setScaleY(0.92f);
            linearLayout19.setAlpha(0.0f);
            linearLayout19.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(new OvershootInterpolator(1.6f)).start();
            d5Var22 = this.q0;
            if (d5Var22 == null) {
                xv1.q(str);
                throw null;
            }
            LinearLayout linearLayout110 = d5Var22.u;
            linearLayout110.setScaleX(0.6f);
            linearLayout110.setScaleY(0.6f);
            linearLayout110.setAlpha(0.0f);
            linearLayout110.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setStartDelay(180L).setDuration(460L).setInterpolator(new OvershootInterpolator(2.0f)).start();
            d5Var23 = this.q0;
            if (d5Var23 == null) {
                xv1.q(str);
                throw null;
            }
            d5Var23.d.animate().rotationBy(360.0f).setDuration(700L).setInterpolator(new DecelerateInterpolator()).start();
            d5Var24 = this.q0;
            if (d5Var24 == null) {
                xv1.q(str);
                throw null;
            }
            d5Var24.a.performHapticFeedback(16);
        }
        if (goVar2 != null) {
            this.C0 = str2;
        }
        this.u0 = zA;
        d5Var15 = this.q0;
        if (d5Var15 != null) {
            xv1.q(str);
            throw null;
        }
        parent = d5Var15.y.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return;
        }
        d5Var16 = this.q0;
        if (d5Var16 != null) {
            xv1.q(str);
            throw null;
        }
        view = (LinearLayout) d5Var16.e.a;
        xv1.e(view, "getRoot(...)");
        if (view.getParent() != viewGroup) {
            return;
        }
        d5Var17 = this.q0;
        if (d5Var17 != null) {
            xv1.q(str);
            throw null;
        }
        if (d5Var17.y.getVisibility() == 0) {
            d5Var20 = this.q0;
            if (d5Var20 != null) {
                xv1.q(str);
                throw null;
            }
            linearLayout = d5Var20.y;
        } else {
            d5Var18 = this.q0;
            if (d5Var18 != null) {
                xv1.q(str);
                throw null;
            }
            linearLayout = (LinearLayout) d5Var18.w.a;
        }
        xv1.c(linearLayout);
        if (viewGroup.indexOfChild(view) != viewGroup.indexOfChild(linearLayout) + 1) {
            viewGroup.removeView(view);
            viewGroup.addView(view, viewGroup.indexOfChild(linearLayout) + 1);
        }
        layoutParams2 = view.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        } else {
            marginLayoutParams2 = null;
        }
        if (marginLayoutParams2 != null) {
            d5Var19 = this.q0;
            if (d5Var19 != null) {
                xv1.q(str);
                throw null;
            }
            marginLayoutParams2.topMargin = d5Var19.y.getVisibility() == 0 ? (int) (10 * getResources().getDisplayMetrics().density) : 0;
            view.setLayoutParams(marginLayoutParams2);
        }
    }

    public final void U(String str) {
        d5 d5Var = this.q0;
        if (d5Var == null) {
            xv1.q("binding");
            throw null;
        }
        d5Var.f.setText(str);
        d5 d5Var2 = this.q0;
        if (d5Var2 != null) {
            d5Var2.f.setVisibility(0);
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    public final void V(boolean z, boolean z2, bf1 bf1Var) {
        String string;
        int i;
        qw2 qw2Var;
        wx2 wx2VarF;
        go goVar;
        boolean z3 = (z || (goVar = this.s0) == null || !goVar.l) ? false : true;
        go goVar2 = this.s0;
        double d = goVar2 != null ? goVar2.b : 10.0d;
        String str = d == Math.floor(d) ? String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)) : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        if (z && K()) {
            string = getString(R.string.premium_info_crypto_body_tv);
        } else if (z) {
            string = getString(R.string.premium_info_crypto_body);
        } else if (z3 && K()) {
            string = getString(R.string.premium_info_voucher_body_tv_ln, str);
        } else if (z3) {
            string = getString(R.string.premium_info_voucher_body_ln, str);
        } else {
            string = K() ? getString(R.string.premium_info_voucher_body_tv) : getString(R.string.premium_info_voucher_body);
        }
        xv1.c(string);
        Spanned spannedA0 = (z || !I(this)) ? null : a0();
        if (z2) {
            i = R.string.premium_info_cashapp_title;
        } else {
            i = z ? R.string.premium_info_crypto_title : R.string.premium_info_voucher_title;
        }
        String string2 = getString(i);
        xv1.e(string2, "getString(...)");
        if (z2) {
            mi3 mi3Var = xx2.a;
            wx2VarF = xx2.b(this, K(), false);
        } else {
            mi3 mi3Var2 = xx2.a;
            String str2 = string;
            Spanned spanned = spannedA0;
            boolean zK = K();
            if (z || K()) {
                qw2Var = null;
            } else {
                String string3 = getString(R.string.voucher_find_online);
                xv1.e(string3, "getString(...)");
                qw2Var = new qw2(string3, new r93(this, 16));
            }
            wx2VarF = xx2.f(this, str2, spanned, zK, qw2Var, (z || !K()) ? null : t00.p(getString(R.string.voucher_find_online), ": azte.co/buy"), 16);
        }
        wx2 wx2Var = wx2VarF;
        String string4 = getString(bf1Var != null ? R.string.action_continue : R.string.action_done);
        xv1.e(string4, "getString(...)");
        df6.u(this, string2, null, wx2Var, string4, bf1Var, false, bf1Var != null ? getString(android.R.string.cancel) : null, null, null, null, false, 3908).show();
    }

    public final void Y(String str, int i, boolean z) {
        d5 d5Var = this.q0;
        if (d5Var == null) {
            xv1.q("binding");
            throw null;
        }
        d5Var.B.setText(i);
        d5 d5Var2 = this.q0;
        if (d5Var2 == null) {
            xv1.q("binding");
            throw null;
        }
        d5Var2.x.setText(str);
        d5 d5Var3 = this.q0;
        if (d5Var3 == null) {
            xv1.q("binding");
            throw null;
        }
        d5Var3.A.setVisibility(z ? 0 : 8);
        d5 d5Var4 = this.q0;
        if (d5Var4 == null) {
            xv1.q("binding");
            throw null;
        }
        d5Var4.z.setVisibility(z ? 4 : 0);
        d5 d5Var5 = this.q0;
        if (d5Var5 != null) {
            d5Var5.y.setVisibility(0);
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    public final void Z(LinearLayout linearLayout) {
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = linearLayout.getChildAt(i);
            LinearLayout linearLayout2 = childAt instanceof LinearLayout ? (LinearLayout) childAt : null;
            if (linearLayout2 != null) {
                boolean zA = xv1.a(linearLayout2.getTag(), this.z0);
                linearLayout2.setBackgroundResource(zA ? R.drawable.premium_tier_bg_selected : R.drawable.premium_tier_bg);
                View childAt2 = linearLayout2.getChildAt(1);
                TextView textView = childAt2 instanceof TextView ? (TextView) childAt2 : null;
                if (textView != null) {
                    textView.setTextColor(zA ? -11930 : -855649946);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    public final Spanned a0() {
        int i;
        List list;
        Object next;
        go goVar = this.s0;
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
        g62.a(context, new n(1, this, PremiumActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 15));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        qj0 qj0Var = null;
        if (bundle == null && c96.c(this)) {
            Intent intent = getIntent();
            if (o26.g(intent != null ? intent.getData() : null)) {
                try {
                    startActivity(new Intent(this, (Class<?>) TvPremiumActivity.class));
                } catch (Throwable th) {
                    o56.a(th);
                }
                finish();
                return;
            }
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_premium, (ViewGroup) null, false);
        int i = R.id.benefits;
        LinearLayout linearLayout = (LinearLayout) bc6.a(R.id.benefits, viewInflate);
        if (linearLayout != null) {
            i = R.id.hero;
            LinearLayout linearLayout2 = (LinearLayout) bc6.a(R.id.hero, viewInflate);
            if (linearLayout2 != null) {
                i = R.id.heroCrown;
                ImageView imageView = (ImageView) bc6.a(R.id.heroCrown, viewInflate);
                if (imageView != null) {
                    i = R.id.manageDevices;
                    View viewA = bc6.a(R.id.manageDevices, viewInflate);
                    if (viewA != null) {
                        jl2 jl2VarD = jl2.d(viewA);
                        i = R.id.notice;
                        TextView textView = (TextView) bc6.a(R.id.notice, viewInflate);
                        if (textView != null) {
                            i = R.id.payCashApp;
                            View viewA2 = bc6.a(R.id.payCashApp, viewInflate);
                            if (viewA2 != null) {
                                jl2 jl2VarD2 = jl2.d(viewA2);
                                i = R.id.payCashAppInfo;
                                LinearLayout linearLayout3 = (LinearLayout) bc6.a(R.id.payCashAppInfo, viewInflate);
                                if (linearLayout3 != null) {
                                    i = R.id.payCashAppRow;
                                    LinearLayout linearLayout4 = (LinearLayout) bc6.a(R.id.payCashAppRow, viewInflate);
                                    if (linearLayout4 != null) {
                                        i = R.id.payCrypto;
                                        View viewA3 = bc6.a(R.id.payCrypto, viewInflate);
                                        if (viewA3 != null) {
                                            jl2 jl2VarD3 = jl2.d(viewA3);
                                            i = R.id.payCryptoInfo;
                                            LinearLayout linearLayout5 = (LinearLayout) bc6.a(R.id.payCryptoInfo, viewInflate);
                                            if (linearLayout5 != null) {
                                                i = R.id.payCryptoRow;
                                                LinearLayout linearLayout6 = (LinearLayout) bc6.a(R.id.payCryptoRow, viewInflate);
                                                if (linearLayout6 != null) {
                                                    i = R.id.paySection;
                                                    TextView textView2 = (TextView) bc6.a(R.id.paySection, viewInflate);
                                                    if (textView2 != null) {
                                                        i = R.id.payVoucher;
                                                        View viewA4 = bc6.a(R.id.payVoucher, viewInflate);
                                                        if (viewA4 != null) {
                                                            jl2 jl2VarD4 = jl2.d(viewA4);
                                                            i = R.id.payVoucherInfo;
                                                            LinearLayout linearLayout7 = (LinearLayout) bc6.a(R.id.payVoucherInfo, viewInflate);
                                                            if (linearLayout7 != null) {
                                                                i = R.id.payVoucherRow;
                                                                LinearLayout linearLayout8 = (LinearLayout) bc6.a(R.id.payVoucherRow, viewInflate);
                                                                if (linearLayout8 != null) {
                                                                    i = R.id.premiumContent;
                                                                    if (((LinearLayout) bc6.a(R.id.premiumContent, viewInflate)) != null) {
                                                                        i = R.id.premiumScroll;
                                                                        NestedScrollView nestedScrollView = (NestedScrollView) bc6.a(R.id.premiumScroll, viewInflate);
                                                                        if (nestedScrollView != null) {
                                                                            i = R.id.premiumTerms;
                                                                            TextView textView3 = (TextView) bc6.a(R.id.premiumTerms, viewInflate);
                                                                            if (textView3 != null) {
                                                                                i = R.id.priceText;
                                                                                TextView textView4 = (TextView) bc6.a(R.id.priceText, viewInflate);
                                                                                if (textView4 != null) {
                                                                                    i = R.id.priceTextRow;
                                                                                    LinearLayout linearLayout9 = (LinearLayout) bc6.a(R.id.priceTextRow, viewInflate);
                                                                                    if (linearLayout9 != null) {
                                                                                        i = R.id.priceTextVipPill;
                                                                                        LinearLayout linearLayout10 = (LinearLayout) bc6.a(R.id.priceTextVipPill, viewInflate);
                                                                                        if (linearLayout10 != null) {
                                                                                            i = R.id.scrollIndicator;
                                                                                            ImageView imageView2 = (ImageView) bc6.a(R.id.scrollIndicator, viewInflate);
                                                                                            if (imageView2 != null) {
                                                                                                i = R.id.signIn;
                                                                                                View viewA5 = bc6.a(R.id.signIn, viewInflate);
                                                                                                if (viewA5 != null) {
                                                                                                    jl2 jl2VarD5 = jl2.d(viewA5);
                                                                                                    i = R.id.stateBody;
                                                                                                    TextView textView5 = (TextView) bc6.a(R.id.stateBody, viewInflate);
                                                                                                    if (textView5 != null) {
                                                                                                        i = R.id.stateCard;
                                                                                                        LinearLayout linearLayout11 = (LinearLayout) bc6.a(R.id.stateCard, viewInflate);
                                                                                                        if (linearLayout11 != null) {
                                                                                                            i = R.id.stateIcon;
                                                                                                            ImageView imageView3 = (ImageView) bc6.a(R.id.stateIcon, viewInflate);
                                                                                                            if (imageView3 != null) {
                                                                                                                i = R.id.stateProgress;
                                                                                                                ProgressBar progressBar = (ProgressBar) bc6.a(R.id.stateProgress, viewInflate);
                                                                                                                if (progressBar != null) {
                                                                                                                    i = R.id.stateTitle;
                                                                                                                    TextView textView6 = (TextView) bc6.a(R.id.stateTitle, viewInflate);
                                                                                                                    if (textView6 != null) {
                                                                                                                        i = R.id.taglineText;
                                                                                                                        TextView textView7 = (TextView) bc6.a(R.id.taglineText, viewInflate);
                                                                                                                        if (textView7 != null) {
                                                                                                                            i = R.id.toolbar;
                                                                                                                            MaterialToolbar materialToolbar = (MaterialToolbar) bc6.a(R.id.toolbar, viewInflate);
                                                                                                                            if (materialToolbar != null) {
                                                                                                                                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewInflate;
                                                                                                                                this.q0 = new d5(coordinatorLayout, linearLayout, linearLayout2, imageView, jl2VarD, textView, jl2VarD2, linearLayout3, linearLayout4, jl2VarD3, linearLayout5, linearLayout6, textView2, jl2VarD4, linearLayout7, linearLayout8, nestedScrollView, textView3, textView4, linearLayout9, linearLayout10, imageView2, jl2VarD5, textView5, linearLayout11, imageView3, progressBar, textView6, textView7, materialToolbar);
                                                                                                                                setContentView(coordinatorLayout);
                                                                                                                                pa.a(this);
                                                                                                                                d5 d5Var = this.q0;
                                                                                                                                if (d5Var == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                v(d5Var.D);
                                                                                                                                z16 z16VarM = m();
                                                                                                                                if (z16VarM != null) {
                                                                                                                                    z16VarM.n(true);
                                                                                                                                }
                                                                                                                                d5 d5Var2 = this.q0;
                                                                                                                                if (d5Var2 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                d5Var2.D.setNavigationOnClickListener(new n93(this, 0));
                                                                                                                                i().a(this, new p(this, 11));
                                                                                                                                if (!K()) {
                                                                                                                                    d5 d5Var3 = this.q0;
                                                                                                                                    if (d5Var3 == null) {
                                                                                                                                        xv1.q("binding");
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    NestedScrollView nestedScrollView2 = d5Var3.q;
                                                                                                                                    if (d5Var3 == null) {
                                                                                                                                        xv1.q("binding");
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    ImageView imageView4 = d5Var3.v;
                                                                                                                                    imageView4.setOnClickListener(new dq3(nestedScrollView2, 0));
                                                                                                                                    nestedScrollView2.setOnScrollChangeListener(new p00(nestedScrollView2, imageView4, 26));
                                                                                                                                    nestedScrollView2.getViewTreeObserver().addOnGlobalLayoutListener(new eq3(imageView4, nestedScrollView2));
                                                                                                                                }
                                                                                                                                d5 d5Var4 = this.q0;
                                                                                                                                if (d5Var4 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                d5Var4.r.setText(u86.b(this));
                                                                                                                                d5 d5Var5 = this.q0;
                                                                                                                                if (d5Var5 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                d5Var5.r.setOnClickListener(new n93(this, 1));
                                                                                                                                this.u0 = j93.a.A(this);
                                                                                                                                nj3 nj3VarD = mj3.d(this);
                                                                                                                                d5 d5Var6 = this.q0;
                                                                                                                                if (d5Var6 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                TextView textView8 = d5Var6.s;
                                                                                                                                String str = nj3VarD.X;
                                                                                                                                if (c24.J(str)) {
                                                                                                                                    str = "10";
                                                                                                                                }
                                                                                                                                textView8.setText(getString(R.string.premium_price_fmt, str));
                                                                                                                                d5 d5Var7 = this.q0;
                                                                                                                                if (d5Var7 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                jl2 jl2Var = d5Var7.j;
                                                                                                                                String string = getString(R.string.premium_pay_crypto);
                                                                                                                                xv1.e(string, "getString(...)");
                                                                                                                                String string2 = getString(R.string.premium_pay_crypto_sub);
                                                                                                                                d5 d5Var8 = this.q0;
                                                                                                                                if (d5Var8 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                S(jl2Var, R.drawable.ic_coins, string, string2, true, d5Var8.k, new r93(this, 10), new r93(this, 12));
                                                                                                                                d5 d5Var9 = this.q0;
                                                                                                                                if (d5Var9 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                jl2 jl2Var2 = d5Var9.g;
                                                                                                                                String string3 = getString(R.string.premium_pay_cashapp);
                                                                                                                                xv1.e(string3, "getString(...)");
                                                                                                                                String string4 = getString(R.string.premium_pay_cashapp_sub);
                                                                                                                                d5 d5Var10 = this.q0;
                                                                                                                                if (d5Var10 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                T(jl2Var2, R.drawable.ic_pay_cashapp_strike, string3, string4, d5Var10.h, new r93(this, 13), new r93(this, 15), 16);
                                                                                                                                d5 d5Var11 = this.q0;
                                                                                                                                if (d5Var11 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                ImageView imageView5 = (ImageView) d5Var11.g.c;
                                                                                                                                int i2 = (int) (5 * getResources().getDisplayMetrics().density);
                                                                                                                                imageView5.setPadding(i2, i2, i2, i2);
                                                                                                                                d5 d5Var12 = this.q0;
                                                                                                                                if (d5Var12 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                jl2 jl2Var3 = d5Var12.n;
                                                                                                                                String string5 = getString(R.string.premium_voucher);
                                                                                                                                xv1.e(string5, "getString(...)");
                                                                                                                                String string6 = getString(R.string.premium_voucher_sub);
                                                                                                                                d5 d5Var13 = this.q0;
                                                                                                                                if (d5Var13 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                T(jl2Var3, R.drawable.ic_voucher, string5, string6, d5Var13.o, new r93(this, 5), new r93(this, 7), 16);
                                                                                                                                d5 d5Var14 = this.q0;
                                                                                                                                if (d5Var14 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                jl2 jl2Var4 = d5Var14.w;
                                                                                                                                String string7 = getString(R.string.premium_sign_in);
                                                                                                                                xv1.e(string7, "getString(...)");
                                                                                                                                T(jl2Var4, R.drawable.ic_account, string7, null, null, null, new r93(this, 8), 96);
                                                                                                                                d5 d5Var15 = this.q0;
                                                                                                                                if (d5Var15 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                jl2 jl2Var5 = d5Var15.e;
                                                                                                                                String string8 = getString(R.string.premium_devices);
                                                                                                                                xv1.e(string8, "getString(...)");
                                                                                                                                T(jl2Var5, R.drawable.ic_device_phone, string8, null, null, null, new r93(this, 9), 112);
                                                                                                                                Q();
                                                                                                                                d5 d5Var16 = this.q0;
                                                                                                                                if (d5Var16 == null) {
                                                                                                                                    xv1.q("binding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                d5Var16.a.post(new l93(this, 1));
                                                                                                                                gv0.p(this);
                                                                                                                                l46.c(pi5.a(this), null, new u93(this, qj0Var, 2), 3);
                                                                                                                                J(getIntent());
                                                                                                                                return;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // defpackage.ye0, android.app.Activity
    public final void onNewIntent(Intent intent) {
        xv1.f(intent, "intent");
        super.onNewIntent(intent);
        J(intent);
    }
}
