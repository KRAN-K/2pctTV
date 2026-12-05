package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.bumptech.glide.a;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pk3 implements Handler.Callback {
    public static final gl0 W = new gl0(26);
    public volatile nk3 R;
    public final HashMap S = new HashMap();
    public final HashMap T = new HashMap();
    public final Handler U;
    public final gl0 V;

    public pk3() {
        new Bundle();
        this.V = W;
        this.U = new Handler(Looper.getMainLooper(), this);
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static boolean e(Context context) {
        Activity activityA = a(context);
        return activityA == null || !activityA.isFinishing();
    }

    public final nk3 b(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        char[] cArr = jw4.a;
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof zc) {
                zc zcVar = (zc) context;
                if (!(Looper.myLooper() == Looper.getMainLooper())) {
                    return b(zcVar.getApplicationContext());
                }
                if (zcVar.isDestroyed()) {
                    throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
                }
                w44 w44VarD = d(zcVar.n(), null, e(zcVar));
                nk3 nk3Var = w44VarD.P0;
                if (nk3Var != null) {
                    return nk3Var;
                }
                a aVarB = a.b(zcVar);
                gl0 gl0Var = this.V;
                b5 b5Var = w44VarD.L0;
                ze1 ze1Var = w44VarD.M0;
                gl0Var.getClass();
                nk3 nk3Var2 = new nk3(aVarB, b5Var, ze1Var, zcVar);
                w44VarD.P0 = nk3Var2;
                return nk3Var2;
            }
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (!(Looper.myLooper() == Looper.getMainLooper())) {
                    return b(activity.getApplicationContext());
                }
                if (activity.isDestroyed()) {
                    throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
                }
                ok3 ok3VarC = c(activity.getFragmentManager(), e(activity));
                nk3 nk3Var3 = ok3VarC.U;
                if (nk3Var3 != null) {
                    return nk3Var3;
                }
                a aVarB2 = a.b(activity);
                gl0 gl0Var2 = this.V;
                b5 b5Var2 = ok3VarC.R;
                b11 b11Var = ok3VarC.S;
                gl0Var2.getClass();
                nk3 nk3Var4 = new nk3(aVarB2, b5Var2, b11Var, activity);
                ok3VarC.U = nk3Var4;
                return nk3Var4;
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return b(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.R == null) {
            synchronized (this) {
                try {
                    if (this.R == null) {
                        a aVarB3 = a.b(context.getApplicationContext());
                        gl0 gl0Var3 = this.V;
                        mv5 mv5Var = new mv5(17);
                        gl0 gl0Var4 = new gl0(6);
                        Context applicationContext = context.getApplicationContext();
                        gl0Var3.getClass();
                        this.R = new nk3(aVarB3, mv5Var, gl0Var4, applicationContext);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.R;
    }

    public final ok3 c(FragmentManager fragmentManager, boolean z) {
        ok3 ok3Var = (ok3) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (ok3Var != null) {
            return ok3Var;
        }
        HashMap map = this.S;
        ok3 ok3Var2 = (ok3) map.get(fragmentManager);
        if (ok3Var2 == null) {
            ok3Var2 = new ok3();
            if (z) {
                ok3Var2.R.b();
            }
            map.put(fragmentManager, ok3Var2);
            fragmentManager.beginTransaction().add(ok3Var2, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.U.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return ok3Var2;
    }

    public final w44 d(ud1 ud1Var, ed1 ed1Var, boolean z) {
        w44 w44Var = (w44) ud1Var.B("com.bumptech.glide.manager");
        if (w44Var != null) {
            return w44Var;
        }
        HashMap map = this.T;
        w44 w44Var2 = (w44) map.get(ud1Var);
        if (w44Var2 == null) {
            w44Var2 = new w44();
            w44Var2.Q0 = ed1Var;
            if (ed1Var != null && ed1Var.h() != null) {
                ed1 ed1Var2 = ed1Var;
                while (true) {
                    ed1 ed1Var3 = ed1Var2.l0;
                    if (ed1Var3 == null) {
                        break;
                    }
                    ed1Var2 = ed1Var3;
                }
                ud1 ud1Var2 = ed1Var2.i0;
                if (ud1Var2 != null) {
                    w44Var2.J(ed1Var.h(), ud1Var2);
                }
            }
            if (z) {
                w44Var2.L0.b();
            }
            map.put(ud1Var, w44Var2);
            ln lnVar = new ln(ud1Var);
            lnVar.e(0, w44Var2, "com.bumptech.glide.manager", 1);
            lnVar.d(true);
            this.U.obtainMessage(2, ud1Var).sendToTarget();
        }
        return w44Var2;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Object obj;
        Object objRemove;
        Object obj2;
        Object obj3;
        int i = message.what;
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                obj3 = null;
                z = false;
                obj2 = null;
            } else {
                obj = (ud1) message.obj;
                objRemove = this.T.remove(obj);
            }
            if (z && obj3 == null && Log.isLoggable("RMRetriever", 5)) {
                Objects.toString(obj2);
            }
            return z;
        }
        obj = (FragmentManager) message.obj;
        objRemove = this.S.remove(obj);
        Object obj4 = objRemove;
        obj2 = obj;
        obj3 = obj4;
        if (z) {
            Objects.toString(obj2);
        }
        return z;
    }
}
