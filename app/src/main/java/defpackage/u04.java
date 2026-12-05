package defpackage;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class u04 implements xw0 {
    public final /* synthetic */ yw0 b;

    public u04(yw0 yw0Var) {
        this.b = yw0Var;
    }

    @Override // defpackage.xw0
    public final List lookup(String str) throws UnknownHostException {
        yw0 yw0Var;
        List listLookup;
        xv1.f(str, "hostname");
        qw2 qw2Var = (qw2) v04.a.get(str);
        if (qw2Var != null) {
            long jLongValue = ((Number) qw2Var.R).longValue();
            List list = (List) qw2Var.S;
            if (System.currentTimeMillis() - jLongValue < 600000) {
                return list;
            }
        }
        ArrayList arrayList = null;
        if (System.currentTimeMillis() >= v04.b && (yw0Var = this.b) != null) {
            try {
                listLookup = yw0Var.lookup(str);
            } catch (Throwable th) {
                ConcurrentHashMap concurrentHashMap = v04.a;
                if (!(th instanceof UnknownHostException) || th.getCause() != null) {
                    ConcurrentHashMap concurrentHashMap2 = v04.a;
                    v04.b = System.currentTimeMillis() + 600000;
                }
                listLookup = null;
            }
            if (listLookup != null) {
                arrayList = new ArrayList();
                for (Object obj : listLookup) {
                    if (!v04.a((InetAddress) obj)) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            try {
                InetAddress[] allByName = InetAddress.getAllByName(str);
                xv1.e(allByName, "getAllByName(hostname)");
                List listC = yg.C(allByName);
                arrayList = new ArrayList();
                for (Object obj2 : listC) {
                    if (!v04.a((InetAddress) obj2)) {
                        arrayList.add(obj2);
                    }
                }
            } catch (NullPointerException e) {
                UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
                unknownHostException.initCause(e);
                throw unknownHostException;
            }
        }
        List listO0 = ic0.o0(new p42(20), arrayList);
        if (listO0.isEmpty()) {
            throw new UnknownHostException(str.concat(": blocked by DNS"));
        }
        v04.a.put(str, new qw2(Long.valueOf(System.currentTimeMillis()), listO0));
        return listO0;
    }
}
