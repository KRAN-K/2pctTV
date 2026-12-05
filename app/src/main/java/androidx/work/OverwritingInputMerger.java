package androidx.work;

import defpackage.lm0;
import defpackage.mm0;
import defpackage.wu1;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class OverwritingInputMerger extends wu1 {
    @Override // defpackage.wu1
    public final mm0 a(ArrayList arrayList) throws Throwable {
        lm0 lm0Var = new lm0(0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Map mapUnmodifiableMap = Collections.unmodifiableMap(((mm0) obj).a);
            xv1.e(mapUnmodifiableMap, "input.keyValueMap");
            linkedHashMap.putAll(mapUnmodifiableMap);
        }
        lm0Var.a(linkedHashMap);
        mm0 mm0Var = new mm0(lm0Var.a);
        mm0.b(mm0Var);
        return mm0Var;
    }
}
