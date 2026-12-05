package defpackage;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ic1 extends hk3 {
    public static final tj2 c;
    public final List a;
    public final List b;

    static {
        Pattern pattern = tj2.d;
        c = ok5.a("application/x-www-form-urlencoded");
    }

    public ic1(ArrayList arrayList, ArrayList arrayList2) {
        xv1.f(arrayList, "encodedNames");
        xv1.f(arrayList2, "encodedValues");
        this.a = kw4.w(arrayList);
        this.b = kw4.w(arrayList2);
    }

    @Override // defpackage.hk3
    public final long a() {
        return d(null, true);
    }

    @Override // defpackage.hk3
    public final tj2 b() {
        return c;
    }

    @Override // defpackage.hk3
    public final void c(qx qxVar) throws EOFException {
        d(qxVar, false);
    }

    public final long d(qx qxVar, boolean z) throws EOFException {
        hx hxVarB;
        if (z) {
            hxVarB = new hx();
        } else {
            xv1.c(qxVar);
            hxVarB = qxVar.b();
        }
        List list = this.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                hxVarB.Y(38);
            }
            hxVarB.e0((String) list.get(i));
            hxVarB.Y(61);
            hxVarB.e0((String) this.b.get(i));
        }
        if (!z) {
            return 0L;
        }
        long j = hxVarB.S;
        hxVarB.a();
        return j;
    }
}
