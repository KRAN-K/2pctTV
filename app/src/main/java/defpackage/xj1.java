package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xj1 {
    private static volatile Choreographer choreographer;

    static {
        Object objA;
        try {
            objA = new vj1(b(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
    }

    public static final void a(f40 f40Var) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            choreographer2 = Choreographer.getInstance();
            xv1.c(choreographer2);
            choreographer = choreographer2;
        }
        choreographer2.postFrameCallback(new wj1(f40Var));
    }

    public static final Handler b(Looper looper) throws IllegalAccessException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 28) {
            Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            xv1.d(objInvoke, "null cannot be cast to non-null type android.os.Handler");
            return (Handler) objInvoke;
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }

    public static final Object c(a6 a6Var) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 != null) {
            f40 f40Var = new f40(1, bv2.d(a6Var));
            f40Var.u();
            choreographer2.postFrameCallback(new wj1(f40Var));
            Object objT = f40Var.t();
            tk0 tk0Var = tk0.R;
            return objT;
        }
        f40 f40Var2 = new f40(1, bv2.d(a6Var));
        f40Var2.u();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            a(f40Var2);
        } else {
            yr0 yr0Var = jw0.a;
            r72.a.T(f40Var2.V, new s4(f40Var2, 12));
        }
        Object objT2 = f40Var2.t();
        tk0 tk0Var2 = tk0.R;
        return objT2;
    }
}
