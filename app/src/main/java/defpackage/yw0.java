package defpackage;

import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yw0 implements xw0 {
    public static final tj2 e;
    public final ut2 b;
    public final cq1 c;
    public final boolean d;

    static {
        Pattern pattern = tj2.d;
        e = ok5.a("application/dns-message");
    }

    public yw0(ut2 ut2Var, cq1 cq1Var, boolean z) {
        this.b = ut2Var;
        this.c = cq1Var;
        this.d = z;
    }

    public static void b(ul3 ul3Var, String str, ArrayList arrayList, ArrayList arrayList2) {
        try {
            ArrayList arrayListC = c(str, ul3Var);
            synchronized (arrayList) {
                arrayList.addAll(arrayListC);
            }
        } catch (Exception e2) {
            synchronized (arrayList2) {
                arrayList2.add(e2);
            }
        }
    }

    public static ArrayList c(String str, ul3 ul3Var) {
        if (ul3Var.Z == null && ul3Var.S != ed3.HTTP_2) {
            yy2 yy2Var = yy2.a;
            yy2.j(yy2.a, "Incorrect protocol: " + ul3Var.S, 4);
        }
        try {
            if (!ul3Var.f()) {
                throw new IOException("response: " + ul3Var.U + ' ' + ul3Var.T);
            }
            wl3 wl3Var = ul3Var.X;
            xv1.c(wl3Var);
            if (wl3Var.f() <= 65536) {
                ArrayList arrayListA = zw0.a(wl3Var.n().C(), str);
                ul3Var.close();
                return arrayListA;
            }
            throw new IOException("response size exceeds limit (65536 bytes): " + wl3Var.f() + " bytes");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(ul3Var, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0126  */
    public final void a(String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i) {
        List<String> listP0;
        ul3 ul3VarG;
        ck3 ck3Var = new ck3();
        ck3Var.d("Accept", e.a);
        int i2 = zw0.a;
        xv1.f(str, "host");
        hx hxVar = new hx();
        hxVar.c0(0);
        hxVar.c0(256);
        hxVar.c0(1);
        hxVar.c0(0);
        hxVar.c0(0);
        hxVar.c0(0);
        hx hxVar2 = new hx();
        List listZ = c24.Z(str, new char[]{'.'}, 6);
        if (listZ.isEmpty()) {
            listP0 = j21.R;
            break;
        }
        ListIterator listIterator = listZ.listIterator(listZ.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listP0 = ic0.p0(listZ, listIterator.nextIndex() + 1);
                    break;
                }
            } else {
                listP0 = j21.R;
                break;
            }
        }
        for (String str2 : listP0) {
            long jA = yb6.a(str2);
            if (jA != str2.length()) {
                throw new IllegalArgumentException("non-ascii hostname: ".concat(str).toString());
            }
            hxVar2.Y((int) jA);
            hxVar2.e0(str2);
        }
        hxVar2.Y(0);
        hxVar2.r(hxVar, 0L, hxVar2.S);
        hxVar.c0(i);
        hxVar.c0(1);
        String strQ = k24.q(hxVar.g(hxVar.S).a(), "=", "", false);
        bq1 bq1VarF = this.c.f();
        bq1VarF.b("dns", strQ);
        ck3Var.a = bq1VarF.c();
        dk3 dk3VarB = ck3Var.b();
        ut2 ut2Var = this.b;
        if (ut2Var.b0 != null) {
            try {
                ez ezVar = new ez(false, false, -1, -1, false, false, false, -1, -1, true, false, false, null);
                ck3 ck3VarB = dk3VarB.b();
                String string = ezVar.toString();
                if (string.length() == 0) {
                    ck3VarB.c.j("Cache-Control");
                } else {
                    ck3VarB.d("Cache-Control", string);
                }
                ul3VarG = ut2Var.b(ck3VarB.b()).g();
                if (ul3VarG.U == 504) {
                    ul3VarG = null;
                }
            } catch (IOException unused) {
            }
        } else {
            ul3VarG = null;
        }
        if (ul3VarG != null) {
            b(ul3VarG, str, arrayList2, arrayList3);
        } else {
            arrayList.add(ut2Var.b(dk3VarB));
        }
    }

    @Override // defpackage.xw0
    public final List lookup(String str) throws Exception {
        xv1.f(str, "hostname");
        if (PublicSuffixDatabase.g.a(str) == null) {
            throw new UnknownHostException("private hosts not resolved");
        }
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(2);
        ArrayList arrayList3 = new ArrayList(5);
        a(str, arrayList, arrayList3, arrayList2, 1);
        if (this.d) {
            a(str, arrayList, arrayList3, arrayList2, 28);
        }
        CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList4 = arrayList3;
            arrayList3 = arrayList4;
            ((gg3) obj).e(new r74(arrayList2, countDownLatch, this, str, arrayList4));
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e2) {
            arrayList2.add(e2);
        }
        if (!arrayList3.isEmpty()) {
            return arrayList3;
        }
        if (arrayList2.isEmpty()) {
            throw new UnknownHostException(str);
        }
        Exception exc = (Exception) arrayList2.get(0);
        if (exc instanceof UnknownHostException) {
            throw exc;
        }
        UnknownHostException unknownHostException = new UnknownHostException(str);
        unknownHostException.initCause(exc);
        int size2 = arrayList2.size();
        for (int i2 = 1; i2 < size2; i2++) {
            pa6.a(unknownHostException, (Throwable) arrayList2.get(i2));
        }
        throw unknownHostException;
    }
}
