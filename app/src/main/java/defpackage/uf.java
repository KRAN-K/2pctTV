package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uf implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ ClipBoxApplication S;

    public /* synthetic */ uf(ClipBoxApplication clipBoxApplication, int i) {
        this.R = i;
        this.S = clipBoxApplication;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objA;
        Activity activity;
        switch (this.R) {
            case 0:
                try {
                    wf.a(this.S);
                } catch (Throwable th) {
                    o56.a(th);
                    return;
                }
                break;
            case 1:
                ClipBoxApplication clipBoxApplication = this.S;
                ClipBoxApplication clipBoxApplication2 = ClipBoxApplication.Z;
                try {
                    nj3 nj3VarD = mj3.d(clipBoxApplication);
                    String str = nj3VarD.Q;
                    if (nj3VarD.K && !c24.J(str) && !j93.a.A(clipBoxApplication)) {
                        c8.a.b();
                        c8.d(str);
                        break;
                    }
                } catch (Throwable th2) {
                    o56.a(th2);
                    return;
                }
                break;
            case 2:
                ClipBoxApplication clipBoxApplication3 = this.S;
                ClipBoxApplication clipBoxApplication4 = ClipBoxApplication.Z;
                me4 me4Var = me4.a;
                try {
                    me4.a0();
                } catch (Throwable th3) {
                    o56.a(th3);
                }
                Set set = q40.a;
                SystemClock.elapsedRealtime();
                try {
                    Context applicationContext = clipBoxApplication3.getApplicationContext();
                    xv1.e(applicationContext, "getApplicationContext(...)");
                    objA = q40.a(applicationContext);
                } catch (Throwable th4) {
                    objA = o56.a(th4);
                }
                Object obj = j21.R;
                if (objA instanceof dm3) {
                    objA = obj;
                }
                List list = (List) objA;
                q40.e = list;
                SystemClock.elapsedRealtime();
                list.size();
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((o40) it.next()).c.R) {
                            clipBoxApplication3.R.post(new uf(clipBoxApplication3, 3));
                            break;
                        }
                    }
                    break;
                }
                break;
            default:
                ClipBoxApplication clipBoxApplication5 = this.S;
                ClipBoxApplication clipBoxApplication6 = ClipBoxApplication.Z;
                WeakReference weakReference = clipBoxApplication5.Y;
                if (weakReference != null && (activity = (Activity) weakReference.get()) != null) {
                    if (activity.isFinishing()) {
                        activity = null;
                    }
                    if (activity != null) {
                        clipBoxApplication5.a(activity);
                    }
                    break;
                }
                break;
        }
    }
}
