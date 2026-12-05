package defpackage;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class yo3 {
    public static final List a = jc0.v(Application.class, oo3.class);
    public static final List b = v66.p(oo3.class);

    public static final Constructor a(List list, Class cls) {
        xv1.f(list, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        xv1.e(constructors, "getConstructors(...)");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            xv1.e(parameterTypes, "getParameterTypes(...)");
            List listC = yg.C(parameterTypes);
            if (list.equals(listC)) {
                return constructor;
            }
            if (list.size() == listC.size() && listC.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final j05 b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (j05) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to access " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e3.getCause());
        }
    }
}
