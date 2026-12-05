package defpackage;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ch0 {
    public final List a;
    public int b;
    public boolean c;
    public boolean d;

    public ch0(List list) {
        xv1.f(list, "connectionSpecs");
        this.a = list;
    }

    public final bh0 a(SSLSocket sSLSocket) throws UnknownServiceException {
        bh0 bh0Var;
        int i;
        boolean z;
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        int i2 = this.b;
        List list = this.a;
        int size = list.size();
        while (true) {
            if (i2 >= size) {
                bh0Var = null;
                break;
            }
            bh0Var = (bh0) list.get(i2);
            if (bh0Var.b(sSLSocket)) {
                this.b = i2 + 1;
                break;
            }
            i2++;
        }
        if (bh0Var == null) {
            StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb.append(this.d);
            sb.append(", modes=");
            sb.append(list);
            sb.append(", supported protocols=");
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            xv1.c(enabledProtocols2);
            String string = Arrays.toString(enabledProtocols2);
            xv1.e(string, "toString(this)");
            sb.append(string);
            throw new UnknownServiceException(sb.toString());
        }
        int i3 = this.b;
        int size2 = list.size();
        while (true) {
            i = 0;
            if (i3 >= size2) {
                z = false;
                break;
            }
            if (((bh0) list.get(i3)).b(sSLSocket)) {
                z = true;
                break;
            }
            i3++;
        }
        this.c = z;
        boolean z2 = this.d;
        String[] strArr = bh0Var.d;
        String[] strArr2 = bh0Var.c;
        if (strArr2 != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            xv1.e(enabledCipherSuites2, "sslSocket.enabledCipherSuites");
            enabledCipherSuites = kw4.o(enabledCipherSuites2, strArr2, ia0.c);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (strArr != null) {
            String[] enabledProtocols3 = sSLSocket.getEnabledProtocols();
            xv1.e(enabledProtocols3, "sslSocket.enabledProtocols");
            enabledProtocols = kw4.o(enabledProtocols3, strArr, dp2.S);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        xv1.e(supportedCipherSuites, "supportedCipherSuites");
        be2 be2Var = ia0.c;
        byte[] bArr = kw4.a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (be2Var.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i++;
        }
        if (z2 && i != -1) {
            xv1.e(enabledCipherSuites, "cipherSuitesIntersection");
            String str = supportedCipherSuites[i];
            xv1.e(str, "supportedCipherSuites[indexOfFallbackScsv]");
            Object[] objArrCopyOf = Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            xv1.e(objArrCopyOf, "copyOf(this, newSize)");
            enabledCipherSuites = (String[]) objArrCopyOf;
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        ah0 ah0Var = new ah0(bh0Var);
        xv1.e(enabledCipherSuites, "cipherSuitesIntersection");
        ah0Var.c((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        xv1.e(enabledProtocols, "tlsVersionsIntersection");
        ah0Var.e((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length));
        bh0 bh0VarA = ah0Var.a();
        if (bh0VarA.c() != null) {
            sSLSocket.setEnabledProtocols(bh0VarA.d);
        }
        if (bh0VarA.a() != null) {
            sSLSocket.setEnabledCipherSuites(bh0VarA.c);
        }
        return bh0Var;
    }
}
