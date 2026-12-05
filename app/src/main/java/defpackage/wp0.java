package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wp0 {
    public final b62 a;
    public final r74 b;
    public final int[] c;
    public final int d;
    public final bn0 e;
    public final long f;
    public final int g;
    public final z63 h;
    public final up0[] i;
    public p71 j;
    public xl0 k;
    public int l;
    public rt m;
    public boolean n;

    public wp0(pq0 pq0Var, b62 b62Var, xl0 xl0Var, r74 r74Var, int i, int[] iArr, p71 p71Var, int i2, bn0 bn0Var, long j, int i3, boolean z, ArrayList arrayList, z63 z63Var) {
        String str;
        bk3 bk3Var;
        u71 je1Var;
        mc1 mc1Var;
        cy cyVar;
        this.a = b62Var;
        this.k = xl0Var;
        this.b = r74Var;
        this.c = iArr;
        this.j = p71Var;
        this.d = i2;
        this.e = bn0Var;
        this.l = i;
        this.f = j;
        this.g = i3;
        z63 z63Var2 = z63Var;
        this.h = z63Var2;
        long jD = xl0Var.d(i);
        ArrayList arrayListA = a();
        this.i = new up0[p71Var.length()];
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.i.length) {
            bk3 bk3Var2 = (bk3) arrayListA.get(p71Var.j(i5));
            et etVarQ0 = r74Var.q0(bk3Var2.S);
            up0[] up0VarArr = this.i;
            et etVar = etVarQ0 == null ? (et) bk3Var2.S.get(i4) : etVarQ0;
            mc1 mc1Var2 = bk3Var2.R;
            pq0Var.getClass();
            String str2 = mc1Var2.l;
            if (nl2.l(str2)) {
                if (pq0Var.c) {
                    je1Var = new i34(pq0Var.b.g(mc1Var2), mc1Var2);
                } else {
                    cyVar = null;
                    bk3Var = bk3Var2;
                    up0VarArr = up0VarArr;
                }
                cy cyVar2 = cyVar;
                long j2 = jD;
                int i6 = i5;
                up0VarArr[i6] = new up0(j2, bk3Var, etVar, cyVar2, 0L, bk3Var.d());
                i5 = i6 + 1;
                z63Var2 = z63Var;
                jD = j2;
                i4 = 0;
            } else {
                if (str2 != null && (str2.startsWith("video/webm") || str2.startsWith("audio/webm") || str2.startsWith("application/webm") || str2.startsWith("video/x-matroska") || str2.startsWith("audio/x-matroska") || str2.startsWith("application/x-matroska"))) {
                    bk3Var = bk3Var2;
                    mc1Var = mc1Var2;
                    str = str2;
                    je1Var = new ja2(pq0Var.b, pq0Var.c ? 1 : 3);
                } else if (Objects.equals(str2, "image/jpeg")) {
                    je1Var = new qr0(1);
                } else if (Objects.equals(str2, "image/png")) {
                    je1Var = new ru(1);
                } else {
                    int i7 = z ? 4 : 0;
                    str = str2;
                    bk3Var = bk3Var2;
                    je1Var = new je1(pq0Var.b, pq0Var.c ? i7 : i7 | 32, null, arrayList, z63Var2);
                    mc1Var = mc1Var2;
                }
                if (pq0Var.c && !nl2.l(str) && !(je1Var.b() instanceof je1) && !(je1Var.b() instanceof ja2)) {
                    je1Var = new y34(je1Var, pq0Var.b);
                }
                cyVar = new cy(je1Var, i2, mc1Var);
                cy cyVar3 = cyVar;
                long j3 = jD;
                int i8 = i5;
                up0VarArr[i8] = new up0(j3, bk3Var, etVar, cyVar3, 0L, bk3Var.d());
                i5 = i8 + 1;
                z63Var2 = z63Var;
                jD = j3;
                i4 = 0;
            }
            bk3Var = bk3Var2;
            mc1Var = mc1Var2;
            str = str2;
            if (pq0Var.c) {
                je1Var = new y34(je1Var, pq0Var.b);
            }
            cyVar = new cy(je1Var, i2, mc1Var);
            cy cyVar4 = cyVar;
            long j4 = jD;
            int i9 = i5;
            up0VarArr[i9] = new up0(j4, bk3Var, etVar, cyVar4, 0L, bk3Var.d());
            i5 = i9 + 1;
            z63Var2 = z63Var;
            jD = j4;
            i4 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.k.b(this.l).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((g8) list.get(i)).c);
        }
        return arrayList;
    }

    public final up0 b(int i) {
        up0[] up0VarArr = this.i;
        up0 up0Var = up0VarArr[i];
        et etVarQ0 = this.b.q0(up0Var.b.S);
        if (etVarQ0 == null || etVarQ0.equals(up0Var.c)) {
            return up0Var;
        }
        up0 up0Var2 = new up0(up0Var.e, up0Var.b, etVarQ0, up0Var.a, up0Var.f, up0Var.d);
        up0VarArr[i] = up0Var2;
        return up0Var2;
    }
}
