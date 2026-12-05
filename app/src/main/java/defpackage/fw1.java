package defpackage;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fw1 {
    public static final String[] m = {"UPDATE", "DELETE", "INSERT"};
    public final WorkDatabase_Impl a;
    public final HashMap b;
    public final LinkedHashMap c;
    public final String[] d;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public volatile boolean f;
    public volatile we1 g;
    public final qa1 h;
    public final go3 i;
    public final Object j;
    public final Object k;
    public final s4 l;

    public fw1(WorkDatabase_Impl workDatabase_Impl, HashMap map, HashMap map2, String... strArr) {
        String lowerCase;
        this.a = workDatabase_Impl;
        this.b = map;
        this.h = new qa1(strArr.length);
        xv1.e(Collections.newSetFromMap(new IdentityHashMap()), "newSetFromMap(IdentityHashMap())");
        this.i = new go3();
        this.j = new Object();
        this.k = new Object();
        this.c = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.US;
            String strJ = sc0.j(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
            this.c.put(strJ, Integer.valueOf(i));
            String str2 = (String) this.b.get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                xv1.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                strJ = lowerCase;
            }
            strArr2[i] = strJ;
        }
        this.d = strArr2;
        for (Map.Entry entry : this.b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String strJ2 = sc0.j(locale2, "US", str3, locale2, "this as java.lang.String).toLowerCase(locale)");
            if (this.c.containsKey(strJ2)) {
                String lowerCase2 = ((String) entry.getKey()).toLowerCase(locale2);
                xv1.e(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                LinkedHashMap linkedHashMap = this.c;
                linkedHashMap.put(lowerCase2, q82.a(linkedHashMap, strJ2));
            }
        }
        this.l = new s4(this, 14);
    }

    public final boolean a() {
        qe1 qe1Var = this.a.a;
        if (qe1Var == null || !qe1Var.R.isOpen()) {
            return false;
        }
        if (!this.f) {
            this.a.h().x();
        }
        if (this.f) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final void b(qe1 qe1Var, int i) {
        qe1Var.n("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.d[i];
        for (int i2 = 0; i2 < 3; i2++) {
            String str2 = m[i2];
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + yf3.d(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i + " AND invalidated = 0; END";
            xv1.e(str3, "StringBuilder().apply(builderAction).toString()");
            qe1Var.n(str3);
        }
    }

    public final void c(qe1 qe1Var) {
        xv1.f(qe1Var, "database");
        if (qe1Var.r()) {
            return;
        }
        try {
            ReentrantReadWriteLock.ReadLock lock = this.a.h.readLock();
            xv1.e(lock, "readWriteLock.readLock()");
            lock.lock();
            try {
                synchronized (this.j) {
                    try {
                        int[] iArrQ = this.h.q();
                        if (iArrQ != null) {
                            if (qe1Var.v()) {
                                qe1Var.d();
                            } else {
                                qe1Var.a();
                            }
                            try {
                                int length = iArrQ.length;
                                int i = 0;
                                int i2 = 0;
                                while (i < length) {
                                    int i3 = iArrQ[i];
                                    int i4 = i2 + 1;
                                    if (i3 == 1) {
                                        b(qe1Var, i2);
                                    } else if (i3 == 2) {
                                        String str = this.d[i2];
                                        String[] strArr = m;
                                        for (int i5 = 0; i5 < 3; i5++) {
                                            String str2 = "DROP TRIGGER IF EXISTS " + yf3.d(str, strArr[i5]);
                                            xv1.e(str2, "StringBuilder().apply(builderAction).toString()");
                                            qe1Var.n(str2);
                                        }
                                    }
                                    i++;
                                    i2 = i4;
                                }
                                qe1Var.G();
                                qe1Var.k();
                            } catch (Throwable th) {
                                qe1Var.k();
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                lock.unlock();
            } catch (Throwable th3) {
                lock.unlock();
                throw th3;
            }
        } catch (SQLiteException e) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
        } catch (IllegalStateException e2) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
        }
    }
}
