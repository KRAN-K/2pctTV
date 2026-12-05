package defpackage;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d41 implements Runnable {
    public static final String T = z62.e("EnqueueRunnable");
    public final x55 R;
    public final h93 S;

    public d41(x55 x55Var, h93 h93Var) {
        this.R = x55Var;
        this.S = h93Var;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v0 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static boolean a(defpackage.x55 r61) {
        /*
            Method dump skipped, instruction units count: 1056
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d41.a(x55):boolean");
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        h93 h93Var = this.S;
        x55 x55Var = this.R;
        g65 g65Var = x55Var.b;
        try {
            HashSet hashSet = new HashSet();
            hashSet.addAll(x55Var.f);
            HashSet hashSetH = x55.h(x55Var);
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    hashSet.removeAll(x55Var.f);
                    z = false;
                    break;
                } else if (hashSetH.contains((String) it.next())) {
                    z = true;
                    break;
                }
            }
            if (z) {
                throw new IllegalStateException("WorkContinuation has cycles (" + x55Var + ")");
            }
            WorkDatabase workDatabase = g65Var.e;
            workDatabase.c();
            try {
                la6.a(workDatabase, g65Var.d, x55Var);
                boolean zA = a(x55Var);
                workDatabase.o();
                workDatabase.k();
                if (zA) {
                    hw2.a(g65Var.c, RescheduleReceiver.class, true);
                    np3.b(g65Var.d, g65Var.e, g65Var.g);
                }
                h93Var.m(h93.U);
            } catch (Throwable th) {
                workDatabase.k();
                throw th;
            }
        } catch (Throwable th2) {
            h93Var.m(new dv2(th2));
        }
    }
}
