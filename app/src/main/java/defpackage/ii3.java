package defpackage;

import java.lang.reflect.Field;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ii3 extends hi3 {
    public final zs2 b;

    public ii3(zs2 zs2Var, LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        this.b = zs2Var;
    }

    @Override // defpackage.hi3
    public final Object a() {
        return this.b.i();
    }

    @Override // defpackage.hi3
    public final void c(Object obj, jz1 jz1Var, gi3 gi3Var) throws IllegalAccessException {
        Field field = gi3Var.b;
        Object obj2 = gi3Var.h.read(jz1Var);
        if (obj2 == null && gi3Var.k) {
            return;
        }
        if (gi3Var.l) {
            throw new ry1(t00.z("Cannot set value of 'static final' ", fi3.d(field, false)));
        }
        field.set(obj, obj2);
    }

    @Override // defpackage.hi3
    public final Object b(Object obj) {
        return obj;
    }
}
