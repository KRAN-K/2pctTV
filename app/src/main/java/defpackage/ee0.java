package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ee0 implements oz, zs2 {
    public final Type R;

    public /* synthetic */ ee0(Type type) {
        this.R = type;
    }

    @Override // defpackage.oz
    public Type e() {
        return this.R;
    }

    @Override // defpackage.oz
    public Object f(st2 st2Var) {
        de0 de0Var = new de0(st2Var);
        st2Var.d(new hn3(de0Var, 18));
        return de0Var;
    }

    @Override // defpackage.zs2
    public Object i() {
        Type type = this.R;
        if (!(type instanceof ParameterizedType)) {
            throw new ry1("Invalid EnumMap type: " + type.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return new EnumMap((Class) type2);
        }
        throw new ry1("Invalid EnumMap type: " + type.toString());
    }
}
