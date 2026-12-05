package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tk3 extends ll2 {
    public final /* synthetic */ int c = 1;
    public final Context d;

    public tk3(Context context, int i, int i2) {
        super(i, i2);
        this.d = context;
    }

    @Override // defpackage.ll2
    public final void a(qe1 qe1Var) {
        switch (this.c) {
            case 0:
                if (this.b >= 10) {
                    qe1Var.q(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    this.d.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                qe1Var.n("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                Context context = this.d;
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    qe1Var.a();
                    try {
                        qe1Var.q(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                        qe1Var.q(new Object[]{"reschedule_needed", Long.valueOf(j2)});
                        sharedPreferences.edit().clear().apply();
                        qe1Var.G();
                        qe1Var.k();
                    } catch (Throwable th) {
                        qe1Var.k();
                        throw th;
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i2 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    qe1Var.a();
                    try {
                        qe1Var.q(new Object[]{"next_job_scheduler_id", Integer.valueOf(i)});
                        qe1Var.q(new Object[]{"next_alarm_manager_id", Integer.valueOf(i2)});
                        sharedPreferences2.edit().clear().apply();
                        qe1Var.G();
                        return;
                    } finally {
                        qe1Var.k();
                    }
                }
                return;
        }
    }

    public tk3(Context context) {
        super(9, 10);
        this.d = context;
    }
}
