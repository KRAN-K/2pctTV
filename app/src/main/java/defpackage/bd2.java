package defpackage;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bd2 {
    public static final bd2 J = new bd2(new zc2());
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public static final String p0;
    public static final String q0;
    public static final String r0;
    public final CharSequence A;
    public final CharSequence B;
    public final Integer C;
    public final Integer D;
    public final CharSequence E;
    public final CharSequence F;
    public final CharSequence G;
    public final Integer H;
    public final Bundle I;
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final CharSequence f;
    public final CharSequence g;
    public final Long h;
    public final tf3 i;
    public final tf3 j;
    public final byte[] k;
    public final Integer l;
    public final Uri m;
    public final Integer n;
    public final Integer o;
    public final Integer p;
    public final Boolean q;
    public final Boolean r;
    public final Integer s;
    public final Integer t;
    public final Integer u;
    public final Integer v;
    public final Integer w;
    public final Integer x;
    public final Integer y;
    public final CharSequence z;

    static {
        int i = lw4.a;
        K = Integer.toString(0, 36);
        L = Integer.toString(1, 36);
        M = Integer.toString(2, 36);
        N = Integer.toString(3, 36);
        O = Integer.toString(4, 36);
        P = Integer.toString(5, 36);
        Q = Integer.toString(6, 36);
        R = Integer.toString(8, 36);
        S = Integer.toString(9, 36);
        T = Integer.toString(10, 36);
        U = Integer.toString(11, 36);
        V = Integer.toString(12, 36);
        W = Integer.toString(13, 36);
        X = Integer.toString(14, 36);
        Y = Integer.toString(15, 36);
        Z = Integer.toString(16, 36);
        a0 = Integer.toString(17, 36);
        b0 = Integer.toString(18, 36);
        c0 = Integer.toString(19, 36);
        d0 = Integer.toString(20, 36);
        e0 = Integer.toString(21, 36);
        f0 = Integer.toString(22, 36);
        g0 = Integer.toString(23, 36);
        h0 = Integer.toString(24, 36);
        i0 = Integer.toString(25, 36);
        j0 = Integer.toString(26, 36);
        k0 = Integer.toString(27, 36);
        l0 = Integer.toString(28, 36);
        m0 = Integer.toString(29, 36);
        n0 = Integer.toString(30, 36);
        o0 = Integer.toString(31, 36);
        p0 = Integer.toString(32, 36);
        q0 = Integer.toString(33, 36);
        r0 = Integer.toString(1000, 36);
    }

    public bd2(zc2 zc2Var) {
        Boolean boolValueOf = zc2Var.q;
        Integer numValueOf = zc2Var.p;
        Integer numValueOf2 = zc2Var.G;
        int i = 1;
        int i2 = 0;
        int i3 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                            break;
                        case 20:
                        case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        default:
                            i = 0;
                            break;
                        case 21:
                            i = 2;
                            break;
                        case 22:
                            i = 3;
                            break;
                        case 23:
                            i = 4;
                            break;
                        case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                            i = 5;
                            break;
                        case 25:
                            i = 6;
                            break;
                    }
                    i3 = i;
                }
                numValueOf = Integer.valueOf(i3);
            }
        } else if (numValueOf != null) {
            boolean z = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z);
            if (z && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i2 = 21;
                        break;
                    case 3:
                        i2 = 22;
                        break;
                    case 4:
                        i2 = 23;
                        break;
                    case 5:
                        i2 = 24;
                        break;
                    case 6:
                        i2 = 25;
                        break;
                    default:
                        i2 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i2);
            }
        }
        this.a = zc2Var.a;
        this.b = zc2Var.b;
        this.c = zc2Var.c;
        this.d = zc2Var.d;
        this.e = zc2Var.e;
        this.f = zc2Var.f;
        this.g = zc2Var.g;
        this.h = zc2Var.h;
        this.i = zc2Var.i;
        this.j = zc2Var.j;
        this.k = zc2Var.k;
        this.l = zc2Var.l;
        this.m = zc2Var.m;
        this.n = zc2Var.n;
        this.o = zc2Var.o;
        this.p = numValueOf;
        this.q = boolValueOf;
        this.r = zc2Var.r;
        Integer num = zc2Var.s;
        this.s = num;
        this.t = num;
        this.u = zc2Var.t;
        this.v = zc2Var.u;
        this.w = zc2Var.v;
        this.x = zc2Var.w;
        this.y = zc2Var.x;
        this.z = zc2Var.y;
        this.A = zc2Var.z;
        this.B = zc2Var.A;
        this.C = zc2Var.B;
        this.D = zc2Var.C;
        this.E = zc2Var.D;
        this.F = zc2Var.E;
        this.G = zc2Var.F;
        this.H = numValueOf2;
        this.I = zc2Var.H;
    }

    public static bd2 b(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        zc2 zc2Var = new zc2();
        zc2Var.a = bundle.getCharSequence(K);
        zc2Var.b = bundle.getCharSequence(L);
        zc2Var.c = bundle.getCharSequence(M);
        zc2Var.d = bundle.getCharSequence(N);
        zc2Var.e = bundle.getCharSequence(O);
        zc2Var.f = bundle.getCharSequence(P);
        zc2Var.g = bundle.getCharSequence(Q);
        byte[] byteArray = bundle.getByteArray(T);
        String str = m0;
        Integer numValueOf = bundle.containsKey(str) ? Integer.valueOf(bundle.getInt(str)) : null;
        zc2Var.k = byteArray != null ? (byte[]) byteArray.clone() : null;
        zc2Var.l = numValueOf;
        zc2Var.m = (Uri) bundle.getParcelable(U);
        zc2Var.y = bundle.getCharSequence(f0);
        zc2Var.z = bundle.getCharSequence(g0);
        zc2Var.A = bundle.getCharSequence(h0);
        zc2Var.D = bundle.getCharSequence(k0);
        zc2Var.E = bundle.getCharSequence(l0);
        zc2Var.F = bundle.getCharSequence(n0);
        zc2Var.H = bundle.getBundle(r0);
        String str2 = R;
        if (bundle.containsKey(str2) && (bundle3 = bundle.getBundle(str2)) != null) {
            zc2Var.i = tf3.a(bundle3);
        }
        String str3 = S;
        if (bundle.containsKey(str3) && (bundle2 = bundle.getBundle(str3)) != null) {
            zc2Var.j = tf3.a(bundle2);
        }
        String str4 = q0;
        if (bundle.containsKey(str4)) {
            long j = bundle.getLong(str4);
            Long lValueOf = Long.valueOf(j);
            r26.c(j >= 0);
            zc2Var.h = lValueOf;
        }
        String str5 = V;
        if (bundle.containsKey(str5)) {
            zc2Var.n = Integer.valueOf(bundle.getInt(str5));
        }
        String str6 = W;
        if (bundle.containsKey(str6)) {
            zc2Var.o = Integer.valueOf(bundle.getInt(str6));
        }
        String str7 = X;
        if (bundle.containsKey(str7)) {
            zc2Var.p = Integer.valueOf(bundle.getInt(str7));
        }
        String str8 = p0;
        if (bundle.containsKey(str8)) {
            zc2Var.q = Boolean.valueOf(bundle.getBoolean(str8));
        }
        String str9 = Y;
        if (bundle.containsKey(str9)) {
            zc2Var.r = Boolean.valueOf(bundle.getBoolean(str9));
        }
        String str10 = Z;
        if (bundle.containsKey(str10)) {
            zc2Var.s = Integer.valueOf(bundle.getInt(str10));
        }
        String str11 = a0;
        if (bundle.containsKey(str11)) {
            zc2Var.t = Integer.valueOf(bundle.getInt(str11));
        }
        String str12 = b0;
        if (bundle.containsKey(str12)) {
            zc2Var.u = Integer.valueOf(bundle.getInt(str12));
        }
        String str13 = c0;
        if (bundle.containsKey(str13)) {
            zc2Var.v = Integer.valueOf(bundle.getInt(str13));
        }
        String str14 = d0;
        if (bundle.containsKey(str14)) {
            zc2Var.w = Integer.valueOf(bundle.getInt(str14));
        }
        String str15 = e0;
        if (bundle.containsKey(str15)) {
            zc2Var.x = Integer.valueOf(bundle.getInt(str15));
        }
        String str16 = i0;
        if (bundle.containsKey(str16)) {
            zc2Var.B = Integer.valueOf(bundle.getInt(str16));
        }
        String str17 = j0;
        if (bundle.containsKey(str17)) {
            zc2Var.C = Integer.valueOf(bundle.getInt(str17));
        }
        String str18 = o0;
        if (bundle.containsKey(str18)) {
            zc2Var.G = Integer.valueOf(bundle.getInt(str18));
        }
        return new bd2(zc2Var);
    }

    public final zc2 a() {
        zc2 zc2Var = new zc2();
        zc2Var.a = this.a;
        zc2Var.b = this.b;
        zc2Var.c = this.c;
        zc2Var.d = this.d;
        zc2Var.e = this.e;
        zc2Var.f = this.f;
        zc2Var.g = this.g;
        zc2Var.h = this.h;
        zc2Var.i = this.i;
        zc2Var.j = this.j;
        zc2Var.k = this.k;
        zc2Var.l = this.l;
        zc2Var.m = this.m;
        zc2Var.n = this.n;
        zc2Var.o = this.o;
        zc2Var.p = this.p;
        zc2Var.q = this.q;
        zc2Var.r = this.r;
        zc2Var.s = this.t;
        zc2Var.t = this.u;
        zc2Var.u = this.v;
        zc2Var.v = this.w;
        zc2Var.w = this.x;
        zc2Var.x = this.y;
        zc2Var.y = this.z;
        zc2Var.z = this.A;
        zc2Var.A = this.B;
        zc2Var.B = this.C;
        zc2Var.C = this.D;
        zc2Var.D = this.E;
        zc2Var.E = this.F;
        zc2Var.F = this.G;
        zc2Var.G = this.H;
        zc2Var.H = this.I;
        return zc2Var;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.a;
        if (charSequence != null) {
            bundle.putCharSequence(K, charSequence);
        }
        CharSequence charSequence2 = this.b;
        if (charSequence2 != null) {
            bundle.putCharSequence(L, charSequence2);
        }
        CharSequence charSequence3 = this.c;
        if (charSequence3 != null) {
            bundle.putCharSequence(M, charSequence3);
        }
        CharSequence charSequence4 = this.d;
        if (charSequence4 != null) {
            bundle.putCharSequence(N, charSequence4);
        }
        CharSequence charSequence5 = this.e;
        if (charSequence5 != null) {
            bundle.putCharSequence(O, charSequence5);
        }
        CharSequence charSequence6 = this.f;
        if (charSequence6 != null) {
            bundle.putCharSequence(P, charSequence6);
        }
        CharSequence charSequence7 = this.g;
        if (charSequence7 != null) {
            bundle.putCharSequence(Q, charSequence7);
        }
        Long l = this.h;
        if (l != null) {
            bundle.putLong(q0, l.longValue());
        }
        byte[] bArr = this.k;
        if (bArr != null) {
            bundle.putByteArray(T, bArr);
        }
        Uri uri = this.m;
        if (uri != null) {
            bundle.putParcelable(U, uri);
        }
        CharSequence charSequence8 = this.z;
        if (charSequence8 != null) {
            bundle.putCharSequence(f0, charSequence8);
        }
        CharSequence charSequence9 = this.A;
        if (charSequence9 != null) {
            bundle.putCharSequence(g0, charSequence9);
        }
        CharSequence charSequence10 = this.B;
        if (charSequence10 != null) {
            bundle.putCharSequence(h0, charSequence10);
        }
        CharSequence charSequence11 = this.E;
        if (charSequence11 != null) {
            bundle.putCharSequence(k0, charSequence11);
        }
        CharSequence charSequence12 = this.F;
        if (charSequence12 != null) {
            bundle.putCharSequence(l0, charSequence12);
        }
        CharSequence charSequence13 = this.G;
        if (charSequence13 != null) {
            bundle.putCharSequence(n0, charSequence13);
        }
        tf3 tf3Var = this.i;
        if (tf3Var != null) {
            bundle.putBundle(R, tf3Var.c());
        }
        tf3 tf3Var2 = this.j;
        if (tf3Var2 != null) {
            bundle.putBundle(S, tf3Var2.c());
        }
        Integer num = this.n;
        if (num != null) {
            bundle.putInt(V, num.intValue());
        }
        Integer num2 = this.o;
        if (num2 != null) {
            bundle.putInt(W, num2.intValue());
        }
        Integer num3 = this.p;
        if (num3 != null) {
            bundle.putInt(X, num3.intValue());
        }
        Boolean bool = this.q;
        if (bool != null) {
            bundle.putBoolean(p0, bool.booleanValue());
        }
        Boolean bool2 = this.r;
        if (bool2 != null) {
            bundle.putBoolean(Y, bool2.booleanValue());
        }
        Integer num4 = this.t;
        if (num4 != null) {
            bundle.putInt(Z, num4.intValue());
        }
        Integer num5 = this.u;
        if (num5 != null) {
            bundle.putInt(a0, num5.intValue());
        }
        Integer num6 = this.v;
        if (num6 != null) {
            bundle.putInt(b0, num6.intValue());
        }
        Integer num7 = this.w;
        if (num7 != null) {
            bundle.putInt(c0, num7.intValue());
        }
        Integer num8 = this.x;
        if (num8 != null) {
            bundle.putInt(d0, num8.intValue());
        }
        Integer num9 = this.y;
        if (num9 != null) {
            bundle.putInt(e0, num9.intValue());
        }
        Integer num10 = this.C;
        if (num10 != null) {
            bundle.putInt(i0, num10.intValue());
        }
        Integer num11 = this.D;
        if (num11 != null) {
            bundle.putInt(j0, num11.intValue());
        }
        Integer num12 = this.l;
        if (num12 != null) {
            bundle.putInt(m0, num12.intValue());
        }
        Integer num13 = this.H;
        if (num13 != null) {
            bundle.putInt(o0, num13.intValue());
        }
        Bundle bundle2 = this.I;
        if (bundle2 != null) {
            bundle.putBundle(r0, bundle2);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bd2.class == obj.getClass()) {
            bd2 bd2Var = (bd2) obj;
            if (lw4.a(this.a, bd2Var.a) && lw4.a(this.b, bd2Var.b) && lw4.a(this.c, bd2Var.c) && lw4.a(this.d, bd2Var.d) && lw4.a(this.e, bd2Var.e) && lw4.a(this.f, bd2Var.f) && lw4.a(this.g, bd2Var.g) && lw4.a(this.h, bd2Var.h) && lw4.a(this.i, bd2Var.i) && lw4.a(this.j, bd2Var.j) && Arrays.equals(this.k, bd2Var.k) && lw4.a(this.l, bd2Var.l) && lw4.a(this.m, bd2Var.m) && lw4.a(this.n, bd2Var.n) && lw4.a(this.o, bd2Var.o) && lw4.a(this.p, bd2Var.p) && lw4.a(this.q, bd2Var.q) && lw4.a(this.r, bd2Var.r) && lw4.a(this.t, bd2Var.t) && lw4.a(this.u, bd2Var.u) && lw4.a(this.v, bd2Var.v) && lw4.a(this.w, bd2Var.w) && lw4.a(this.x, bd2Var.x) && lw4.a(this.y, bd2Var.y) && lw4.a(this.z, bd2Var.z) && lw4.a(this.A, bd2Var.A) && lw4.a(this.B, bd2Var.B) && lw4.a(this.C, bd2Var.C) && lw4.a(this.D, bd2Var.D) && lw4.a(this.E, bd2Var.E) && lw4.a(this.F, bd2Var.F) && lw4.a(this.G, bd2Var.G) && lw4.a(this.H, bd2Var.H)) {
                if ((this.I == null) == (bd2Var.I == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, Integer.valueOf(Arrays.hashCode(this.k)), this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, Boolean.valueOf(this.I == null)});
    }
}
