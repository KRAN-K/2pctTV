package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ht3 extends dt3 {
    public final st3 i = new st3(2);
    public boolean j = true;
    public boolean k = false;
    public final ArrayList l = new ArrayList();

    public final void a(it3 it3Var) {
        Object objE;
        n40 n40Var = it3Var.g;
        int i = n40Var.c;
        mv2 mv2Var = n40Var.b;
        m40 m40Var = this.b;
        if (i != -1) {
            this.k = true;
            int i2 = m40Var.R;
            List list = it3.i;
            if (list.indexOf(Integer.valueOf(i)) < list.indexOf(Integer.valueOf(i2))) {
                i = i2;
            }
            m40Var.R = i;
        }
        pl plVar = n40.j;
        Object objE2 = nm.f;
        try {
            objE2 = mv2Var.e(plVar);
        } catch (IllegalArgumentException unused) {
        }
        Range range = (Range) objE2;
        Objects.requireNonNull(range);
        Range range2 = nm.f;
        if (!range.equals(range2)) {
            co2 co2Var = (co2) m40Var.U;
            pl plVar2 = n40.j;
            co2Var.getClass();
            try {
                objE = co2Var.e(plVar2);
            } catch (IllegalArgumentException unused2) {
                objE = range2;
            }
            if (((Range) objE).equals(range2)) {
                ((co2) m40Var.U).m(n40.j, range);
            } else {
                co2 co2Var2 = (co2) m40Var.U;
                pl plVar3 = n40.j;
                Object objE3 = nm.f;
                co2Var2.getClass();
                try {
                    objE3 = co2Var2.e(plVar3);
                } catch (IllegalArgumentException unused3) {
                }
                if (!((Range) objE3).equals(range)) {
                    this.j = false;
                    ej5.a("ValidatingBuilder");
                }
            }
        }
        int iA = n40Var.a();
        if (iA != 0) {
            m40Var.getClass();
            if (iA != 0) {
                ((co2) m40Var.U).m(xv4.O, Integer.valueOf(iA));
            }
        }
        int iB = n40Var.b();
        if (iB != 0) {
            m40Var.getClass();
            if (iB != 0) {
                ((co2) m40Var.U).m(xv4.P, Integer.valueOf(iB));
            }
        }
        x84 x84Var = n40Var.f;
        fo2 fo2Var = (fo2) m40Var.W;
        HashSet hashSet = (HashSet) m40Var.T;
        fo2Var.a.putAll((Map) x84Var.a);
        this.c.addAll(it3Var.c);
        this.d.addAll(it3Var.d);
        m40Var.a(n40Var.d);
        this.e.addAll(it3Var.e);
        gt3 gt3Var = it3Var.f;
        if (gt3Var != null) {
            this.l.add(gt3Var);
        }
        InputConfiguration inputConfiguration = it3Var.h;
        if (inputConfiguration != null) {
            this.g = inputConfiguration;
        }
        ArrayList arrayList = it3Var.a;
        LinkedHashSet<lm> linkedHashSet = this.a;
        linkedHashSet.addAll(arrayList);
        hashSet.addAll(Collections.unmodifiableList(n40Var.a));
        ArrayList arrayList2 = new ArrayList();
        for (lm lmVar : linkedHashSet) {
            arrayList2.add(lmVar.a);
            Iterator it = lmVar.b.iterator();
            while (it.hasNext()) {
                arrayList2.add((zs0) it.next());
            }
        }
        if (!arrayList2.containsAll(hashSet)) {
            ej5.a("ValidatingBuilder");
            this.j = false;
        }
        lm lmVar2 = it3Var.b;
        if (lmVar2 != null) {
            lm lmVar3 = this.h;
            if (lmVar3 == lmVar2 || lmVar3 == null) {
                this.h = lmVar2;
            } else {
                ej5.a("ValidatingBuilder");
                this.j = false;
            }
        }
        m40Var.c(mv2Var);
    }

    public final it3 b() {
        if (!this.j) {
            throw new IllegalArgumentException("Unsupported session configuration combination");
        }
        ArrayList arrayList = new ArrayList(this.a);
        st3 st3Var = this.i;
        if (st3Var.a) {
            Collections.sort(arrayList, new ae0(st3Var, 2));
        }
        return new it3(arrayList, new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.e), this.b.d(), !this.l.isEmpty() ? new tr1(this, 4) : null, this.g, this.h);
    }
}
