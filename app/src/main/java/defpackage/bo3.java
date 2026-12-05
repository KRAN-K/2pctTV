package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bo3 implements p51, a74, hb0 {
    public static final n31 W = new n31("proto");
    public final pp3 R;
    public final xb0 S;
    public final xb0 T;
    public final wl U;
    public final fd3 V;

    public bo3(xb0 xb0Var, xb0 xb0Var2, wl wlVar, pp3 pp3Var, fd3 fd3Var) {
        this.R = pp3Var;
        this.S = xb0Var;
        this.T = xb0Var2;
        this.U = wlVar;
        this.V = fd3Var;
    }

    public static Long d(SQLiteDatabase sQLiteDatabase, wm wmVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(wmVar.a, String.valueOf(ua3.a(wmVar.c))));
        byte[] bArr = wmVar.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String r(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((im) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object v(Cursor cursor, zn3 zn3Var) {
        try {
            return zn3Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        pp3 pp3Var = this.R;
        Objects.requireNonNull(pp3Var);
        xb0 xb0Var = this.T;
        long jE = xb0Var.e();
        while (true) {
            try {
                return pp3Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (xb0Var.e() >= ((long) this.U.c) + jE) {
                    throw new y64("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.R.close();
    }

    public final Object f(zn3 zn3Var) {
        SQLiteDatabase sQLiteDatabaseA = a();
        sQLiteDatabaseA.beginTransaction();
        try {
            Object objApply = zn3Var.apply(sQLiteDatabaseA);
            sQLiteDatabaseA.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }

    public final ArrayList k(SQLiteDatabase sQLiteDatabase, wm wmVar, int i) {
        ArrayList arrayList = new ArrayList();
        Long lD = d(sQLiteDatabase, wmVar);
        if (lD == null) {
            return arrayList;
        }
        v(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lD.toString()}, null, null, null, String.valueOf(i)), new w40(this, arrayList, wmVar, 11));
        return arrayList;
    }

    public final void n(long j, t62 t62Var, String str) {
        f(new jg1(str, j, t62Var));
    }

    public final Object q(z64 z64Var) {
        SQLiteDatabase sQLiteDatabaseA = a();
        xb0 xb0Var = this.T;
        long jE = xb0Var.e();
        while (true) {
            try {
                sQLiteDatabaseA.beginTransaction();
                try {
                    Object objExecute = z64Var.execute();
                    sQLiteDatabaseA.setTransactionSuccessful();
                    return objExecute;
                } finally {
                    sQLiteDatabaseA.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (xb0Var.e() >= ((long) this.U.c) + jE) {
                    throw new y64("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
