package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zy2 {
    public static final Method a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        xv1.c(methods);
        int length = methods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                break;
            }
            Method method2 = methods[i];
            if (xv1.a(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                xv1.e(parameterTypes, "getParameterTypes(...)");
                if (xv1.a(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i++;
        }
        a = method;
        int length2 = methods.length;
        for (int i2 = 0; i2 < length2 && !xv1.a(methods[i2].getName(), "getSuppressed"); i2++) {
        }
    }
}
