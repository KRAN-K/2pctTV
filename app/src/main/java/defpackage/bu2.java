package defpackage;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bu2 {
    public static final bu2 a = new bu2();

    public final OnBackInvokedCallback a(bf1 bf1Var) {
        xv1.f(bf1Var, "onBackInvoked");
        return new pd(bf1Var, 2);
    }

    public final void b(Object obj, int i, Object obj2) {
        xv1.f(obj, "dispatcher");
        xv1.f(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        xv1.f(obj, "dispatcher");
        xv1.f(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
