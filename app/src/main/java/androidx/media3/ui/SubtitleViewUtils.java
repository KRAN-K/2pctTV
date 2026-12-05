package androidx.media3.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import defpackage.d93;
import defpackage.el0;
import defpackage.p12;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class SubtitleViewUtils {
    private SubtitleViewUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$removeAllEmbeddedStyling$0(Object obj) {
        return !(obj instanceof p12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$removeEmbeddedFontSizes$1(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    public static void removeAllEmbeddedStyling(el0 el0Var) {
        el0Var.n = false;
        CharSequence charSequence = el0Var.a;
        if (charSequence instanceof Spanned) {
            if (!(charSequence instanceof Spannable)) {
                el0Var.a = SpannableString.valueOf(charSequence);
            }
            CharSequence charSequence2 = el0Var.a;
            charSequence2.getClass();
            removeSpansIf((Spannable) charSequence2, new j(0));
        }
        removeEmbeddedFontSizes(el0Var);
    }

    public static void removeEmbeddedFontSizes(el0 el0Var) {
        el0Var.k = -3.4028235E38f;
        el0Var.j = Integer.MIN_VALUE;
        CharSequence charSequence = el0Var.a;
        if (charSequence instanceof Spanned) {
            if (!(charSequence instanceof Spannable)) {
                el0Var.a = SpannableString.valueOf(charSequence);
            }
            CharSequence charSequence2 = el0Var.a;
            charSequence2.getClass();
            removeSpansIf((Spannable) charSequence2, new j(1));
        }
    }

    private static void removeSpansIf(Spannable spannable, d93 d93Var) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (d93Var.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    public static float resolveTextSize(int i, float f, int i2, int i3) {
        float f2;
        if (f == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i == 0) {
            f2 = i3;
        } else {
            if (i != 1) {
                if (i != 2) {
                    return -3.4028235E38f;
                }
                return f;
            }
            f2 = i2;
        }
        return f * f2;
    }
}
