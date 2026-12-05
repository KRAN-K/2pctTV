package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class qd {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, xd xdVar) {
        Objects.requireNonNull(xdVar);
        pd pdVar = new pd(xdVar, 0);
        u2.h(obj).registerOnBackInvokedCallback(1000000, pdVar);
        return pdVar;
    }

    public static void c(Object obj, Object obj2) {
        u2.h(obj).unregisterOnBackInvokedCallback(u2.d(obj2));
    }
}
