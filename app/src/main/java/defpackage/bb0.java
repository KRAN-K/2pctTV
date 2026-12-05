package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bb0 {
    public static final bb0 c = new bb0();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap map, ab0 ab0Var, q22 q22Var, Class cls) {
        q22 q22Var2 = (q22) map.get(ab0Var);
        if (q22Var2 == null || q22Var == q22Var2) {
            if (q22Var2 == null) {
                map.put(ab0Var, q22Var);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + ab0Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + q22Var2 + ", new value " + q22Var);
    }

    public final za0 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            za0 za0VarA = (za0) map2.get(superclass);
            if (za0VarA == null) {
                za0VarA = a(superclass, null);
            }
            map.putAll(za0VarA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            za0 za0VarA2 = (za0) map2.get(cls2);
            if (za0VarA2 == null) {
                za0VarA2 = a(cls2, null);
            }
            for (Map.Entry entry : za0VarA2.b.entrySet()) {
                b(map, (ab0) entry.getKey(), (q22) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            ru2 ru2Var = (ru2) method.getAnnotation(ru2.class);
            if (ru2Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!d32.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                q22 q22VarValue = ru2Var.value();
                if (parameterTypes.length > 1) {
                    if (!q22.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (q22VarValue != q22.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(map, new ab0(method, i), q22VarValue, cls);
                z = true;
            }
        }
        za0 za0Var = new za0(map);
        map2.put(cls, za0Var);
        this.b.put(cls, Boolean.valueOf(z));
        return za0Var;
    }
}
