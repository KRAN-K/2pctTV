package defpackage;

import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionUriBuilder;
import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class m94 {
    public static final t14 h = new t14(3);
    public static final m94 i;
    public static final Logger j;
    public final f34 a;
    public boolean c;
    public long d;
    public int b = ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final s4 g = new s4(this, 27);

    static {
        String str = kw4.g + " TaskRunner";
        xv1.f(str, "name");
        i = new m94(new f34(new fw4(str, true)));
        Logger logger = Logger.getLogger(m94.class.getName());
        xv1.e(logger, "getLogger(TaskRunner::class.java.name)");
        j = logger;
    }

    public m94(f34 f34Var) {
        this.a = f34Var;
    }

    public static final void a(m94 m94Var, f94 f94Var) {
        byte[] bArr = kw4.a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(f94Var.a);
        try {
            long jA = f94Var.a();
            synchronized (m94Var) {
                m94Var.b(f94Var, jA);
            }
        } finally {
            synchronized (m94Var) {
                m94Var.b(f94Var, -1L);
                threadCurrentThread.setName(name);
            }
        }
    }

    public final void b(f94 f94Var, long j2) {
        byte[] bArr = kw4.a;
        l94 l94Var = f94Var.c;
        xv1.c(l94Var);
        if (l94Var.d != f94Var) {
            throw new IllegalStateException("Check failed.");
        }
        boolean z = l94Var.f;
        l94Var.f = false;
        l94Var.d = null;
        this.e.remove(l94Var);
        if (j2 != -1 && !z && !l94Var.c) {
            l94Var.e(f94Var, j2, true);
        }
        if (l94Var.e.isEmpty()) {
            return;
        }
        this.f.add(l94Var);
    }

    public final f94 c() {
        long j2;
        f94 f94Var;
        boolean z;
        byte[] bArr = kw4.a;
        while (true) {
            ArrayList arrayList = this.f;
            if (arrayList.isEmpty()) {
                return null;
            }
            long jNanoTime = System.nanoTime();
            int size = arrayList.size();
            long jMin = Long.MAX_VALUE;
            int i2 = 0;
            f94 f94Var2 = null;
            while (true) {
                if (i2 >= size) {
                    j2 = jNanoTime;
                    f94Var = null;
                    z = false;
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                f94 f94Var3 = (f94) ((l94) obj).e.get(0);
                j2 = jNanoTime;
                f94Var = null;
                long jMax = Math.max(0L, f94Var3.d - j2);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (f94Var2 != null) {
                        z = true;
                        break;
                    }
                    f94Var2 = f94Var3;
                }
                jNanoTime = j2;
            }
            ArrayList arrayList2 = this.e;
            if (f94Var2 != null) {
                byte[] bArr2 = kw4.a;
                f94Var2.d = -1L;
                l94 l94Var = f94Var2.c;
                xv1.c(l94Var);
                l94Var.e.remove(f94Var2);
                arrayList.remove(l94Var);
                l94Var.d = f94Var2;
                arrayList2.add(l94Var);
                if (z || (!this.c && !arrayList.isEmpty())) {
                    s4 s4Var = this.g;
                    xv1.f(s4Var, "runnable");
                    ((ThreadPoolExecutor) this.a.S).execute(s4Var);
                }
                return f94Var2;
            }
            if (this.c) {
                if (jMin >= this.d - j2) {
                    return f94Var;
                }
                notify();
                return f94Var;
            }
            this.c = true;
            this.d = j2 + jMin;
            try {
                try {
                    long j3 = jMin / 1000000;
                    long j4 = jMin - (1000000 * j3);
                    if (j3 > 0 || jMin > 0) {
                        wait(j3, (int) j4);
                    }
                } catch (InterruptedException unused) {
                    for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
                        ((l94) arrayList2.get(size2)).b();
                    }
                    for (int size3 = arrayList.size() - 1; -1 < size3; size3--) {
                        l94 l94Var2 = (l94) arrayList.get(size3);
                        l94Var2.b();
                        if (l94Var2.e.isEmpty()) {
                            arrayList.remove(size3);
                        }
                    }
                }
                this.c = false;
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
    }

    public final void d(l94 l94Var) {
        xv1.f(l94Var, "taskQueue");
        byte[] bArr = kw4.a;
        if (l94Var.d == null) {
            boolean zIsEmpty = l94Var.e.isEmpty();
            ArrayList arrayList = this.f;
            if (zIsEmpty) {
                arrayList.remove(l94Var);
            } else {
                xv1.f(arrayList, "<this>");
                if (!arrayList.contains(l94Var)) {
                    arrayList.add(l94Var);
                }
            }
        }
        if (this.c) {
            notify();
            return;
        }
        s4 s4Var = this.g;
        xv1.f(s4Var, "runnable");
        ((ThreadPoolExecutor) this.a.S).execute(s4Var);
    }

    public final l94 e() {
        int i2;
        synchronized (this) {
            i2 = this.b;
            this.b = i2 + 1;
        }
        return new l94(this, cd2.l(i2, "Q"));
    }
}
