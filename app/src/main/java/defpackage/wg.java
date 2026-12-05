package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wg implements zs4 {
    public final /* synthetic */ int R;

    public /* synthetic */ wg(int i) {
        this.R = i;
    }

    @Override // defpackage.zs4
    public final ys4 a(jj jjVar, gt4 gt4Var) {
        switch (this.R) {
            case 0:
                Type type = gt4Var.getType();
                boolean z = type instanceof GenericArrayType;
                if (!z && (!(type instanceof Class) || !((Class) type).isArray())) {
                    return null;
                }
                Type genericComponentType = z ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
                return new xg(jjVar, jjVar.f(gt4.get(genericComponentType)), c41.j(genericComponentType));
            case 1:
                if (gt4Var.getRawType() == Date.class) {
                    return new mn0();
                }
                return null;
            case 2:
                if (gt4Var.getRawType() == java.sql.Date.class) {
                    return new az3(0);
                }
                return null;
            case 3:
                if (gt4Var.getRawType() == Time.class) {
                    return new az3(1);
                }
                return null;
            case 4:
                if (gt4Var.getRawType() == Timestamp.class) {
                    return new bz3(jjVar.f(gt4.get(Date.class)), 0);
                }
                return null;
            default:
                Class<? super Object> rawType = gt4Var.getRawType();
                if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
                    return null;
                }
                if (!rawType.isEnum()) {
                    rawType = rawType.getSuperclass();
                }
                return new b82(rawType);
        }
    }
}
