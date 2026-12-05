package defpackage;

import android.os.SystemClock;
import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionUriBuilder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class u00 {
    public final long a;
    public long b;
    public final Object c;

    public u00(long j) {
        this.c = new LinkedHashMap(100, 0.75f, true);
        this.a = j;
    }

    public synchronized Object a(Object obj) {
        return ((LinkedHashMap) this.c).get(obj);
    }

    public int b() {
        if (!((w00) this.c).c()) {
            return 700;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.b == -1) {
            this.b = jUptimeMillis;
        }
        long j = jUptimeMillis - this.b;
        if (j <= 120000) {
            return 1000;
        }
        return j <= 300000 ? 2000 : 4000;
    }

    public int c() {
        boolean zC = ((w00) this.c).c();
        long j = this.a;
        if (!zC) {
            return j > 0 ? Math.min((int) j, ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS) : ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS;
        }
        if (j > 0) {
            return Math.min((int) j, 1800000);
        }
        return 1800000;
    }

    public int d(Object obj) {
        return 1;
    }

    public synchronized Object f(Object obj, Object obj2) {
        long jD = d(obj2);
        if (jD >= this.a) {
            e(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.b += jD;
        }
        Object objPut = ((LinkedHashMap) this.c).put(obj, obj2);
        if (objPut != null) {
            this.b -= (long) d(objPut);
            if (!objPut.equals(obj2)) {
                e(obj, objPut);
            }
        }
        g(this.a);
        return objPut;
    }

    public synchronized void g(long j) {
        while (this.b > j) {
            Iterator it = ((LinkedHashMap) this.c).entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            Object value = entry.getValue();
            this.b -= (long) d(value);
            Object key = entry.getKey();
            it.remove();
            e(key, value);
        }
    }

    public u00(w00 w00Var, long j) {
        this.c = w00Var;
        this.b = -1L;
        this.a = j;
    }

    public void e(Object obj, Object obj2) {
    }
}
