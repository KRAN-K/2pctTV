package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class l05 extends s14 {
    public static l05 U;
    public static final n34 V = new n34();
    public final Application T;

    public l05(Application application) {
        super(9);
        this.T = application;
    }

    @Override // defpackage.s14, defpackage.m05
    public final j05 a(Class cls) {
        Application application = this.T;
        if (application != null) {
            return m(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // defpackage.s14, defpackage.m05
    public final j05 d(Class cls, ao2 ao2Var) {
        if (this.T != null) {
            return a(cls);
        }
        Application application = (Application) ao2Var.a.get(V);
        if (application != null) {
            return m(cls, application);
        }
        if (ma.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return ph5.a(cls);
    }

    public final j05 m(Class cls, Application application) {
        if (!ma.class.isAssignableFrom(cls)) {
            return ph5.a(cls);
        }
        try {
            j05 j05Var = (j05) cls.getConstructor(Application.class).newInstance(application);
            xv1.c(j05Var);
            return j05Var;
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Cannot create an instance of " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        }
    }
}
