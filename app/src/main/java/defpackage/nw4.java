package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nw4 implements ParameterizedType {
    public final Type R;
    public final Type S;
    public final Type[] T;

    public nw4(Type type, Type type2, Type... typeArr) {
        if (type2 instanceof Class) {
            if ((type == null) != (((Class) type2).getEnclosingClass() == null)) {
                throw new IllegalArgumentException();
            }
        }
        for (Type type3 : typeArr) {
            Objects.requireNonNull(type3, "typeArgument == null");
            k06.a(type3);
        }
        this.R = type;
        this.S = type2;
        this.T = (Type[]) typeArr.clone();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && k06.b(this, (ParameterizedType) obj);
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
            return k06.p(type);
        }
        StringBuilder sb = new StringBuilder((typeArr.length + 1) * 30);
        sb.append(k06.p(type));
        sb.append("<");
        sb.append(k06.p(typeArr[0]));
        for (int i = 1; i < typeArr.length; i++) {
            sb.append(", ");
            sb.append(k06.p(typeArr[i]));
        }
        sb.append(">");
        return sb.toString();
    }
}
