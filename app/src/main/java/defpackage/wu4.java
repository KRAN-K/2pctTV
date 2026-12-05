package defpackage;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wu4 implements Spannable {
    public boolean R = false;
    public Spannable S;

    public wu4(Spannable spannable) {
        this.S = spannable;
    }

    public final void a() {
        Spannable spannable = this.S;
        if (!this.R) {
            if ((Build.VERSION.SDK_INT < 28 ? new n34() : new vu4()).e(spannable)) {
                this.S = new SpannableString(spannable);
            }
        }
        this.R = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.S.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.S.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.S.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.S.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.S.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.S.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        return this.S.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.S.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.S.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.S.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        a();
        this.S.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.S.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.S.toString();
    }
}
