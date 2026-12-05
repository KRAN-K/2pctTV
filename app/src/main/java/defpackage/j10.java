package defpackage;

import android.content.Context;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class j10 implements aw4 {
    public final mw0 b;

    public j10(Context context) {
        this.b = mw0.b(context);
    }

    /* JADX WARN: Code duplicated, block: B:5:0x003a  */
    @Override // defpackage.aw4
    public final gg0 a(zv4 zv4Var, int i) {
        int i2;
        co2 co2VarJ = co2.j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet hashSet = new HashSet();
        co2 co2VarJ2 = co2.j();
        ArrayList arrayList = new ArrayList();
        ArrayMap arrayMap = fo2.a().a;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int iOrdinal = zv4Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 3) {
                i2 = 1;
            } else {
                i2 = 3;
            }
        } else if (i == 2) {
            i2 = 5;
        } else {
            i2 = 1;
        }
        pl plVar = xv4.F;
        ArrayList arrayList5 = new ArrayList(linkedHashSet);
        ArrayList arrayList6 = new ArrayList(arrayList2);
        ArrayList arrayList7 = new ArrayList(arrayList3);
        ArrayList arrayList8 = new ArrayList(arrayList4);
        ArrayList arrayList9 = new ArrayList(hashSet);
        mv2 mv2VarD = mv2.d(co2VarJ2);
        ArrayList arrayList10 = new ArrayList(arrayList);
        x84 x84Var = x84.b;
        ArrayMap arrayMap2 = new ArrayMap();
        for (String str : arrayMap.keySet()) {
            arrayMap2.put(str, arrayMap.get(str));
        }
        co2VarJ.m(plVar, new it3(arrayList5, arrayList6, arrayList7, arrayList8, new n40(arrayList9, mv2VarD, i2, arrayList10, false, new x84(arrayMap2), null), null, null, null));
        co2VarJ.m(xv4.H, i10.a);
        HashSet hashSet2 = new HashSet();
        co2 co2VarJ3 = co2.j();
        ArrayList arrayList11 = new ArrayList();
        ArrayMap arrayMap3 = fo2.a().a;
        int iOrdinal2 = zv4Var.ordinal();
        int i3 = iOrdinal2 != 0 ? iOrdinal2 != 3 ? 1 : 3 : i == 2 ? 5 : 2;
        pl plVar2 = xv4.G;
        ArrayList arrayList12 = new ArrayList(hashSet2);
        mv2 mv2VarD2 = mv2.d(co2VarJ3);
        ArrayList arrayList13 = new ArrayList(arrayList11);
        x84 x84Var2 = x84.b;
        ArrayMap arrayMap4 = new ArrayMap();
        for (String str2 : arrayMap3.keySet()) {
            arrayMap4.put(str2, arrayMap3.get(str2));
        }
        co2VarJ.m(plVar2, new n40(arrayList12, mv2VarD2, i3, arrayList13, false, new x84(arrayMap4), null));
        co2VarJ.m(xv4.I, zv4Var == zv4.R ? ms1.b : c10.a);
        zv4 zv4Var2 = zv4.S;
        mw0 mw0Var = this.b;
        if (zv4Var == zv4Var2) {
            co2VarJ.m(us1.t, mw0Var.e());
        }
        co2VarJ.m(us1.o, Integer.valueOf(mw0Var.c(true).getRotation()));
        if (zv4Var == zv4.U || zv4Var == zv4.V) {
            co2VarJ.m(xv4.L, Boolean.TRUE);
        }
        return mv2.d(co2VarJ);
    }
}
