package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ux extends wj0 {
    public final /* synthetic */ int a;

    public /* synthetic */ ux(int i) {
        this.a = i;
    }

    @Override // defpackage.wj0
    public xj0 requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, nm3 nm3Var) {
        switch (this.a) {
            case 0:
                if (hk3.class.isAssignableFrom(k06.e(type))) {
                    return oi1.U;
                }
                return null;
            case 1:
            default:
                return super.requestBodyConverter(type, annotationArr, annotationArr2, nm3Var);
            case 2:
                if (type == String.class || type == Boolean.TYPE || type == Boolean.class || type == Byte.TYPE || type == Byte.class || type == Character.TYPE || type == Character.class || type == Double.TYPE || type == Double.class || type == Float.TYPE || type == Float.class || type == Integer.TYPE || type == Integer.class || type == Long.TYPE || type == Long.class || type == Short.TYPE || type == Short.class) {
                    return zo3.R;
                }
                return null;
        }
    }

    @Override // defpackage.wj0
    public final xj0 responseBodyConverter(Type type, Annotation[] annotationArr, nm3 nm3Var) {
        switch (this.a) {
            case 0:
                if (type == wl3.class) {
                    return k06.i(annotationArr, n14.class) ? df6.U : v01.T;
                }
                if (type == Void.class) {
                    return df6.V;
                }
                if (k06.b && type == pu4.class) {
                    return oi1.V;
                }
                return null;
            case 1:
                if (wj0.getRawType(type) != Optional.class) {
                    return null;
                }
                return new qd1(nm3Var.d(wj0.getParameterUpperBound(0, (ParameterizedType) type), annotationArr), 17);
            default:
                if (type == String.class) {
                    return df6.e0;
                }
                if (type == Boolean.class || type == Boolean.TYPE) {
                    return v01.f0;
                }
                if (type == Byte.class || type == Byte.TYPE) {
                    return oi1.d0;
                }
                if (type == Character.class || type == Character.TYPE) {
                    return df6.c0;
                }
                if (type == Double.class || type == Double.TYPE) {
                    return v01.g0;
                }
                if (type == Float.class || type == Float.TYPE) {
                    return oi1.e0;
                }
                if (type == Integer.class || type == Integer.TYPE) {
                    return df6.d0;
                }
                if (type == Long.class || type == Long.TYPE) {
                    return v01.h0;
                }
                if (type == Short.class || type == Short.TYPE) {
                    return oi1.f0;
                }
                return null;
        }
    }
}
