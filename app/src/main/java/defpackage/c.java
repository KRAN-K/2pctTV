package defpackage;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c implements WildcardType, Serializable {
    public final Type R;
    public final Type S;

    public c(Type[] typeArr, Type[] typeArr2) {
        g16.b(typeArr2.length <= 1);
        g16.b(typeArr.length == 1);
        if (typeArr2.length != 1) {
            Objects.requireNonNull(typeArr[0]);
            c41.c(typeArr[0]);
            this.S = null;
            this.R = c41.b(typeArr[0]);
            return;
        }
        Objects.requireNonNull(typeArr2[0]);
        c41.c(typeArr2[0]);
        g16.b(typeArr[0] == Object.class);
        this.S = c41.b(typeArr2[0]);
        this.R = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && c41.g(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.S;
        return type != null ? new Type[]{type} : c41.e;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.R};
    }

    public final int hashCode() {
        Type type = this.S;
        return (type != null ? type.hashCode() + 31 : 1) ^ (this.R.hashCode() + 31);
    }

    public final String toString() {
        Type type = this.S;
        if (type != null) {
            return "? super " + c41.q(type);
        }
        Type type2 = this.R;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + c41.q(type2);
    }
}
