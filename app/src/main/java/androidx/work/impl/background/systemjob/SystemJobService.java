package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import defpackage.a04;
import defpackage.d65;
import defpackage.eb3;
import defpackage.g65;
import defpackage.h93;
import defpackage.i65;
import defpackage.k65;
import defpackage.t65;
import defpackage.u74;
import defpackage.v74;
import defpackage.w74;
import defpackage.xh0;
import defpackage.y51;
import defpackage.z62;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements y51 {
    public static final String V = z62.e("SystemJobService");
    public g65 R;
    public final HashMap S = new HashMap();
    public final t65 T = new t65(15);
    public h93 U;

    public static d65 a(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new d65(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.y51
    public final void b(d65 d65Var, boolean z) {
        JobParameters jobParameters;
        z62.d().getClass();
        synchronized (this.S) {
            jobParameters = (JobParameters) this.S.remove(d65Var);
        }
        this.T.q(d65Var);
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            g65 g65VarE = g65.e(getApplicationContext());
            this.R = g65VarE;
            eb3 eb3Var = g65VarE.h;
            this.U = new h93(eb3Var, g65VarE.f);
            eb3Var.a(this);
        } catch (IllegalStateException e) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
            }
            z62.d().getClass();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        g65 g65Var = this.R;
        if (g65Var != null) {
            g65Var.h.f(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        if (this.R == null) {
            z62.d().getClass();
            jobFinished(jobParameters, true);
            return false;
        }
        d65 d65VarA = a(jobParameters);
        if (d65VarA == null) {
            z62.d().a(V, "WorkSpec id not found!");
            return false;
        }
        synchronized (this.S) {
            try {
                if (this.S.containsKey(d65VarA)) {
                    z62 z62VarD = z62.d();
                    d65VarA.toString();
                    z62VarD.getClass();
                    return false;
                }
                z62 z62VarD2 = z62.d();
                d65VarA.toString();
                z62VarD2.getClass();
                this.S.put(d65VarA, jobParameters);
                int i = Build.VERSION.SDK_INT;
                k65 k65Var = new k65(18, (byte) 0);
                if (u74.b(jobParameters) != null) {
                    k65Var.T = Arrays.asList(u74.b(jobParameters));
                }
                if (u74.a(jobParameters) != null) {
                    k65Var.S = Arrays.asList(u74.a(jobParameters));
                }
                if (i >= 28) {
                    v74.a(jobParameters);
                }
                h93 h93Var = this.U;
                ((i65) h93Var.T).a(new xh0((eb3) h93Var.S, this.T.y(d65VarA), k65Var));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        if (this.R == null) {
            z62.d().getClass();
            return true;
        }
        d65 d65VarA = a(jobParameters);
        if (d65VarA == null) {
            z62.d().a(V, "WorkSpec id not found!");
            return false;
        }
        z62 z62VarD = z62.d();
        d65VarA.toString();
        z62VarD.getClass();
        synchronized (this.S) {
            this.S.remove(d65VarA);
        }
        a04 a04VarQ = this.T.q(d65VarA);
        if (a04VarQ != null) {
            int iA = Build.VERSION.SDK_INT >= 31 ? w74.a(jobParameters) : -512;
            h93 h93Var = this.U;
            h93Var.getClass();
            h93Var.n(a04VarQ, iA);
        }
        eb3 eb3Var = this.R.h;
        String str = d65VarA.a;
        synchronized (eb3Var.k) {
            zContains = eb3Var.i.contains(str);
        }
        return !zContains;
    }
}
