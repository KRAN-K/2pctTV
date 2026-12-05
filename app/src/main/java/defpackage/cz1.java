package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cz1 implements es3 {
    public static final cz1 b = new cz1();
    public static final String c = "kotlinx.serialization.json.JsonObject";
    public final /* synthetic */ r32 a;

    public cz1() {
        w14 w14Var = w14.a;
        oy1 oy1Var = oy1.a;
        w14 w14Var2 = w14.a;
        oy1 oy1Var2 = oy1.a;
        es3 descriptor = w14Var2.getDescriptor();
        es3 descriptor2 = oy1Var2.getDescriptor();
        xv1.f(descriptor, "keyDesc");
        xv1.f(descriptor2, "valueDesc");
        this.a = new r32("kotlin.collections.LinkedHashMap", descriptor, descriptor2);
    }

    @Override // defpackage.es3
    public final String a() {
        return c;
    }

    @Override // defpackage.es3
    public final boolean c() {
        this.a.getClass();
        return false;
    }

    @Override // defpackage.es3
    public final int d(String str) {
        xv1.f(str, "name");
        return this.a.d(str);
    }

    @Override // defpackage.es3
    public final int e() {
        this.a.getClass();
        return 2;
    }

    @Override // defpackage.es3
    public final String f(int i) {
        this.a.getClass();
        return String.valueOf(i);
    }

    @Override // defpackage.es3
    public final List g(int i) {
        this.a.g(i);
        return j21.R;
    }

    @Override // defpackage.es3
    public final List getAnnotations() {
        this.a.getClass();
        return j21.R;
    }

    @Override // defpackage.es3
    public final p66 getKind() {
        this.a.getClass();
        return r24.d;
    }

    @Override // defpackage.es3
    public final es3 h(int i) {
        return this.a.h(i);
    }

    @Override // defpackage.es3
    public final boolean i(int i) {
        this.a.i(i);
        return false;
    }

    @Override // defpackage.es3
    public final boolean isInline() {
        this.a.getClass();
        return false;
    }
}
