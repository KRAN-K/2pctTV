package defpackage;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ow4 implements WildcardType {
    public final Type R;
    public final Type S;

    public ow4(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length > 1) {
            throw new IllegalArgumentException();
        }
        if (typeArr.length != 1) {
            throw new IllegalArgumentException();
        }
        if (typeArr2.length != 1) {
            typeArr[0].getClass();
            k06.a(typeArr[0]);
            this.S = null;
            this.R = typeArr[0];
            return;
        }
        typeArr2[0].getClass();
        k06.a(typeArr2[0]);
        if (typeArr[0] != Object.class) {
            throw new IllegalArgumentException();
        }
        this.S = typeArr2[0];
        this.R = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && k06.b(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.S;
        return type != null ? new Type[]{type} : k06.a;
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
            return "? super " + k06.p(type);
        }
        Type type2 = this.R;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + k06.p(type2);
    }
}
