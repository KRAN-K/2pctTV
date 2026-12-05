package defpackage;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class et2 extends ys4 {
    public static final ws2 c = new ws2(xe4.R, 1);
    public final jj a;
    public final xe4 b;

    public et2(jj jjVar, xe4 xe4Var) {
        this.a = jjVar;
        this.b = xe4Var;
    }

    public final Serializable a(jz1 jz1Var, kz1 kz1Var) {
        int iOrdinal = kz1Var.ordinal();
        if (iOrdinal == 5) {
            return jz1Var.Z();
        }
        if (iOrdinal == 6) {
            return this.b.a(jz1Var);
        }
        if (iOrdinal == 7) {
            return Boolean.valueOf(jz1Var.L());
        }
        if (iOrdinal == 8) {
            jz1Var.X();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + kz1Var);
    }

    @Override // defpackage.ys4
    public final Object read(jz1 jz1Var) {
        Object arrayList;
        Serializable arrayList2;
        kz1 kz1VarB0 = jz1Var.b0();
        int iOrdinal = kz1VarB0.ordinal();
        if (iOrdinal == 0) {
            jz1Var.a();
            arrayList = new ArrayList();
        } else if (iOrdinal != 2) {
            arrayList = null;
        } else {
            jz1Var.d();
            arrayList = new x32(true);
        }
        if (arrayList == null) {
            return a(jz1Var, kz1VarB0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (jz1Var.G()) {
                String strV = arrayList instanceof Map ? jz1Var.V() : null;
                kz1 kz1VarB1 = jz1Var.b0();
                int iOrdinal2 = kz1VarB1.ordinal();
                if (iOrdinal2 == 0) {
                    jz1Var.a();
                    arrayList2 = new ArrayList();
                } else if (iOrdinal2 != 2) {
                    arrayList2 = null;
                } else {
                    jz1Var.d();
                    arrayList2 = new x32(true);
                }
                boolean z = arrayList2 != null;
                if (arrayList2 == null) {
                    arrayList2 = a(jz1Var, kz1VarB1);
                }
                if (arrayList instanceof List) {
                    ((List) arrayList).add(arrayList2);
                } else {
                    ((Map) arrayList).put(strV, arrayList2);
                }
                if (z) {
                    arrayDeque.addLast(arrayList);
                    arrayList = arrayList2;
                }
            } else {
                if (arrayList instanceof List) {
                    jz1Var.n();
                } else {
                    jz1Var.q();
                }
                if (arrayDeque.isEmpty()) {
                    return arrayList;
                }
                arrayList = arrayDeque.removeLast();
            }
        }
    }

    @Override // defpackage.ys4
    public final void write(tz1 tz1Var, Object obj) throws IOException {
        if (obj == null) {
            tz1Var.z();
            return;
        }
        ys4 ys4VarF = this.a.f(gt4.get((Class) obj.getClass()));
        if (!(ys4VarF instanceof et2)) {
            ys4VarF.write(tz1Var, obj);
        } else {
            tz1Var.f();
            tz1Var.q();
        }
    }
}
