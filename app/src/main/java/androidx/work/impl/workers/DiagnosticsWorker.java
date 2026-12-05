package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.g65;
import defpackage.gn3;
import defpackage.h86;
import defpackage.k65;
import defpackage.li0;
import defpackage.mm0;
import defpackage.q65;
import defpackage.r65;
import defpackage.r74;
import defpackage.t14;
import defpackage.t65;
import defpackage.v42;
import defpackage.xv1;
import defpackage.z62;
import defpackage.zu0;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        xv1.f(context, "context");
        xv1.f(workerParameters, "parameters");
    }

    @Override // androidx.work.Worker
    public final v42 f() throws Throwable {
        gn3 gn3Var;
        r74 r74Var;
        k65 k65Var;
        t65 t65Var;
        g65 g65VarE = g65.e(this.R);
        WorkDatabase workDatabase = g65VarE.e;
        xv1.e(workDatabase, "workManager.workDatabase");
        r65 r65VarT = workDatabase.t();
        k65 k65VarR = workDatabase.r();
        t65 t65VarU = workDatabase.u();
        r74 r74VarP = workDatabase.p();
        ((t14) g65VarE.d.g).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L);
        r65VarT.getClass();
        gn3 gn3VarF = gn3.f(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        gn3VarF.p(1, jCurrentTimeMillis);
        WorkDatabase_Impl workDatabase_Impl = r65VarT.a;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(gn3VarF);
        try {
            int iA = h86.a(cursorM, TranslateLanguage.INDONESIAN);
            int iA2 = h86.a(cursorM, "state");
            int iA3 = h86.a(cursorM, "worker_class_name");
            int iA4 = h86.a(cursorM, "input_merger_class_name");
            int iA5 = h86.a(cursorM, "input");
            int iA6 = h86.a(cursorM, "output");
            int iA7 = h86.a(cursorM, "initial_delay");
            int iA8 = h86.a(cursorM, "interval_duration");
            int iA9 = h86.a(cursorM, "flex_duration");
            int iA10 = h86.a(cursorM, "run_attempt_count");
            int iA11 = h86.a(cursorM, "backoff_policy");
            gn3Var = gn3VarF;
            try {
                int iA12 = h86.a(cursorM, "backoff_delay_duration");
                int iA13 = h86.a(cursorM, "last_enqueue_time");
                int iA14 = h86.a(cursorM, "minimum_retention_duration");
                int iA15 = h86.a(cursorM, "schedule_requested_at");
                int iA16 = h86.a(cursorM, "run_in_foreground");
                int iA17 = h86.a(cursorM, "out_of_quota_policy");
                int iA18 = h86.a(cursorM, "period_count");
                int iA19 = h86.a(cursorM, "generation");
                int iA20 = h86.a(cursorM, "next_schedule_time_override");
                int iA21 = h86.a(cursorM, "next_schedule_time_override_generation");
                int iA22 = h86.a(cursorM, "stop_reason");
                int iA23 = h86.a(cursorM, "required_network_type");
                int iA24 = h86.a(cursorM, "requires_charging");
                int iA25 = h86.a(cursorM, "requires_device_idle");
                int iA26 = h86.a(cursorM, "requires_battery_not_low");
                int iA27 = h86.a(cursorM, "requires_storage_not_low");
                int iA28 = h86.a(cursorM, "trigger_content_update_delay");
                int iA29 = h86.a(cursorM, "trigger_max_content_delay");
                int iA30 = h86.a(cursorM, "content_uri_triggers");
                int i = iA14;
                ArrayList arrayList = new ArrayList(cursorM.getCount());
                while (cursorM.moveToNext()) {
                    byte[] blob = null;
                    String string = cursorM.isNull(iA) ? null : cursorM.getString(iA);
                    int iM = xv1.m(cursorM.getInt(iA2));
                    String string2 = cursorM.isNull(iA3) ? null : cursorM.getString(iA3);
                    String string3 = cursorM.isNull(iA4) ? null : cursorM.getString(iA4);
                    mm0 mm0VarA = mm0.a(cursorM.isNull(iA5) ? null : cursorM.getBlob(iA5));
                    mm0 mm0VarA2 = mm0.a(cursorM.isNull(iA6) ? null : cursorM.getBlob(iA6));
                    long j = cursorM.getLong(iA7);
                    long j2 = cursorM.getLong(iA8);
                    long j3 = cursorM.getLong(iA9);
                    int i2 = cursorM.getInt(iA10);
                    int iJ = xv1.j(cursorM.getInt(iA11));
                    long j4 = cursorM.getLong(iA12);
                    long j5 = cursorM.getLong(iA13);
                    int i3 = i;
                    long j6 = cursorM.getLong(i3);
                    int i4 = iA9;
                    int i5 = iA15;
                    long j7 = cursorM.getLong(i5);
                    iA15 = i5;
                    int i6 = iA16;
                    boolean z = cursorM.getInt(i6) != 0;
                    iA16 = i6;
                    int i7 = iA17;
                    int iL = xv1.l(cursorM.getInt(i7));
                    iA17 = i7;
                    int i8 = iA18;
                    int i9 = cursorM.getInt(i8);
                    iA18 = i8;
                    int i10 = iA19;
                    int i11 = cursorM.getInt(i10);
                    iA19 = i10;
                    int i12 = iA20;
                    long j8 = cursorM.getLong(i12);
                    iA20 = i12;
                    int i13 = iA21;
                    int i14 = cursorM.getInt(i13);
                    iA21 = i13;
                    int i15 = iA22;
                    int i16 = cursorM.getInt(i15);
                    iA22 = i15;
                    int i17 = iA23;
                    int iK = xv1.k(cursorM.getInt(i17));
                    iA23 = i17;
                    int i18 = iA24;
                    boolean z2 = cursorM.getInt(i18) != 0;
                    iA24 = i18;
                    int i19 = iA25;
                    boolean z3 = cursorM.getInt(i19) != 0;
                    iA25 = i19;
                    int i20 = iA26;
                    boolean z4 = cursorM.getInt(i20) != 0;
                    iA26 = i20;
                    int i21 = iA27;
                    boolean z5 = cursorM.getInt(i21) != 0;
                    iA27 = i21;
                    int i22 = iA28;
                    long j9 = cursorM.getLong(i22);
                    iA28 = i22;
                    int i23 = iA29;
                    long j10 = cursorM.getLong(i23);
                    iA29 = i23;
                    int i24 = iA30;
                    if (!cursorM.isNull(i24)) {
                        blob = cursorM.getBlob(i24);
                    }
                    iA30 = i24;
                    arrayList.add(new q65(string, iM, string2, string3, mm0VarA, mm0VarA2, j, j2, j3, new li0(iK, z2, z3, z4, z5, j9, j10, xv1.b(blob)), i2, iJ, j4, j5, j6, j7, z, iL, i9, i11, j8, i14, i16));
                    iA9 = i4;
                    i = i3;
                }
                cursorM.close();
                gn3Var.k();
                ArrayList arrayListE = r65VarT.e();
                ArrayList arrayListB = r65VarT.b();
                if (arrayList.isEmpty()) {
                    r74Var = r74VarP;
                    k65Var = k65VarR;
                    t65Var = t65VarU;
                } else {
                    z62 z62VarD = z62.d();
                    int i25 = zu0.a;
                    z62VarD.getClass();
                    z62 z62VarD2 = z62.d();
                    r74Var = r74VarP;
                    k65Var = k65VarR;
                    t65Var = t65VarU;
                    zu0.a(k65Var, t65Var, r74Var, arrayList);
                    z62VarD2.getClass();
                }
                if (!arrayListE.isEmpty()) {
                    z62 z62VarD3 = z62.d();
                    int i26 = zu0.a;
                    z62VarD3.getClass();
                    z62 z62VarD4 = z62.d();
                    zu0.a(k65Var, t65Var, r74Var, arrayListE);
                    z62VarD4.getClass();
                }
                if (!arrayListB.isEmpty()) {
                    z62 z62VarD5 = z62.d();
                    int i27 = zu0.a;
                    z62VarD5.getClass();
                    z62 z62VarD6 = z62.d();
                    zu0.a(k65Var, t65Var, r74Var, arrayListB);
                    z62VarD6.getClass();
                }
                return new v42(mm0.c);
            } catch (Throwable th) {
                th = th;
                cursorM.close();
                gn3Var.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            gn3Var = gn3VarF;
        }
    }
}
