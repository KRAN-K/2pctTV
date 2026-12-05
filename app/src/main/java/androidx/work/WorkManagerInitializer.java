package androidx.work;

import android.content.Context;
import defpackage.g65;
import defpackage.gv1;
import defpackage.hg0;
import defpackage.mu1;
import defpackage.mv5;
import defpackage.z62;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements mu1 {
    static {
        z62.e("WrkMgrInitializer");
    }

    @Override // defpackage.mu1
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.mu1
    public final Object b(Context context) {
        z62.d().getClass();
        hg0 hg0Var = new hg0(new mv5(26));
        synchronized (g65.o) {
            try {
                g65 g65Var = g65.m;
                if (g65Var != null && g65.n != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (g65Var == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (g65.n == null) {
                        g65.n = gv1.c(applicationContext, hg0Var);
                    }
                    g65.m = g65.n;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return g65.e(context);
    }
}
