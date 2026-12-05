package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class og extends gc0 {
    public final mg b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og(e02 e02Var) {
        super(e02Var);
        xv1.f(e02Var, "element");
        es3 descriptor = e02Var.getDescriptor();
        xv1.f(descriptor, "elementDesc");
        this.b = new mg(descriptor);
    }

    @Override // defpackage.a0
    public final Object a() {
        return new ArrayList();
    }

    @Override // defpackage.a0
    public final int b(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        xv1.f(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // defpackage.a0
    public final Object e(Object obj) {
        xv1.f(null, "<this>");
        return new ArrayList((Collection) null);
    }

    @Override // defpackage.a0
    public final Object f(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        xv1.f(arrayList, "<this>");
        return arrayList;
    }

    @Override // defpackage.gc0
    public final void g(int i, Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        xv1.f(arrayList, "<this>");
        arrayList.add(i, obj2);
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return this.b;
    }
}
