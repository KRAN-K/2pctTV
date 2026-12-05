package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ar2 implements es3 {
    public static final ar2 a = new ar2();

    @Override // defpackage.es3
    public final String a() {
        return "kotlin.Nothing";
    }

    @Override // defpackage.es3
    public final boolean c() {
        return false;
    }

    @Override // defpackage.es3
    public final int d(String str) {
        xv1.f(str, "name");
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // defpackage.es3
    public final int e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // defpackage.es3
    public final String f(int i) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // defpackage.es3
    public final List g(int i) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // defpackage.es3
    public final List getAnnotations() {
        return j21.R;
    }

    @Override // defpackage.es3
    public final p66 getKind() {
        return r24.e;
    }

    @Override // defpackage.es3
    public final es3 h(int i) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    public final int hashCode() {
        return (r24.e.hashCode() * 31) - 1818355776;
    }

    @Override // defpackage.es3
    public final boolean i(int i) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // defpackage.es3
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "NothingSerialDescriptor";
    }
}
