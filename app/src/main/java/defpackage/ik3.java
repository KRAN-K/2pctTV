package defpackage;

import java.util.ArrayList;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ik3 {
    public static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final Pattern m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    public final String a;
    public final cq1 b;
    public String c;
    public bq1 d;
    public final ck3 e = new ck3();
    public final rk1 f;
    public tj2 g;
    public final boolean h;
    public final ah2 i;
    public final v06 j;
    public hk3 k;

    public ik3(String str, cq1 cq1Var, String str2, sk1 sk1Var, tj2 tj2Var, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = cq1Var;
        this.c = str2;
        this.g = tj2Var;
        this.h = z;
        if (sk1Var != null) {
            this.f = sk1Var.f();
        } else {
            this.f = new rk1();
        }
        if (z2) {
            this.j = new v06(8);
            return;
        }
        if (z3) {
            String string = UUID.randomUUID().toString();
            xv1.e(string, "randomUUID().toString()");
            ah2 ah2Var = new ah2();
            uy uyVar = uy.U;
            ah2Var.R = rv5.p(string);
            ah2Var.S = xn2.e;
            ah2Var.T = new ArrayList();
            this.i = ah2Var;
            tj2 tj2Var2 = xn2.f;
            xv1.f(tj2Var2, "type");
            if (tj2Var2.b.equals("multipart")) {
                ah2Var.S = tj2Var2;
            } else {
                throw new IllegalArgumentException(("multipart != " + tj2Var2).toString());
            }
        }
    }

    public final void a(String str, String str2, boolean z) {
        v06 v06Var = this.j;
        if (!z) {
            v06Var.j(str, str2);
            return;
        }
        v06Var.getClass();
        xv1.f(str, "name");
        ((ArrayList) v06Var.S).add(hl0.z(0, 0, 83, str, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
        ((ArrayList) v06Var.T).add(hl0.z(0, 0, 83, str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
    }

    public final void b(String str, String str2, boolean z) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                Pattern pattern = tj2.d;
                this.g = ok5.a(str2);
                return;
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(t00.z("Malformed content type: ", str2), e);
            }
        }
        rk1 rk1Var = this.f;
        if (z) {
            rk1Var.d(str, str2);
        } else {
            rk1Var.a(str, str2);
        }
    }

    public final void c(sk1 sk1Var, hk3 hk3Var) {
        ah2 ah2Var = this.i;
        ah2Var.getClass();
        xv1.f(hk3Var, "body");
        if (sk1Var.d("Content-Type") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        }
        if (sk1Var.d("Content-Length") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
        ((ArrayList) ah2Var.T).add(new wn2(sk1Var, hk3Var));
    }

    public final void d(String str, String str2, boolean z) {
        String str3 = this.c;
        if (str3 != null) {
            cq1 cq1Var = this.b;
            bq1 bq1VarG = cq1Var.g(str3);
            this.d = bq1VarG;
            if (bq1VarG == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + cq1Var + ", Relative: " + this.c);
            }
            this.c = null;
        }
        if (!z) {
            this.d.b(str, str2);
            return;
        }
        bq1 bq1Var = this.d;
        bq1Var.getClass();
        xv1.f(str, "encodedName");
        if (bq1Var.g == null) {
            bq1Var.g = new ArrayList();
        }
        ArrayList arrayList = bq1Var.g;
        xv1.c(arrayList);
        arrayList.add(hl0.z(0, 0, 211, str, " \"'<>#&="));
        ArrayList arrayList2 = bq1Var.g;
        xv1.c(arrayList2);
        arrayList2.add(str2 != null ? hl0.z(0, 0, 211, str2, " \"'<>#&=") : null);
    }
}
