package defpackage;

import java.io.EOFException;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xn2 extends hk3 {
    public static final tj2 e;
    public static final tj2 f;
    public static final byte[] g;
    public static final byte[] h;
    public static final byte[] i;
    public final uy a;
    public final List b;
    public final tj2 c;
    public long d;

    static {
        Pattern pattern = tj2.d;
        e = ok5.a("multipart/mixed");
        ok5.a("multipart/alternative");
        ok5.a("multipart/digest");
        ok5.a("multipart/parallel");
        f = ok5.a("multipart/form-data");
        g = new byte[]{58, 32};
        h = new byte[]{13, 10};
        i = new byte[]{45, 45};
    }

    public xn2(uy uyVar, tj2 tj2Var, List list) {
        xv1.f(uyVar, "boundaryByteString");
        xv1.f(tj2Var, "type");
        this.a = uyVar;
        this.b = list;
        Pattern pattern = tj2.d;
        this.c = ok5.a(tj2Var + "; boundary=" + uyVar.k());
        this.d = -1L;
    }

    @Override // defpackage.hk3
    public final long a() throws EOFException {
        long j = this.d;
        if (j != -1) {
            return j;
        }
        long jD = d(null, true);
        this.d = jD;
        return jD;
    }

    @Override // defpackage.hk3
    public final tj2 b() {
        return this.c;
    }

    @Override // defpackage.hk3
    public final void c(qx qxVar) throws EOFException {
        d(qxVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long d(qx qxVar, boolean z) throws EOFException {
        hx hxVar;
        qx hxVar2;
        if (z) {
            hxVar2 = new hx();
            hxVar = hxVar2;
        } else {
            hxVar = 0;
            hxVar2 = qxVar;
        }
        List list = this.b;
        int size = list.size();
        long j = 0;
        int i2 = 0;
        while (true) {
            uy uyVar = this.a;
            byte[] bArr = i;
            byte[] bArr2 = h;
            if (i2 >= size) {
                xv1.c(hxVar2);
                hxVar2.write(bArr);
                hxVar2.y(uyVar);
                hxVar2.write(bArr);
                hxVar2.write(bArr2);
                if (!z) {
                    return j;
                }
                xv1.c(hxVar);
                long j2 = j + hxVar.S;
                hxVar.a();
                return j2;
            }
            wn2 wn2Var = (wn2) list.get(i2);
            sk1 sk1Var = wn2Var.a;
            hk3 hk3Var = wn2Var.b;
            xv1.c(hxVar2);
            hxVar2.write(bArr);
            hxVar2.y(uyVar);
            hxVar2.write(bArr2);
            int size2 = sk1Var.size();
            for (int i3 = 0; i3 < size2; i3++) {
                hxVar2.w(sk1Var.e(i3)).write(g).w(sk1Var.h(i3)).write(bArr2);
            }
            tj2 tj2VarB = hk3Var.b();
            if (tj2VarB != null) {
                hxVar2.w("Content-Type: ").w(tj2VarB.a).write(bArr2);
            }
            long jA = hk3Var.a();
            if (jA != -1) {
                hxVar2.w("Content-Length: ").P(jA).write(bArr2);
            } else if (z) {
                xv1.c(hxVar);
                hxVar.a();
                return -1L;
            }
            hxVar2.write(bArr2);
            if (z) {
                j += jA;
            } else {
                hk3Var.c(hxVar2);
            }
            hxVar2.write(bArr2);
            i2++;
        }
    }
}
