package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class iv implements jx3 {
    public static final hv a = new hv();

    @Override // defpackage.jx3
    public final boolean a(SSLSocket sSLSocket) {
        return false;
    }

    @Override // defpackage.jx3
    public final boolean b() {
        boolean z = gv.d;
        return gv.d;
    }

    @Override // defpackage.jx3
    public final String c(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // defpackage.jx3
    public final void d(SSLSocket sSLSocket, String str, List list) {
        xv1.f(list, "protocols");
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            yy2 yy2Var = yy2.a;
            parameters.setApplicationProtocols((String[]) gl0.p(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
