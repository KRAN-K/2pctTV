package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mw4 implements GenericArrayType {
    public final Type R;

    public mw4(Type type) {
        this.R = type;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && k06.b(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.R;
    }

    public final int hashCode() {
        return this.R.hashCode();
    }

    public final String toString() {
        return k06.p(this.R) + "[]";
    }
}
