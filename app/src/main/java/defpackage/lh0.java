package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lh0 implements jx3 {
    public static final kh0 a = new kh0();

    @Override // defpackage.jx3
    public final boolean a(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.jx3
    public final boolean b() {
        boolean z = jh0.d;
        return jh0.d;
    }

    @Override // defpackage.jx3
    public final String c(SSLSocket sSLSocket) {
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.jx3
    public final void d(SSLSocket sSLSocket, String str, List list) {
        xv1.f(list, "protocols");
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            yy2 yy2Var = yy2.a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) gl0.p(list).toArray(new String[0]));
        }
    }
}
