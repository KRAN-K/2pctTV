package defpackage;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class v51 {
    public final jg3 a;
    public final l8 b;
    public final gg3 c;
    public jf4 d;
    public i8 e;
    public int f;
    public int g;
    public int h;
    public nn3 i;

    public v51(jg3 jg3Var, l8 l8Var, gg3 gg3Var) {
        xv1.f(jg3Var, "connectionPool");
        this.a = jg3Var;
        this.b = l8Var;
        this.c = gg3Var;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0240  */
    /* JADX WARN: Code duplicated, block: B:112:0x025b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0267  */
    /* JADX WARN: Code duplicated, block: B:115:0x0270  */
    /* JADX WARN: Code duplicated, block: B:117:0x0276  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:171:0x02cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x02a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0332 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x032a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0324 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x006c  */
    /* JADX WARN: Code duplicated, block: B:45:0x009d  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:67:0x0141  */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Object, java.util.List] */
    public final ig3 a(int i, int i2, int i3, boolean z, boolean z2) throws IOException {
        nn3 nn3Var;
        jf4 jf4Var;
        i8 i8Var;
        ArrayList arrayList;
        jf4 jf4Var2;
        l8 l8Var;
        Proxy proxy;
        String hostAddress;
        int port;
        List listP;
        boolean zContains;
        ig3 ig3Var;
        qd1 qd1Var;
        Socket socketM;
        while (!this.c.d0) {
            ig3 ig3Var2 = this.c.Y;
            if (ig3Var2 != null) {
                synchronized (ig3Var2) {
                    try {
                        socketM = (ig3Var2.j || !b(ig3Var2.b.a.h)) ? this.c.m() : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.c.Y == null) {
                    if (socketM != null) {
                        kw4.e(socketM);
                    }
                    this.f = 0;
                    this.g = 0;
                    this.h = 0;
                    if (this.a.a(this.b, this.c, null, false)) {
                        ig3Var2 = this.c.Y;
                        xv1.c(ig3Var2);
                    } else {
                        nn3Var = this.i;
                        try {
                            if (nn3Var != null) {
                                this.i = null;
                            } else {
                                jf4Var = this.d;
                                if (jf4Var == null && jf4Var.p()) {
                                    jf4 jf4Var3 = this.d;
                                    xv1.c(jf4Var3);
                                    if (!jf4Var3.p()) {
                                        throw new NoSuchElementException();
                                    }
                                    ArrayList arrayList2 = (ArrayList) jf4Var3.T;
                                    int i4 = jf4Var3.S;
                                    jf4Var3.S = i4 + 1;
                                    nn3Var = (nn3) arrayList2.get(i4);
                                } else {
                                    i8Var = this.e;
                                    if (i8Var == null) {
                                        l8 l8Var2 = this.b;
                                        gg3 gg3Var = this.c;
                                        i8Var = new i8(l8Var2, gg3Var.R.s0, gg3Var);
                                        this.e = i8Var;
                                    }
                                    if (i8Var.j()) {
                                        throw new NoSuchElementException();
                                    }
                                    arrayList = new ArrayList();
                                    while (i8Var.a < ((List) i8Var.e).size()) {
                                        l8Var = (l8) i8Var.b;
                                        if (i8Var.a < ((List) i8Var.e).size()) {
                                            throw new SocketException("No route to " + l8Var.h.d + "; exhausted proxy configurations: " + ((List) i8Var.e));
                                        }
                                        List list = (List) i8Var.e;
                                        int i5 = i8Var.a;
                                        i8Var.a = i5 + 1;
                                        proxy = (Proxy) list.get(i5);
                                        ArrayList arrayList3 = new ArrayList();
                                        i8Var.f = arrayList3;
                                        if (proxy.type() != Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                            cq1 cq1Var = l8Var.h;
                                            hostAddress = cq1Var.d;
                                            port = cq1Var.e;
                                        } else {
                                            SocketAddress socketAddressAddress = proxy.address();
                                            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                                                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
                                            }
                                            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                                            InetAddress address = inetSocketAddress.getAddress();
                                            if (address == null) {
                                                hostAddress = inetSocketAddress.getHostName();
                                                xv1.e(hostAddress, "hostName");
                                            } else {
                                                hostAddress = address.getHostAddress();
                                                xv1.e(hostAddress, "address.hostAddress");
                                            }
                                            port = inetSocketAddress.getPort();
                                        }
                                        if (1 <= port || port >= 65536) {
                                            throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                                        }
                                        if (proxy.type() == Proxy.Type.SOCKS) {
                                            arrayList3.add(InetSocketAddress.createUnresolved(hostAddress, port));
                                        } else {
                                            byte[] bArr = kw4.a;
                                            xv1.f(hostAddress, "<this>");
                                            if (kw4.f.d(hostAddress)) {
                                                listP = v66.p(InetAddress.getByName(hostAddress));
                                            } else {
                                                List listLookup = l8Var.a.lookup(hostAddress);
                                                if (listLookup.isEmpty()) {
                                                    throw new UnknownHostException(l8Var.a + " returned no addresses for " + hostAddress);
                                                }
                                                listP = listLookup;
                                            }
                                            Iterator it = listP.iterator();
                                            while (it.hasNext()) {
                                                arrayList3.add(new InetSocketAddress((InetAddress) it.next(), port));
                                            }
                                        }
                                        Iterator it2 = i8Var.f.iterator();
                                        while (it2.hasNext()) {
                                            nn3 nn3Var2 = new nn3((l8) i8Var.b, proxy, (InetSocketAddress) it2.next());
                                            qd1 qd1Var2 = (qd1) i8Var.d;
                                            synchronized (qd1Var2) {
                                                zContains = ((LinkedHashSet) qd1Var2.S).contains(nn3Var2);
                                            }
                                            if (zContains) {
                                                ((ArrayList) i8Var.c).add(nn3Var2);
                                            } else {
                                                arrayList.add(nn3Var2);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            break;
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        oc0.F((ArrayList) i8Var.c, arrayList);
                                        ((ArrayList) i8Var.c).clear();
                                    }
                                    jf4Var2 = new jf4(arrayList);
                                    this.d = jf4Var2;
                                    if (!this.c.d0) {
                                        throw new IOException("Canceled");
                                    }
                                    if (this.a.a(this.b, this.c, arrayList, false)) {
                                        ig3Var2 = this.c.Y;
                                        xv1.c(ig3Var2);
                                    } else {
                                        if (jf4Var2.p()) {
                                            throw new NoSuchElementException();
                                        }
                                        int i6 = jf4Var2.S;
                                        jf4Var2.S = i6 + 1;
                                        nn3Var = (nn3) arrayList.get(i6);
                                        ig3Var = new ig3(this.a, nn3Var);
                                        this.c.f0 = ig3Var;
                                        ig3Var.c(i, i2, i3, z, this.c);
                                        this.c.f0 = null;
                                        qd1Var = this.c.R.s0;
                                        synchronized (qd1Var) {
                                            ((LinkedHashSet) qd1Var.S).remove(nn3Var);
                                        }
                                        if (this.a.a(this.b, this.c, arrayList, true)) {
                                            ig3Var2 = this.c.Y;
                                            xv1.c(ig3Var2);
                                            this.i = nn3Var;
                                            Socket socket = ig3Var.d;
                                            xv1.c(socket);
                                            kw4.e(socket);
                                        } else {
                                            synchronized (ig3Var) {
                                                jg3 jg3Var = this.a;
                                                jg3Var.getClass();
                                                byte[] bArr2 = kw4.a;
                                                jg3Var.e.add(ig3Var);
                                                jg3Var.c.c(jg3Var.d, 0L);
                                                this.c.b(ig3Var);
                                            }
                                            ig3Var2 = ig3Var;
                                        }
                                    }
                                }
                            }
                            ig3Var.c(i, i2, i3, z, this.c);
                            this.c.f0 = null;
                            qd1Var = this.c.R.s0;
                            synchronized (qd1Var) {
                                ((LinkedHashSet) qd1Var.S).remove(nn3Var);
                                if (this.a.a(this.b, this.c, arrayList, true)) {
                                    ig3Var2 = this.c.Y;
                                    xv1.c(ig3Var2);
                                    this.i = nn3Var;
                                    Socket socket2 = ig3Var.d;
                                    xv1.c(socket2);
                                    kw4.e(socket2);
                                } else {
                                    synchronized (ig3Var) {
                                        jg3 jg3Var2 = this.a;
                                        jg3Var2.getClass();
                                        byte[] bArr3 = kw4.a;
                                        jg3Var2.e.add(ig3Var);
                                        jg3Var2.c.c(jg3Var2.d, 0L);
                                        this.c.b(ig3Var);
                                        ig3Var2 = ig3Var;
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            this.c.f0 = null;
                            throw th2;
                        }
                        arrayList = null;
                        ig3Var = new ig3(this.a, nn3Var);
                        this.c.f0 = ig3Var;
                    }
                } else if (socketM != null) {
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                this.f = 0;
                this.g = 0;
                this.h = 0;
                if (this.a.a(this.b, this.c, null, false)) {
                    ig3Var2 = this.c.Y;
                    xv1.c(ig3Var2);
                } else {
                    nn3Var = this.i;
                    if (nn3Var != null) {
                        this.i = null;
                    } else {
                        jf4Var = this.d;
                        if (jf4Var == null) {
                        }
                        i8Var = this.e;
                        if (i8Var == null) {
                            l8 l8Var3 = this.b;
                            gg3 gg3Var2 = this.c;
                            i8Var = new i8(l8Var3, gg3Var2.R.s0, gg3Var2);
                            this.e = i8Var;
                        }
                        if (i8Var.j()) {
                            throw new NoSuchElementException();
                        }
                        arrayList = new ArrayList();
                        while (i8Var.a < ((List) i8Var.e).size()) {
                            l8Var = (l8) i8Var.b;
                            if (i8Var.a < ((List) i8Var.e).size()) {
                                throw new SocketException("No route to " + l8Var.h.d + "; exhausted proxy configurations: " + ((List) i8Var.e));
                            }
                            List list2 = (List) i8Var.e;
                            int i7 = i8Var.a;
                            i8Var.a = i7 + 1;
                            proxy = (Proxy) list2.get(i7);
                            ArrayList arrayList4 = new ArrayList();
                            i8Var.f = arrayList4;
                            if (proxy.type() != Proxy.Type.DIRECT) {
                                cq1 cq1Var2 = l8Var.h;
                                hostAddress = cq1Var2.d;
                                port = cq1Var2.e;
                            } else {
                                cq1 cq1Var3 = l8Var.h;
                                hostAddress = cq1Var3.d;
                                port = cq1Var3.e;
                            }
                            if (1 <= port) {
                            }
                            throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                        }
                        if (arrayList.isEmpty()) {
                            oc0.F((ArrayList) i8Var.c, arrayList);
                            ((ArrayList) i8Var.c).clear();
                        }
                        jf4Var2 = new jf4(arrayList);
                        this.d = jf4Var2;
                        if (!this.c.d0) {
                            throw new IOException("Canceled");
                        }
                        if (this.a.a(this.b, this.c, arrayList, false)) {
                            ig3Var2 = this.c.Y;
                            xv1.c(ig3Var2);
                        } else {
                            if (jf4Var2.p()) {
                                throw new NoSuchElementException();
                            }
                            int i8 = jf4Var2.S;
                            jf4Var2.S = i8 + 1;
                            nn3Var = (nn3) arrayList.get(i8);
                            ig3Var = new ig3(this.a, nn3Var);
                            this.c.f0 = ig3Var;
                            ig3Var.c(i, i2, i3, z, this.c);
                            this.c.f0 = null;
                            qd1Var = this.c.R.s0;
                            synchronized (qd1Var) {
                                ((LinkedHashSet) qd1Var.S).remove(nn3Var);
                                if (this.a.a(this.b, this.c, arrayList, true)) {
                                    ig3Var2 = this.c.Y;
                                    xv1.c(ig3Var2);
                                    this.i = nn3Var;
                                    Socket socket3 = ig3Var.d;
                                    xv1.c(socket3);
                                    kw4.e(socket3);
                                } else {
                                    synchronized (ig3Var) {
                                        jg3 jg3Var3 = this.a;
                                        jg3Var3.getClass();
                                        byte[] bArr4 = kw4.a;
                                        jg3Var3.e.add(ig3Var);
                                        jg3Var3.c.c(jg3Var3.d, 0L);
                                        this.c.b(ig3Var);
                                        ig3Var2 = ig3Var;
                                    }
                                }
                            }
                        }
                    }
                    arrayList = null;
                    ig3Var = new ig3(this.a, nn3Var);
                    this.c.f0 = ig3Var;
                    ig3Var.c(i, i2, i3, z, this.c);
                    this.c.f0 = null;
                    qd1Var = this.c.R.s0;
                    synchronized (qd1Var) {
                        ((LinkedHashSet) qd1Var.S).remove(nn3Var);
                        if (this.a.a(this.b, this.c, arrayList, true)) {
                            ig3Var2 = this.c.Y;
                            xv1.c(ig3Var2);
                            this.i = nn3Var;
                            Socket socket4 = ig3Var.d;
                            xv1.c(socket4);
                            kw4.e(socket4);
                        } else {
                            synchronized (ig3Var) {
                                jg3 jg3Var4 = this.a;
                                jg3Var4.getClass();
                                byte[] bArr5 = kw4.a;
                                jg3Var4.e.add(ig3Var);
                                jg3Var4.c.c(jg3Var4.d, 0L);
                                this.c.b(ig3Var);
                                ig3Var2 = ig3Var;
                            }
                        }
                    }
                }
            }
            if (ig3Var2.i(z2)) {
                return ig3Var2;
            }
            ig3Var2.k();
            if (this.i == null) {
                jf4 jf4Var4 = this.d;
                if (jf4Var4 != null ? jf4Var4.p() : true) {
                    continue;
                } else {
                    i8 i8Var2 = this.e;
                    if (!(i8Var2 != null ? i8Var2.j() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
        throw new IOException("Canceled");
    }

    public final boolean b(cq1 cq1Var) {
        xv1.f(cq1Var, "url");
        cq1 cq1Var2 = this.b.h;
        return cq1Var.e == cq1Var2.e && xv1.a(cq1Var.d, cq1Var2.d);
    }

    public final void c(IOException iOException) {
        xv1.f(iOException, "e");
        this.i = null;
        if ((iOException instanceof i14) && ((i14) iOException).R == 8) {
            this.f++;
        } else if (iOException instanceof zg0) {
            this.g++;
        } else {
            this.h++;
        }
    }
}
