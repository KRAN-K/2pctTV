package defpackage;

import android.os.Looper;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class q86 {
    public static Object a(g94 g94Var) throws InterruptedException {
        k26.g("Must not be called on the main application thread");
        k26.f();
        k26.i(g94Var, "Task must not be null");
        if (g94Var.k()) {
            return j(g94Var);
        }
        yb4 yb4Var = new yb4(7);
        Executor executor = j94.b;
        g94Var.f(executor, yb4Var);
        g94Var.e(executor, yb4Var);
        g94Var.a(executor, yb4Var);
        ((CountDownLatch) yb4Var.S).await();
        return j(g94Var);
    }

    public static Object b(g94 g94Var, long j, TimeUnit timeUnit) throws TimeoutException {
        k26.g("Must not be called on the main application thread");
        k26.f();
        k26.i(g94Var, "Task must not be null");
        k26.i(timeUnit, "TimeUnit must not be null");
        if (g94Var.k()) {
            return j(g94Var);
        }
        yb4 yb4Var = new yb4(7);
        Executor executor = j94.b;
        g94Var.f(executor, yb4Var);
        g94Var.e(executor, yb4Var);
        g94Var.a(executor, yb4Var);
        if (((CountDownLatch) yb4Var.S).await(j, timeUnit)) {
            return j(g94Var);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static void c(bn0 bn0Var) {
        if (bn0Var != null) {
            try {
                bn0Var.close();
            } catch (IOException unused) {
            }
        }
    }

    public static pi6 d(Exception exc) {
        pi6 pi6Var = new pi6();
        pi6Var.m(exc);
        return pi6Var;
    }

    public static pi6 e(Object obj) {
        pi6 pi6Var = new pi6();
        pi6Var.n(obj);
        return pi6Var;
    }

    public static byte[] f(bn0 bn0Var) {
        byte[] bArrCopyOf = new byte[1024];
        int i = 0;
        int i2 = 0;
        while (i != -1) {
            if (i2 == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
            }
            i = bn0Var.read(bArrCopyOf, i2, bArrCopyOf.length - i2);
            if (i != -1) {
                i2 += i;
            }
        }
        return Arrays.copyOf(bArrCopyOf, i2);
    }

    public static pi6 g(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return e(null);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((g94) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        pi6 pi6Var = new pi6();
        vc5 vc5Var = new vc5(collection.size(), pi6Var);
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            g94 g94Var = (g94) it2.next();
            rv0 rv0Var = j94.b;
            g94Var.f(rv0Var, vc5Var);
            g94Var.e(rv0Var, vc5Var);
            g94Var.a(rv0Var, vc5Var);
        }
        return pi6Var;
    }

    public static pi6 h(g94... g94VarArr) {
        if (g94VarArr.length == 0) {
            return e(Collections.EMPTY_LIST);
        }
        List listAsList = Arrays.asList(g94VarArr);
        return (listAsList == null || listAsList.isEmpty()) ? e(Collections.EMPTY_LIST) : g(listAsList).h(j94.a, new f34(listAsList, 11));
    }

    public static pi6 i(g94 g94Var, long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        k26.i(g94Var, "Task must not be null");
        k26.a("Timeout must be positive", j > 0);
        k26.i(timeUnit, "TimeUnit must not be null");
        eg5 eg5Var = new eg5();
        i94 i94Var = new i94(eg5Var);
        ui3 ui3Var = new ui3(Looper.getMainLooper(), 3);
        ui3Var.postDelayed(new ii4(i94Var, 19), timeUnit.toMillis(j));
        g94Var.b(new z75(ui3Var, i94Var, eg5Var));
        return i94Var.a;
    }

    public static Object j(g94 g94Var) throws ExecutionException {
        if (g94Var.l()) {
            return g94Var.j();
        }
        if (((pi6) g94Var).d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(g94Var.i());
    }
}
