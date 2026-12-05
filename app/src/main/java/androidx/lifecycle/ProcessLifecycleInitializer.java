package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.ab3;
import defpackage.ah2;
import defpackage.j21;
import defpackage.mu1;
import defpackage.q22;
import defpackage.x22;
import defpackage.xv1;
import defpackage.y22;
import defpackage.za3;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements mu1 {
    @Override // defpackage.mu1
    public final List a() {
        return j21.R;
    }

    @Override // defpackage.mu1
    public final Object b(Context context) {
        xv1.f(context, "context");
        ah2 ah2VarK = ah2.K(context);
        xv1.e(ah2VarK, "getInstance(...)");
        if (!((HashSet) ah2VarK.S).contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!y22.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            xv1.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new x22());
        }
        ab3 ab3Var = ab3.Z;
        ab3Var.getClass();
        ab3Var.V = new Handler();
        ab3Var.W.d(q22.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        xv1.d(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new za3(ab3Var));
        return ab3Var;
    }
}
