package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g65 extends e65 {
    public static g65 m;
    public static g65 n;
    public static final Object o;
    public final Context c;
    public final hg0 d;
    public final WorkDatabase e;
    public final i65 f;
    public final List g;
    public final eb3 h;
    public final rr1 i;
    public boolean j = false;
    public BroadcastReceiver.PendingResult k;
    public final r74 l;

    static {
        z62.e("WorkManagerImpl");
        m = null;
        n = null;
        o = new Object();
    }

    public g65(Context context, final hg0 hg0Var, i65 i65Var, final WorkDatabase workDatabase, final List list, eb3 eb3Var, r74 r74Var) {
        Context applicationContext = context.getApplicationContext();
        if (f65.a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        z62 z62Var = new z62(hg0Var.a, false);
        synchronized (z62.S) {
            z62.T = z62Var;
        }
        this.c = applicationContext;
        this.f = i65Var;
        this.e = workDatabase;
        this.h = eb3Var;
        this.l = r74Var;
        this.d = hg0Var;
        this.g = list;
        this.i = new rr1(workDatabase, 1);
        final id idVar = (id) i65Var.a;
        int i = np3.a;
        eb3Var.a(new y51() { // from class: mp3
            @Override // defpackage.y51
            public final void b(d65 d65Var, boolean z) {
                idVar.execute(new p7(list, d65Var, hg0Var, workDatabase, 15));
            }
        });
        i65Var.a(new dc1(applicationContext, this));
    }

    public static g65 e(Context context) {
        g65 g65Var;
        Object obj = o;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    try {
                        g65Var = m;
                        if (g65Var == null) {
                            g65Var = n;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return g65Var;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (g65Var != null) {
            return g65Var;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    public final void f() {
        synchronized (o) {
            try {
                this.j = true;
                BroadcastReceiver.PendingResult pendingResult = this.k;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        ArrayList arrayListB;
        String str = t74.W;
        Context context = this.c;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (arrayListB = t74.b(context, jobScheduler)) != null && !arrayListB.isEmpty()) {
            int size = arrayListB.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListB.get(i);
                i++;
                t74.a(jobScheduler, ((JobInfo) obj).getId());
            }
        }
        WorkDatabase workDatabase = this.e;
        r65 r65VarT = workDatabase.t();
        WorkDatabase_Impl workDatabase_Impl = r65VarT.a;
        workDatabase_Impl.b();
        q74 q74Var = r65VarT.m;
        we1 we1VarA = q74Var.a();
        workDatabase_Impl.c();
        try {
            we1VarA.a();
            workDatabase_Impl.o();
            workDatabase_Impl.k();
            q74Var.d(we1VarA);
            np3.b(this.d, workDatabase, this.g);
        } catch (Throwable th) {
            workDatabase_Impl.k();
            q74Var.d(we1VarA);
            throw th;
        }
    }
}
