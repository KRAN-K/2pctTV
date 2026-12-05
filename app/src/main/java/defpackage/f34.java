package defpackage;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;
import com.google.android.gms.common.api.Status;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class f34 implements g34, uu2, n4, xj2, im2, ov4, t35, qr, lj3, rj0, cf5, x95, mu2 {
    public final /* synthetic */ int R;
    public Object S;

    public /* synthetic */ f34(int i) {
        this.R = i;
    }

    public static void e(qe1 qe1Var) {
        qe1Var.n("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        qe1Var.n("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        qe1Var.n("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        qe1Var.n("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        qe1Var.n("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        qe1Var.n("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        qe1Var.n("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        qe1Var.n("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        qe1Var.n("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        qe1Var.n("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        qe1Var.n("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        qe1Var.n("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        qe1Var.n("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        qe1Var.n("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        qe1Var.n("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
    }

    public static ka f(qe1 qe1Var) {
        HashMap map = new HashMap(2);
        map.put("work_spec_id", new p84(1, 1, "work_spec_id", "TEXT", null, true));
        map.put("prerequisite_id", new p84(2, 1, "prerequisite_id", "TEXT", null, true));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new q84("WorkSpec", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(TranslateLanguage.INDONESIAN), "CASCADE"));
        hashSet.add(new q84("WorkSpec", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList(TranslateLanguage.INDONESIAN), "CASCADE"));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new s84("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        hashSet2.add(new s84("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
        t84 t84Var = new t84("Dependency", map, hashSet, hashSet2);
        t84 t84VarA = t84.a(qe1Var, "Dependency");
        if (!t84Var.equals(t84VarA)) {
            return new ka(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + t84Var + "\n Found:\n" + t84VarA);
        }
        HashMap map2 = new HashMap(30);
        map2.put(TranslateLanguage.INDONESIAN, new p84(1, 1, TranslateLanguage.INDONESIAN, "TEXT", null, true));
        map2.put("state", new p84(0, 1, "state", "INTEGER", null, true));
        map2.put("worker_class_name", new p84(0, 1, "worker_class_name", "TEXT", null, true));
        map2.put("input_merger_class_name", new p84(0, 1, "input_merger_class_name", "TEXT", null, true));
        map2.put("input", new p84(0, 1, "input", "BLOB", null, true));
        map2.put("output", new p84(0, 1, "output", "BLOB", null, true));
        map2.put("initial_delay", new p84(0, 1, "initial_delay", "INTEGER", null, true));
        map2.put("interval_duration", new p84(0, 1, "interval_duration", "INTEGER", null, true));
        map2.put("flex_duration", new p84(0, 1, "flex_duration", "INTEGER", null, true));
        map2.put("run_attempt_count", new p84(0, 1, "run_attempt_count", "INTEGER", null, true));
        map2.put("backoff_policy", new p84(0, 1, "backoff_policy", "INTEGER", null, true));
        map2.put("backoff_delay_duration", new p84(0, 1, "backoff_delay_duration", "INTEGER", null, true));
        map2.put("last_enqueue_time", new p84(0, 1, "last_enqueue_time", "INTEGER", "-1", true));
        map2.put("minimum_retention_duration", new p84(0, 1, "minimum_retention_duration", "INTEGER", null, true));
        map2.put("schedule_requested_at", new p84(0, 1, "schedule_requested_at", "INTEGER", null, true));
        map2.put("run_in_foreground", new p84(0, 1, "run_in_foreground", "INTEGER", null, true));
        map2.put("out_of_quota_policy", new p84(0, 1, "out_of_quota_policy", "INTEGER", null, true));
        map2.put("period_count", new p84(0, 1, "period_count", "INTEGER", "0", true));
        map2.put("generation", new p84(0, 1, "generation", "INTEGER", "0", true));
        map2.put("next_schedule_time_override", new p84(0, 1, "next_schedule_time_override", "INTEGER", "9223372036854775807", true));
        map2.put("next_schedule_time_override_generation", new p84(0, 1, "next_schedule_time_override_generation", "INTEGER", "0", true));
        map2.put("stop_reason", new p84(0, 1, "stop_reason", "INTEGER", "-256", true));
        map2.put("required_network_type", new p84(0, 1, "required_network_type", "INTEGER", null, true));
        map2.put("requires_charging", new p84(0, 1, "requires_charging", "INTEGER", null, true));
        map2.put("requires_device_idle", new p84(0, 1, "requires_device_idle", "INTEGER", null, true));
        map2.put("requires_battery_not_low", new p84(0, 1, "requires_battery_not_low", "INTEGER", null, true));
        map2.put("requires_storage_not_low", new p84(0, 1, "requires_storage_not_low", "INTEGER", null, true));
        map2.put("trigger_content_update_delay", new p84(0, 1, "trigger_content_update_delay", "INTEGER", null, true));
        map2.put("trigger_max_content_delay", new p84(0, 1, "trigger_max_content_delay", "INTEGER", null, true));
        map2.put("content_uri_triggers", new p84(0, 1, "content_uri_triggers", "BLOB", null, true));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new s84("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
        hashSet4.add(new s84("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
        t84 t84Var2 = new t84("WorkSpec", map2, hashSet3, hashSet4);
        t84 t84VarA2 = t84.a(qe1Var, "WorkSpec");
        if (!t84Var2.equals(t84VarA2)) {
            return new ka(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + t84Var2 + "\n Found:\n" + t84VarA2);
        }
        HashMap map3 = new HashMap(2);
        map3.put("tag", new p84(1, 1, "tag", "TEXT", null, true));
        map3.put("work_spec_id", new p84(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new q84("WorkSpec", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(TranslateLanguage.INDONESIAN), "CASCADE"));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new s84("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        t84 t84Var3 = new t84("WorkTag", map3, hashSet5, hashSet6);
        t84 t84VarA3 = t84.a(qe1Var, "WorkTag");
        if (!t84Var3.equals(t84VarA3)) {
            return new ka(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + t84Var3 + "\n Found:\n" + t84VarA3);
        }
        HashMap map4 = new HashMap(3);
        map4.put("work_spec_id", new p84(1, 1, "work_spec_id", "TEXT", null, true));
        map4.put("generation", new p84(2, 1, "generation", "INTEGER", "0", true));
        map4.put("system_id", new p84(0, 1, "system_id", "INTEGER", null, true));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new q84("WorkSpec", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(TranslateLanguage.INDONESIAN), "CASCADE"));
        t84 t84Var4 = new t84("SystemIdInfo", map4, hashSet7, new HashSet(0));
        t84 t84VarA4 = t84.a(qe1Var, "SystemIdInfo");
        if (!t84Var4.equals(t84VarA4)) {
            return new ka(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + t84Var4 + "\n Found:\n" + t84VarA4);
        }
        HashMap map5 = new HashMap(2);
        map5.put("name", new p84(1, 1, "name", "TEXT", null, true));
        map5.put("work_spec_id", new p84(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new q84("WorkSpec", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(TranslateLanguage.INDONESIAN), "CASCADE"));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new s84("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        t84 t84Var5 = new t84("WorkName", map5, hashSet8, hashSet9);
        t84 t84VarA5 = t84.a(qe1Var, "WorkName");
        if (!t84Var5.equals(t84VarA5)) {
            return new ka(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + t84Var5 + "\n Found:\n" + t84VarA5);
        }
        HashMap map6 = new HashMap(2);
        map6.put("work_spec_id", new p84(1, 1, "work_spec_id", "TEXT", null, true));
        map6.put("progress", new p84(0, 1, "progress", "BLOB", null, true));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new q84("WorkSpec", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(TranslateLanguage.INDONESIAN), "CASCADE"));
        t84 t84Var6 = new t84("WorkProgress", map6, hashSet10, new HashSet(0));
        t84 t84VarA6 = t84.a(qe1Var, "WorkProgress");
        if (!t84Var6.equals(t84VarA6)) {
            return new ka(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + t84Var6 + "\n Found:\n" + t84VarA6);
        }
        HashMap map7 = new HashMap(2);
        map7.put("key", new p84(1, 1, "key", "TEXT", null, true));
        map7.put("long_value", new p84(0, 1, "long_value", "INTEGER", null, false));
        t84 t84Var7 = new t84("Preference", map7, new HashSet(0), new HashSet(0));
        t84 t84VarA7 = t84.a(qe1Var, "Preference");
        if (t84Var7.equals(t84VarA7)) {
            return new ka(true, (String) null);
        }
        return new ka(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + t84Var7 + "\n Found:\n" + t84VarA7);
    }

    @Override // defpackage.xj2
    public void K(zj2 zj2Var) {
        ji4 ji4Var = (ji4) this.S;
        Window.Callback callback = ji4Var.b;
        if (ji4Var.a.a.p()) {
            callback.onPanelClosed(108, zj2Var);
        } else if (callback.onPreparePanel(0, null, zj2Var)) {
            callback.onMenuOpened(108, zj2Var);
        }
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return new pv4(this);
    }

    @Override // defpackage.cf5
    public void a(String str, long j, long j2, long j3) {
        lh5 lh5Var = (lh5) this.S;
        try {
            lh5Var.l(new ah5(new Status(2103, null, null, null), 1));
        } catch (IllegalStateException e) {
            a72 a72Var = sj3.k;
            Log.e(a72Var.a, a72Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = lh5Var.n.i.iterator();
        while (it.hasNext()) {
            ((rj3) it.next()).g(str, j, 2103, j2, j3);
        }
    }

    @Override // defpackage.lj3
    public void accept(Object obj, Object obj2) {
        q95 q95Var = new q95(1, (i94) obj2);
        f95 f95Var = (f95) ((t95) obj).getService();
        rc rcVar = (rc) this.S;
        f95Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(f95Var.g);
        int i = p85.a;
        parcelObtain.writeStrongBinder(q95Var);
        p85.c(parcelObtain, rcVar);
        parcelObtain.writeStrongBinder(null);
        f95Var.m0(2, parcelObtain);
    }

    @Override // defpackage.t35
    public String[] b() {
        return ((WebViewProviderFactoryBoundaryInterface) this.S).getSupportedFeatures();
    }

    @Override // defpackage.ov4
    public qm0 c(Uri uri) {
        return new fh((ContentResolver) this.S, uri, 1);
    }

    @Override // defpackage.t35
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) kv.b(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.S).createWebView(webView));
    }

    @Override // defpackage.x95
    public void d(Bitmap bitmap) {
        a72 a72Var = nh6.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int i = (int) (((9.0f * f) / 16.0f) + 0.5f);
            float f2 = (i - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f2, f, height + f2);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, i, config);
            new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = bitmapCreateBitmap;
        }
        ((nh6) this.S).e(bitmap2, 0);
    }

    @Override // defpackage.t35
    public ProxyControllerBoundaryInterface getProxyController() {
        return (ProxyControllerBoundaryInterface) kv.b(ProxyControllerBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.S).getProxyController());
    }

    @Override // defpackage.t35
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) kv.b(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.S).getStatics());
    }

    @Override // defpackage.cf5
    public void h(String str, long j, int i, Object obj, long j2, long j3) {
        int i2;
        lh5 lh5Var = (lh5) this.S;
        try {
            i2 = i;
            try {
                Status status = new Status(i2, null, null, null);
                Object obj2 = true == (obj instanceof re5) ? obj : null;
                if (obj2 != null) {
                }
                if (obj2 != null) {
                }
                lh5Var.l(new ah5(status, 2));
            } catch (IllegalStateException e) {
                e = e;
                a72 a72Var = sj3.k;
                Log.e(a72Var.a, a72Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        Iterator it = lh5Var.n.i.iterator();
        while (it.hasNext()) {
            ((rj3) it.next()).g(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // defpackage.xj2
    public boolean j(zj2 zj2Var, MenuItem menuItem) {
        return false;
    }

    @Override // defpackage.mu2
    public void onComplete(g94 g94Var) {
        y50.g((y50) ((gh5) this.S).g, "launchApplication", g94Var);
    }

    @Override // defpackage.qr
    public void onConnectionFailed(yg0 yg0Var) {
        ((nu2) this.S).onConnectionFailed(yg0Var);
    }

    @Override // defpackage.uu2
    public void onSuccess(Object obj) {
        switch (this.R) {
            case 1:
                ((gb3) this.S).invoke(obj);
                break;
            default:
                ((l50) this.S).getClass();
                mh5.d("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
                break;
        }
    }

    @Override // defpackage.rj0
    public /* bridge */ /* synthetic */ Object then(g94 g94Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((Collection) this.S);
        return q86.e(arrayList);
    }

    public /* synthetic */ f34(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    public /* synthetic */ f34(n95 n95Var, rc rcVar) {
        this.R = 10;
        this.S = rcVar;
    }

    public f34(ViewGroup viewGroup) {
        this.R = 6;
        this.S = viewGroup.getOverlay();
    }

    public f34() {
        this.R = 0;
        this.S = new gl0(3);
    }

    public f34(fw4 fw4Var) {
        this.R = 2;
        this.S = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), fw4Var);
    }
}
