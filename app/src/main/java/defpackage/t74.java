package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t74 implements jp3 {
    public static final String W = z62.e("SystemJobScheduler");
    public final Context R;
    public final JobScheduler S;
    public final s74 T;
    public final WorkDatabase U;
    public final hg0 V;

    public t74(Context context, WorkDatabase workDatabase, hg0 hg0Var) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        s74 s74Var = new s74(context, (t14) hg0Var.g);
        this.R = context;
        this.S = jobScheduler;
        this.T = s74Var;
        this.U = workDatabase;
        this.V = hg0Var;
    }

    public static void a(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            z62.d().b(W, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    public static ArrayList b(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            z62.d().b(W, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static d65 f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new d65(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.jp3
    public final boolean c() {
        return true;
    }

    @Override // defpackage.jp3
    public final void d(String str) {
        ArrayList arrayList;
        Context context = this.R;
        JobScheduler jobScheduler = this.S;
        ArrayList arrayListB = b(context, jobScheduler);
        int i = 0;
        if (arrayListB == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            int size = arrayListB.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListB.get(i2);
                i2++;
                JobInfo jobInfo = (JobInfo) obj;
                d65 d65VarF = f(jobInfo);
                if (d65VarF != null && str.equals(d65VarF.a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            a(jobScheduler, ((Integer) obj2).intValue());
        }
        r74 r74VarP = this.U.p();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) r74VarP.S;
        workDatabase_Impl.b();
        q74 q74Var = (q74) r74VarP.V;
        we1 we1VarA = q74Var.a();
        if (str == null) {
            we1VarA.H(1);
        } else {
            we1VarA.h(1, str);
        }
        workDatabase_Impl.c();
        try {
            we1VarA.a();
            workDatabase_Impl.o();
        } finally {
            workDatabase_Impl.k();
            q74Var.d(we1VarA);
        }
    }

    @Override // defpackage.jp3
    public final void e(q65... q65VarArr) {
        int iIntValue;
        hg0 hg0Var = this.V;
        WorkDatabase workDatabase = this.U;
        final rr1 rr1Var = new rr1(workDatabase, 0);
        for (q65 q65Var : q65VarArr) {
            workDatabase.c();
            try {
                q65 q65VarI = workDatabase.t().i(q65Var.a);
                if (q65VarI != null && q65VarI.b == 1) {
                    d65 d65VarA = wv1.a(q65Var);
                    p74 p74VarW = workDatabase.p().W(d65VarA);
                    if (p74VarW != null) {
                        iIntValue = p74VarW.c;
                    } else {
                        hg0Var.getClass();
                        final int i = hg0Var.b;
                        Object objN = rr1Var.a.n(new Callable() { // from class: qr1
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                WorkDatabase workDatabase2 = rr1Var.a;
                                Long lI = workDatabase2.l().i("next_job_scheduler_id");
                                int i2 = 0;
                                int iLongValue = lI != null ? (int) lI.longValue() : 0;
                                workDatabase2.l().l(new g93("next_job_scheduler_id", Long.valueOf(iLongValue == Integer.MAX_VALUE ? 0 : iLongValue + 1)));
                                if (iLongValue < 0 || iLongValue > i) {
                                    workDatabase2.l().l(new g93("next_job_scheduler_id", Long.valueOf(1)));
                                } else {
                                    i2 = iLongValue;
                                }
                                return Integer.valueOf(i2);
                            }
                        });
                        xv1.e(objN, "workDatabase.runInTransa…            id\n        })");
                        iIntValue = ((Number) objN).intValue();
                    }
                    if (p74VarW == null) {
                        workDatabase.p().Y(new p74(d65VarA.a, d65VarA.b, iIntValue));
                    }
                    g(q65Var, iIntValue);
                    workDatabase.o();
                } else {
                    z62.d().getClass();
                    workDatabase.o();
                }
                workDatabase.k();
            } catch (Throwable th) {
                workDatabase.k();
                throw th;
            }
        }
    }

    /* JADX WARN: Switch 'out' block B:23:0x0088 for B:19:0x0080 already processed. Defaulting to fallback option. */
    public final void g(q65 q65Var, int i) {
        int i2;
        int i3;
        String str = W;
        JobScheduler jobScheduler = this.S;
        s74 s74Var = this.T;
        s74Var.getClass();
        li0 li0Var = q65Var.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", q65Var.a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", q65Var.t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", q65Var.c());
        JobInfo.Builder builder = new JobInfo.Builder(i, s74Var.a);
        boolean z = li0Var.b;
        Set<ki0> set = li0Var.h;
        JobInfo.Builder requiresCharging = builder.setRequiresCharging(z);
        boolean z2 = li0Var.c;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z2).setExtras(persistableBundle);
        int i4 = li0Var.a;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 30 || i4 != 6) {
            int iB = t00.B(i4);
            if (iB == 0) {
                i2 = 0;
            } else if (iB == 1) {
                i2 = 1;
            } else if (iB != 2) {
                i2 = 3;
                if (iB != 3) {
                    i2 = 4;
                    if (iB != 4 || i5 < 26) {
                        z62 z62VarD = z62.d();
                        switch (i4) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                z62VarD.getClass();
                                i2 = 1;
                                break;
                            default:
                                throw null;
                        }
                    }
                }
            } else {
                i2 = 2;
            }
            extras.setRequiredNetworkType(i2);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!z2) {
            extras.setBackoffCriteria(q65Var.m, q65Var.l == 2 ? 0 : 1);
        }
        long jA = q65Var.a();
        s74Var.b.getClass();
        long jMax = Math.max(jA - System.currentTimeMillis(), 0L);
        if (i5 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!q65Var.q) {
            extras.setImportantWhileForeground(true);
        }
        if (!set.isEmpty()) {
            for (ki0 ki0Var : set) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(ki0Var.a, ki0Var.b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(li0Var.f);
            extras.setTriggerContentMaxDelay(li0Var.g);
        }
        extras.setPersisted(false);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            extras.setRequiresBatteryNotLow(li0Var.d);
            extras.setRequiresStorageNotLow(li0Var.e);
        }
        boolean z3 = q65Var.k > 0;
        boolean z4 = jMax > 0;
        if (i6 >= 31 && q65Var.q && !z3 && !z4) {
            extras.setExpedited(true);
        }
        JobInfo jobInfoBuild = extras.build();
        z62.d().getClass();
        try {
            try {
                if (jobScheduler.schedule(jobInfoBuild) == 0) {
                    z62.d().getClass();
                    if (q65Var.q && q65Var.r == 1) {
                        i3 = 0;
                        try {
                            q65Var.q = false;
                            z62.d().getClass();
                            g(q65Var, i);
                        } catch (IllegalStateException e) {
                            e = e;
                            ArrayList arrayListB = b(this.R, jobScheduler);
                            String str2 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(arrayListB != null ? arrayListB.size() : i3), Integer.valueOf(this.U.t().f().size()), Integer.valueOf(this.V.d));
                            z62.d().a(str, str2);
                            throw new IllegalStateException(str2, e);
                        }
                    }
                }
            } catch (Throwable th) {
                z62.d().b(str, "Unable to schedule " + q65Var, th);
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i3 = 0;
        }
    }
}
