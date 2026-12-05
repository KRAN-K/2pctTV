package defpackage;

import android.graphics.Paint;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.view.ActionMode;
import android.widget.TextView;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class y86 {
    public static String a(ClipBoxApplication clipBoxApplication) {
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "";
        }
        String string = c24.p0(str).toString();
        if (string.length() > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append((Object) p66.e(string.charAt(0)));
            String strSubstring = string.substring(1);
            xv1.e(strSubstring, "substring(...)");
            sb.append(strSubstring);
            string = sb.toString();
        }
        String str2 = Build.MODEL;
        String string2 = c24.p0(str2 != null ? str2 : "").toString();
        if (string2.length() != 0) {
            string = k24.u(string2, string, true) ? string2 : sc0.f(string, " ", string2);
        }
        return c24.m0(60, string);
    }

    public static b93 b(jf jfVar) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new b93(na4.c(jfVar));
        }
        TextPaint textPaint = new TextPaint(jfVar.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int iA = ka4.a(jfVar);
        int iD = ka4.d(jfVar);
        if (jfVar.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i < 28 || (jfVar.getInputType() & 15) != 3) {
            boolean z = jfVar.getLayoutDirection() == 1;
            switch (jfVar.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(na4.b(la4.a(jfVar.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new b93(textPaint, textDirectionHeuristic, iA, iD);
    }

    public static void c(TextView textView, int i) {
        n26.d(i);
        if (Build.VERSION.SDK_INT >= 28) {
            na4.d(textView, i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), i + i2, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void d(TextView textView, int i) {
        n26.d(i);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }

    public static void e(TextView textView, int i) {
        n26.d(i);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            textView.setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    public static ActionMode.Callback f(ActionMode.Callback callback) {
        return (!(callback instanceof pa4) || Build.VERSION.SDK_INT < 26) ? callback : ((pa4) callback).a;
    }

    public static ActionMode.Callback g(ActionMode.Callback callback, TextView textView) {
        int i = Build.VERSION.SDK_INT;
        return (i < 26 || i > 27 || (callback instanceof pa4) || callback == null) ? callback : new pa4(callback, textView);
    }
}
