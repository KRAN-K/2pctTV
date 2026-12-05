package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.icu.text.MeasureFormat;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvPremiumActivity;
import org.clipbox.player.ui.PremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class o26 {
    public static final void a(int i, int i2) {
        if (i <= i2) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i + ") is greater than size (" + i2 + ").");
    }

    public static TextView b(zc zcVar, yn ynVar, float f, boolean z) {
        Object objA;
        long j = ynVar.b;
        if (j > 0) {
            long j2 = j * ((long) 1000);
            if (j2 > System.currentTimeMillis()) {
                float f2 = zcVar.getResources().getDisplayMetrics().density;
                try {
                    objA = MeasureFormat.getInstance(zcVar.getResources().getConfiguration().getLocales().get(0), MeasureFormat.FormatWidth.NARROW);
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                MeasureFormat measureFormat = (MeasureFormat) (objA instanceof dm3 ? null : objA);
                TextView textView = new TextView(zcVar);
                textView.setText(c(j2, measureFormat));
                textView.setTextColor(-11930);
                textView.setTextSize(f);
                textView.setMaxLines(1);
                textView.setTypeface(Typeface.create("sans-serif-medium", 0));
                textView.setFontFeatureSettings("tnum");
                int i = z ? 1 : 3;
                int i2 = (int) (10 * f2);
                int i3 = (int) (i * f2);
                textView.setPadding(i2, i3, i2, i3);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(999.0f);
                gradientDrawable.setColor(1426063360);
                int i4 = (int) (1 * f2);
                gradientDrawable.setStroke(i4 >= 1 ? i4 : 1, 2013253990);
                textView.setBackground(gradientDrawable);
                textView.addOnAttachStateChangeListener(new id1(textView, new k93(textView, j2, measureFormat)));
                return textView;
            }
        }
        return null;
    }

    public static final String c(long j, MeasureFormat measureFormat) {
        String strP;
        long jCurrentTimeMillis = j - System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            jCurrentTimeMillis = 0;
        }
        long j2 = jCurrentTimeMillis / ((long) 1000);
        long j3 = 86400;
        long j4 = j2 / j3;
        long j5 = 3600;
        long j6 = 60;
        String str = String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf((j2 % j3) / j5), Long.valueOf((j2 % j5) / j6), Long.valueOf(j2 % j6)}, 3));
        if (j4 > 0) {
            String str2 = measureFormat != null ? measureFormat.format(new Measure(Long.valueOf(j4), MeasureUnit.DAY)) : null;
            if (str2 == null) {
                str2 = j4 + "d";
            }
            strP = t00.p(str2, " ");
        } else {
            strP = "";
        }
        return cd2.p("⏱ ", strP, str);
    }

    public static GradientDrawable d(float f, GradientDrawable.Orientation orientation, float f2) {
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{-9760729, -12971464, -14413254});
        gradientDrawable.setCornerRadius(f2 * f);
        int i = (int) (f * 1.5f);
        if (i < 1) {
            i = 1;
        }
        gradientDrawable.setStroke(i, -1711287962);
        return gradientDrawable;
    }

    public static LinearLayout e(zc zcVar, yn ynVar, boolean z) {
        float f;
        xv1.f(ynVar, "d");
        int i = ynVar.d;
        int i2 = ynVar.c;
        String strO = ynVar.a;
        if (z) {
            float f2 = zcVar.getResources().getDisplayMetrics().density;
            LinearLayout linearLayout = new LinearLayout(zcVar);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            int i3 = (int) (4.0f * f2);
            int i4 = (int) (12.0f * f2);
            linearLayout.setPadding((int) (8.0f * f2), i3, i4, i3);
            linearLayout.setBackground(d(f2, GradientDrawable.Orientation.LEFT_RIGHT, 12.0f));
            Integer numM = m(ynVar);
            if (numM != null) {
                TextView textViewK = k(zcVar, numM.intValue(), 14.0f, true);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMarginEnd(i4);
                linearLayout.addView(textViewK, layoutParams);
            }
            TextView textView = new TextView(zcVar);
            if (c24.J(strO)) {
                strO = t00.o("-", Math.max(i2, i), "%");
            }
            textView.setText(strO);
            textView.setTextColor(-1);
            textView.setTextSize(16.0f);
            textView.setTypeface(Typeface.create("sans-serif-medium", 1));
            textView.setMaxLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView textViewB = b(zcVar, ynVar, 14.0f, true);
            if (textViewB != null) {
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.setMarginStart(i4);
                linearLayout.addView(textViewB, layoutParams2);
            }
            return linearLayout;
        }
        float f3 = zcVar.getResources().getDisplayMetrics().density;
        LinearLayout linearLayout2 = new LinearLayout(zcVar);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        int i5 = (int) (16.0f * f3);
        int i6 = (int) (14.0f * f3);
        linearLayout2.setPadding(i5, i6, i5, i6);
        linearLayout2.setBackground(d(f3, GradientDrawable.Orientation.TL_BR, 18.0f));
        LinearLayout linearLayout3 = new LinearLayout(zcVar);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(17);
        Integer numM2 = m(ynVar);
        if (numM2 != null) {
            f = 10.0f;
            TextView textViewK2 = k(zcVar, numM2.intValue(), 15.0f, false);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.setMarginEnd((int) (10.0f * f3));
            linearLayout3.addView(textViewK2, layoutParams3);
        } else {
            f = 10.0f;
        }
        TextView textView2 = new TextView(zcVar);
        if (c24.J(strO)) {
            strO = t00.o("-", Math.max(i2, i), "%");
        }
        textView2.setText(strO);
        textView2.setTextColor(-1);
        textView2.setTextSize(16.0f);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView2.setGravity(16);
        textView2.setMaxLines(3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        if (m(ynVar) == null) {
            layoutParams4 = null;
        }
        if (layoutParams4 == null) {
            layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        }
        linearLayout3.addView(textView2, layoutParams4);
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
        View viewB = b(zcVar, ynVar, 13.0f, false);
        if (viewB != null) {
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams5.topMargin = (int) (f * f3);
            linearLayout2.addView(viewB, layoutParams5);
        }
        return linearLayout2;
    }

    public static boolean f(go goVar, List list) {
        if ((goVar != null ? goVar.p : null) == null || list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            no noVar = (no) it.next();
            if (noVar.g > 0 && noVar.f > noVar.b) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(Uri uri) {
        String lowerCase;
        String host;
        if (uri != null) {
            String scheme = uri.getScheme();
            if (scheme != null) {
                lowerCase = scheme.toLowerCase(Locale.ROOT);
                xv1.e(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (xv1.a(lowerCase, "clipbox")) {
                return k24.n(uri.getHost(), "vip");
            }
            if ((xv1.a(lowerCase, "https") || xv1.a(lowerCase, "http")) && (host = uri.getHost()) != null) {
                Locale locale = Locale.ROOT;
                String lowerCase2 = host.toLowerCase(locale);
                xv1.e(lowerCase2, "toLowerCase(...)");
                if (lowerCase2.equals("clipbox.mov") || lowerCase2.equals("www.clipbox.mov")) {
                    String path = uri.getPath();
                    if (path == null) {
                        path = "";
                    }
                    String lowerCase3 = c24.s0(path, '/').toLowerCase(locale);
                    xv1.e(lowerCase3, "toLowerCase(...)");
                    if (lowerCase3.equals("/vip") || lowerCase3.equals("/vip.html")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String h(double d) {
        return d == Math.floor(d) ? String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)) : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    public static LinearLayout i(Context context, double d, int i, boolean z, boolean z2) {
        float f = context.getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity((z2 ? 8388613 : 1) | 16);
        TextView textView = new TextView(context);
        textView.setText(context.getString(R.string.premium_price_fmt, h(d)));
        textView.setPaintFlags(textView.getPaintFlags() | 16);
        textView.setTextColor(-1711276033);
        textView.setTextSize(z ? 17.0f : 13.0f);
        linearLayout.addView(textView);
        if (i > 0) {
            TextView textView2 = new TextView(context);
            textView2.setText("-" + i + "%");
            textView2.setTextColor(-1);
            textView2.setTextSize(z ? 14.0f : 11.0f);
            textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
            int i2 = (int) (6 * f);
            int i3 = (int) (2 * f);
            textView2.setPadding(i2, i3, i2, i3);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(999.0f);
            gradientDrawable.setColor(-2613444);
            textView2.setBackground(gradientDrawable);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart(i2);
            linearLayout.addView(textView2, layoutParams);
        }
        return linearLayout;
    }

    public static boolean j(Activity activity) {
        Object objA;
        try {
            activity.startActivity(new Intent(activity, (Class<?>) (c96.c(activity) ? TvPremiumActivity.class : PremiumActivity.class)));
            objA = pu4.a;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        return !(objA instanceof dm3);
    }

    public static TextView k(zc zcVar, int i, float f, boolean z) {
        TextView textView = new TextView(zcVar);
        float f2 = zcVar.getResources().getDisplayMetrics().density;
        textView.setText("-" + i + "%");
        textView.setTextColor(-14019536);
        textView.setTextSize(f);
        textView.setTypeface(Typeface.create("sans-serif-black", 1));
        int i2 = (int) (10 * f2);
        int i3 = (int) ((z ? 1 : 4) * f2);
        textView.setPadding(i2, i3, i2, i3);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-8054, -673731});
        gradientDrawable.setCornerRadius(999.0f);
        textView.setBackground(gradientDrawable);
        return textView;
    }

    public static Bitmap l(int i, String str) {
        Object objA;
        xv1.f(str, "text");
        try {
            du duVarA = j46.a(str, i, i, q82.e(new qw2(d31.T, 2), new qw2(d31.R, p41.M)));
            int[] iArr = new int[i * i];
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < i; i3++) {
                    iArr[(i2 * i) + i3] = duVarA.b(i3, i2) ? -16777216 : -1;
                }
            }
            objA = Bitmap.createBitmap(iArr, i, i, Bitmap.Config.ARGB_8888);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        return (Bitmap) objA;
    }

    public static Integer m(yn ynVar) {
        List listV = jc0.v(Integer.valueOf(ynVar.c), Integer.valueOf(ynVar.d));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV) {
            if (((Number) obj).intValue() > 0) {
                arrayList.add(obj);
            }
        }
        Integer num = (Integer) ic0.V(arrayList);
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                if (((Number) obj2).intValue() != iIntValue) {
                    return null;
                }
            }
        }
        return num;
    }
}
