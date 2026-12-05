package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dt0 implements jx3 {
    public final ct0 a;
    public jx3 b;

    public dt0(ct0 ct0Var) {
        this.a = ct0Var;
    }

    @Override // defpackage.jx3
    public final boolean a(SSLSocket sSLSocket) {
        return this.a.a(sSLSocket);
    }

    @Override // defpackage.jx3
    public final boolean b() {
        return true;
    }

    @Override // defpackage.jx3
    public final String c(SSLSocket sSLSocket) {
        jx3 jx3VarE = e(sSLSocket);
        if (jx3VarE != null) {
            return jx3VarE.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.jx3
    public final void d(SSLSocket sSLSocket, String str, List list) {
        xv1.f(list, "protocols");
        jx3 jx3VarE = e(sSLSocket);
        if (jx3VarE != null) {
            jx3VarE.d(sSLSocket, str, list);
        }
    }

    public final synchronized jx3 e(SSLSocket sSLSocket) {
        try {
            if (this.b == null && this.a.a(sSLSocket)) {
                this.b = this.a.e(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }
}
