package defpackage;

import java.io.InputStream;
import java.net.InetAddress;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class v04 {
    public static volatile long b;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final f74 c = di5.e(l3.t0);
    public static final f74 d = di5.e(l3.s0);
    public static final f74 e = di5.e(l3.u0);

    public static final boolean a(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress() || xv1.a(inetAddress.getHostAddress(), "0.0.0.0");
    }

    public static String b(wl3 wl3Var, long j) {
        rx rxVarN;
        if (wl3Var == null || (rxVarN = wl3Var.n()) == null) {
            return null;
        }
        hx hxVar = new hx();
        while (hxVar.S <= j) {
            if (rxVarN.s(hxVar, 65536L) == -1) {
                return hxVar.L();
            }
        }
        return null;
    }

    public static ut2 c() {
        return (ut2) d.getValue();
    }

    public static xw0 d() {
        return (xw0) c.getValue();
    }

    public static InputStream e(String str) {
        Object objA;
        xv1.f(str, "url");
        try {
            ut2 ut2Var = (ut2) e.getValue();
            ck3 ck3Var = new ck3();
            ck3Var.h(str);
            ul3 ul3VarG = ut2Var.b(ck3Var.b()).g();
            wl3 wl3Var = ul3VarG.X;
            if (!ul3VarG.f() || wl3Var == null) {
                ul3VarG.close();
                objA = null;
            } else {
                objA = wl3Var.a();
            }
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        return (InputStream) (objA instanceof dm3 ? null : objA);
    }

    public static String f(wl3 wl3Var) {
        rx rxVarN;
        if (wl3Var == null || (rxVarN = wl3Var.n()) == null) {
            return null;
        }
        rxVarN.F(64L);
        long jMin = Math.min(rxVarN.b().S, 64L);
        if (jMin != 0 && k24.u(c24.u0(rxVarN.b().U((int) jMin).k(), 65279, ' ', '\t', '\r', '\n'), "#EXTM3U", false)) {
            return b(wl3Var, 4194304L);
        }
        return null;
    }
}
