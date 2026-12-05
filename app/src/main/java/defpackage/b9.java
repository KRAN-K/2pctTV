package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class b9 {
    public static final /* synthetic */ int a = 0;

    static {
        z62.e("Alarms");
    }

    public static void a(Context context, d65 d65Var, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        String str = pd0.W;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        pd0.d(intent, d65Var);
        PendingIntent service = PendingIntent.getService(context, i, intent, 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        z62 z62VarD = z62.d();
        d65Var.toString();
        z62VarD.getClass();
        alarmManager.cancel(service);
    }

    public static void b(Context context, WorkDatabase workDatabase, d65 d65Var, long j) {
        r74 r74VarP = workDatabase.p();
        p74 p74VarW = r74VarP.W(d65Var);
        if (p74VarW != null) {
            int i = p74VarW.c;
            a(context, d65Var, i);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            String str = pd0.W;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_DELAY_MET");
            pd0.d(intent, d65Var);
            PendingIntent service = PendingIntent.getService(context, i, intent, 201326592);
            if (alarmManager != null) {
                a9.a(alarmManager, 0, j, service);
                return;
            }
            return;
        }
        Object objN = workDatabase.n(new cn0(new rr1(workDatabase, 0), 1));
        xv1.e(objN, "workDatabase.runInTransa…ANAGER_ID_KEY)\n        })");
        int iIntValue = ((Number) objN).intValue();
        r74VarP.Y(new p74(d65Var.a, d65Var.b, iIntValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        String str2 = pd0.W;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_DELAY_MET");
        pd0.d(intent2, d65Var);
        PendingIntent service2 = PendingIntent.getService(context, iIntValue, intent2, 201326592);
        if (alarmManager2 != null) {
            a9.a(alarmManager2, 0, j, service2);
        }
    }
}
