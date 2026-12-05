package androidx.recyclerview.widget;

import android.os.Trace;
import defpackage.be2;
import defpackage.mh3;
import defpackage.oa0;
import defpackage.tg1;
import defpackage.wi4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {
    public static final ThreadLocal V = new ThreadLocal();
    public static final be2 W = new be2(22);
    public ArrayList R;
    public long S;
    public long T;
    public ArrayList U;

    public static g c(RecyclerView recyclerView, int i, long j) {
        int iB = recyclerView.W.B();
        for (int i2 = 0; i2 < iB; i2++) {
            g gVarN = RecyclerView.N(recyclerView.W.A(i2));
            if (gVarN.mPosition == i && !gVarN.isInvalid()) {
                return null;
            }
        }
        f fVar = recyclerView.T;
        try {
            recyclerView.V();
            g gVarL = fVar.l(i, j);
            if (gVarL != null) {
                if (!gVarL.isBound() || gVarL.isInvalid()) {
                    fVar.a(gVarL, false);
                } else {
                    fVar.i(gVarL.itemView);
                }
            }
            return gVarL;
        } finally {
            recyclerView.W(false);
        }
    }

    public final void a(int i, RecyclerView recyclerView, int i2) {
        if (recyclerView.n0) {
            if (RecyclerView.t1 && !this.R.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.S == 0) {
                this.S = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        oa0 oa0Var = recyclerView.Y0;
        oa0Var.a = i;
        oa0Var.b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    public final void b(long j) {
        tg1 tg1Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        tg1 tg1Var2;
        ArrayList arrayList = this.U;
        ArrayList arrayList2 = this.R;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            oa0 oa0Var = recyclerView3.Y0;
            if (windowVisibility == 0) {
                oa0Var.c(recyclerView3, false);
                i += oa0Var.d;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                oa0 oa0Var2 = recyclerView4.Y0;
                int iAbs = Math.abs(oa0Var2.b) + Math.abs(oa0Var2.a);
                for (int i5 = 0; i5 < oa0Var2.d * 2; i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        tg1Var2 = new tg1();
                        arrayList.add(tg1Var2);
                    } else {
                        tg1Var2 = (tg1) arrayList.get(i3);
                    }
                    int[] iArr = oa0Var2.c;
                    int i6 = iArr[i5 + 1];
                    tg1Var2.a = i6 <= iAbs;
                    tg1Var2.b = iAbs;
                    tg1Var2.c = i6;
                    tg1Var2.d = recyclerView4;
                    tg1Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, W);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (tg1Var = (tg1) arrayList.get(i7)).d) != null; i7++) {
            g gVarC = c(recyclerView, tg1Var.e, tg1Var.a ? Long.MAX_VALUE : j);
            if (gVarC != null && gVarC.mNestedRecyclerView != null && gVarC.isBound() && !gVarC.isInvalid() && (recyclerView2 = gVarC.mNestedRecyclerView.get()) != null) {
                if (recyclerView2.y0 && recyclerView2.W.B() != 0) {
                    f fVar = recyclerView2.T;
                    d dVar = recyclerView2.H0;
                    if (dVar != null) {
                        dVar.e();
                    }
                    e eVar = recyclerView2.h0;
                    if (eVar != null) {
                        eVar.v0(fVar);
                        recyclerView2.h0.w0(fVar);
                    }
                    fVar.a.clear();
                    fVar.g();
                }
                oa0 oa0Var3 = recyclerView2.Y0;
                oa0Var3.c(recyclerView2, true);
                if (oa0Var3.d != 0) {
                    try {
                        int i8 = wi4.a;
                        Trace.beginSection("RV Nested Prefetch");
                        mh3 mh3Var = recyclerView2.Z0;
                        c cVar = recyclerView2.g0;
                        mh3Var.d = 1;
                        mh3Var.e = cVar.getItemCount();
                        mh3Var.g = false;
                        mh3Var.h = false;
                        mh3Var.i = false;
                        for (int i9 = 0; i9 < oa0Var3.d * 2; i9 += 2) {
                            c(recyclerView2, oa0Var3.c[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = wi4.a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            tg1Var.a = false;
            tg1Var.b = 0;
            tg1Var.c = 0;
            tg1Var.d = null;
            tg1Var.e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.R;
        try {
            int i = wi4.a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.T);
                }
            }
            this.S = 0L;
        } finally {
            this.S = 0L;
            int i3 = wi4.a;
            Trace.endSection();
        }
    }
}
