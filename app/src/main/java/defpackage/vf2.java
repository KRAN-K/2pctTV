package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vf2 {
    public static qf2 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("MediaRouter", 3);
    }

    public vf2(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("The media router service must only be accessed on the application's main thread.");
        }
    }

    public static qf2 c() {
        qf2 qf2Var = c;
        if (qf2Var == null) {
            return null;
        }
        Context context = qf2Var.a;
        if (!qf2Var.b) {
            qf2Var.b = true;
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                int i2 = sj2.b;
                Intent intent = new Intent(context, (Class<?>) sj2.class);
                intent.setPackage(context.getPackageName());
                qf2Var.e = context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0;
            } else {
                qf2Var.e = false;
            }
            if (qf2Var.e) {
                qf2Var.f = new wd2(context, new b11(qf2Var, 16));
            } else {
                qf2Var.f = null;
            }
            qf2Var.c = new x74(context, qf2Var);
            qf2Var.p = new wf2(new s4(qf2Var, 20));
            qf2Var.a(qf2Var.c, true);
            wd2 wd2Var = qf2Var.f;
            if (wd2Var != null) {
                qf2Var.a(wd2Var, true);
            }
            pr0 pr0Var = new pr0(context, qf2Var);
            qf2Var.d = pr0Var;
            td tdVar = (td) pr0Var.g;
            Context context2 = (Context) pr0Var.b;
            Handler handler = (Handler) pr0Var.d;
            if (!pr0Var.a) {
                pr0Var.a = true;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                intentFilter.addDataScheme("package");
                if (i < 33) {
                    context2.registerReceiver(tdVar, intentFilter, null, handler);
                } else {
                    zi3.a(context2, tdVar, intentFilter, handler, 4);
                }
                handler.post((s4) pr0Var.h);
            }
        }
        return c;
    }

    public static vf2 d(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        b();
        if (c == null) {
            c = new qf2(context.getApplicationContext());
        }
        ArrayList arrayList = c.g;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                vf2 vf2Var = new vf2(context);
                arrayList.add(new WeakReference(vf2Var));
                return vf2Var;
            }
            vf2 vf2Var2 = (vf2) ((WeakReference) arrayList.get(size)).get();
            if (vf2Var2 == null) {
                arrayList.remove(size);
            } else if (vf2Var2.a == context) {
                return vf2Var2;
            }
        }
    }

    public static MediaSessionCompat$Token e() {
        qf2 qf2Var = c;
        if (qf2Var == null) {
            return null;
        }
        l65 l65Var = qf2Var.D;
        if (l65Var != null) {
            ah2 ah2Var = (ah2) l65Var.S;
            if (ah2Var != null) {
                return ((pg2) ah2Var.R).c;
            }
            return null;
        }
        ah2 ah2Var2 = qf2Var.E;
        if (ah2Var2 != null) {
            return ((pg2) ah2Var2.R).c;
        }
        return null;
    }

    public static List f() {
        b();
        qf2 qf2VarC = c();
        return qf2VarC == null ? Collections.EMPTY_LIST : qf2VarC.h;
    }

    public static tf2 g() {
        b();
        return c().e();
    }

    public static boolean h() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        bg2 bg2Var = c().q;
        return bg2Var == null || (bundle = bg2Var.d) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    public static void j(tf2 tf2Var) {
        if (tf2Var == null) {
            throw new IllegalArgumentException("route must not be null");
        }
        b();
        c().j(tf2Var, 3);
    }

    public static void k(int i) {
        if (i < 0 || i > 3) {
            throw new IllegalArgumentException("Unsupported reason to unselect route");
        }
        b();
        qf2 qf2VarC = c();
        tf2 tf2VarC = qf2VarC.c();
        if (qf2VarC.e() != tf2VarC) {
            qf2VarC.j(tf2VarC, i);
        }
    }

    public final void a(jf2 jf2Var, kf2 kf2Var, int i) {
        lf2 lf2Var;
        boolean z;
        jf2 jf2Var2;
        if (jf2Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (kf2Var == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((lf2) arrayList.get(i3)).b == kf2Var) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 < 0) {
            lf2Var = new lf2(this, kf2Var);
            arrayList.add(lf2Var);
        } else {
            lf2Var = (lf2) arrayList.get(i3);
        }
        boolean z2 = true;
        if (i != lf2Var.d) {
            lf2Var.d = i;
            z = true;
        } else {
            z = false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        lf2Var.e = jElapsedRealtime;
        jf2 jf2Var3 = lf2Var.c;
        jf2Var3.a();
        jf2Var.a();
        if (jf2Var3.b.containsAll(jf2Var.b)) {
            z2 = z;
        } else {
            jf2 jf2Var4 = lf2Var.c;
            if (jf2Var4 == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            jf2Var4.a();
            ArrayList<String> arrayList2 = !jf2Var4.b.isEmpty() ? new ArrayList<>(jf2Var4.b) : null;
            ArrayList arrayListC = jf2Var.c();
            if (!arrayListC.isEmpty()) {
                int size2 = arrayListC.size();
                while (i2 < size2) {
                    Object obj = arrayListC.get(i2);
                    i2++;
                    String str = (String) obj;
                    if (str == null) {
                        throw new IllegalArgumentException("category must not be null");
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    if (!arrayList2.contains(str)) {
                        arrayList2.add(str);
                    }
                }
            }
            if (arrayList2 == null) {
                jf2Var2 = jf2.c;
            } else {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList2);
                jf2Var2 = new jf2(bundle, arrayList2);
            }
            lf2Var.c = jf2Var2;
        }
        if (z2) {
            c().l();
        }
    }

    public final void i(kf2 kf2Var) {
        if (kf2Var == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (((lf2) arrayList.get(i)).b == kf2Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            arrayList.remove(i);
            c().l();
        }
    }
}
