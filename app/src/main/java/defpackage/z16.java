package defpackage;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import java.lang.ref.WeakReference;
import java.util.List;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class z16 {
    public static boolean g(zc zcVar) {
        Object objA;
        Object objA2;
        WeakReference weakReference = PlayerActivity.h9;
        Object obj = null;
        PlayerActivity playerActivity = weakReference != null ? (PlayerActivity) weakReference.get() : null;
        if (playerActivity == null || playerActivity.isDestroyed() || playerActivity.isFinishing() || !playerActivity.isInPictureInPictureMode()) {
            return false;
        }
        try {
            Intent intentPutExtra = new Intent(playerActivity.getIntent()).setClass(zcVar, PlayerActivity.class).putExtra("extra_restore_pip", true);
            xv1.e(intentPutExtra, "putExtra(...)");
            intentPutExtra.setFlags(805306368);
            zcVar.startActivity(intentPutExtra);
            return true;
        } catch (Throwable th) {
            Throwable thA = em3.a(o56.a(th));
            if (thA != null) {
                thA.toString();
            }
            Object systemService = zcVar.getSystemService("activity");
            xv1.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            try {
                List<ActivityManager.AppTask> appTasks = ((ActivityManager) systemService).getAppTasks();
                xv1.e(appTasks, "getAppTasks(...)");
                for (Object obj2 : appTasks) {
                    try {
                        ComponentName componentName = ((ActivityManager.AppTask) obj2).getTaskInfo().topActivity;
                        objA2 = componentName != null ? componentName.getClassName() : null;
                    } catch (Throwable th2) {
                        objA2 = o56.a(th2);
                    }
                    if (objA2 instanceof dm3) {
                        objA2 = null;
                    }
                    if (xv1.a(objA2, PlayerActivity.class.getName())) {
                        obj = obj2;
                        break;
                    }
                }
                ActivityManager.AppTask appTask = (ActivityManager.AppTask) obj;
                if (appTask == null) {
                    return false;
                }
                appTask.moveToFront();
                objA = Boolean.TRUE;
            } catch (Throwable th3) {
                objA = o56.a(th3);
            }
            Object obj3 = Boolean.FALSE;
            if (objA instanceof dm3) {
                objA = obj3;
            }
            return ((Boolean) objA).booleanValue();
        }
    }

    public boolean a() {
        return false;
    }

    public abstract boolean b();

    public abstract void c(boolean z);

    public abstract int d();

    public abstract Context e();

    public boolean f() {
        return false;
    }

    public abstract void h();

    public abstract boolean j(int i, KeyEvent keyEvent);

    public boolean k(KeyEvent keyEvent) {
        return false;
    }

    public boolean l() {
        return false;
    }

    public abstract void m(boolean z);

    public abstract void n(boolean z);

    public abstract void o();

    public abstract void p(boolean z);

    public abstract void q(CharSequence charSequence);

    public o4 r(v06 v06Var) {
        return null;
    }

    public void i() {
    }
}
