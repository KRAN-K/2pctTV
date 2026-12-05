package defpackage;

import android.widget.ImageButton;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fq extends u02 implements df1 {
    public static final fq S;
    public static final fq T;
    public static final fq U;
    public static final fq V;
    public static final fq W;
    public static final fq X;
    public static final fq Y;
    public static final fq Z;
    public static final fq a0;
    public static final fq b0;
    public static final fq c0;
    public static final fq d0;
    public static final fq e0;
    public static final fq f0;
    public static final fq g0;
    public static final fq h0;
    public static final fq i0;
    public static final fq j0;
    public static final fq k0;
    public static final fq l0;
    public static final fq m0;
    public static final fq n0;
    public static final fq o0;
    public static final fq p0;
    public static final fq q0;
    public static final fq r0;
    public static final fq s0;
    public static final fq t0;
    public static final fq u0;
    public static final fq v0;
    public final /* synthetic */ int R;

    static {
        int i = 1;
        S = new fq(i, 0);
        T = new fq(i, 1);
        U = new fq(i, 2);
        V = new fq(i, 3);
        W = new fq(i, 4);
        X = new fq(i, 5);
        Y = new fq(i, 6);
        Z = new fq(i, 7);
        a0 = new fq(i, 8);
        b0 = new fq(i, 9);
        c0 = new fq(i, 10);
        d0 = new fq(i, 11);
        e0 = new fq(i, 12);
        f0 = new fq(i, 13);
        g0 = new fq(i, 14);
        h0 = new fq(i, 15);
        i0 = new fq(i, 16);
        j0 = new fq(i, 17);
        k0 = new fq(i, 18);
        l0 = new fq(i, 19);
        m0 = new fq(i, 20);
        n0 = new fq(i, 21);
        o0 = new fq(i, 22);
        p0 = new fq(i, 23);
        q0 = new fq(i, 24);
        r0 = new fq(i, 25);
        s0 = new fq(i, 26);
        t0 = new fq(i, 27);
        u0 = new fq(i, 28);
        v0 = new fq(i, 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fq(int i, int i2) {
        super(i);
        this.R = i2;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        String str;
        Float fH;
        String str2;
        int i = this.R;
        boolean z = false;
        pu4 pu4Var = pu4.a;
        switch (i) {
            case 0:
                tw1 tw1Var = (tw1) obj;
                xv1.f(tw1Var, TranslateLanguage.ITALIAN);
                return new tw1(tw1Var.w("data", "{}"));
            case 1:
                xv1.f((tw1) obj, TranslateLanguage.ITALIAN);
                return pu4Var;
            case 2:
                xv1.f((tw1) obj, TranslateLanguage.ITALIAN);
                return pu4Var;
            case 3:
                xv1.f((tw1) obj, TranslateLanguage.ITALIAN);
                return pu4Var;
            case 4:
                xv1.f((tw1) obj, TranslateLanguage.ITALIAN);
                return pu4Var;
            case 5:
                xv1.f((tw1) obj, TranslateLanguage.ITALIAN);
                return pu4Var;
            case 6:
                xv1.f((tw1) obj, TranslateLanguage.ITALIAN);
                return pu4Var;
            case 7:
                tw1 tw1Var2 = (tw1) obj;
                xv1.f(tw1Var2, TranslateLanguage.ITALIAN);
                cr crVar = cr.a;
                return cr.e(tw1Var2.i("profile"));
            case 8:
                tw1 tw1Var3 = (tw1) obj;
                xv1.f(tw1Var3, TranslateLanguage.ITALIAN);
                return new un(tw1Var3.k("token"), tw1Var3.g("userId"), tw1Var3.w("recoveryCode", null));
            case 9:
                tw1 tw1Var4 = (tw1) obj;
                xv1.f(tw1Var4, TranslateLanguage.ITALIAN);
                return tw1Var4.k("invoiceId");
            case 10:
                tw1 tw1Var5 = (tw1) obj;
                xv1.f(tw1Var5, TranslateLanguage.ITALIAN);
                return new un(tw1Var5.k("token"), tw1Var5.g("userId"), tw1Var5.w("recoveryCode", null));
            case 11:
                tw1 tw1Var6 = (tw1) obj;
                xv1.f(tw1Var6, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(tw1Var6.p("self", false));
            case 12:
                xv1.f((tw1) obj, TranslateLanguage.ITALIAN);
                return Boolean.TRUE;
            case 13:
                xv1.f((tw1) obj, TranslateLanguage.ITALIAN);
                return pu4Var;
            case 14:
                tw1 tw1Var7 = (tw1) obj;
                xv1.f(tw1Var7, TranslateLanguage.ITALIAN);
                return tw1Var7.w("displayName", "");
            case 15:
                tw1 tw1Var8 = (tw1) obj;
                xv1.f(tw1Var8, TranslateLanguage.ITALIAN);
                cr crVar2 = cr.a;
                return cr.e(tw1Var8.i("profile"));
            case 16:
                xv1.f((tw1) obj, TranslateLanguage.ITALIAN);
                return pu4Var;
            case 17:
                o40 o40Var = (o40) obj;
                xv1.f(o40Var, TranslateLanguage.ITALIAN);
                return o40Var.a;
            case 18:
                ik0 ik0Var = (ik0) obj;
                if (ik0Var instanceof mk0) {
                    return (mk0) ik0Var;
                }
                return null;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Boolean.valueOf(obj instanceof ImageButton);
            case 20:
                String str3 = (String) obj;
                xv1.f(str3, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(str3.equals("FenixFlix"));
            case 21:
                String str4 = (String) obj;
                xv1.f(str4, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(!str4.equals("FenixFlix"));
            case 22:
                i81 i81Var = (i81) obj;
                xv1.f(i81Var, TranslateLanguage.ITALIAN);
                return c24.p0(i81Var.b + "p " + i81Var.c + " " + i81Var.d).toString();
            case 23:
                i81 i81Var2 = (i81) obj;
                xv1.f(i81Var2, TranslateLanguage.ITALIAN);
                return Integer.valueOf(i81Var2.b);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                i81 i81Var3 = (i81) obj;
                xv1.f(i81Var3, TranslateLanguage.ITALIAN);
                return Long.valueOf(i81Var3.a);
            case 25:
                y82 y82Var = (y82) obj;
                xv1.f(y82Var, "m");
                String str5 = (String) ((z82) ((b92) y82Var).a()).get(1);
                b92 b92VarB = sl1.b.b(str5);
                if (b92VarB == null) {
                    return null;
                }
                int i2 = Integer.parseInt((String) ((z82) b92VarB.a()).get(1));
                int i3 = Integer.parseInt((String) ((z82) b92VarB.a()).get(2));
                b92 b92VarB2 = sl1.c.b(str5);
                String str6 = b92VarB2 != null ? (String) ((z82) b92VarB2.a()).get(1) : null;
                String str7 = str6 != null ? str6 : "";
                b92 b92VarB3 = sl1.d.b(str5);
                return new rl1(i2, i3, str7, (b92VarB3 == null || (str = (String) ((z82) b92VarB3.a()).get(1)) == null || (fH = i24.h(str)) == null) ? -1.0f : fH.floatValue());
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                String str8 = (String) obj;
                xv1.f(str8, "l");
                ni3 ni3Var = ni3.IGNORE_CASE;
                Pattern patternCompile = Pattern.compile("LANGUAGE=\"([^\"]*)\"", hl0.y(2));
                xv1.e(patternCompile, "compile(...)");
                Matcher matcher = patternCompile.matcher(str8);
                xv1.e(matcher, "matcher(...)");
                b92 b92VarA = b56.a(matcher, 0, str8);
                if (b92VarA != null && (str2 = (String) ((z82) b92VarA.a()).get(1)) != null) {
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase, "toLowerCase(...)");
                    if (k24.u(lowerCase, TranslateLanguage.ENGLISH, false) || lowerCase.equals("eng")) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 27:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 28:
                String str9 = (String) obj;
                xv1.f(str9, TranslateLanguage.ITALIAN);
                return c24.p0(str9).toString();
            default:
                String str10 = (String) obj;
                xv1.f(str10, TranslateLanguage.ITALIAN);
                if (str10.length() > 0 && !k24.u(str10, "#", false)) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
