package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c42 implements s42 {
    public ArrayList R;
    public ArrayList S;
    public final boolean T;
    public final AtomicInteger U;
    public final zz V = f56.a(new qd1(this, 7));
    public wz W;

    public c42(ArrayList arrayList, boolean z, rv0 rv0Var) {
        this.R = arrayList;
        this.S = new ArrayList(arrayList.size());
        this.T = z;
        this.U = new AtomicInteger(arrayList.size());
        a(new s4(this, 15), a66.a());
        if (this.R.isEmpty()) {
            this.W.a(new ArrayList(this.S));
            return;
        }
        for (int i = 0; i < this.R.size(); i++) {
            this.S.add(null);
        }
        ArrayList arrayList2 = this.R;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            s42 s42Var = (s42) arrayList2.get(i2);
            s42Var.a(new af(this, i2, s42Var, 2), rv0Var);
        }
    }

    @Override // defpackage.s42
    public final void a(Runnable runnable, Executor executor) {
        this.V.S.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ArrayList arrayList = this.R;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((s42) obj).cancel(z);
            }
        }
        return this.V.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return (List) this.V.S.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.V.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.V.S.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        ArrayList arrayList = this.R;
        if (arrayList != null && !isDone()) {
            int size = arrayList.size();
            int i = 0;
            loop0: while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                s42 s42Var = (s42) obj;
                while (!s42Var.isDone()) {
                    try {
                        s42Var.get();
                    } catch (Error e) {
                        throw e;
                    } catch (InterruptedException e2) {
                        throw e2;
                    } catch (Throwable unused) {
                        if (this.T) {
                            return (List) this.V.S.get();
                        }
                    }
                }
            }
        }
        return (List) this.V.S.get();
    }
}
