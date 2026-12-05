package defpackage;

import android.content.Context;
import android.util.Base64;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.clipbox.player.scraper.StreamSource;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jn1 extends u02 implements df1 {
    public static final jn1 S;
    public static final jn1 T;
    public static final jn1 U;
    public static final jn1 V;
    public static final jn1 W;
    public static final jn1 X;
    public static final jn1 Y;
    public static final jn1 Z;
    public static final jn1 a0;
    public static final jn1 b0;
    public static final jn1 c0;
    public static final jn1 d0;
    public static final jn1 e0;
    public static final jn1 f0;
    public static final jn1 g0;
    public static final jn1 h0;
    public static final jn1 i0;
    public static final jn1 j0;
    public static final jn1 k0;
    public static final jn1 l0;
    public static final jn1 m0;
    public static final jn1 n0;
    public static final jn1 o0;
    public static final jn1 p0;
    public static final jn1 q0;
    public static final jn1 r0;
    public static final jn1 s0;
    public static final jn1 t0;
    public static final jn1 u0;
    public static final jn1 v0;
    public final /* synthetic */ int R;

    static {
        int i = 1;
        S = new jn1(i, 0);
        T = new jn1(i, 1);
        U = new jn1(i, 2);
        V = new jn1(i, 3);
        W = new jn1(i, 4);
        X = new jn1(i, 5);
        Y = new jn1(i, 6);
        Z = new jn1(i, 7);
        a0 = new jn1(i, 8);
        b0 = new jn1(i, 9);
        c0 = new jn1(i, 10);
        d0 = new jn1(i, 11);
        e0 = new jn1(i, 12);
        f0 = new jn1(i, 13);
        g0 = new jn1(i, 14);
        h0 = new jn1(i, 15);
        i0 = new jn1(i, 16);
        j0 = new jn1(i, 17);
        k0 = new jn1(i, 18);
        l0 = new jn1(i, 19);
        m0 = new jn1(i, 20);
        n0 = new jn1(i, 21);
        o0 = new jn1(i, 22);
        p0 = new jn1(i, 23);
        q0 = new jn1(i, 24);
        r0 = new jn1(i, 25);
        s0 = new jn1(i, 26);
        t0 = new jn1(i, 27);
        u0 = new jn1(i, 28);
        v0 = new jn1(i, 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jn1(int i, int i2) {
        super(i);
        this.R = i2;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x02e1  */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        Object objA;
        cq1 cq1VarC;
        boolean z = false;
        switch (this.R) {
            case 0:
                y82 y82Var = (y82) obj;
                xv1.f(y82Var, TranslateLanguage.ITALIAN);
                kn1 kn1Var = kn1.a;
                b92 b92Var = (b92) y82Var;
                String str = (String) ((z82) b92Var.a()).get(1);
                String str2 = (String) ((z82) b92Var.a()).get(2);
                try {
                    byte[] bArrDecode = Base64.decode(str, 11);
                    PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(kn1.g("Ids=")).generatePublic(new X509EncodedKeySpec(Base64.decode(kn1.g("Kd4rV2m7naE1vkb_dfjhtLmwu5_xWso0YGUSXnSUAW7QE9XqzEkHwSx94XPDJCp_0NeYATJNCAxQz7w48CgTvlGpubjFtc_W56TzGYnpi_cGhhJ1Y2m9UcU1839GwB5NkhXoPupAn25lPRjjJfxutglAIAzLJ2uW-kc77Q=="), 0)));
                    Signature signature = Signature.getInstance(kn1.g("N9ABEhn6s4AKuVn1S8GQ"));
                    signature.initVerify(publicKeyGeneratePublic);
                    signature.update(bArrDecode);
                    if (signature.verify(Base64.decode(str2, 11))) {
                        xv1.c(bArrDecode);
                        List listZ = c24.Z(new String(bArrDecode, u80.a), new char[]{'|'}, 6);
                        String str3 = (String) listZ.get(2);
                        if (!xv1.a(str3, kn1.g("CvcuRQ=="))) {
                            xv1.f(str3, "<this>");
                            try {
                                bq1 bq1Var = new bq1();
                                bq1Var.f(null, str3);
                                cq1VarC = bq1Var.c();
                            } catch (IllegalArgumentException unused) {
                                cq1VarC = null;
                            }
                            if (cq1VarC == null || !cq1VarC.j) {
                                objA = null;
                            }
                        }
                        objA = new in1(Long.parseLong((String) listZ.get(0)), Long.parseLong((String) listZ.get(1)), c24.s0(str3, '/'));
                    } else {
                        objA = null;
                    }
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                return (in1) (objA instanceof dm3 ? null : objA);
            case 1:
                ya0 ya0Var = (ya0) obj;
                xv1.f(ya0Var, "$this$buildSerialDescriptor");
                ya0.a(ya0Var, "JsonPrimitive", new py1(l3.d0));
                ya0.a(ya0Var, "JsonNull", new py1(l3.e0));
                ya0.a(ya0Var, "JsonLiteral", new py1(l3.f0));
                ya0.a(ya0Var, "JsonObject", new py1(l3.g0));
                ya0.a(ya0Var, "JsonArray", new py1(l3.h0));
                return pu4.a;
            case 2:
                Map.Entry entry = (Map.Entry) obj;
                xv1.f(entry, "<name for destructuring parameter 0>");
                String str4 = (String) entry.getKey();
                jy1 jy1Var = (jy1) entry.getValue();
                StringBuilder sb = new StringBuilder();
                v14.a(sb, str4);
                sb.append(':');
                sb.append(jy1Var);
                String string = sb.toString();
                xv1.e(string, "toString(...)");
                return string;
            case 3:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 4:
                Context context = (Context) obj;
                xv1.f(context, TranslateLanguage.ITALIAN);
                oo2 oo2Var = oo2.a;
                return oo2.a(context);
            case 5:
                bw4 bw4Var = (bw4) obj;
                xv1.f(bw4Var, TranslateLanguage.ITALIAN);
                return bw4Var.a + ":" + bw4Var.b + ":" + bw4Var.d.size() + ":" + bw4Var.c;
            case 6:
                Context context2 = (Context) obj;
                xv1.f(context2, TranslateLanguage.ITALIAN);
                f91 f91Var = f91.a;
                return f91.a(context2);
            case 7:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 8:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 9:
                Map.Entry entry2 = (Map.Entry) obj;
                xv1.f(entry2, TranslateLanguage.ITALIAN);
                return (Comparable) entry2.getValue();
            case 10:
                Map.Entry entry3 = (Map.Entry) obj;
                xv1.f(entry3, TranslateLanguage.ITALIAN);
                return (Comparable) entry3.getValue();
            case 11:
                StreamSource streamSource = (StreamSource) obj;
                xv1.f(streamSource, TranslateLanguage.ITALIAN);
                return streamSource.getProvider();
            case 12:
                Throwable th2 = (Throwable) obj;
                xv1.f(th2, TranslateLanguage.ITALIAN);
                return th2.getCause();
            case 13:
                Throwable th3 = (Throwable) obj;
                xv1.f(th3, TranslateLanguage.ITALIAN);
                String simpleName = th3.getClass().getSimpleName();
                String message = th3.getMessage();
                return sc0.f(simpleName, ": ", message != null ? c24.m0(80, message) : null);
            case 14:
                rs3 rs3Var = (rs3) obj;
                xv1.f(rs3Var, TranslateLanguage.ITALIAN);
                return t00.k(rs3Var.a, rs3Var.e, "#", "/");
            case 15:
                Throwable th4 = (Throwable) obj;
                xv1.f(th4, TranslateLanguage.ITALIAN);
                return th4.getCause();
            case 16:
                return Boolean.valueOf(obj instanceof ab2);
            case 17:
                Throwable th5 = (Throwable) obj;
                xv1.f(th5, TranslateLanguage.ITALIAN);
                return th5.getCause();
            case 18:
                y82 y82Var2 = (y82) obj;
                xv1.f(y82Var2, TranslateLanguage.ITALIAN);
                return j24.k((String) ((z82) ((b92) y82Var2).a()).get(1));
            case com.google.crypto.tink.subtle.Base64.Encoder.LINE_GROUPS /* 19 */:
                y82 y82Var3 = (y82) obj;
                xv1.f(y82Var3, TranslateLanguage.ITALIAN);
                return j24.k((String) ((z82) ((b92) y82Var3).a()).get(1));
            case 20:
                String str5 = (String) obj;
                xv1.f(str5, TranslateLanguage.ITALIAN);
                return c24.p0(str5).toString();
            case 21:
                String str6 = (String) obj;
                xv1.f(str6, TranslateLanguage.ITALIAN);
                if (str6.length() > 0 && !k24.u(str6, "#", false)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 22:
                String strValueOf = String.valueOf(((Character) obj).charValue());
                xv1.f(strValueOf, "literal");
                String strQuote = Pattern.quote(strValueOf);
                xv1.e(strQuote, "quote(...)");
                return strQuote;
            case 23:
                r12 r12Var = (r12) obj;
                xv1.f(r12Var, TranslateLanguage.ITALIAN);
                return r12Var.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                r12 r12Var2 = (r12) obj;
                xv1.f(r12Var2, TranslateLanguage.ITALIAN);
                return r12Var2.b;
            case 25:
                qw2 qw2Var = (qw2) obj;
                xv1.f(qw2Var, TranslateLanguage.ITALIAN);
                Object obj2 = qw2Var.R;
                xv1.e(obj2, "<get-first>(...)");
                return (String) obj2;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                qw2 qw2Var2 = (qw2) obj;
                xv1.f(qw2Var2, TranslateLanguage.ITALIAN);
                return (String) qw2Var2.S;
            case 27:
                qw2 qw2Var3 = (qw2) obj;
                xv1.f(qw2Var3, TranslateLanguage.ITALIAN);
                return (CharSequence) qw2Var3.R;
            case 28:
                h81 h81Var = (h81) obj;
                xv1.f(h81Var, "h");
                String provider = h81Var.a.getProvider();
                int i = h81Var.b;
                f81 f81Var = h81Var.e;
                String str7 = "";
                if (f81Var != null) {
                    z81 z81Var = z81.a;
                    String strO = t00.o("/", z81.g(h81Var), f81Var.g ? "/nosound" : "");
                    if (strO != null) {
                        str7 = strO;
                    }
                }
                return provider + ":" + i + str7;
            default:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
        }
    }
}
