package defpackage;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dc1 implements Runnable {
    public static final String V = z62.e("ForceStopRunnable");
    public static final long W = TimeUnit.DAYS.toMillis(3650);
    public final Context R;
    public final g65 S;
    public final rr1 T;
    public int U = 0;

    public dc1(Context context, g65 g65Var) {
        this.R = context.getApplicationContext();
        this.S = g65Var;
        this.T = g65Var.i;
    }

    public static void b(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i);
        long jCurrentTimeMillis = System.currentTimeMillis() + W;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0210  */
    public final void a() {
        boolean z;
        rr1 rr1Var = this.T;
        g65 g65Var = this.S;
        WorkDatabase workDatabase = g65Var.e;
        hg0 hg0Var = g65Var.d;
        rr1 rr1Var2 = g65Var.i;
        WorkDatabase workDatabase2 = g65Var.e;
        String str = t74.W;
        Context context = this.R;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        ArrayList arrayListB = t74.b(context, jobScheduler);
        r74 r74VarP = workDatabase.p();
        r74VarP.getClass();
        gn3 gn3VarF = gn3.f(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) r74VarP.S;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(gn3VarF);
        try {
            ArrayList arrayList = new ArrayList(cursorM.getCount());
            while (cursorM.moveToNext()) {
                arrayList.add(cursorM.isNull(0) ? null : cursorM.getString(0));
            }
            cursorM.close();
            gn3VarF.k();
            HashSet hashSet = new HashSet(arrayListB != null ? arrayListB.size() : 0);
            if (arrayListB != null && !arrayListB.isEmpty()) {
                int size = arrayListB.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListB.get(i);
                    i++;
                    JobInfo jobInfo = (JobInfo) obj;
                    d65 d65VarF = t74.f(jobInfo);
                    if (d65VarF != null) {
                        hashSet.add(d65VarF.a);
                    } else {
                        t74.a(jobScheduler, jobInfo.getId());
                    }
                }
            }
            int size2 = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    z = false;
                    break;
                }
                Object obj2 = arrayList.get(i2);
                i2++;
                if (!hashSet.contains((String) obj2)) {
                    z62.d().getClass();
                    z = true;
                    break;
                }
            }
            if (z) {
                workDatabase.c();
                try {
                    r65 r65VarT = workDatabase.t();
                    int size3 = arrayList.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        r65VarT.k(-1L, (String) obj3);
                    }
                    workDatabase.o();
                    workDatabase.k();
                } catch (Throwable th) {
                    workDatabase.k();
                    throw th;
                }
            }
            r65 r65VarT2 = workDatabase2.t();
            l65 l65VarS = workDatabase2.s();
            workDatabase2.c();
            try {
                ArrayList arrayListE = r65VarT2.e();
                boolean zIsEmpty = arrayListE.isEmpty();
                if (!zIsEmpty) {
                    int size4 = arrayListE.size();
                    int i4 = 0;
                    while (i4 < size4) {
                        Object obj4 = arrayListE.get(i4);
                        i4++;
                        String str2 = ((q65) obj4).a;
                        r65VarT2.o(1, str2);
                        r65VarT2.p(-512, str2);
                        r65VarT2.k(-1L, str2);
                        arrayListE = arrayListE;
                        zIsEmpty = zIsEmpty;
                    }
                }
                boolean z2 = zIsEmpty;
                WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) l65VarS.S;
                workDatabase_Impl2.b();
                q74 q74Var = (q74) l65VarS.U;
                we1 we1VarA = q74Var.a();
                workDatabase_Impl2.c();
                try {
                    we1VarA.a();
                    workDatabase_Impl2.o();
                    workDatabase_Impl2.k();
                    q74Var.d(we1VarA);
                    workDatabase2.o();
                    workDatabase2.k();
                    boolean z3 = !z2 || z;
                    Long lI = rr1Var2.a.l().i("reschedule_needed");
                    if (lI != null && lI.longValue() == 1) {
                        z62.d().getClass();
                        g65Var.g();
                        rr1Var2.getClass();
                        rr1Var2.a.l().l(new g93("reschedule_needed", 0L));
                        return;
                    }
                    try {
                        int i5 = Build.VERSION.SDK_INT;
                        int i6 = i5 >= 31 ? 570425344 : 536870912;
                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i6);
                        if (i5 < 30) {
                            if (broadcast == null) {
                                b(context);
                                z62.d().getClass();
                                g65Var.g();
                                ((t14) hg0Var.g).getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                rr1Var.getClass();
                                rr1Var.a.l().l(new g93("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis)));
                                return;
                            }
                            if (z3) {
                                z62.d().getClass();
                                np3.b(hg0Var, workDatabase2, g65Var.g);
                            }
                        }
                        if (broadcast != null) {
                            broadcast.cancel();
                        }
                        List historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                        if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                            Long lI2 = rr1Var.a.l().i("last_force_stop_ms");
                            long jLongValue = lI2 != null ? lI2.longValue() : 0L;
                            for (int i7 = 0; i7 < historicalProcessExitReasons.size(); i7++) {
                                ApplicationExitInfo applicationExitInfoE = s2.e(historicalProcessExitReasons.get(i7));
                                if (applicationExitInfoE.getReason() == 10 && applicationExitInfoE.getTimestamp() >= jLongValue) {
                                    z62.d().getClass();
                                    g65Var.g();
                                    ((t14) hg0Var.g).getClass();
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    rr1Var.getClass();
                                    rr1Var.a.l().l(new g93("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis2)));
                                    return;
                                }
                            }
                        }
                        if (z3) {
                            z62.d().getClass();
                            np3.b(hg0Var, workDatabase2, g65Var.g);
                        }
                    } catch (IllegalArgumentException | SecurityException unused) {
                        z62.d().getClass();
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl2.k();
                    q74Var.d(we1VarA);
                    throw th2;
                }
            } catch (Throwable th3) {
                workDatabase2.k();
                throw th3;
            }
        } catch (Throwable th4) {
            cursorM.close();
            gn3VarF.k();
            throw th4;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zA;
        String str = V;
        g65 g65Var = this.S;
        try {
            hg0 hg0Var = g65Var.d;
            hg0Var.getClass();
            boolean zIsEmpty = TextUtils.isEmpty(null);
            Context context = this.R;
            if (zIsEmpty) {
                z62.d().getClass();
                zA = true;
            } else {
                zA = cb3.a(context, hg0Var);
                z62.d().getClass();
            }
            if (!zA) {
                g65Var.f();
                return;
            }
            while (true) {
                try {
                    sn0.c(context);
                    z62.d().getClass();
                    try {
                        a();
                        g65Var.f();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e) {
                        int i = this.U + 1;
                        this.U = i;
                        if (i >= 3) {
                            String str2 = dw4.a(context) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            z62.d().b(str, str2, e);
                            IllegalStateException illegalStateException = new IllegalStateException(str2, e);
                            g65Var.d.getClass();
                            throw illegalStateException;
                        }
                        z62.d().getClass();
                        try {
                            Thread.sleep(((long) this.U) * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e2) {
                    z62.d().a(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e2);
                    g65Var.d.getClass();
                    throw illegalStateException2;
                }
            }
        } catch (Throwable th) {
            g65Var.f();
            throw th;
        }
    }
}
