package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import defpackage.l65;
import defpackage.mz0;
import defpackage.nv4;
import defpackage.qh2;
import defpackage.qk4;
import defpackage.ua3;
import defpackage.wm;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int R = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        qk4.b(getApplicationContext());
        l65 l65VarA = wm.a();
        l65VarA.H(string);
        l65VarA.U = ua3.b(i);
        if (string2 != null) {
            l65VarA.T = Base64.decode(string2, 0);
        }
        nv4 nv4Var = qk4.a().d;
        nv4Var.e.execute(new qh2(nv4Var, l65VarA.d(), i2, new mz0(this, jobParameters, 7), 4));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
