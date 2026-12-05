package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ig3 extends yo1 {
    public final nn3 b;
    public Socket c;
    public Socket d;
    public ck1 e;
    public ed3 f;
    public fp1 g;
    public cg3 h;
    public bg3 i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final ArrayList p;
    public long q;

    public ig3(jg3 jg3Var, nn3 nn3Var) {
        xv1.f(jg3Var, "connectionPool");
        xv1.f(nn3Var, "route");
        this.b = nn3Var;
        this.o = 1;
        this.p = new ArrayList();
        this.q = Long.MAX_VALUE;
    }

    public static void d(ut2 ut2Var, nn3 nn3Var, IOException iOException) {
        xv1.f(nn3Var, "failedRoute");
        xv1.f(iOException, "failure");
        if (nn3Var.b.type() != Proxy.Type.DIRECT) {
            l8 l8Var = nn3Var.a;
            l8Var.g.connectFailed(l8Var.h.k(), nn3Var.b.address(), iOException);
        }
        qd1 qd1Var = ut2Var.s0;
        synchronized (qd1Var) {
            ((LinkedHashSet) qd1Var.S).add(nn3Var);
        }
    }

    @Override // defpackage.yo1
    public final synchronized void a(fp1 fp1Var, gu3 gu3Var) {
        xv1.f(gu3Var, "settings");
        this.o = (gu3Var.a & 16) != 0 ? gu3Var.b[4] : Integer.MAX_VALUE;
    }

    @Override // defpackage.yo1
    public final void b(mp1 mp1Var) {
        mp1Var.c(8, null);
    }

    public final void c(int i, int i2, int i3, boolean z, gg3 gg3Var) throws Throwable {
        if (this.f != null) {
            throw new IllegalStateException("already connected");
        }
        List list = this.b.a.j;
        ch0 ch0Var = new ch0(list);
        l8 l8Var = this.b.a;
        if (l8Var.c == null) {
            if (!list.contains(bh0.g)) {
                throw new on3(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.b.a.h.d;
            yy2 yy2Var = yy2.a;
            if (!yy2.a.h(str)) {
                throw new on3(new UnknownServiceException(cd2.p("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (l8Var.i.contains(ed3.H2_PRIOR_KNOWLEDGE)) {
            throw new on3(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        on3 on3Var = null;
        while (true) {
            try {
                nn3 nn3Var = this.b;
                if (nn3Var.a.c != null && nn3Var.b.type() == Proxy.Type.HTTP) {
                    f(i, i2, i3, gg3Var);
                    if (this.c != null) {
                        break;
                    } else {
                        break;
                    }
                }
                e(i, i2, gg3Var);
                g(ch0Var, gg3Var);
                xv1.f(this.b.c, "inetSocketAddress");
                break;
            } catch (IOException e) {
                Socket socket = this.d;
                if (socket != null) {
                    kw4.e(socket);
                }
                Socket socket2 = this.c;
                if (socket2 != null) {
                    kw4.e(socket2);
                }
                this.d = null;
                this.c = null;
                this.h = null;
                this.i = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.o = 1;
                xv1.f(this.b.c, "inetSocketAddress");
                if (on3Var == null) {
                    on3Var = new on3(e);
                } else {
                    pa6.a(on3Var.R, e);
                    on3Var.S = e;
                }
                if (!z) {
                    throw on3Var;
                }
                ch0Var.d = true;
                if (!ch0Var.c) {
                    throw on3Var;
                }
                if (e instanceof ProtocolException) {
                    throw on3Var;
                }
                if (e instanceof InterruptedIOException) {
                    throw on3Var;
                }
                if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                    throw on3Var;
                }
                if (e instanceof SSLPeerUnverifiedException) {
                    throw on3Var;
                }
                if (!(e instanceof SSLException)) {
                    throw on3Var;
                }
            }
        }
        nn3 nn3Var2 = this.b;
        if (nn3Var2.a.c != null && nn3Var2.b.type() == Proxy.Type.HTTP && this.c == null) {
            throw new on3(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.q = System.nanoTime();
    }

    public final void e(int i, int i2, gg3 gg3Var) throws IOException {
        Socket socketCreateSocket;
        nn3 nn3Var = this.b;
        Proxy proxy = nn3Var.b;
        l8 l8Var = nn3Var.a;
        Proxy.Type type = proxy.type();
        int i3 = type == null ? -1 : hg3.a[type.ordinal()];
        if (i3 == 1 || i3 == 2) {
            socketCreateSocket = l8Var.b.createSocket();
            xv1.c(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.c = socketCreateSocket;
        xv1.f(this.b.c, "inetSocketAddress");
        socketCreateSocket.setSoTimeout(i2);
        try {
            yy2 yy2Var = yy2.a;
            yy2.a.e(socketCreateSocket, this.b.c, i);
            try {
                this.h = d16.b(d16.e(socketCreateSocket));
                this.i = d16.a(d16.d(socketCreateSocket));
            } catch (NullPointerException e) {
                if (xv1.a(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.b.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void f(int i, int i2, int i3, gg3 gg3Var) throws IOException {
        ck3 ck3Var = new ck3();
        nn3 nn3Var = this.b;
        cq1 cq1Var = nn3Var.a.h;
        xv1.f(cq1Var, "url");
        ck3Var.a = cq1Var;
        ck3Var.f("CONNECT", null);
        l8 l8Var = nn3Var.a;
        ck3Var.d("Host", kw4.v(l8Var.h, true));
        ck3Var.d("Proxy-Connection", "Keep-Alive");
        ck3Var.d("User-Agent", "okhttp/4.12.0");
        dk3 dk3VarB = ck3Var.b();
        rk1 rk1Var = new rk1();
        zc6.a("Proxy-Authenticate");
        zc6.b("OkHttp-Preemptive", "Proxy-Authenticate");
        rk1Var.j("Proxy-Authenticate");
        rk1Var.c("Proxy-Authenticate", "OkHttp-Preemptive");
        rk1Var.e();
        l8Var.f.getClass();
        cq1 cq1Var2 = dk3VarB.a;
        e(i, i2, gg3Var);
        String str = "CONNECT " + kw4.v(cq1Var2, true) + " HTTP/1.1";
        cg3 cg3Var = this.h;
        xv1.c(cg3Var);
        bg3 bg3Var = this.i;
        xv1.c(bg3Var);
        vo1 vo1Var = new vo1(null, this, cg3Var, bg3Var);
        sb4 sb4VarC = cg3Var.R.c();
        long j = i2;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        sb4VarC.g(j, timeUnit);
        bg3Var.R.c().g(i3, timeUnit);
        vo1Var.j(dk3VarB.c, str);
        vo1Var.c();
        sl3 sl3VarF = vo1Var.f(false);
        xv1.c(sl3VarF);
        sl3VarF.a = dk3VarB;
        ul3 ul3VarA = sl3VarF.a();
        int i4 = ul3VarA.U;
        long j2 = kw4.j(ul3VarA);
        if (j2 != -1) {
            so1 so1VarI = vo1Var.i(j2);
            kw4.t(so1VarI, Integer.MAX_VALUE);
            so1VarI.close();
        }
        if (i4 != 200) {
            if (i4 != 407) {
                throw new IOException(cd2.l(i4, "Unexpected response code for CONNECT: "));
            }
            l8Var.f.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!cg3Var.S.v() || !bg3Var.S.v()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(ch0 ch0Var, gg3 gg3Var) throws Throwable {
        ed3 ed3VarB = ed3.HTTP_1_1;
        l8 l8Var = this.b.a;
        SSLSocketFactory sSLSocketFactory = l8Var.c;
        if (sSLSocketFactory == null) {
            List list = l8Var.i;
            ed3 ed3Var = ed3.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(ed3Var)) {
                this.d = this.c;
                this.f = ed3VarB;
                return;
            } else {
                this.d = this.c;
                this.f = ed3Var;
                l();
                return;
            }
        }
        SSLSocket sSLSocket = null;
        String strF = null;
        try {
            xv1.c(sSLSocketFactory);
            Socket socket = this.c;
            cq1 cq1Var = l8Var.h;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, cq1Var.d, cq1Var.e, true);
            xv1.d(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                bh0 bh0VarA = ch0Var.a(sSLSocket2);
                if (bh0VarA.b) {
                    yy2 yy2Var = yy2.a;
                    yy2.a.d(sSLSocket2, l8Var.h.d, l8Var.i);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                xv1.e(session, "sslSocketSession");
                ck1 ck1VarA = vc6.a(session);
                HostnameVerifier hostnameVerifier = l8Var.d;
                xv1.c(hostnameVerifier);
                if (hostnameVerifier.verify(l8Var.h.d, session)) {
                    p70 p70Var = l8Var.e;
                    xv1.c(p70Var);
                    this.e = new ck1(ck1VarA.a, ck1VarA.b, ck1VarA.c, new m3(p70Var, ck1VarA, l8Var, 14));
                    p70Var.a(l8Var.h.d, new a7(this, 13));
                    if (bh0VarA.b) {
                        yy2 yy2Var2 = yy2.a;
                        strF = yy2.a.f(sSLSocket2);
                    }
                    this.d = sSLSocket2;
                    this.h = d16.b(d16.e(sSLSocket2));
                    this.i = d16.a(d16.d(sSLSocket2));
                    if (strF != null) {
                        ed3VarB = c36.b(strF);
                    }
                    this.f = ed3VarB;
                    yy2 yy2Var3 = yy2.a;
                    yy2.a.a(sSLSocket2);
                    if (this.f == ed3.HTTP_2) {
                        l();
                        return;
                    }
                    return;
                }
                List listA = ck1VarA.a();
                if (listA.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + l8Var.h.d + " not verified (no certificates)");
                }
                Object obj = listA.get(0);
                xv1.d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb = new StringBuilder("\n              |Hostname ");
                sb.append(l8Var.h.d);
                sb.append(" not verified:\n              |    certificate: ");
                p70 p70Var2 = p70.c;
                uy uyVar = uy.U;
                byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                xv1.e(encoded, "publicKey.encoded");
                sb.append("sha256/".concat(d.a(rv5.r(encoded).b("SHA-256").R, d.a)));
                sb.append("\n              |    DN: ");
                sb.append(x509Certificate.getSubjectDN().getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(ic0.i0(pt2.a(x509Certificate, 2), pt2.a(x509Certificate, 7)));
                sb.append("\n              ");
                throw new SSLPeerUnverifiedException(d24.f(sb.toString()));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    yy2 yy2Var4 = yy2.a;
                    yy2.a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    kw4.e(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean h(l8 l8Var, List list) {
        ck1 ck1Var;
        cq1 cq1Var = l8Var.h;
        byte[] bArr = kw4.a;
        if (this.p.size() < this.o && !this.j) {
            nn3 nn3Var = this.b;
            l8 l8Var2 = nn3Var.a;
            l8 l8Var3 = nn3Var.a;
            if (l8Var2.a(l8Var)) {
                String str = cq1Var.d;
                String str2 = cq1Var.d;
                if (!xv1.a(str, l8Var3.h.d)) {
                    if (this.g != null && list != null && !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            nn3 nn3Var2 = (nn3) it.next();
                            Proxy.Type type = nn3Var2.b.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && nn3Var.b.type() == type2 && xv1.a(nn3Var.c, nn3Var2.c)) {
                                if (l8Var.d != pt2.a) {
                                    break;
                                }
                                byte[] bArr2 = kw4.a;
                                cq1 cq1Var2 = l8Var3.h;
                                if (cq1Var.e != cq1Var2.e) {
                                    break;
                                }
                                if (!xv1.a(str2, cq1Var2.d)) {
                                    if (!this.k && (ck1Var = this.e) != null) {
                                        List listA = ck1Var.a();
                                        if (!listA.isEmpty()) {
                                            Object obj = listA.get(0);
                                            xv1.d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                            if (!pt2.b(str2, (X509Certificate) obj)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    p70 p70Var = l8Var.e;
                                    xv1.c(p70Var);
                                    ck1 ck1Var2 = this.e;
                                    xv1.c(ck1Var2);
                                    List listA2 = ck1Var2.a();
                                    xv1.f(str2, "hostname");
                                    xv1.f(listA2, "peerCertificates");
                                    p70Var.a(str2, new m3(p70Var, listA2, str2, 3));
                                    return true;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean i(boolean z) {
        long j;
        byte[] bArr = kw4.a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.c;
        xv1.c(socket);
        Socket socket2 = this.d;
        xv1.c(socket2);
        cg3 cg3Var = this.h;
        xv1.c(cg3Var);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        fp1 fp1Var = this.g;
        if (fp1Var != null) {
            synchronized (fp1Var) {
                if (fp1Var.W) {
                    return false;
                }
                return fp1Var.e0 >= fp1Var.d0 || jNanoTime < fp1Var.f0;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.q;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !cg3Var.a();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final u51 j(ut2 ut2Var, kg3 kg3Var) throws SocketException {
        int i = kg3Var.g;
        Socket socket = this.d;
        xv1.c(socket);
        cg3 cg3Var = this.h;
        xv1.c(cg3Var);
        bg3 bg3Var = this.i;
        xv1.c(bg3Var);
        fp1 fp1Var = this.g;
        if (fp1Var != null) {
            return new gp1(ut2Var, this, kg3Var, fp1Var);
        }
        socket.setSoTimeout(i);
        sb4 sb4VarC = cg3Var.R.c();
        long j = i;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        sb4VarC.g(j, timeUnit);
        bg3Var.R.c().g(kg3Var.h, timeUnit);
        return new vo1(ut2Var, this, cg3Var, bg3Var);
    }

    public final synchronized void k() {
        this.j = true;
    }

    public final void l() throws SocketException {
        int i;
        Socket socket = this.d;
        xv1.c(socket);
        cg3 cg3Var = this.h;
        xv1.c(cg3Var);
        bg3 bg3Var = this.i;
        xv1.c(bg3Var);
        socket.setSoTimeout(0);
        m94 m94Var = m94.i;
        xv1.f(m94Var, "taskRunner");
        jl2 jl2Var = new jl2();
        jl2Var.a = m94Var;
        jl2Var.f = yo1.a;
        String str = this.b.a.h.d;
        xv1.f(str, "peerName");
        jl2Var.b = socket;
        String str2 = kw4.g + ' ' + str;
        xv1.f(str2, "<set-?>");
        jl2Var.c = str2;
        jl2Var.d = cg3Var;
        jl2Var.e = bg3Var;
        jl2Var.f = this;
        fp1 fp1Var = new fp1(jl2Var);
        this.g = fp1Var;
        gu3 gu3Var = fp1.q0;
        this.o = (gu3Var.a & 16) != 0 ? gu3Var.b[4] : Integer.MAX_VALUE;
        np1 np1Var = fp1Var.n0;
        synchronized (np1Var) {
            try {
                if (np1Var.U) {
                    throw new IOException("closed");
                }
                Logger logger = np1.W;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(kw4.h(">> CONNECTION " + wo1.a.d(), new Object[0]));
                }
                np1Var.R.y(wo1.a);
                np1Var.R.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
        np1 np1Var2 = fp1Var.n0;
        gu3 gu3Var2 = fp1Var.g0;
        synchronized (np1Var2) {
            try {
                xv1.f(gu3Var2, "settings");
                if (np1Var2.U) {
                    throw new IOException("closed");
                }
                np1Var2.f(0, Integer.bitCount(gu3Var2.a) * 6, 4, 0);
                int i2 = 0;
                while (i2 < 10) {
                    boolean z = true;
                    if (((1 << i2) & gu3Var2.a) == 0) {
                        z = false;
                    }
                    if (z) {
                        if (i2 != 4) {
                            i = i2 != 7 ? i2 : 4;
                        } else {
                            i = 3;
                        }
                        np1Var2.R.writeShort(i);
                        np1Var2.R.writeInt(gu3Var2.b[i2]);
                    }
                    i2++;
                }
                np1Var2.R.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iA = fp1Var.g0.a();
        if (iA != 65535) {
            fp1Var.n0.v(0, iA - 65535);
        }
        m94Var.e().c(new cw0(fp1Var.T, fp1Var.o0, 3), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        nn3 nn3Var = this.b;
        sb.append(nn3Var.a.h.d);
        sb.append(':');
        sb.append(nn3Var.a.h.e);
        sb.append(", proxy=");
        sb.append(nn3Var.b);
        sb.append(" hostAddress=");
        sb.append(nn3Var.c);
        sb.append(" cipherSuite=");
        ck1 ck1Var = this.e;
        if (ck1Var == null || (obj = ck1Var.b) == null) {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f);
        sb.append('}');
        return sb.toString();
    }
}
