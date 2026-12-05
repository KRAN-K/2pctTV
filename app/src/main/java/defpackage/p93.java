package defpackage;

import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.providers.Provider;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p93 extends u02 implements df1 {
    public static final p93 S;
    public static final p93 T;
    public static final p93 U;
    public static final p93 V;
    public static final p93 W;
    public static final p93 X;
    public static final p93 Y;
    public static final p93 Z;
    public static final p93 a0;
    public static final p93 b0;
    public static final p93 c0;
    public static final p93 d0;
    public static final p93 e0;
    public static final p93 f0;
    public static final p93 g0;
    public static final p93 h0;
    public static final p93 i0;
    public static final p93 j0;
    public static final p93 k0;
    public static final p93 l0;
    public static final p93 m0;
    public static final p93 n0;
    public static final p93 o0;
    public static final p93 p0;
    public static final p93 q0;
    public static final p93 r0;
    public static final p93 s0;
    public static final p93 t0;
    public static final p93 u0;
    public static final p93 v0;
    public final /* synthetic */ int R;

    static {
        int i = 1;
        S = new p93(i, 0);
        T = new p93(i, 1);
        U = new p93(i, 2);
        V = new p93(i, 3);
        W = new p93(i, 4);
        X = new p93(i, 5);
        Y = new p93(i, 6);
        Z = new p93(i, 7);
        a0 = new p93(i, 8);
        b0 = new p93(i, 9);
        c0 = new p93(i, 10);
        d0 = new p93(i, 11);
        e0 = new p93(i, 12);
        f0 = new p93(i, 13);
        g0 = new p93(i, 14);
        h0 = new p93(i, 15);
        i0 = new p93(i, 16);
        j0 = new p93(i, 17);
        k0 = new p93(i, 18);
        l0 = new p93(i, 19);
        m0 = new p93(i, 20);
        n0 = new p93(i, 21);
        o0 = new p93(i, 22);
        p0 = new p93(i, 23);
        q0 = new p93(i, 24);
        r0 = new p93(i, 25);
        s0 = new p93(i, 26);
        t0 = new p93(i, 27);
        u0 = new p93(i, 28);
        v0 = new p93(i, 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p93(int i, int i2) {
        super(i);
        this.R = i2;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        boolean z = false;
        switch (this.R) {
            case 0:
                no noVar = (no) obj;
                xv1.f(noVar, TranslateLanguage.ITALIAN);
                return noVar.a + ":" + noVar.b + ":" + noVar.c;
            case 1:
                Provider provider = (Provider) obj;
                xv1.f(provider, TranslateLanguage.ITALIAN);
                return provider.getLanguage();
            case 2:
                Provider provider2 = (Provider) obj;
                xv1.f(provider2, TranslateLanguage.ITALIAN);
                return provider2.getName();
            case 3:
                Provider provider3 = (Provider) obj;
                xv1.f(provider3, TranslateLanguage.ITALIAN);
                return provider3.getLanguage();
            case 4:
                Provider provider4 = (Provider) obj;
                xv1.f(provider4, TranslateLanguage.ITALIAN);
                return provider4.getName();
            case 5:
                return c24.m0(18, ((hd3) obj).d);
            case 6:
                qw2 qw2Var = (qw2) obj;
                xv1.f(qw2Var, TranslateLanguage.ITALIAN);
                return ((pg3) qw2Var.R).a;
            case 7:
                vr3 vr3Var = (vr3) obj;
                xv1.f(vr3Var, TranslateLanguage.ITALIAN);
                return vr3Var.iterator();
            case 8:
            case 9:
                return obj;
            case 10:
                return Boolean.valueOf(obj == null);
            case 11:
                String str = (String) obj;
                xv1.f(str, TranslateLanguage.ITALIAN);
                return c24.j0(str, '-');
            case 12:
                String str2 = (String) obj;
                xv1.f(str2, TranslateLanguage.ITALIAN);
                return g62.c(str2);
            case 13:
                qw2 qw2Var2 = (qw2) obj;
                xv1.f(qw2Var2, TranslateLanguage.ITALIAN);
                Object obj2 = qw2Var2.R;
                xv1.e(obj2, "<get-first>(...)");
                return (String) obj2;
            case 14:
                qw2 qw2Var3 = (qw2) obj;
                xv1.f(qw2Var3, TranslateLanguage.ITALIAN);
                return (String) qw2Var3.S;
            case 15:
                ay3 ay3Var = (ay3) obj;
                xv1.f(ay3Var, TranslateLanguage.ITALIAN);
                String str3 = ay3Var.b;
                return str3 != null ? str3 : "?";
            case 16:
                qw2 qw2Var4 = (qw2) obj;
                xv1.f(qw2Var4, TranslateLanguage.ITALIAN);
                return String.valueOf(((List) qw2Var4.S).size());
            case 17:
                List list = (List) obj;
                xv1.f(list, TranslateLanguage.ITALIAN);
                return String.valueOf(list.size());
            case 18:
                by3 by3Var = (by3) obj;
                xv1.f(by3Var, TranslateLanguage.ITALIAN);
                return by3Var.c.size() + " distinct 4-grams";
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                n45 n45Var = (n45) obj;
                xv1.f(n45Var, TranslateLanguage.ITALIAN);
                return c24.p0(n45Var.c).toString();
            case 20:
                y82 y82Var = (y82) obj;
                xv1.f(y82Var, TranslateLanguage.ITALIAN);
                return (String) ((z82) ((b92) y82Var).a()).get(1);
            case 21:
                String str4 = (String) obj;
                xv1.f(str4, TranslateLanguage.ITALIAN);
                return c24.p0(str4).toString();
            case 22:
                String str5 = (String) obj;
                xv1.f(str5, TranslateLanguage.ITALIAN);
                if (k24.u(str5, "#EXT-X-MEDIA:", false) && c24.w(str5, "TYPE=AUDIO", false) && c24.w(str5, "URI=\"", false)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 23:
                y82 y82Var2 = (y82) obj;
                xv1.f(y82Var2, TranslateLanguage.ITALIAN);
                return i24.g((String) ((z82) ((b92) y82Var2).a()).get(1));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                y82 y82Var3 = (y82) obj;
                xv1.f(y82Var3, TranslateLanguage.ITALIAN);
                String str6 = (String) ((z82) ((b92) y82Var3).a()).get(1);
                Locale locale = Locale.US;
                return c24.j0(sc0.j(locale, "US", str6, locale, "toLowerCase(...)"), '-');
            case 25:
                String str7 = (String) obj;
                xv1.f(str7, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(u34.e.d(c24.r0(str7).toString()));
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                String str8 = (String) obj;
                xv1.f(str8, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(c24.w(str8, "-->", false));
            case 27:
                y82 y82Var4 = (y82) obj;
                xv1.f(y82Var4, TranslateLanguage.ITALIAN);
                mi3 mi3Var = x34.a;
                b92 b92Var = (b92) y82Var4;
                return new qw2(Long.valueOf(x34.a((String) ((z82) b92Var.a()).get(1))), Long.valueOf(x34.a((String) ((z82) b92Var.a()).get(2))));
            case 28:
                cc4 cc4Var = (cc4) obj;
                xv1.f(cc4Var, TranslateLanguage.ITALIAN);
                return cc4Var.a + "\u0002" + cc4Var.b + "\u0002" + cc4Var.c + "\u0002" + cc4Var.d;
            default:
                Map.Entry entry = (Map.Entry) obj;
                xv1.f(entry, TranslateLanguage.ITALIAN);
                return "&" + entry.getKey() + "=" + entry.getValue();
        }
    }
}
