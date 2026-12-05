package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bf0 implements gd3 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ bf0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.gd3
    public final Object get() {
        switch (this.a) {
            case 0:
                String str = (String) this.b;
                try {
                    Class<?> cls = Class.forName(str);
                    if (df0.class.isAssignableFrom(cls)) {
                        return (df0) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new dw1("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    return null;
                } catch (IllegalAccessException e) {
                    throw new dw1(cd2.p("Could not instantiate ", str, "."), e);
                } catch (InstantiationException e2) {
                    throw new dw1(cd2.p("Could not instantiate ", str, "."), e2);
                } catch (NoSuchMethodException e3) {
                    throw new dw1(t00.z("Could not instantiate ", str), e3);
                } catch (InvocationTargetException e4) {
                    throw new dw1(t00.z("Could not instantiate ", str), e4);
                }
            default:
                return (df0) this.b;
        }
    }
}
