package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r65 {
    public final WorkDatabase_Impl a;
    public final qt0 b;
    public final q74 c;
    public final q74 d;
    public final q74 e;
    public final q74 f;
    public final q74 g;
    public final q74 h;
    public final q74 i;
    public final q74 j;
    public final q74 k;
    public final q74 l;
    public final q74 m;
    public final q74 n;

    public r65(WorkDatabase_Impl workDatabase_Impl) {
        this.a = workDatabase_Impl;
        this.b = new qt0(workDatabase_Impl, 5);
        new q74(workDatabase_Impl, 12);
        this.c = new q74(workDatabase_Impl, 13);
        this.d = new q74(workDatabase_Impl, 14);
        this.e = new q74(workDatabase_Impl, 15);
        this.f = new q74(workDatabase_Impl, 16);
        this.g = new q74(workDatabase_Impl, 17);
        this.h = new q74(workDatabase_Impl, 18);
        this.i = new q74(workDatabase_Impl, 19);
        this.j = new q74(workDatabase_Impl, 4);
        new q74(workDatabase_Impl, 5);
        this.k = new q74(workDatabase_Impl, 6);
        this.l = new q74(workDatabase_Impl, 7);
        this.m = new q74(workDatabase_Impl, 8);
        new q74(workDatabase_Impl, 9);
        new q74(workDatabase_Impl, 10);
        this.n = new q74(workDatabase_Impl, 11);
    }

    public final void a(String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        q74 q74Var = this.c;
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

    public final ArrayList b() throws Throwable {
        gn3 gn3Var;
        gn3 gn3VarF = gn3.f(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        gn3VarF.p(1, 200);
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iA12 = h86.a(cursorM, "backoff_delay_duration");
            int iA13 = h86.a(cursorM, "last_enqueue_time");
            gn3Var = gn3VarF;
            try {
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
                    int i4 = iA13;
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
                    iA13 = i4;
                    i = i3;
                }
                cursorM.close();
                gn3Var.k();
                return arrayList;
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

    public final ArrayList c(int i) throws Throwable {
        gn3 gn3Var;
        gn3 gn3VarF = gn3.f(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        gn3VarF.p(1, i);
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iA12 = h86.a(cursorM, "backoff_delay_duration");
            int iA13 = h86.a(cursorM, "last_enqueue_time");
            gn3Var = gn3VarF;
            try {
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
                int i2 = iA14;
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
                    int i3 = cursorM.getInt(iA10);
                    int iJ = xv1.j(cursorM.getInt(iA11));
                    long j4 = cursorM.getLong(iA12);
                    long j5 = cursorM.getLong(iA13);
                    int i4 = i2;
                    long j6 = cursorM.getLong(i4);
                    int i5 = iA13;
                    int i6 = iA15;
                    long j7 = cursorM.getLong(i6);
                    iA15 = i6;
                    int i7 = iA16;
                    boolean z = cursorM.getInt(i7) != 0;
                    iA16 = i7;
                    int i8 = iA17;
                    int iL = xv1.l(cursorM.getInt(i8));
                    iA17 = i8;
                    int i9 = iA18;
                    int i10 = cursorM.getInt(i9);
                    iA18 = i9;
                    int i11 = iA19;
                    int i12 = cursorM.getInt(i11);
                    iA19 = i11;
                    int i13 = iA20;
                    long j8 = cursorM.getLong(i13);
                    iA20 = i13;
                    int i14 = iA21;
                    int i15 = cursorM.getInt(i14);
                    iA21 = i14;
                    int i16 = iA22;
                    int i17 = cursorM.getInt(i16);
                    iA22 = i16;
                    int i18 = iA23;
                    int iK = xv1.k(cursorM.getInt(i18));
                    iA23 = i18;
                    int i19 = iA24;
                    boolean z2 = cursorM.getInt(i19) != 0;
                    iA24 = i19;
                    int i20 = iA25;
                    boolean z3 = cursorM.getInt(i20) != 0;
                    iA25 = i20;
                    int i21 = iA26;
                    boolean z4 = cursorM.getInt(i21) != 0;
                    iA26 = i21;
                    int i22 = iA27;
                    boolean z5 = cursorM.getInt(i22) != 0;
                    iA27 = i22;
                    int i23 = iA28;
                    long j9 = cursorM.getLong(i23);
                    iA28 = i23;
                    int i24 = iA29;
                    long j10 = cursorM.getLong(i24);
                    iA29 = i24;
                    int i25 = iA30;
                    if (!cursorM.isNull(i25)) {
                        blob = cursorM.getBlob(i25);
                    }
                    iA30 = i25;
                    arrayList.add(new q65(string, iM, string2, string3, mm0VarA, mm0VarA2, j, j2, j3, new li0(iK, z2, z3, z4, z5, j9, j10, xv1.b(blob)), i3, iJ, j4, j5, j6, j7, z, iL, i10, i12, j8, i15, i17));
                    iA13 = i5;
                    i2 = i4;
                }
                cursorM.close();
                gn3Var.k();
                return arrayList;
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

    public final ArrayList d() throws Throwable {
        gn3 gn3Var;
        gn3 gn3VarF = gn3.f(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iA12 = h86.a(cursorM, "backoff_delay_duration");
            int iA13 = h86.a(cursorM, "last_enqueue_time");
            gn3Var = gn3VarF;
            try {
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
                    int i4 = iA13;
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
                    iA13 = i4;
                    i = i3;
                }
                cursorM.close();
                gn3Var.k();
                return arrayList;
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

    public final ArrayList e() throws Throwable {
        gn3 gn3Var;
        gn3 gn3VarF = gn3.f(0, "SELECT * FROM workspec WHERE state=1");
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iA12 = h86.a(cursorM, "backoff_delay_duration");
            int iA13 = h86.a(cursorM, "last_enqueue_time");
            gn3Var = gn3VarF;
            try {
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
                    int i4 = iA13;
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
                    iA13 = i4;
                    i = i3;
                }
                cursorM.close();
                gn3Var.k();
                return arrayList;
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

    public final ArrayList f() {
        gn3 gn3Var;
        gn3 gn3VarF = gn3.f(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iA12 = h86.a(cursorM, "backoff_delay_duration");
            int iA13 = h86.a(cursorM, "last_enqueue_time");
            gn3Var = gn3VarF;
            try {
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
                    int i4 = iA13;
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
                    iA13 = i4;
                    i = i3;
                }
                cursorM.close();
                gn3Var.k();
                return arrayList;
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

    public final int g(String str) {
        gn3 gn3VarF = gn3.f(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            gn3VarF.H(1);
        } else {
            gn3VarF.h(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(gn3VarF);
        try {
            int iM = 0;
            if (cursorM.moveToFirst()) {
                Integer numValueOf = cursorM.isNull(0) ? null : Integer.valueOf(cursorM.getInt(0));
                if (numValueOf != null) {
                    iM = xv1.m(numValueOf.intValue());
                }
            }
            return iM;
        } finally {
            cursorM.close();
            gn3VarF.k();
        }
    }

    public final ArrayList h(String str) {
        gn3 gn3VarF = gn3.f(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            gn3VarF.H(1);
        } else {
            gn3VarF.h(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(gn3VarF);
        try {
            ArrayList arrayList = new ArrayList(cursorM.getCount());
            while (cursorM.moveToNext()) {
                arrayList.add(cursorM.isNull(0) ? null : cursorM.getString(0));
            }
            return arrayList;
        } finally {
            cursorM.close();
            gn3VarF.k();
        }
    }

    public final q65 i(String str) {
        gn3 gn3Var;
        gn3 gn3VarF = gn3.f(1, "SELECT * FROM workspec WHERE id=?");
        if (str == null) {
            gn3VarF.H(1);
        } else {
            gn3VarF.h(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iA12 = h86.a(cursorM, "backoff_delay_duration");
            int iA13 = h86.a(cursorM, "last_enqueue_time");
            gn3Var = gn3VarF;
            try {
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
                q65 q65Var = null;
                byte[] blob = null;
                if (cursorM.moveToFirst()) {
                    String string = cursorM.isNull(iA) ? null : cursorM.getString(iA);
                    int iM = xv1.m(cursorM.getInt(iA2));
                    String string2 = cursorM.isNull(iA3) ? null : cursorM.getString(iA3);
                    String string3 = cursorM.isNull(iA4) ? null : cursorM.getString(iA4);
                    mm0 mm0VarA = mm0.a(cursorM.isNull(iA5) ? null : cursorM.getBlob(iA5));
                    mm0 mm0VarA2 = mm0.a(cursorM.isNull(iA6) ? null : cursorM.getBlob(iA6));
                    long j = cursorM.getLong(iA7);
                    long j2 = cursorM.getLong(iA8);
                    long j3 = cursorM.getLong(iA9);
                    int i = cursorM.getInt(iA10);
                    int iJ = xv1.j(cursorM.getInt(iA11));
                    long j4 = cursorM.getLong(iA12);
                    long j5 = cursorM.getLong(iA13);
                    long j6 = cursorM.getLong(iA14);
                    long j7 = cursorM.getLong(iA15);
                    boolean z = cursorM.getInt(iA16) != 0;
                    int iL = xv1.l(cursorM.getInt(iA17));
                    int i2 = cursorM.getInt(iA18);
                    int i3 = cursorM.getInt(iA19);
                    long j8 = cursorM.getLong(iA20);
                    int i4 = cursorM.getInt(iA21);
                    int i5 = cursorM.getInt(iA22);
                    int iK = xv1.k(cursorM.getInt(iA23));
                    boolean z2 = cursorM.getInt(iA24) != 0;
                    boolean z3 = cursorM.getInt(iA25) != 0;
                    boolean z4 = cursorM.getInt(iA26) != 0;
                    boolean z5 = cursorM.getInt(iA27) != 0;
                    long j9 = cursorM.getLong(iA28);
                    long j10 = cursorM.getLong(iA29);
                    if (!cursorM.isNull(iA30)) {
                        blob = cursorM.getBlob(iA30);
                    }
                    q65Var = new q65(string, iM, string2, string3, mm0VarA, mm0VarA2, j, j2, j3, new li0(iK, z2, z3, z4, z5, j9, j10, xv1.b(blob)), i, iJ, j4, j5, j6, j7, z, iL, i2, i3, j8, i4, i5);
                }
                cursorM.close();
                gn3Var.k();
                return q65Var;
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

    public final ArrayList j(String str) {
        gn3 gn3VarF = gn3.f(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            gn3VarF.H(1);
        } else {
            gn3VarF.h(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(gn3VarF);
        try {
            ArrayList arrayList = new ArrayList(cursorM.getCount());
            while (cursorM.moveToNext()) {
                String string = cursorM.isNull(0) ? null : cursorM.getString(0);
                int iM = xv1.m(cursorM.getInt(1));
                xv1.f(string, TranslateLanguage.INDONESIAN);
                p65 p65Var = new p65();
                p65Var.a = string;
                p65Var.b = iM;
                arrayList.add(p65Var);
            }
            return arrayList;
        } finally {
            cursorM.close();
            gn3VarF.k();
        }
    }

    public final void k(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        q74 q74Var = this.l;
        we1 we1VarA = q74Var.a();
        we1VarA.p(1, j);
        if (str == null) {
            we1VarA.H(2);
        } else {
            we1VarA.h(2, str);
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

    public final void l(int i, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        q74 q74Var = this.k;
        we1 we1VarA = q74Var.a();
        if (str == null) {
            we1VarA.H(1);
        } else {
            we1VarA.h(1, str);
        }
        we1VarA.p(2, i);
        workDatabase_Impl.c();
        try {
            we1VarA.a();
            workDatabase_Impl.o();
        } finally {
            workDatabase_Impl.k();
            q74Var.d(we1VarA);
        }
    }

    public final void m(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        q74 q74Var = this.h;
        we1 we1VarA = q74Var.a();
        we1VarA.p(1, j);
        if (str == null) {
            we1VarA.H(2);
        } else {
            we1VarA.h(2, str);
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

    public final void n(String str, mm0 mm0Var) throws Throwable {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        q74 q74Var = this.g;
        we1 we1VarA = q74Var.a();
        byte[] bArrB = mm0.b(mm0Var);
        if (bArrB == null) {
            we1VarA.H(1);
        } else {
            we1VarA.t(1, bArrB);
        }
        if (str == null) {
            we1VarA.H(2);
        } else {
            we1VarA.h(2, str);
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

    public final void o(int i, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        q74 q74Var = this.d;
        we1 we1VarA = q74Var.a();
        we1VarA.p(1, xv1.p(i));
        if (str == null) {
            we1VarA.H(2);
        } else {
            we1VarA.h(2, str);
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

    public final void p(int i, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        q74 q74Var = this.n;
        we1 we1VarA = q74Var.a();
        we1VarA.p(1, i);
        if (str == null) {
            we1VarA.H(2);
        } else {
            we1VarA.h(2, str);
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
}
