package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jg1 implements xz, zn3, z64 {
    public final /* synthetic */ long R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ jg1(Object obj, long j, Object obj2) {
        this.S = obj;
        this.T = obj2;
        this.R = j;
    }

    @Override // defpackage.xz
    public Object D(final wz wzVar) {
        final s42 s42Var = (s42) this.S;
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.T;
        di5.g(true, s42Var, wzVar, a66.a());
        if (!s42Var.isDone()) {
            final long j = this.R;
            s42Var.a(new dp0(scheduledExecutorService.schedule(new Callable() { // from class: hg1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(wzVar.b(new TimeoutException("Future[" + s42Var + "] is not done within " + j + " ms.")));
                }
            }, j, TimeUnit.MILLISECONDS), 18), a66.a());
        }
        return "TimeoutFuture[" + s42Var + "]";
    }

    @Override // defpackage.zn3
    public Object apply(Object obj) {
        String str = (String) this.S;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i = ((t62) this.T).R;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i)});
        try {
            boolean z = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j = this.R;
            if (z) {
                sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(i));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // defpackage.z64
    public Object execute() {
        nv4 nv4Var = (nv4) this.S;
        wm wmVar = (wm) this.T;
        p51 p51Var = nv4Var.c;
        long jE = nv4Var.g.e() + this.R;
        bo3 bo3Var = (bo3) p51Var;
        bo3Var.getClass();
        bo3Var.f(new g00(jE, wmVar));
        return null;
    }
}
