package defpackage;

import android.content.Context;
import android.database.Cursor;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.UUID;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y65 implements Runnable {
    public static final String i0 = z62.e("WorkerWrapper");
    public final Context R;
    public final String S;
    public final q65 T;
    public x42 U;
    public final i65 V;
    public final hg0 X;
    public final t14 Y;
    public final eb3 Z;
    public final WorkDatabase a0;
    public final r65 b0;
    public final rt0 c0;
    public final ArrayList d0;
    public String e0;
    public w42 W = new t42();
    public final eu3 f0 = new eu3();
    public final eu3 g0 = new eu3();
    public volatile int h0 = -256;

    public y65(qi4 qi4Var) {
        this.R = (Context) qi4Var.R;
        this.V = (i65) qi4Var.T;
        this.Z = (eb3) qi4Var.S;
        q65 q65Var = (q65) qi4Var.W;
        this.T = q65Var;
        this.S = q65Var.a;
        this.U = null;
        hg0 hg0Var = (hg0) qi4Var.U;
        this.X = hg0Var;
        this.Y = (t14) hg0Var.g;
        WorkDatabase workDatabase = (WorkDatabase) qi4Var.V;
        this.a0 = workDatabase;
        this.b0 = workDatabase.t();
        this.c0 = workDatabase.f();
        this.d0 = (ArrayList) qi4Var.X;
    }

    public final void a(w42 w42Var) {
        boolean z = w42Var instanceof v42;
        q65 q65Var = this.T;
        if (!z) {
            if (w42Var instanceof u42) {
                z62.d().getClass();
                c();
                return;
            }
            z62.d().getClass();
            if (q65Var.c()) {
                d();
                return;
            } else {
                g();
                return;
            }
        }
        z62.d().getClass();
        if (q65Var.c()) {
            d();
            return;
        }
        rt0 rt0Var = this.c0;
        String str = this.S;
        r65 r65Var = this.b0;
        WorkDatabase workDatabase = this.a0;
        workDatabase.c();
        try {
            r65Var.o(3, str);
            r65Var.n(str, ((v42) this.W).a);
            this.Y.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayListT = rt0Var.t(str);
            int size = arrayListT.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListT.get(i);
                i++;
                String str2 = (String) obj;
                if (r65Var.g(str2) == 5) {
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) rt0Var.S;
                    gn3 gn3VarF = gn3.f(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                    if (str2 == null) {
                        gn3VarF.H(1);
                    } else {
                        gn3VarF.h(1, str2);
                    }
                    workDatabase_Impl.b();
                    Cursor cursorM = workDatabase_Impl.m(gn3VarF);
                    try {
                        boolean z2 = cursorM.moveToFirst() && cursorM.getInt(0) != 0;
                        cursorM.close();
                        gn3VarF.k();
                        if (z2) {
                            z62.d().getClass();
                            r65Var.o(1, str2);
                            r65Var.m(jCurrentTimeMillis, str2);
                        }
                    } catch (Throwable th) {
                        cursorM.close();
                        gn3VarF.k();
                        throw th;
                    }
                }
            }
            workDatabase.o();
            workDatabase.k();
            e(false);
        } catch (Throwable th2) {
            workDatabase.k();
            e(false);
            throw th2;
        }
    }

    public final void b() {
        if (h()) {
            return;
        }
        this.a0.c();
        try {
            int iG = this.b0.g(this.S);
            this.a0.s().h(this.S);
            if (iG == 0) {
                e(false);
            } else if (iG == 2) {
                a(this.W);
            } else if (!cd2.d(iG)) {
                this.h0 = -512;
                c();
            }
            this.a0.o();
        } finally {
            this.a0.k();
        }
    }

    public final void c() {
        String str = this.S;
        r65 r65Var = this.b0;
        WorkDatabase workDatabase = this.a0;
        workDatabase.c();
        try {
            r65Var.o(1, str);
            this.Y.getClass();
            r65Var.m(System.currentTimeMillis(), str);
            r65Var.l(this.T.v, str);
            r65Var.k(-1L, str);
            workDatabase.o();
        } finally {
            workDatabase.k();
            e(true);
        }
    }

    public final void d() {
        String str = this.S;
        r65 r65Var = this.b0;
        WorkDatabase workDatabase = this.a0;
        workDatabase.c();
        try {
            this.Y.getClass();
            r65Var.m(System.currentTimeMillis(), str);
            WorkDatabase_Impl workDatabase_Impl = r65Var.a;
            r65Var.o(1, str);
            workDatabase_Impl.b();
            q74 q74Var = r65Var.j;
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
                workDatabase_Impl.k();
                q74Var.d(we1VarA);
                r65Var.l(this.T.v, str);
                workDatabase_Impl.b();
                q74 q74Var2 = r65Var.f;
                we1 we1VarA2 = q74Var2.a();
                if (str == null) {
                    we1VarA2.H(1);
                } else {
                    we1VarA2.h(1, str);
                }
                workDatabase_Impl.c();
                try {
                    we1VarA2.a();
                    workDatabase_Impl.o();
                    workDatabase_Impl.k();
                    q74Var2.d(we1VarA2);
                    r65Var.k(-1L, str);
                    workDatabase.o();
                    workDatabase.k();
                    e(false);
                } catch (Throwable th) {
                    workDatabase_Impl.k();
                    q74Var2.d(we1VarA2);
                    throw th;
                }
            } catch (Throwable th2) {
                workDatabase_Impl.k();
                q74Var.d(we1VarA);
                throw th2;
            }
        } catch (Throwable th3) {
            workDatabase.k();
            e(false);
            throw th3;
        }
    }

    public final void e(boolean z) {
        this.a0.c();
        try {
            r65 r65VarT = this.a0.t();
            r65VarT.getClass();
            gn3 gn3VarF = gn3.f(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
            WorkDatabase_Impl workDatabase_Impl = r65VarT.a;
            workDatabase_Impl.b();
            Cursor cursorM = workDatabase_Impl.m(gn3VarF);
            try {
                boolean z2 = cursorM.moveToFirst() && cursorM.getInt(0) != 0;
                cursorM.close();
                gn3VarF.k();
                if (!z2) {
                    hw2.a(this.R, RescheduleReceiver.class, false);
                }
                if (z) {
                    this.b0.o(1, this.S);
                    this.b0.p(this.h0, this.S);
                    this.b0.k(-1L, this.S);
                }
                this.a0.o();
                this.a0.k();
                this.f0.i(Boolean.valueOf(z));
            } catch (Throwable th) {
                cursorM.close();
                gn3VarF.k();
                throw th;
            }
        } catch (Throwable th2) {
            this.a0.k();
            throw th2;
        }
    }

    public final void f() {
        if (this.b0.g(this.S) == 2) {
            z62.d().getClass();
            e(true);
        } else {
            z62.d().getClass();
            e(false);
        }
    }

    public final void g() {
        String str = this.S;
        WorkDatabase workDatabase = this.a0;
        workDatabase.c();
        try {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            while (true) {
                boolean zIsEmpty = linkedList.isEmpty();
                r65 r65Var = this.b0;
                if (zIsEmpty) {
                    mm0 mm0Var = ((t42) this.W).a;
                    r65Var.l(this.T.v, str);
                    r65Var.n(str, mm0Var);
                    workDatabase.o();
                    return;
                }
                String str2 = (String) linkedList.remove();
                if (r65Var.g(str2) != 6) {
                    r65Var.o(4, str2);
                }
                linkedList.addAll(this.c0.t(str2));
            }
        } finally {
            workDatabase.k();
            e(false);
        }
    }

    public final boolean h() {
        if (this.h0 == -256) {
            return false;
        }
        z62.d().getClass();
        int iG = this.b0.g(this.S);
        if (iG == 0) {
            e(false);
            return true;
        }
        e(!cd2.d(iG));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: all -> 0x0069, TryCatch #4 {all -> 0x0069, blocks: (B:13:0x004e, B:16:0x0058, B:21:0x006c, B:23:0x0072, B:25:0x0076, B:35:0x00a1, B:30:0x007f, B:32:0x0090), top: B:110:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0090 A[Catch: all -> 0x0069, TRY_LEAVE, TryCatch #4 {all -> 0x0069, blocks: (B:13:0x004e, B:16:0x0058, B:21:0x006c, B:23:0x0072, B:25:0x0076, B:35:0x00a1, B:30:0x007f, B:32:0x0090), top: B:110:0x004e }] */
    @Override // java.lang.Runnable
    public final void run() {
        wu1 wu1Var;
        StringBuilder sb = new StringBuilder("Work [ id=");
        String str = this.S;
        sb.append(str);
        sb.append(", tags={ ");
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        boolean z = true;
        int i = 0;
        boolean z2 = true;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            if (z2) {
                z2 = false;
            } else {
                sb.append(", ");
            }
            sb.append(str2);
        }
        sb.append(" } ]");
        this.e0 = sb.toString();
        q65 q65Var = this.T;
        if (h()) {
            return;
        }
        WorkDatabase workDatabase = this.a0;
        workDatabase.c();
        try {
            int i2 = q65Var.b;
            String str3 = q65Var.d;
            mm0 mm0VarA = q65Var.e;
            String str4 = q65Var.c;
            if (i2 != 1) {
                f();
                workDatabase.o();
                z62.d().getClass();
                workDatabase.k();
                return;
            }
            if (q65Var.c()) {
                this.Y.getClass();
                if (System.currentTimeMillis() < q65Var.a()) {
                    z62.d().getClass();
                    e(true);
                    workDatabase.o();
                    workDatabase.k();
                    return;
                }
            } else {
                if (q65Var.b == 1 && q65Var.k > 0) {
                    this.Y.getClass();
                    if (System.currentTimeMillis() < q65Var.a()) {
                        z62.d().getClass();
                        e(true);
                        workDatabase.o();
                        workDatabase.k();
                        return;
                    }
                }
            }
            workDatabase.o();
            workDatabase.k();
            boolean zC = q65Var.c();
            r65 r65Var = this.b0;
            String str5 = i0;
            hg0 hg0Var = this.X;
            if (!zC) {
                ((df6) hg0Var.i).getClass();
                xv1.f(str3, "className");
                String str6 = xu1.a;
                try {
                    Object objNewInstance = Class.forName(str3).getDeclaredConstructor(null).newInstance(null);
                    xv1.d(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
                    wu1Var = (wu1) objNewInstance;
                } catch (Exception e) {
                    z62.d().b(xu1.a, "Trouble instantiating ".concat(str3), e);
                    wu1Var = null;
                }
                if (wu1Var == null) {
                    z62.d().a(str5, "Could not create Input Merger ".concat(str3));
                    g();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(mm0VarA);
                WorkDatabase_Impl workDatabase_Impl = r65Var.a;
                gn3 gn3VarF = gn3.f(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                if (str == null) {
                    gn3VarF.H(1);
                } else {
                    gn3VarF.h(1, str);
                }
                workDatabase_Impl.b();
                Cursor cursorM = workDatabase_Impl.m(gn3VarF);
                try {
                    ArrayList arrayList3 = new ArrayList(cursorM.getCount());
                    while (cursorM.moveToNext()) {
                        arrayList3.add(mm0.a(cursorM.isNull(0) ? null : cursorM.getBlob(0)));
                    }
                    cursorM.close();
                    gn3VarF.k();
                    arrayList2.addAll(arrayList3);
                    mm0VarA = wu1Var.a(arrayList2);
                } catch (Throwable th) {
                    cursorM.close();
                    gn3VarF.k();
                    throw th;
                }
            }
            UUID uuidFromString = UUID.fromString(str);
            ExecutorService executorService = (ExecutorService) hg0Var.e;
            x65 x65Var = (x65) hg0Var.h;
            eb3 eb3Var = this.Z;
            i65 i65Var = this.V;
            c65 c65Var = new c65(workDatabase, eb3Var, i65Var);
            WorkerParameters workerParameters = new WorkerParameters();
            workerParameters.a = uuidFromString;
            workerParameters.b = mm0VarA;
            new HashSet(arrayList);
            workerParameters.c = executorService;
            workerParameters.d = i65Var;
            workerParameters.e = x65Var;
            if (this.U == null) {
                x65Var.getClass();
                this.U = x65.a(this.R, str4, workerParameters);
            }
            x42 x42Var = this.U;
            if (x42Var == null) {
                z62.d().a(str5, "Could not create Worker " + str4);
                g();
                return;
            }
            if (x42Var.U) {
                z62.d().a(str5, "Received an already-used Worker " + str4 + "; Worker Factory should return new instances");
                g();
                return;
            }
            x42Var.U = true;
            workDatabase.c();
            try {
                if (r65Var.g(str) == 1) {
                    r65Var.o(2, str);
                    WorkDatabase_Impl workDatabase_Impl2 = r65Var.a;
                    workDatabase_Impl2.b();
                    q74 q74Var = r65Var.i;
                    we1 we1VarA = q74Var.a();
                    if (str == null) {
                        we1VarA.H(1);
                    } else {
                        we1VarA.h(1, str);
                    }
                    workDatabase_Impl2.c();
                    try {
                        we1VarA.a();
                        workDatabase_Impl2.o();
                        workDatabase_Impl2.k();
                        q74Var.d(we1VarA);
                        r65Var.p(-256, str);
                    } catch (Throwable th2) {
                        workDatabase_Impl2.k();
                        q74Var.d(we1VarA);
                        throw th2;
                    }
                } else {
                    z = false;
                }
                workDatabase.o();
                workDatabase.k();
                if (!z) {
                    f();
                    return;
                }
                if (h()) {
                    return;
                }
                a65 a65Var = new a65(this.R, this.T, this.U, c65Var, this.V);
                ((jw1) i65Var.d).execute(a65Var);
                eu3 eu3Var = a65Var.R;
                my3 my3Var = new my3(this, eu3Var, 19);
                rv0 rv0Var = new rv0(4);
                eu3 eu3Var2 = this.g0;
                eu3Var2.a(my3Var, rv0Var);
                boolean z3 = false;
                eu3Var.a(new kg1(12, this, eu3Var, z3), (jw1) i65Var.d);
                eu3Var2.a(new lg1(14, this, this.e0, z3), (id) i65Var.a);
            } catch (Throwable th3) {
                workDatabase.k();
                throw th3;
            }
        } catch (Throwable th4) {
            workDatabase.k();
            throw th4;
        }
    }
}
