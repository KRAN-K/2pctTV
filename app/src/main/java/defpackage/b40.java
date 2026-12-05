package defpackage;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b40 implements Runnable {
    public final h93 R = new h93(1);
    public final /* synthetic */ int S;
    public final /* synthetic */ g65 T;
    public final /* synthetic */ Object U;

    public b40(g65 g65Var, Object obj, int i) {
        this.S = i;
        this.T = g65Var;
        this.U = obj;
    }

    public static void a(g65 g65Var, String str) {
        y65 y65VarB;
        WorkDatabase workDatabase = g65Var.e;
        r65 r65VarT = workDatabase.t();
        rt0 rt0VarF = workDatabase.f();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            int iG = r65VarT.g(str2);
            if (iG != 3 && iG != 4) {
                WorkDatabase_Impl workDatabase_Impl = r65VarT.a;
                workDatabase_Impl.b();
                q74 q74Var = r65VarT.e;
                we1 we1VarA = q74Var.a();
                if (str2 == null) {
                    we1VarA.H(1);
                } else {
                    we1VarA.h(1, str2);
                }
                workDatabase_Impl.c();
                try {
                    we1VarA.a();
                    workDatabase_Impl.o();
                    workDatabase_Impl.k();
                    q74Var.d(we1VarA);
                } catch (Throwable th) {
                    workDatabase_Impl.k();
                    q74Var.d(we1VarA);
                    throw th;
                }
            }
            linkedList.addAll(rt0VarF.t(str2));
        }
        eb3 eb3Var = g65Var.h;
        synchronized (eb3Var.k) {
            z62.d().getClass();
            eb3Var.i.add(str);
            y65VarB = eb3Var.b(str);
        }
        eb3.d(y65VarB, 1);
        Iterator it = g65Var.g.iterator();
        while (it.hasNext()) {
            ((jp3) it.next()).d(str);
        }
    }

    public final void b() {
        switch (this.S) {
            case 0:
                g65 g65Var = this.T;
                WorkDatabase workDatabase = g65Var.e;
                workDatabase.c();
                try {
                    a(g65Var, ((UUID) this.U).toString());
                    workDatabase.o();
                    workDatabase.k();
                    np3.b(g65Var.d, g65Var.e, g65Var.g);
                    return;
                } catch (Throwable th) {
                    workDatabase.k();
                    throw th;
                }
            default:
                g65 g65Var2 = this.T;
                WorkDatabase workDatabase2 = g65Var2.e;
                workDatabase2.c();
                try {
                    ArrayList arrayListH = workDatabase2.t().h((String) this.U);
                    int size = arrayListH.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayListH.get(i);
                        i++;
                        a(g65Var2, (String) obj);
                    }
                    workDatabase2.o();
                    return;
                } finally {
                    workDatabase2.k();
                }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        h93 h93Var = this.R;
        try {
            b();
            h93Var.m(h93.U);
        } catch (Throwable th) {
            h93Var.m(new dv2(th));
        }
    }
}
