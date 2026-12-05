package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class it3 {
    public static final List i = Arrays.asList(1, 5, 3);
    public final ArrayList a;
    public final lm b;
    public final List c;
    public final List d;
    public final List e;
    public final gt3 f;
    public final n40 g;
    public final InputConfiguration h;

    public it3(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, n40 n40Var, gt3 gt3Var, InputConfiguration inputConfiguration, lm lmVar) {
        this.a = arrayList;
        this.c = Collections.unmodifiableList(arrayList2);
        this.d = Collections.unmodifiableList(arrayList3);
        this.e = Collections.unmodifiableList(arrayList4);
        this.f = gt3Var;
        this.g = n40Var;
        this.h = inputConfiguration;
        this.b = lmVar;
    }

    public static it3 a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = new ArrayList(0);
        HashSet hashSet = new HashSet();
        co2 co2VarJ = co2.j();
        ArrayList arrayList5 = new ArrayList();
        fo2 fo2VarA = fo2.a();
        ArrayList arrayList6 = new ArrayList(hashSet);
        mv2 mv2VarD = mv2.d(co2VarJ);
        ArrayList arrayList7 = new ArrayList(arrayList5);
        x84 x84Var = x84.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = fo2VarA.a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        return new it3(arrayList, arrayList2, arrayList3, arrayList4, new n40(arrayList6, mv2VarD, -1, arrayList7, false, new x84(arrayMap), null), null, null, null);
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            lm lmVar = (lm) obj;
            arrayList.add(lmVar.a);
            Iterator it = lmVar.b.iterator();
            while (it.hasNext()) {
                arrayList.add((zs0) it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
