package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.StyleSpan;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xx2 {
    public static final mi3 a = new mi3("^\\s*\\d{1,2}\\s*[.)．。、]\\s*");

    /* JADX WARN: Code duplicated, block: B:26:0x0093 A[LOOP:3: B:25:0x0091->B:26:0x0093, LOOP_END] */
    public static SpannableStringBuilder a(String str, ArrayList arrayList) {
        xv1.f(str, "text");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        String string = str.toString();
        boolean[] zArr = new boolean[string.length()];
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((String) obj).length() >= 2) {
                arrayList2.add(obj);
            }
        }
        for (String str2 : ic0.o0(new p42(6), ic0.O(arrayList2))) {
            int i2 = 0;
            while (true) {
                int iH = c24.H(string, str2, i2, false, 4);
                if (iH >= 0) {
                    int length = str2.length() + iH;
                    Iterable iterableH = q46.h(iH, length);
                    if ((iterableH instanceof Collection) && ((Collection) iterableH).isEmpty()) {
                        spannableStringBuilder.setSpan(new StyleSpan(1), iH, length, 33);
                        while (iH < length) {
                            zArr[iH] = true;
                            iH++;
                        }
                    } else {
                        Iterator it = iterableH.iterator();
                        while (true) {
                            lv1 lv1Var = (lv1) it;
                            if (!lv1Var.T) {
                                spannableStringBuilder.setSpan(new StyleSpan(1), iH, length, 33);
                                while (iH < length) {
                                    zArr[iH] = true;
                                    iH++;
                                }
                            } else if (zArr[lv1Var.nextInt()]) {
                            }
                        }
                    }
                    i2 = length;
                }
            }
        }
        return spannableStringBuilder;
    }

    public static wx2 b(zc zcVar, boolean z, boolean z2) {
        String strQ;
        mi3 mi3Var;
        float f;
        Object obj;
        boolean z3;
        float f2 = zcVar.getResources().getDisplayMetrics().density;
        float f3 = z ? 18.0f : 16.0f;
        int color = zcVar.getColor(z ? R.color.tv_text_primary : R.color.text_primary);
        List listV = jc0.v(Integer.valueOf(R.string.premium_pay_crypto), Integer.valueOf(R.string.premium_pay_cashapp));
        ArrayList arrayList = new ArrayList(kc0.B(listV, 10));
        Iterator it = listV.iterator();
        while (it.hasNext()) {
            arrayList.add(zcVar.getString(((Number) it.next()).intValue()));
        }
        ArrayList arrayListI0 = ic0.i0(jc0.v("Lightning", "QR", "lnbc", "Cash App", "Strike", "Money", "Bitcoin", "Send", "scan"), arrayList);
        String string = zcVar.getString(z ? R.string.premium_info_crypto_body_tv : R.string.premium_info_crypto_body);
        xv1.e(string, "getString(...)");
        List listA0 = c24.a0(string, new String[]{"\n"}, 0, 6);
        ArrayList arrayList2 = new ArrayList(kc0.B(listA0, 10));
        Iterator it2 = listA0.iterator();
        while (it2.hasNext()) {
            arrayList2.add(c24.p0((String) it2.next()).toString());
        }
        int size = arrayList2.size();
        int i = 0;
        do {
            strQ = null;
            mi3Var = a;
            if (i >= size) {
                f = 18.0f;
                obj = null;
                break;
            }
            obj = arrayList2.get(i);
            i++;
            f = 18.0f;
        } while (!mi3Var.a((String) obj));
        String str = (String) obj;
        if (str != null) {
            mi3Var.getClass();
            String strReplaceFirst = mi3Var.R.matcher(str).replaceFirst("");
            xv1.e(strReplaceFirst, "replaceFirst(...)");
            String string2 = zcVar.getString(R.string.premium_pay_crypto);
            xv1.e(string2, "getString(...)");
            String string3 = zcVar.getString(R.string.premium_pay_cashapp);
            xv1.e(string3, "getString(...)");
            strQ = k24.q(strReplaceFirst, string2, string3, false);
        }
        LinearLayout linearLayout = new LinearLayout(zcVar);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(zcVar);
        textView.setText(zcVar.getString(R.string.premium_pay_cashapp_sub));
        float f4 = f3 - 1.0f;
        textView.setTextSize(f4);
        textView.setTextColor(zcVar.getColor(z ? R.color.tv_text_muted : R.color.text_secondary));
        textView.setLineSpacing(0.0f, 1.3f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = (int) (8.0f * f2);
        linearLayout.addView(textView, layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(zcVar);
        linearLayout2.setOrientation(!z ? 1 : 0);
        linearLayout.addView(linearLayout2);
        String string4 = zcVar.getString(R.string.premium_pay_step_copy);
        xv1.e(string4, "getString(...)");
        if (z2) {
            c(zcVar, linearLayout2, z, f2, f3, color, arrayListI0, R.drawable.ic_pay_cashapp, "Cash App (US)", v66.p(zcVar.getString(R.string.premium_tv_cashapp_scan)), true);
            List listP = v66.p(zcVar.getString(R.string.premium_tv_strike_scan));
            z3 = z ? 1 : 0;
            c(zcVar, linearLayout2, z3, f2, f3, color, arrayListI0, R.drawable.ic_pay_strike, "Strike", listP, false);
        } else {
            c(zcVar, linearLayout2, z, f2, f3, color, arrayListI0, R.drawable.ic_pay_cashapp, "Cash App (US)", yg.v(new String[]{strQ, string4, zcVar.getString(R.string.premium_pay_step_cashapp)}), true);
            List listV2 = yg.v(new String[]{strQ, string4, zcVar.getString(R.string.premium_pay_step_strike)});
            z3 = z ? 1 : 0;
            c(zcVar, linearLayout2, z3, f2, f3, color, arrayListI0, R.drawable.ic_pay_strike, "Strike", listV2, false);
        }
        TextView textView2 = new TextView(zcVar);
        textView2.setText(zcVar.getString(R.string.premium_pay_warn));
        textView2.setTextSize(f4);
        textView2.setTextColor(color);
        textView2.setLineSpacing(0.0f, 1.25f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        float f5 = 12.0f * f2;
        gradientDrawable.setCornerRadius(f5);
        gradientDrawable.setColor(536858982);
        gradientDrawable.setStroke((int) (1.5f * f2), -1711287962);
        textView2.setBackground(gradientDrawable);
        int i2 = (int) (14.0f * f2);
        int i3 = (int) f5;
        textView2.setPadding(i2, i3, i2, i3);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = (int) (f2 * f);
        linearLayout.addView(textView2, layoutParams2);
        return e(zcVar, linearLayout, z3);
    }

    public static final void c(zc zcVar, LinearLayout linearLayout, boolean z, float f, float f2, int i, ArrayList arrayList, int i2, String str, List list, boolean z2) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout linearLayout2 = new LinearLayout(zcVar);
        int i3 = 1;
        linearLayout2.setOrientation(1);
        float f3 = 24.0f;
        if (z) {
            layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            if (!z2) {
                layoutParams.setMarginStart((int) (24.0f * f));
            }
        } else {
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
        }
        linearLayout.addView(linearLayout2, layoutParams);
        LinearLayout linearLayout3 = new LinearLayout(zcVar);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        ImageView imageView = new ImageView(zcVar);
        imageView.setImageResource(i2);
        linearLayout3.addView(imageView, new LinearLayout.LayoutParams((int) ((z ? 30.0f : 26.0f) * f), (int) ((z ? 30.0f : 26.0f) * f)));
        TextView textView = new TextView(zcVar);
        textView.setText(str);
        textView.setTextSize(f2 + 1.0f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView.setTextColor(i);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginStart((int) (10.0f * f));
        linearLayout3.addView(textView, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        float f4 = 6.0f;
        layoutParams3.topMargin = (int) (((z2 || z) ? 6.0f : 18.0f) * f);
        layoutParams3.bottomMargin = (int) (4.0f * f);
        linearLayout2.addView(linearLayout3, layoutParams3);
        int i4 = 0;
        for (Object obj : list) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                jc0.A();
                throw null;
            }
            String str2 = (String) obj;
            LinearLayout linearLayout4 = new LinearLayout(zcVar);
            linearLayout4.setOrientation(0);
            linearLayout4.setGravity(48);
            int i6 = (int) (f4 * f);
            linearLayout4.setPadding(0, i6, 0, i6);
            TextView textView2 = new TextView(zcVar);
            textView2.setText(String.valueOf(i5));
            textView2.setTextSize(f2 - 3.0f);
            textView2.setTypeface(Typeface.create("sans-serif-medium", i3));
            textView2.setTextColor(-15068664);
            textView2.setGravity(17);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(i3);
            gradientDrawable.setColor(-11930);
            textView2.setBackground(gradientDrawable);
            linearLayout4.addView(textView2, new LinearLayout.LayoutParams((int) ((z ? 28.0f : f3) * f), (int) ((z ? 28.0f : f3) * f)));
            TextView textView3 = new TextView(zcVar);
            textView3.setText(a(str2, arrayList));
            textView3.setTextSize(f2);
            textView3.setTextColor(i);
            textView3.setLineSpacing(0.0f, 1.25f);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams4.setMarginStart((int) (12.0f * f));
            linearLayout4.addView(textView3, layoutParams4);
            linearLayout2.addView(linearLayout4);
            i4 = i5;
            i3 = 1;
            f4 = 6.0f;
            f3 = 24.0f;
        }
    }

    public static boolean d(Context context, String str) {
        xv1.f(context, "ctx");
        SharedPreferences sharedPreferences = context.getSharedPreferences("clipbox_premium_hints", 0);
        if (sharedPreferences.getBoolean("seen_".concat(str), false)) {
            return false;
        }
        sharedPreferences.edit().putBoolean("seen_".concat(str), true).apply();
        return true;
    }

    public static wx2 e(zc zcVar, LinearLayout linearLayout, boolean z) {
        wx2 wx2Var = new wx2(zcVar, (int) (zcVar.getResources().getDisplayMetrics().heightPixels * (z ? 0.62f : 0.6f)));
        int i = gv0.a;
        gv0.a(wx2Var);
        wx2Var.setScrollBarStyle(33554432);
        wx2Var.setPaddingRelative(0, 0, (int) (10 * zcVar.getResources().getDisplayMetrics().density), 0);
        wx2Var.setFocusable(false);
        wx2Var.addView(linearLayout);
        return wx2Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0380  */
    /* JADX WARN: Code duplicated, block: B:102:0x0382  */
    /* JADX WARN: Code duplicated, block: B:105:0x0389  */
    /* JADX WARN: Code duplicated, block: B:106:0x038f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0336  */
    /* JADX WARN: Code duplicated, block: B:91:0x0358 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x035a  */
    /* JADX WARN: Code duplicated, block: B:93:0x035e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0360  */
    /* JADX WARN: Code duplicated, block: B:95:0x0363  */
    /* JADX WARN: Code duplicated, block: B:98:0x036f  */
    public static wx2 f(zc zcVar, String str, Spanned spanned, boolean z, qw2 qw2Var, String str2, int i) {
        List listP;
        float f;
        int i2;
        boolean z2;
        TextView textView;
        int i3;
        int i4;
        int i5;
        qw2 qw2Var2 = (i & 32) != 0 ? null : qw2Var;
        float f2 = zcVar.getResources().getDisplayMetrics().density;
        float f3 = z ? 18.0f : 16.0f;
        List listV = jc0.v(Integer.valueOf(R.string.premium_pay_crypto), Integer.valueOf(R.string.premium_voucher), Integer.valueOf(R.string.voucher_onchain), Integer.valueOf(R.string.voucher_where_to_buy), Integer.valueOf(R.string.premium_tv_show_voucher));
        ArrayList arrayList = new ArrayList(kc0.B(listV, 10));
        Iterator it = listV.iterator();
        while (it.hasNext()) {
            arrayList.add(zcVar.getString(((Number) it.next()).intValue()));
        }
        ArrayList arrayListI0 = ic0.i0(jc0.v("On-Chain", "on-chain", "Lightning", "QR", "Azteco"), arrayList);
        LinearLayout linearLayout = new LinearLayout(zcVar);
        linearLayout.setOrientation(1);
        float f4 = 1.0f;
        if (spanned != null) {
            TextView textView2 = new TextView(zcVar);
            textView2.setText(spanned);
            textView2.setTextSize(f3 - 1.0f);
            textView2.setTextColor(zcVar.getColor(z ? R.color.tv_text_primary : R.color.text_primary));
            textView2.setLineSpacing(0.0f, 1.25f);
            GradientDrawable gradientDrawable = new GradientDrawable();
            float f5 = f2 * 12.0f;
            gradientDrawable.setCornerRadius(f5);
            gradientDrawable.setColor(536858982);
            gradientDrawable.setStroke((int) (1.5f * f2), -1711287962);
            textView2.setBackground(gradientDrawable);
            int i6 = (int) (14.0f * f2);
            int i7 = (int) f5;
            textView2.setPadding(i6, i7, i6, i7);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = (int) (16.0f * f2);
            linearLayout.addView(textView2, layoutParams);
        }
        Pattern patternCompile = Pattern.compile("\\n\\s*\\n");
        xv1.e(patternCompile, "compile(...)");
        int i8 = 0;
        c24.W(0);
        Matcher matcher = patternCompile.matcher(str);
        if (matcher.find()) {
            ArrayList arrayList2 = new ArrayList(10);
            int iEnd = 0;
            do {
                arrayList2.add(str.subSequence(iEnd, matcher.start()).toString());
                iEnd = matcher.end();
            } while (matcher.find());
            arrayList2.add(str.subSequence(iEnd, str.length()).toString());
            listP = arrayList2;
        } else {
            listP = v66.p(str.toString());
        }
        ArrayList arrayList3 = new ArrayList(kc0.B(listP, 10));
        Iterator it2 = listP.iterator();
        while (it2.hasNext()) {
            arrayList3.add(c24.p0((String) it2.next()).toString());
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList3.get(i9);
            i9++;
            if (((String) obj).length() > 0) {
                arrayList4.add(obj);
            }
        }
        int size2 = arrayList4.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList4.get(i11);
            int i12 = i11 + 1;
            int i13 = i10 + 1;
            if (i10 < 0) {
                jc0.A();
                throw null;
            }
            String str3 = (String) obj2;
            List listA0 = c24.a0(str3, new String[]{"\n"}, i8, 6);
            ArrayList arrayList5 = arrayList4;
            ArrayList arrayList6 = new ArrayList(kc0.B(listA0, 10));
            Iterator it3 = listA0.iterator();
            while (it3.hasNext()) {
                arrayList6.add(c24.p0((String) it3.next()).toString());
            }
            ArrayList arrayList7 = new ArrayList();
            int size3 = arrayList6.size();
            int i14 = 0;
            while (i14 < size3) {
                int i15 = size2;
                Object obj3 = arrayList6.get(i14);
                i14++;
                if (((String) obj3).length() > 0) {
                    arrayList7.add(obj3);
                }
                size2 = i15;
            }
            int i16 = size2;
            if (arrayList7.isEmpty()) {
                f = f2;
                i2 = i12;
                if (i10 == jc0.u(arrayList5)) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                textView = new TextView(zcVar);
                textView.setText(a(str3, arrayListI0));
                textView.setTextSize(f3 - 1.0f);
                textView.setLineSpacing(0.0f, 1.3f);
                if (!z) {
                    if (z) {
                        i3 = R.color.tv_text_secondary;
                    } else if (z2) {
                        i3 = R.color.text_primary;
                    } else {
                        i3 = R.color.text_secondary;
                    }
                } else if (z) {
                    i3 = R.color.tv_text_secondary;
                } else if (z2) {
                    i3 = R.color.text_primary;
                } else {
                    i3 = R.color.text_secondary;
                }
                textView.setTextColor(zcVar.getColor(i3));
                if (z2) {
                    textView.setTypeface(Typeface.create("sans-serif-medium", 0));
                }
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                if (i10 == 0) {
                    i4 = 0;
                } else {
                    i4 = (int) (12.0f * f);
                }
                layoutParams2.topMargin = i4;
                if (i10 == 0) {
                    i5 = (int) (8.0f * f);
                } else {
                    i5 = 0;
                }
                layoutParams2.bottomMargin = i5;
                linearLayout.addView(textView, layoutParams2);
            } else {
                boolean zIsEmpty = arrayList7.isEmpty();
                mi3 mi3Var = a;
                if (!zIsEmpty) {
                    int size4 = arrayList7.size();
                    int i17 = 0;
                    while (true) {
                        if (i17 < size4) {
                            Object obj4 = arrayList7.get(i17);
                            i17++;
                            int i18 = size4;
                            if (mi3Var.a((String) obj4)) {
                                size4 = i18;
                            } else {
                                f = f2;
                                i2 = i12;
                                if (i10 == jc0.u(arrayList5) || i10 <= 0) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                textView = new TextView(zcVar);
                                textView.setText(a(str3, arrayListI0));
                                textView.setTextSize(f3 - 1.0f);
                                textView.setLineSpacing(0.0f, 1.3f);
                                if (!z && z2) {
                                    i3 = R.color.tv_text_primary;
                                } else if (z) {
                                    i3 = R.color.tv_text_secondary;
                                } else if (z2) {
                                    i3 = R.color.text_primary;
                                } else {
                                    i3 = R.color.text_secondary;
                                }
                                textView.setTextColor(zcVar.getColor(i3));
                                if (z2) {
                                    textView.setTypeface(Typeface.create("sans-serif-medium", 0));
                                }
                                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                                if (i10 == 0) {
                                    i4 = 0;
                                } else {
                                    i4 = (int) (12.0f * f);
                                }
                                layoutParams3.topMargin = i4;
                                if (i10 == 0) {
                                    i5 = (int) (8.0f * f);
                                } else {
                                    i5 = 0;
                                }
                                layoutParams3.bottomMargin = i5;
                                linearLayout.addView(textView, layoutParams3);
                            }
                        }
                    }
                }
                int size5 = arrayList7.size();
                int i19 = 0;
                int i20 = 0;
                while (i20 < size5) {
                    Object obj5 = arrayList7.get(i20);
                    i20++;
                    int i21 = i19 + 1;
                    if (i19 < 0) {
                        jc0.A();
                        throw null;
                    }
                    String str4 = (String) obj5;
                    LinearLayout linearLayout2 = new LinearLayout(zcVar);
                    ArrayList arrayList8 = arrayList7;
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(48);
                    int i22 = (int) (6.0f * f2);
                    int i23 = size5;
                    linearLayout2.setPadding(0, i22, 0, i22);
                    TextView textView3 = new TextView(zcVar);
                    textView3.setText(String.valueOf(i21));
                    textView3.setTextSize(f3 - 3.0f);
                    float f6 = f2;
                    textView3.setTypeface(Typeface.create("sans-serif-medium", 1));
                    textView3.setTextColor(-15068664);
                    textView3.setGravity(17);
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setShape(1);
                    gradientDrawable2.setColor(-11930);
                    textView3.setBackground(gradientDrawable2);
                    int i24 = i12;
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams((int) ((z ? 28.0f : 24.0f) * f6), (int) ((z ? 28.0f : 24.0f) * f6));
                    layoutParams4.topMargin = (int) (f4 * f6);
                    linearLayout2.addView(textView3, layoutParams4);
                    TextView textView4 = new TextView(zcVar);
                    mi3Var.getClass();
                    xv1.f(str4, "input");
                    String strReplaceFirst = mi3Var.R.matcher(str4).replaceFirst("");
                    xv1.e(strReplaceFirst, "replaceFirst(...)");
                    textView4.setText(a(strReplaceFirst, arrayListI0));
                    textView4.setTextSize(f3);
                    textView4.setTextColor(zcVar.getColor(z ? R.color.tv_text_primary : R.color.text_primary));
                    textView4.setLineSpacing(0.0f, 1.25f);
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2, f4);
                    layoutParams5.setMarginStart((int) (12.0f * f6));
                    linearLayout2.addView(textView4, layoutParams5);
                    linearLayout.addView(linearLayout2);
                    f2 = f6;
                    i19 = i21;
                    arrayList7 = arrayList8;
                    size5 = i23;
                    i12 = i24;
                    f4 = 1.0f;
                }
                f = f2;
                i2 = i12;
            }
            f2 = f;
            arrayList4 = arrayList5;
            i10 = i13;
            size2 = i16;
            i11 = i2;
            i8 = 0;
            f4 = 1.0f;
        }
        float f7 = f2;
        if (qw2Var2 != null) {
            MaterialButton materialButton = new MaterialButton(zcVar, null);
            materialButton.setText((CharSequence) qw2Var2.R);
            materialButton.setAllCaps(false);
            materialButton.setTextColor(-15068664);
            materialButton.setBackgroundTintList(ColorStateList.valueOf(-11930));
            materialButton.setOnClickListener(new i(qw2Var2, 16));
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams6.topMargin = (int) (14.0f * f7);
            linearLayout.addView(materialButton, layoutParams6);
        }
        if (str2 != null) {
            TextView textView5 = new TextView(zcVar);
            textView5.setText(str2);
            textView5.setTextSize(f3 - 1.0f);
            textView5.setTextColor(zcVar.getColor(z ? R.color.tv_text_primary : R.color.text_primary));
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            float f8 = f7 * 12.0f;
            gradientDrawable3.setCornerRadius(f8);
            gradientDrawable3.setColor(536858982);
            gradientDrawable3.setStroke((int) (1.5f * f7), -1711287962);
            textView5.setBackground(gradientDrawable3);
            int i25 = (int) (14.0f * f7);
            int i26 = (int) f8;
            textView5.setPadding(i25, i26, i25, i26);
            LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams7.topMargin = i25;
            linearLayout.addView(textView5, layoutParams7);
        }
        return e(zcVar, linearLayout, z);
    }
}
