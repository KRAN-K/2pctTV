package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bh0 {
    public static final bh0 e;
    public static final bh0 f;
    public static final bh0 g;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        ia0 ia0Var = ia0.r;
        ia0 ia0Var2 = ia0.s;
        ia0 ia0Var3 = ia0.t;
        ia0 ia0Var4 = ia0.l;
        ia0 ia0Var5 = ia0.n;
        ia0 ia0Var6 = ia0.m;
        ia0 ia0Var7 = ia0.o;
        ia0 ia0Var8 = ia0.q;
        ia0 ia0Var9 = ia0.p;
        ia0[] ia0VarArr = {ia0Var, ia0Var2, ia0Var3, ia0Var4, ia0Var5, ia0Var6, ia0Var7, ia0Var8, ia0Var9};
        ia0[] ia0VarArr2 = {ia0Var, ia0Var2, ia0Var3, ia0Var4, ia0Var5, ia0Var6, ia0Var7, ia0Var8, ia0Var9, ia0.j, ia0.k, ia0.h, ia0.i, ia0.f, ia0.g, ia0.e};
        ah0 ah0Var = new ah0();
        ah0Var.b((ia0[]) Arrays.copyOf(ia0VarArr, 9));
        kc4 kc4Var = kc4.TLS_1_3;
        kc4 kc4Var2 = kc4.TLS_1_2;
        ah0Var.d(kc4Var, kc4Var2);
        ah0Var.b = true;
        ah0Var.a();
        ah0 ah0Var2 = new ah0();
        ah0Var2.b((ia0[]) Arrays.copyOf(ia0VarArr2, 16));
        ah0Var2.d(kc4Var, kc4Var2);
        ah0Var2.b = true;
        e = ah0Var2.a();
        ah0 ah0Var3 = new ah0();
        ah0Var3.b((ia0[]) Arrays.copyOf(ia0VarArr2, 16));
        ah0Var3.d(kc4Var, kc4Var2, kc4.TLS_1_1, kc4.TLS_1_0);
        ah0Var3.b = true;
        f = ah0Var3.a();
        g = new bh0(false, false, null, null);
    }

    public bh0(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final List a() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(ia0.b.q(str));
        }
        return ic0.w0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !kw4.i(strArr, sSLSocket.getEnabledProtocols(), dp2.S)) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || kw4.i(strArr2, sSLSocket.getEnabledCipherSuites(), ia0.c);
    }

    public final List c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(a70.c(str));
        }
        return ic0.w0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bh0)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        bh0 bh0Var = (bh0) obj;
        boolean z = bh0Var.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.c, bh0Var.c) && Arrays.equals(this.d, bh0Var.d) && this.b == bh0Var.b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.b + ')';
    }
}
