package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class i96 {
    public static final void a(f40 f40Var, qj0 qj0Var, boolean z) {
        Object obj = f40.X.get(f40Var);
        Throwable thG = f40Var.g(obj);
        Object objA = thG != null ? o56.a(thG) : f40Var.h(obj);
        if (!z) {
            qj0Var.resumeWith(objA);
            return;
        }
        xv1.d(qj0Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        gw0 gw0Var = (gw0) qj0Var;
        sj0 sj0Var = gw0Var.V;
        Object obj2 = gw0Var.X;
        kk0 context = sj0Var.getContext();
        Object objD = nk5.d(context, obj2);
        nu4 nu4VarD = objD != nk5.R ? a86.d(sj0Var, context, objD) : null;
        try {
            sj0Var.resumeWith(objA);
        } finally {
            if (nu4VarD == null || nu4VarD.f0()) {
                nk5.c(context, objD);
            }
        }
    }

    public static void b(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            mi4.a(view, charSequence);
            return;
        }
        oi4 oi4Var = oi4.b0;
        if (oi4Var != null && oi4Var.R == view) {
            oi4.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new oi4(view, charSequence);
            return;
        }
        oi4 oi4Var2 = oi4.c0;
        if (oi4Var2 != null && oi4Var2.R == view) {
            oi4Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
