package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xs4 implements q34 {
    public final jx2 R = new jx2();
    public final boolean S;
    public final int T;
    public final int U;
    public final String V;
    public final float W;
    public final int X;

    public xs4(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.T = 0;
            this.U = -1;
            this.V = "sans-serif";
            this.S = false;
            this.W = 0.85f;
            this.X = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.T = bArr[24];
        this.U = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.V = "Serif".equals(new String(bArr, 43, bArr.length - 43, v80.c)) ? "serif" : "sans-serif";
        int i = bArr[25] * 20;
        this.X = i;
        boolean z = (bArr[0] & 32) != 0;
        this.S = z;
        if (z) {
            this.W = lw4.g(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i, 0.0f, 0.95f);
        } else {
            this.W = 0.85f;
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = (i & 1) != 0;
            boolean z2 = (i & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            boolean z3 = (i & 4) != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            }
            if (z3 || z || z2) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.q34
    public final void q(byte[] bArr, int i, int i2, p34 p34Var, ri0 ri0Var) {
        String strS;
        jx2 jx2Var = this.R;
        jx2Var.E(i + i2, bArr);
        jx2Var.G(i);
        int i3 = 1;
        int i4 = 0;
        r26.c(jx2Var.a() >= 2);
        int iA = jx2Var.A();
        if (iA == 0) {
            strS = "";
        } else {
            int i5 = jx2Var.b;
            Charset charsetC = jx2Var.C();
            int i6 = iA - (jx2Var.b - i5);
            if (charsetC == null) {
                charsetC = v80.c;
            }
            strS = jx2Var.s(i6, charsetC);
        }
        if (strS.isEmpty()) {
            qt1 qt1Var = st1.S;
            ri0Var.accept(new kl0(-9223372036854775807L, -9223372036854775807L, dj3.V));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strS);
        b(spannableStringBuilder, this.T, 0, 0, spannableStringBuilder.length(), 16711680);
        a(spannableStringBuilder, this.U, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.V;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fG = this.W;
        while (jx2Var.a() >= 8) {
            int i7 = jx2Var.b;
            int iG = jx2Var.g();
            int iG2 = jx2Var.g();
            if (iG2 == 1937013100) {
                r26.c(jx2Var.a() >= 2 ? i3 : i4);
                int iA2 = jx2Var.A();
                int i8 = i4;
                while (i8 < iA2) {
                    r26.c(jx2Var.a() >= 12 ? i3 : i4);
                    int iA3 = jx2Var.A();
                    int iA4 = jx2Var.A();
                    jx2Var.H(2);
                    int i9 = i8;
                    int iU = jx2Var.u();
                    jx2Var.H(i3);
                    int iG3 = jx2Var.g();
                    if (iA4 > spannableStringBuilder.length()) {
                        StringBuilder sbL = sc0.l(iA4, "Truncating styl end (", ") to cueText.length() (");
                        sbL.append(spannableStringBuilder.length());
                        sbL.append(").");
                        qi5.g(sbL.toString());
                        iA4 = spannableStringBuilder.length();
                    }
                    if (iA3 >= iA4) {
                        qi5.g("Ignoring styl with start (" + iA3 + ") >= end (" + iA4 + ").");
                    } else {
                        int i10 = iA4;
                        b(spannableStringBuilder, iU, this.T, iA3, i10, 0);
                        a(spannableStringBuilder, iG3, this.U, iA3, i10, 0);
                    }
                    i8 = i9 + 1;
                    i3 = 1;
                    i4 = 0;
                }
            } else if (iG2 == 1952608120 && this.S) {
                r26.c(jx2Var.a() >= 2);
                fG = lw4.g(jx2Var.A() / this.X, 0.0f, 0.95f);
            }
            jx2Var.G(i7 + iG);
            i3 = 1;
            i4 = 0;
        }
        ri0Var.accept(new kl0(-9223372036854775807L, -9223372036854775807L, st1.q(new fl0(spannableStringBuilder, null, null, null, fG, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f))));
    }

    @Override // defpackage.q34
    public final int s() {
        return 2;
    }
}
