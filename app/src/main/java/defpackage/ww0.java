package defpackage;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ww0 implements xw0 {
    public final /* synthetic */ int b;

    @Override // defpackage.xw0
    public final List lookup(String str) {
        int i = this.b;
        xv1.f(str, "hostname");
        switch (i) {
            case 0:
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(str);
                    xv1.e(allByName, "getAllByName(hostname)");
                    return yg.C(allByName);
                } catch (NullPointerException e) {
                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
                    unknownHostException.initCause(e);
                    throw unknownHostException;
                }
            default:
                try {
                    InetAddress[] allByName2 = InetAddress.getAllByName(str);
                    xv1.e(allByName2, "getAllByName(hostname)");
                    List listC = yg.C(allByName2);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listC) {
                        y73 y73Var = y73.a;
                        if (!y73.f((InetAddress) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        throw new IOException("blocked address");
                    }
                    return arrayList;
                } catch (NullPointerException e2) {
                    UnknownHostException unknownHostException2 = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
                    unknownHostException2.initCause(e2);
                    throw unknownHostException2;
                }
        }
    }
}
