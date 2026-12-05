package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yu4 extends cv4 {
    public final /* synthetic */ Method b;
    public final /* synthetic */ Object c;

    public yu4(Method method, Object obj) {
        this.b = method;
        this.c = obj;
    }

    @Override // defpackage.cv4
    public final Object a(Class cls) {
        String strF = ea.f(cls);
        if (strF != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strF));
        }
        return this.b.invoke(this.c, cls);
    }
}
