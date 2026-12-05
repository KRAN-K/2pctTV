package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s32 extends a0 {
    public final e02 a;
    public final e02 b;
    public final r32 c;

    public s32(e02 e02Var, e02 e02Var2) {
        xv1.f(e02Var, "kSerializer");
        xv1.f(e02Var2, "vSerializer");
        this.a = e02Var;
        this.b = e02Var2;
        es3 descriptor = e02Var.getDescriptor();
        es3 descriptor2 = e02Var2.getDescriptor();
        xv1.f(descriptor, "keyDesc");
        xv1.f(descriptor2, "valueDesc");
        this.c = new r32("kotlin.collections.LinkedHashMap", descriptor, descriptor2);
    }

    @Override // defpackage.a0
    public final Object a() {
        return new LinkedHashMap();
    }

    @Override // defpackage.a0
    public final int b(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        xv1.f(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    @Override // defpackage.a0
    public final void d(hf0 hf0Var, int i, Object obj) {
        Map map = (Map) obj;
        xv1.f(map, "builder");
        Object objP = hf0Var.p(getDescriptor(), i, this.a, null);
        int iE = hf0Var.e(getDescriptor());
        if (iE != i + 1) {
            throw new IllegalArgumentException(t00.k(i, iE, "Value must follow key in a map, index for key: ", ", returned index for value: ").toString());
        }
        boolean zContainsKey = map.containsKey(objP);
        e02 e02Var = this.b;
        map.put(objP, (!zContainsKey || (e02Var.getDescriptor().getKind() instanceof oa3)) ? hf0Var.p(getDescriptor(), iE, e02Var, null) : hf0Var.p(getDescriptor(), iE, e02Var, q82.a(map, objP)));
    }

    @Override // defpackage.a0
    public final Object e(Object obj) {
        xv1.f(null, "<this>");
        return new LinkedHashMap((Map) null);
    }

    @Override // defpackage.a0
    public final Object f(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        xv1.f(linkedHashMap, "<this>");
        return linkedHashMap;
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return this.c;
    }
}
