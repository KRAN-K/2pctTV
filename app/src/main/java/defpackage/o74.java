package defpackage;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class o74 {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public o74(Handler handler) {
        this.a = handler;
    }

    public static n74 b() {
        n74 n74Var;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                n74Var = arrayList.isEmpty() ? new n74() : (n74) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return n74Var;
    }

    public final n74 a(int i, Object obj) {
        n74 n74VarB = b();
        n74VarB.a = this.a.obtainMessage(i, obj);
        return n74VarB;
    }

    public final boolean c(Runnable runnable) {
        return this.a.post(runnable);
    }

    public final void d(int i) {
        r26.c(i != 0);
        this.a.removeMessages(i);
    }

    public final boolean e(int i) {
        return this.a.sendEmptyMessage(i);
    }
}
