package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class od1 {
    public static final vv3 b = new vv3();
    public final /* synthetic */ ud1 a;

    public od1(ud1 ud1Var) {
        this.a = ud1Var;
    }

    public static Class b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        vv3 vv3Var = b;
        vv3 vv3Var2 = (vv3) vv3Var.getOrDefault(classLoader, null);
        if (vv3Var2 == null) {
            vv3Var2 = new vv3();
            vv3Var.put(classLoader, vv3Var2);
        }
        Class cls = (Class) vv3Var2.getOrDefault(str, null);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        vv3Var2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new ke0(cd2.p("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new ke0(cd2.p("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final ed1 a(String str) {
        try {
            return (ed1) c(this.a.u.S.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new ke0(cd2.p("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new ke0(cd2.p("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new ke0(cd2.p("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new ke0(cd2.p("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
