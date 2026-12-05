package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.ah2;
import defpackage.d32;
import defpackage.f32;
import defpackage.mu1;
import defpackage.n11;
import defpackage.o11;
import defpackage.q11;
import defpackage.tb1;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements mu1 {
    @Override // defpackage.mu1
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.mu1
    public final Object b(Context context) {
        Object objF;
        tb1 tb1Var = new tb1(new q11(context, 0));
        tb1Var.a = 1;
        if (n11.k == null) {
            synchronized (n11.j) {
                try {
                    if (n11.k == null) {
                        n11.k = new n11(tb1Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ah2 ah2VarK = ah2.K(context);
        ah2VarK.getClass();
        synchronized (ah2.W) {
            try {
                objF = ((HashMap) ah2VarK.R).get(ProcessLifecycleInitializer.class);
                if (objF == null) {
                    objF = ah2VarK.F(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        f32 f32VarE = ((d32) objF).e();
        f32VarE.a(new o11(this, f32VarE));
        return Boolean.TRUE;
    }
}
