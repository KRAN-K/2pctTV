package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gp1 implements u51 {
    public static final List g = kw4.k("connection", "host", "keep-alive", "proxy-connection", TranslateLanguage.TELUGU, "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List h = kw4.k("connection", "host", "keep-alive", "proxy-connection", TranslateLanguage.TELUGU, "transfer-encoding", "encoding", "upgrade");
    public final ig3 a;
    public final kg3 b;
    public final fp1 c;
    public volatile mp1 d;
    public final ed3 e;
    public volatile boolean f;

    public gp1(ut2 ut2Var, ig3 ig3Var, kg3 kg3Var, fp1 fp1Var) {
        xv1.f(fp1Var, "http2Connection");
        this.a = ig3Var;
        this.b = kg3Var;
        this.c = fp1Var;
        List list = ut2Var.j0;
        ed3 ed3Var = ed3.H2_PRIOR_KNOWLEDGE;
        this.e = list.contains(ed3Var) ? ed3Var : ed3.HTTP_2;
    }

    @Override // defpackage.u51
    public final rx3 a(ul3 ul3Var) {
        mp1 mp1Var = this.d;
        xv1.c(mp1Var);
        return mp1Var.i;
    }

    @Override // defpackage.u51
    public final void b(dk3 dk3Var) throws IOException {
        int i;
        mp1 mp1Var;
        boolean z;
        xv1.f(dk3Var, "request");
        if (this.d != null) {
            return;
        }
        boolean z2 = dk3Var.d != null;
        sk1 sk1Var = dk3Var.c;
        ArrayList arrayList = new ArrayList(sk1Var.size() + 4);
        arrayList.add(new nk1(nk1.f, dk3Var.b));
        uy uyVar = nk1.g;
        cq1 cq1Var = dk3Var.a;
        xv1.f(cq1Var, "url");
        String strB = cq1Var.b();
        String strD = cq1Var.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new nk1(uyVar, strB));
        String strA = dk3Var.a("Host");
        if (strA != null) {
            arrayList.add(new nk1(nk1.i, strA));
        }
        arrayList.add(new nk1(nk1.h, cq1Var.a));
        int size = sk1Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strE = sk1Var.e(i2);
            Locale locale = Locale.US;
            String strJ = sc0.j(locale, "US", strE, locale, "this as java.lang.String).toLowerCase(locale)");
            if (!g.contains(strJ) || (strJ.equals(TranslateLanguage.TELUGU) && xv1.a(sk1Var.h(i2), "trailers"))) {
                arrayList.add(new nk1(strJ, sk1Var.h(i2)));
            }
        }
        fp1 fp1Var = this.c;
        fp1Var.getClass();
        boolean z3 = !z2;
        synchronized (fp1Var.n0) {
            synchronized (fp1Var) {
                try {
                    if (fp1Var.V > 1073741823) {
                        fp1Var.k(8);
                    }
                    if (fp1Var.W) {
                        throw new zg0();
                    }
                    i = fp1Var.V;
                    fp1Var.V = i + 2;
                    mp1Var = new mp1(i, fp1Var, z3, false, null);
                    z = !z2 || fp1Var.k0 >= fp1Var.l0 || mp1Var.e >= mp1Var.f;
                    if (mp1Var.h()) {
                        fp1Var.S.put(Integer.valueOf(i), mp1Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            fp1Var.n0.n(z3, i, arrayList);
        }
        if (z) {
            fp1Var.n0.flush();
        }
        this.d = mp1Var;
        if (this.f) {
            mp1 mp1Var2 = this.d;
            xv1.c(mp1Var2);
            mp1Var2.e(9);
            throw new IOException("Canceled");
        }
        mp1 mp1Var3 = this.d;
        xv1.c(mp1Var3);
        lp1 lp1Var = mp1Var3.k;
        long j = this.b.g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        lp1Var.g(j, timeUnit);
        mp1 mp1Var4 = this.d;
        xv1.c(mp1Var4);
        mp1Var4.l.g(this.b.h, timeUnit);
    }

    @Override // defpackage.u51
    public final void c() {
        mp1 mp1Var = this.d;
        xv1.c(mp1Var);
        mp1Var.f().close();
    }

    @Override // defpackage.u51
    public final void cancel() {
        this.f = true;
        mp1 mp1Var = this.d;
        if (mp1Var != null) {
            mp1Var.e(9);
        }
    }

    @Override // defpackage.u51
    public final long d(ul3 ul3Var) {
        if (up1.a(ul3Var)) {
            return kw4.j(ul3Var);
        }
        return 0L;
    }

    @Override // defpackage.u51
    public final kw3 e(dk3 dk3Var, long j) {
        xv1.f(dk3Var, "request");
        mp1 mp1Var = this.d;
        xv1.c(mp1Var);
        return mp1Var.f();
    }

    @Override // defpackage.u51
    public final sl3 f(boolean z) throws IOException {
        sk1 sk1Var;
        mp1 mp1Var = this.d;
        if (mp1Var == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (mp1Var) {
            mp1Var.k.h();
            while (mp1Var.g.isEmpty() && mp1Var.m == 0) {
                try {
                    try {
                        mp1Var.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    mp1Var.k.k();
                    throw th;
                }
            }
            mp1Var.k.k();
            if (mp1Var.g.isEmpty()) {
                IOException iOException = mp1Var.n;
                if (iOException != null) {
                    throw iOException;
                }
                int i = mp1Var.m;
                sc0.n(i);
                throw new i14(i);
            }
            Object objRemoveFirst = mp1Var.g.removeFirst();
            xv1.e(objRemoveFirst, "headersQueue.removeFirst()");
            sk1Var = (sk1) objRemoveFirst;
        }
        ed3 ed3Var = this.e;
        xv1.f(ed3Var, "protocol");
        ArrayList arrayList = new ArrayList(20);
        int size = sk1Var.size();
        ne1 ne1VarA = null;
        for (int i2 = 0; i2 < size; i2++) {
            String strE = sk1Var.e(i2);
            String strH = sk1Var.h(i2);
            if (xv1.a(strE, ":status")) {
                ne1VarA = e76.a("HTTP/1.1 " + strH);
            } else if (!h.contains(strE)) {
                xv1.f(strE, "name");
                xv1.f(strH, "value");
                arrayList.add(strE);
                arrayList.add(c24.p0(strH).toString());
            }
        }
        if (ne1VarA == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        sl3 sl3Var = new sl3();
        sl3Var.b = ed3Var;
        sl3Var.c = ne1VarA.S;
        sl3Var.d = (String) ne1VarA.U;
        sl3Var.c(new sk1((String[]) arrayList.toArray(new String[0])));
        if (z && sl3Var.c == 100) {
            return null;
        }
        return sl3Var;
    }

    @Override // defpackage.u51
    public final ig3 g() {
        return this.a;
    }

    @Override // defpackage.u51
    public final void h() {
        this.c.flush();
    }
}
