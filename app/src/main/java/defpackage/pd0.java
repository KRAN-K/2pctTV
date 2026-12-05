package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pd0 implements y51 {
    public static final String W = z62.e("CommandHandler");
    public final Context R;
    public final HashMap S = new HashMap();
    public final Object T = new Object();
    public final t14 U;
    public final t65 V;

    public pd0(Context context, t14 t14Var, t65 t65Var) {
        this.R = context;
        this.U = t14Var;
        this.V = t65Var;
    }

    public static d65 c(Intent intent) {
        return new d65(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void d(Intent intent, d65 d65Var) {
        intent.putExtra("KEY_WORKSPEC_ID", d65Var.a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", d65Var.b);
    }

    public final void a(Intent intent, int i, h74 h74Var) {
        List<a04> listS;
        String action = intent.getAction();
        int i2 = 3;
        int i3 = 0;
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            z62 z62VarD = z62.d();
            Objects.toString(intent);
            z62VarD.getClass();
            Context context = this.R;
            ni0 ni0Var = new ni0(context, this.U, i, h74Var);
            ArrayList arrayListF = h74Var.V.e.t().f();
            int i4 = wh0.a;
            int size = arrayListF.size();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayListF.get(i5);
                i5++;
                li0 li0Var = ((q65) obj).j;
                z |= li0Var.d;
                z2 |= li0Var.b;
                z3 |= li0Var.e;
                z4 |= li0Var.a != 1;
                if (z && z2 && z3 && z4) {
                    break;
                }
            }
            int i6 = ConstraintProxyUpdateReceiver.a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z4);
            context.sendBroadcast(intent2);
            ArrayList arrayList = new ArrayList(arrayListF.size());
            ni0Var.a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int size2 = arrayListF.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj2 = arrayListF.get(i7);
                i7++;
                q65 q65Var = (q65) obj2;
                if (jCurrentTimeMillis >= q65Var.a() && (!q65Var.b() || ni0Var.c.c(q65Var))) {
                    arrayList.add(q65Var);
                }
            }
            int size3 = arrayList.size();
            while (i3 < size3) {
                Object obj3 = arrayList.get(i3);
                i3++;
                q65 q65Var2 = (q65) obj3;
                String str = q65Var2.a;
                d65 d65VarA = wv1.a(q65Var2);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                d(intent3, d65VarA);
                z62.d().getClass();
                ((jw1) h74Var.S.d).execute(new af(h74Var, intent3, ni0Var.b, i2));
            }
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            z62 z62VarD2 = z62.d();
            Objects.toString(intent);
            z62VarD2.getClass();
            h74Var.V.g();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            z62.d().a(W, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            Context context2 = this.R;
            d65 d65VarC = c(intent);
            z62 z62VarD3 = z62.d();
            d65VarC.toString();
            z62VarD3.getClass();
            WorkDatabase workDatabase = h74Var.V.e;
            workDatabase.c();
            try {
                q65 q65VarI = workDatabase.t().i(d65VarC.a);
                if (q65VarI == null) {
                    z62 z62VarD4 = z62.d();
                    d65VarC.toString();
                    z62VarD4.getClass();
                    return;
                }
                if (cd2.d(q65VarI.b)) {
                    z62 z62VarD5 = z62.d();
                    d65VarC.toString();
                    z62VarD5.getClass();
                    return;
                }
                long jA = q65VarI.a();
                if (q65VarI.b()) {
                    z62 z62VarD6 = z62.d();
                    d65VarC.toString();
                    z62VarD6.getClass();
                    b9.b(context2, workDatabase, d65VarC, jA);
                    Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                    intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                    ((jw1) h74Var.S.d).execute(new af(h74Var, intent4, i, i2));
                } else {
                    z62 z62VarD7 = z62.d();
                    d65VarC.toString();
                    z62VarD7.getClass();
                    b9.b(context2, workDatabase, d65VarC, jA);
                }
                workDatabase.o();
                return;
            } finally {
                workDatabase.k();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.T) {
                try {
                    d65 d65VarC2 = c(intent);
                    z62 z62VarD8 = z62.d();
                    d65VarC2.toString();
                    z62VarD8.getClass();
                    if (this.S.containsKey(d65VarC2)) {
                        z62 z62VarD9 = z62.d();
                        d65VarC2.toString();
                        z62VarD9.getClass();
                    } else {
                        gt0 gt0Var = new gt0(this.R, i, h74Var, this.V.y(d65VarC2));
                        this.S.put(d65VarC2, gt0Var);
                        gt0Var.e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                z62 z62VarD10 = z62.d();
                intent.toString();
                z62VarD10.getClass();
                return;
            } else {
                d65 d65VarC3 = c(intent);
                boolean z5 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
                z62 z62VarD11 = z62.d();
                intent.toString();
                z62VarD11.getClass();
                b(d65VarC3, z5);
                return;
            }
        }
        t65 t65Var = this.V;
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        if (extras2.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i8 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            ArrayList arrayList2 = new ArrayList(1);
            a04 a04VarQ = t65Var.q(new d65(string, i8));
            listS = arrayList2;
            if (a04VarQ != null) {
                arrayList2.add(a04VarQ);
                listS = arrayList2;
            }
        } else {
            listS = t65Var.s(string);
        }
        for (a04 a04Var : listS) {
            z62.d().getClass();
            h93 h93Var = h74Var.a0;
            h93Var.getClass();
            xv1.f(a04Var, "workSpecId");
            h93Var.n(a04Var, -512);
            d65 d65Var = a04Var.a;
            Context context3 = this.R;
            WorkDatabase workDatabase2 = h74Var.V.e;
            int i9 = b9.a;
            r74 r74VarP = workDatabase2.p();
            p74 p74VarW = r74VarP.W(d65Var);
            if (p74VarW != null) {
                b9.a(context3, d65Var, p74VarW.c);
                z62 z62VarD12 = z62.d();
                d65Var.toString();
                z62VarD12.getClass();
                String str2 = d65Var.a;
                int i10 = d65Var.b;
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) r74VarP.S;
                workDatabase_Impl.b();
                q74 q74Var = (q74) r74VarP.U;
                we1 we1VarA = q74Var.a();
                if (str2 == null) {
                    we1VarA.H(1);
                } else {
                    we1VarA.h(1, str2);
                }
                we1VarA.p(2, i10);
                workDatabase_Impl.c();
                try {
                    we1VarA.a();
                    workDatabase_Impl.o();
                    workDatabase_Impl.k();
                    q74Var.d(we1VarA);
                } catch (Throwable th2) {
                    workDatabase_Impl.k();
                    q74Var.d(we1VarA);
                    throw th2;
                }
            }
            h74Var.b(d65Var, false);
        }
    }

    @Override // defpackage.y51
    public final void b(d65 d65Var, boolean z) {
        synchronized (this.T) {
            try {
                gt0 gt0Var = (gt0) this.S.remove(d65Var);
                this.V.q(d65Var);
                if (gt0Var != null) {
                    gt0Var.f(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
