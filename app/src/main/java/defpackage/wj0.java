package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wj0 {
    public static Type getParameterUpperBound(int i, ParameterizedType parameterizedType) {
        return k06.d(i, parameterizedType);
    }

    public static Class<?> getRawType(Type type) {
        return k06.e(type);
    }

    @Nullable
    public xj0 requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, nm3 nm3Var) {
        return null;
    }

    public abstract xj0 responseBodyConverter(Type type, Annotation[] annotationArr, nm3 nm3Var);

    @Nullable
    public xj0 stringConverter(Type type, Annotation[] annotationArr, nm3 nm3Var) {
        return null;
    }
}
