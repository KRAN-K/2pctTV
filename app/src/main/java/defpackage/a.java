package defpackage;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class a implements GenericArrayType, Serializable {
    public final Type R;

    public a(Type type) {
        Objects.requireNonNull(type);
        this.R = c41.b(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && c41.g(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.R;
    }

    public final int hashCode() {
        return this.R.hashCode();
    }

    public final String toString() {
        return c41.q(this.R) + "[]";
    }
}
