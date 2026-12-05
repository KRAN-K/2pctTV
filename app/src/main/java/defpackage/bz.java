package defpackage;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bz {
    public static final String k;
    public static final String l;
    public final cq1 a;
    public final sk1 b;
    public final String c;
    public final ed3 d;
    public final int e;
    public final String f;
    public final sk1 g;
    public final ck1 h;
    public final long i;
    public final long j;

    static {
        yy2 yy2Var = yy2.a;
        yy2.a.getClass();
        k = "OkHttp-Sent-Millis";
        yy2.a.getClass();
        l = "OkHttp-Received-Millis";
    }

    public bz(rx3 rx3Var) throws IOException {
        cq1 cq1VarC;
        xv1.f(rx3Var, "rawSource");
        try {
            cg3 cg3VarB = d16.b(rx3Var);
            String strO = cg3VarB.o(Long.MAX_VALUE);
            try {
                bq1 bq1Var = new bq1();
                bq1Var.f(null, strO);
                cq1VarC = bq1Var.c();
            } catch (IllegalArgumentException unused) {
                cq1VarC = null;
            }
            if (cq1VarC == null) {
                IOException iOException = new IOException("Cache corruption for ".concat(strO));
                yy2 yy2Var = yy2.a;
                yy2.a.getClass();
                yy2.i("cache corruption", 5, iOException);
                throw iOException;
            }
            this.a = cq1VarC;
            this.c = cg3VarB.o(Long.MAX_VALUE);
            rk1 rk1Var = new rk1();
            int iF = y46.f(cg3VarB);
            for (int i = 0; i < iF; i++) {
                rk1Var.b(cg3VarB.o(Long.MAX_VALUE));
            }
            this.b = rk1Var.e();
            ne1 ne1VarA = e76.a(cg3VarB.o(Long.MAX_VALUE));
            this.d = (ed3) ne1VarA.T;
            this.e = ne1VarA.S;
            this.f = (String) ne1VarA.U;
            rk1 rk1Var2 = new rk1();
            int iF2 = y46.f(cg3VarB);
            for (int i2 = 0; i2 < iF2; i2++) {
                rk1Var2.b(cg3VarB.o(Long.MAX_VALUE));
            }
            String str = k;
            String strI = rk1Var2.i(str);
            String str2 = l;
            String strI2 = rk1Var2.i(str2);
            rk1Var2.j(str);
            rk1Var2.j(str2);
            this.i = strI != null ? Long.parseLong(strI) : 0L;
            this.j = strI2 != null ? Long.parseLong(strI2) : 0L;
            this.g = rk1Var2.e();
            if (xv1.a(this.a.a, "https")) {
                String strO2 = cg3VarB.o(Long.MAX_VALUE);
                if (strO2.length() > 0) {
                    throw new IOException("expected \"\" but was \"" + strO2 + '\"');
                }
                this.h = new ck1(!cg3VarB.a() ? a70.c(cg3VarB.o(Long.MAX_VALUE)) : kc4.SSL_3_0, ia0.b.q(cg3VarB.o(Long.MAX_VALUE)), kw4.w(a(cg3VarB)), new ak1(kw4.w(a(cg3VarB)), 0));
            } else {
                this.h = null;
            }
            rx3Var.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(rx3Var, th);
                throw th2;
            }
        }
    }

    public static List a(cg3 cg3Var) throws IOException {
        int iF = y46.f(cg3Var);
        if (iF == -1) {
            return j21.R;
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            ArrayList arrayList = new ArrayList(iF);
            for (int i = 0; i < iF; i++) {
                String strO = cg3Var.o(Long.MAX_VALUE);
                hx hxVar = new hx();
                uy uyVar = uy.U;
                uy uyVarM = rv5.m(strO);
                if (uyVarM == null) {
                    throw new IOException("Corrupt certificate in cache entry");
                }
                hxVar.W(uyVarM);
                arrayList.add(certificateFactory.generateCertificate(new fx(hxVar, 0)));
            }
            return arrayList;
        } catch (CertificateException e) {
            throw new IOException(e.getMessage());
        }
    }

    public static void b(bg3 bg3Var, List list) throws IOException {
        try {
            bg3Var.P(list.size());
            bg3Var.writeByte(10);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                byte[] encoded = ((Certificate) it.next()).getEncoded();
                uy uyVar = uy.U;
                xv1.e(encoded, "bytes");
                bg3Var.w(d.a(rv5.r(encoded).R, d.a));
                bg3Var.writeByte(10);
            }
        } catch (CertificateEncodingException e) {
            throw new IOException(e.getMessage());
        }
    }

    public final void c(qa1 qa1Var) {
        cq1 cq1Var = this.a;
        ck1 ck1Var = this.h;
        sk1 sk1Var = this.g;
        sk1 sk1Var2 = this.b;
        bg3 bg3VarA = d16.a(qa1Var.u(0));
        try {
            bg3VarA.w(cq1Var.i);
            bg3VarA.writeByte(10);
            bg3VarA.w(this.c);
            bg3VarA.writeByte(10);
            bg3VarA.P(sk1Var2.size());
            bg3VarA.writeByte(10);
            int size = sk1Var2.size();
            for (int i = 0; i < size; i++) {
                bg3VarA.w(sk1Var2.e(i));
                bg3VarA.w(": ");
                bg3VarA.w(sk1Var2.h(i));
                bg3VarA.writeByte(10);
            }
            ed3 ed3Var = this.d;
            int i2 = this.e;
            String str = this.f;
            xv1.f(ed3Var, "protocol");
            xv1.f(str, "message");
            StringBuilder sb = new StringBuilder();
            if (ed3Var == ed3.HTTP_1_0) {
                sb.append("HTTP/1.0");
            } else {
                sb.append("HTTP/1.1");
            }
            sb.append(' ');
            sb.append(i2);
            sb.append(' ');
            sb.append(str);
            String string = sb.toString();
            xv1.e(string, "StringBuilder().apply(builderAction).toString()");
            bg3VarA.w(string);
            bg3VarA.writeByte(10);
            bg3VarA.P(sk1Var.size() + 2);
            bg3VarA.writeByte(10);
            int size2 = sk1Var.size();
            for (int i3 = 0; i3 < size2; i3++) {
                bg3VarA.w(sk1Var.e(i3));
                bg3VarA.w(": ");
                bg3VarA.w(sk1Var.h(i3));
                bg3VarA.writeByte(10);
            }
            bg3VarA.w(k);
            bg3VarA.w(": ");
            bg3VarA.P(this.i);
            bg3VarA.writeByte(10);
            bg3VarA.w(l);
            bg3VarA.w(": ");
            bg3VarA.P(this.j);
            bg3VarA.writeByte(10);
            if (xv1.a(cq1Var.a, "https")) {
                bg3VarA.writeByte(10);
                xv1.c(ck1Var);
                bg3VarA.w(ck1Var.b.a);
                bg3VarA.writeByte(10);
                b(bg3VarA, ck1Var.a());
                b(bg3VarA, ck1Var.c);
                bg3VarA.w(ck1Var.a.R);
                bg3VarA.writeByte(10);
            }
            bg3VarA.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(bg3VarA, th);
                throw th2;
            }
        }
    }

    public bz(ul3 ul3Var) {
        sk1 sk1Var;
        dk3 dk3Var = ul3Var.R;
        this.a = dk3Var.a;
        ul3 ul3Var2 = ul3Var.Y;
        xv1.c(ul3Var2);
        sk1 sk1Var2 = ul3Var2.R.c;
        sk1 sk1Var3 = ul3Var.W;
        Set setG = y46.g(sk1Var3);
        if (setG.isEmpty()) {
            sk1Var = kw4.b;
        } else {
            ArrayList arrayList = new ArrayList(20);
            int size = sk1Var2.size();
            for (int i = 0; i < size; i++) {
                String strE = sk1Var2.e(i);
                if (setG.contains(strE)) {
                    String strH = sk1Var2.h(i);
                    xv1.f(strE, "name");
                    xv1.f(strH, "value");
                    zc6.a(strE);
                    zc6.b(strH, strE);
                    arrayList.add(strE);
                    arrayList.add(c24.p0(strH).toString());
                }
            }
            sk1Var = new sk1((String[]) arrayList.toArray(new String[0]));
        }
        this.b = sk1Var;
        this.c = dk3Var.b;
        this.d = ul3Var.S;
        this.e = ul3Var.U;
        this.f = ul3Var.T;
        this.g = sk1Var3;
        this.h = ul3Var.V;
        this.i = ul3Var.b0;
        this.j = ul3Var.c0;
    }
}
