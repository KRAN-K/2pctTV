package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hc0 implements zs4 {
    public final /* synthetic */ int R;
    public final ea S;

    public /* synthetic */ hc0(ea eaVar, int i) {
        this.R = i;
        this.S = eaVar;
    }

    public static ys4 b(ea eaVar, jj jjVar, gt4 gt4Var, rx1 rx1Var) {
        ys4 ys4VarA;
        Object objI = eaVar.m(gt4.get(rx1Var.value())).i();
        boolean zNullSafe = rx1Var.nullSafe();
        if (objI instanceof ys4) {
            ys4VarA = (ys4) objI;
        } else if (objI instanceof zs4) {
            ys4VarA = ((zs4) objI).a(jjVar, gt4Var);
        } else {
            if (!(objI instanceof hy1)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objI.getClass().getName() + " as a @JsonAdapter for " + gt4Var.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            tk4 tk4Var = new tk4((hy1) objI, jjVar, gt4Var, null, zNullSafe);
            zNullSafe = false;
            ys4VarA = tk4Var;
        }
        return (ys4VarA == null || !zNullSafe) ? ys4VarA : ys4VarA.nullSafe();
    }

    @Override // defpackage.zs4
    public final ys4 a(jj jjVar, gt4 gt4Var) {
        Type[] actualTypeArguments;
        int i = this.R;
        Type type = Object.class;
        ea eaVar = this.S;
        switch (i) {
            case 0:
                Type type2 = gt4Var.getType();
                Class<Object> rawType = gt4Var.getRawType();
                if (!Collection.class.isAssignableFrom(rawType)) {
                    return null;
                }
                if (type2 instanceof WildcardType) {
                    type2 = ((WildcardType) type2).getUpperBounds()[0];
                }
                g16.b(Collection.class.isAssignableFrom(rawType));
                Type typeM = c41.m(type2, rawType, c41.i(type2, rawType, Collection.class), new HashMap());
                type = typeM instanceof ParameterizedType ? ((ParameterizedType) typeM).getActualTypeArguments()[0] : Object.class;
                return new xg(jjVar, type, jjVar.f(gt4.get(type)), eaVar.m(gt4Var));
            case 1:
                rx1 rx1Var = (rx1) gt4Var.getRawType().getAnnotation(rx1.class);
                if (rx1Var == null) {
                    return null;
                }
                return b(eaVar, jjVar, gt4Var, rx1Var);
            default:
                Type type3 = gt4Var.getType();
                Class<Object> rawType2 = gt4Var.getRawType();
                if (!Map.class.isAssignableFrom(rawType2)) {
                    return null;
                }
                if (type3 == Properties.class) {
                    actualTypeArguments = new Type[]{String.class, String.class};
                } else {
                    if (type3 instanceof WildcardType) {
                        type3 = ((WildcardType) type3).getUpperBounds()[0];
                    }
                    g16.b(Map.class.isAssignableFrom(rawType2));
                    Type typeM2 = c41.m(type3, rawType2, c41.i(type3, rawType2, Map.class), new HashMap());
                    actualTypeArguments = typeM2 instanceof ParameterizedType ? ((ParameterizedType) typeM2).getActualTypeArguments() : new Type[]{type, type};
                }
                Type type4 = actualTypeArguments[0];
                ys4 ys4VarF = (type4 == Boolean.TYPE || type4 == Boolean.class) ? et4.c : jjVar.f(gt4.get(type4));
                ys4 ys4VarF2 = jjVar.f(gt4.get(actualTypeArguments[1]));
                zs2 zs2VarM = eaVar.m(gt4Var);
                Type[] typeArr = actualTypeArguments;
                return new b82(this, jjVar, typeArr[0], ys4VarF, typeArr[1], ys4VarF2, zs2VarM);
        }
    }
}
