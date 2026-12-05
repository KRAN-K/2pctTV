package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kh0 implements ct0 {
    @Override // defpackage.ct0
    public final boolean a(SSLSocket sSLSocket) {
        return jh0.d && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.ct0
    public final jx3 e(SSLSocket sSLSocket) {
        return new lh0();
    }
}
