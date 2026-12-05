package defpackage;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b implements ParameterizedType, Serializable {
    public final Type R;
    public final Type S;
    public final Type[] T;

    public b(Type type, Type type2, Type... typeArr) {
        Objects.requireNonNull(type2);
        if (type2 instanceof Class) {
            Class cls = (Class) type2;
            boolean z = true;
            boolean z2 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
            if (type == null && !z2) {
                z = false;
            }
            g16.b(z);
        }
        this.R = type == null ? null : c41.b(type);
        this.S = c41.b(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.T = typeArr2;
        int length = typeArr2.length;
        for (int i = 0; i < length; i++) {
            Objects.requireNonNull(this.T[i]);
            c41.c(this.T[i]);
            Type[] typeArr3 = this.T;
            typeArr3[i] = c41.b(typeArr3[i]);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && c41.g(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.T.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.R;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.S;
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.T) ^ this.S.hashCode();
        Type type = this.R;
        return iHashCode ^ (type != null ? type.hashCode() : 0);
    }

    public final String toString() {
        Type[] typeArr = this.T;
        int length = typeArr.length;
        Type type = this.S;
        if (length == 0) {
            return c41.q(type);
        }
        StringBuilder sb = new StringBuilder((length + 1) * 30);
        sb.append(c41.q(type));
        sb.append("<");
        sb.append(c41.q(typeArr[0]));
        for (int i = 1; i < length; i++) {
            sb.append(", ");
            sb.append(c41.q(typeArr[i]));
        }
        sb.append(">");
        return sb.toString();
    }
}
