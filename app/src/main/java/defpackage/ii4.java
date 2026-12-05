package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.view.Window;
import androidx.work.Worker;
import dalvik.system.DexClassLoader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeoutException;
import org.clipbox.player.tv.TvHomeActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ii4 implements Runnable {
    public final /* synthetic */ int R;
    public final Object S;

    public /* synthetic */ ii4(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x0354  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue;
        CountDownLatch countDownLatch;
        boolean z = false;
        switch (this.R) {
            case 0:
                ji4 ji4Var = (ji4) this.S;
                Window.Callback callback = ji4Var.b;
                Menu menuS = ji4Var.s();
                zj2 zj2Var = menuS instanceof zj2 ? (zj2) menuS : null;
                if (zj2Var != null) {
                    zj2Var.w();
                }
                try {
                    menuS.clear();
                    if (!callback.onCreatePanelMenu(0, menuS) || !callback.onPreparePanel(0, null, menuS)) {
                        menuS.clear();
                    }
                    if (zj2Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (zj2Var != null) {
                        zj2Var.v();
                    }
                }
                break;
            case 1:
                TvHomeActivity tvHomeActivity = (TvHomeActivity) this.S;
                if (tvHomeActivity.isFinishing() || tvHomeActivity.isDestroyed()) {
                    return;
                }
                j93 j93Var = j93.a;
                if (j93.v(tvHomeActivity).getBoolean("tv_hero_rotate", false)) {
                    tvHomeActivity.H(1);
                } else {
                    View view = tvHomeActivity.H0;
                    if (view != null && view.isShown() && view.getHeight() > 0) {
                        Rect rect = new Rect();
                        if (view.getGlobalVisibleRect(rect) && rect.height() * 2 >= view.getHeight()) {
                            tvHomeActivity.H(1);
                        }
                    }
                }
                tvHomeActivity.L0.postDelayed(this, 15000L);
                return;
            case 2:
                ((e05) this.S).p(0);
                return;
            case 3:
                Worker worker = (Worker) this.S;
                try {
                    worker.V.i(worker.f());
                    return;
                } catch (Throwable th) {
                    worker.V.j(th);
                    return;
                }
            case 4:
                ((k85) this.S).f();
                return;
            case 5:
                hc hcVar = ((k85) ((j85) this.S).S).f;
                hcVar.disconnect(hcVar.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 6:
                ((z85) this.S).l.c(new yg0(4));
                return;
            case 7:
                throw null;
            case 8:
                jf5 jf5Var = (jf5) this.S;
                synchronized (jf5.i) {
                    try {
                        if (jf5Var.d()) {
                            jf5Var.f(15);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 9:
                ((bh5) this.S).c();
                return;
            case 10:
                if (((yj5) this.S).b != null) {
                    return;
                }
                synchronized (yj5.c) {
                    if (((yj5) this.S).b != null) {
                        return;
                    }
                    try {
                        zBooleanValue = ((Boolean) at5.e.p()).booleanValue();
                        break;
                    } catch (IllegalStateException unused) {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        try {
                            yj5.d = ka.j(((yj5) this.S).a.a);
                            break;
                        } catch (Throwable unused2) {
                        }
                    }
                    z = zBooleanValue;
                    ((yj5) this.S).b = Boolean.valueOf(z);
                    yj5.c.open();
                    return;
                }
            case 11:
                List list = ((il5) this.S).e;
                if (list == null) {
                    throw null;
                }
                list.isEmpty();
                throw null;
            case 12:
                ((nn5) this.S).c();
                return;
            case 13:
                dq5 dq5Var = (dq5) this.S;
                try {
                    try {
                        sm5 sm5Var = dq5Var.a;
                        DexClassLoader dexClassLoader = sm5Var.c;
                        byte[] bArr = sm5Var.e;
                        String str = dq5Var.b;
                        sm5Var.d.getClass();
                        Class<?> clsLoadClass = dexClassLoader.loadClass(new String(df6.A(bArr, str), "UTF-8"));
                        if (clsLoadClass == null) {
                            countDownLatch = dq5Var.f;
                        } else {
                            sm5 sm5Var2 = dq5Var.a;
                            byte[] bArr2 = sm5Var2.e;
                            String str2 = dq5Var.c;
                            sm5Var2.d.getClass();
                            dq5Var.d = clsLoadClass.getMethod(new String(df6.A(bArr2, str2), "UTF-8"), dq5Var.e);
                            countDownLatch = dq5Var.d == null ? dq5Var.f : dq5Var.f;
                        }
                    } catch (dl5 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException unused3) {
                    }
                } catch (NullPointerException unused4) {
                    countDownLatch = dq5Var.f;
                } catch (Throwable th3) {
                    dq5Var.f.countDown();
                    throw th3;
                }
                countDownLatch.countDown();
                return;
            case 14:
                synchronized (((zt5) this.S).T) {
                    ((iu2) ((zt5) this.S).U).b();
                    break;
                }
                return;
            case 15:
                jz5 jz5Var = (jz5) this.S;
                w06 w06Var = jz5Var.g;
                if (w06Var != null) {
                    jz5Var.a.a((p46) jz5Var.c.b(w06Var).a(), 223);
                }
                jz5Var.e();
                return;
            case 16:
                Context context = (Context) ((v06) this.S).S;
                long j = v06.B(context).getLong("app_set_id_last_used_time", -1L);
                long j2 = j != -1 ? j + 33696000000L : -1L;
                if (j2 == -1 || System.currentTimeMillis() <= j2) {
                    return;
                }
                if (!v06.B(context).edit().remove("app_set_id").commit()) {
                    String strValueOf = String.valueOf(context.getPackageName());
                    Log.e("AppSet", strValueOf.length() != 0 ? "Failed to clear app set ID generated for App ".concat(strValueOf) : new String("Failed to clear app set ID generated for App "));
                }
                if (context.getSharedPreferences("app_set_id_storage", 0).edit().remove("app_set_id_last_used_time").commit()) {
                    return;
                }
                String strValueOf2 = String.valueOf(context.getPackageName());
                Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to clear app set ID last used time for App ".concat(strValueOf2) : new String("Failed to clear app set ID last used time for App "));
                return;
            case 17:
                u56 u56Var = (u56) this.S;
                HashSet hashSet = u56Var.f;
                SharedPreferences sharedPreferences = u56Var.b;
                HashSet hashSet2 = u56Var.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j3 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j4 = u56Var.h;
                if (j4 == 0 || jCurrentTimeMillis - j4 >= j3) {
                    u56.i.a("Upload the feature usage report.", new Object[0]);
                    u36 u36VarL = w36.l();
                    String str3 = u56.j;
                    u36VarL.c();
                    w36.n((w36) u36VarL.S, str3);
                    String str4 = u56Var.c;
                    u36VarL.c();
                    w36.m((w36) u36VarL.S, str4);
                    w36 w36Var = (w36) u36VarL.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    h36 h36VarL = j36.l();
                    h36VarL.c();
                    j36.n((j36) h36VarL.S, arrayList);
                    h36VarL.c();
                    j36.m((j36) h36VarL.S, w36Var);
                    j36 j36Var = (j36) h36VarL.a();
                    n46 n46VarM = p46.m();
                    n46VarM.c();
                    p46.s((p46) n46VarM.S, j36Var);
                    u56Var.a.a((p46) n46VarM.a(), 243);
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String string = Integer.toString(((t26) it.next()).R);
                            String strZ = t00.z("feature_usage_timestamp_reported_feature_", string);
                            if (!sharedPreferences.contains(strZ)) {
                                strZ = t00.z("feature_usage_timestamp_detected_feature_", string);
                            }
                            String strZ2 = t00.z("feature_usage_timestamp_reported_feature_", string);
                            if (!TextUtils.equals(strZ, strZ2)) {
                                long j5 = sharedPreferences.getLong(strZ, 0L);
                                editorEdit.remove(strZ);
                                if (j5 != 0) {
                                    editorEdit.putLong(strZ2, j5);
                                }
                            }
                        }
                    }
                    u56Var.h = jCurrentTimeMillis;
                    editorEdit.putLong("feature_usage_last_report_time", jCurrentTimeMillis).apply();
                    return;
                }
                return;
            case 18:
                ((nh6) this.S).g(false);
                return;
            default:
                ((i94) this.S).c(new TimeoutException());
                return;
        }
    }

    public ii4(f85 f85Var, jf4 jf4Var) {
        this.R = 7;
        this.S = jf4Var;
    }
}
