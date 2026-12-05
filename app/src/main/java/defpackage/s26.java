package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class s26 {
    public static volatile long a;

    public static oh a() throws InterruptedException {
        oh ohVar = oh.l;
        xv1.c(ohVar);
        oh ohVar2 = ohVar.f;
        if (ohVar2 == null) {
            long jNanoTime = System.nanoTime();
            oh.i.await(oh.j, TimeUnit.MILLISECONDS);
            oh ohVar3 = oh.l;
            xv1.c(ohVar3);
            if (ohVar3.f != null || System.nanoTime() - jNanoTime < oh.k) {
                return null;
            }
            return oh.l;
        }
        long jNanoTime2 = ohVar2.g - System.nanoTime();
        if (jNanoTime2 > 0) {
            oh.i.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        oh ohVar4 = oh.l;
        xv1.c(ohVar4);
        ohVar4.f = ohVar2.f;
        ohVar2.f = null;
        return ohVar2;
    }

    public static boolean b(Context context) {
        xv1.f(context, "ctx");
        if (ic3.b(context) >= 0) {
            return true;
        }
        List list = ix2.a;
        if (!ix2.f(context)) {
            return false;
        }
        ic3 ic3Var = ic3.a;
        List<xb3> listE = ic3.e(context);
        if (listE.isEmpty()) {
            return false;
        }
        for (xb3 xb3Var : listE) {
            if (xb3Var.a()) {
                return true;
            }
            ic3 ic3Var2 = ic3.a;
            if (ic3.j(context, xb3Var)) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(Activity activity) {
        xv1.f(activity, "ctx");
        return b(activity) && SystemClock.elapsedRealtime() >= a;
    }
}
