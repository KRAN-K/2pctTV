package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vx1 implements es3 {
    public static final vx1 b = new vx1();
    public static final String c = "kotlinx.serialization.json.JsonArray";
    public final /* synthetic */ mg a;

    public vx1() {
        es3 descriptor = oy1.a.getDescriptor();
        xv1.f(descriptor, "elementDesc");
        this.a = new mg(descriptor);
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
        return 1;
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
        return r24.c;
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
