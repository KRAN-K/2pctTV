package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x65 {
    public static final String a = z62.e("WorkerFactory");

    public static x42 a(Context context, String str, WorkerParameters workerParameters) {
        Class clsAsSubclass;
        String str2 = a;
        x42 x42Var = null;
        try {
            clsAsSubclass = Class.forName(str).asSubclass(x42.class);
        } catch (Throwable th) {
            z62.d().b(str2, "Invalid class: " + str, th);
            clsAsSubclass = null;
        }
        if (clsAsSubclass != null) {
            try {
                x42Var = (x42) clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            } catch (Throwable th2) {
                z62.d().b(str2, "Could not instantiate " + str, th2);
            }
        }
        if (x42Var == null || !x42Var.U) {
            return x42Var;
        }
        throw new IllegalStateException(cd2.B("WorkerFactory (", x65.class.getName(), ") returned an instance of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
    }
}
