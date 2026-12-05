package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xo3 implements m05 {
    public final Application R;
    public final l05 S;
    public final Bundle T;
    public final f32 U;
    public final t65 V;

    public xo3(Application application, wo3 wo3Var, Bundle bundle) {
        l05 l05Var;
        this.V = wo3Var.c();
        this.U = wo3Var.e();
        this.T = bundle;
        this.R = application;
        if (application != null) {
            if (l05.U == null) {
                l05.U = new l05(application);
            }
            l05Var = l05.U;
            xv1.c(l05Var);
        } else {
            l05Var = new l05(null);
        }
        this.S = l05Var;
    }

    @Override // defpackage.m05
    public final j05 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public final j05 b(Class cls, String str) {
        oo3 oo3Var;
        AutoCloseable autoCloseable;
        Application application;
        f32 f32Var = this.U;
        if (f32Var == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = ma.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || this.R == null) ? yo3.a(yo3.b, cls) : yo3.a(yo3.a, cls);
        if (constructorA == null) {
            if (this.R != null) {
                return this.S.a(cls);
            }
            if (s14.S == null) {
                s14.S = new s14(9);
            }
            xv1.c(s14.S);
            return ph5.a(cls);
        }
        t65 t65Var = this.V;
        xv1.c(t65Var);
        Bundle bundle = this.T;
        Bundle bundleG = t65Var.g(str);
        if (bundleG != null) {
            bundle = bundleG;
        }
        if (bundle == null) {
            oo3Var = new oo3();
        } else {
            ClassLoader classLoader = oo3.class.getClassLoader();
            xv1.c(classLoader);
            bundle.setClassLoader(classLoader);
            y72 y72Var = new y72(bundle.size());
            for (String str2 : bundle.keySet()) {
                xv1.c(str2);
                y72Var.put(str2, bundle.get(str2));
            }
            oo3Var = new oo3(y72Var.b());
        }
        po3 po3Var = new po3(str, oo3Var);
        po3Var.a(t65Var, f32Var);
        r22 r22Var = f32Var.d;
        if (r22Var == r22.S || r22Var.compareTo(r22.U) >= 0) {
            t65Var.v();
        } else {
            f32Var.a(new ir0(f32Var, t65Var, 1));
        }
        j05 j05VarB = (!zIsAssignableFrom || (application = this.R) == null) ? yo3.b(cls, constructorA, oo3Var) : yo3.b(cls, constructorA, application, oo3Var);
        j05VarB.getClass();
        k05 k05Var = j05VarB.a;
        if (k05Var == null) {
            return j05VarB;
        }
        if (k05Var.d) {
            k05.a(po3Var);
            return j05VarB;
        }
        synchronized (k05Var.a) {
            autoCloseable = (AutoCloseable) k05Var.b.put("androidx.lifecycle.savedstate.vm.tag", po3Var);
        }
        k05.a(autoCloseable);
        return j05VarB;
    }

    @Override // defpackage.m05
    public final j05 d(Class cls, ao2 ao2Var) {
        t14 t14Var = hn3.W;
        LinkedHashMap linkedHashMap = ao2Var.a;
        String str = (String) linkedHashMap.get(t14Var);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(xj5.a) == null || linkedHashMap.get(xj5.b) == null) {
            if (this.U != null) {
                return b(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(l05.V);
        boolean zIsAssignableFrom = ma.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? yo3.a(yo3.b, cls) : yo3.a(yo3.a, cls);
        if (constructorA == null) {
            return this.S.d(cls, ao2Var);
        }
        return (!zIsAssignableFrom || application == null) ? yo3.b(cls, constructorA, xj5.a(ao2Var)) : yo3.b(cls, constructorA, application, xj5.a(ao2Var));
    }

    @Override // defpackage.m05
    public final j05 f(xa0 xa0Var, ao2 ao2Var) {
        return d(mh5.a(xa0Var), ao2Var);
    }
}
