package defpackage;

import android.content.Context;
import android.util.Base64;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zn5 extends gq5 {
    public static final lm0 i = new lm0(2);
    public final Context h;

    public zn5(sm5 sm5Var, sb6 sb6Var, int i2, Context context) {
        super(sm5Var, "joxZSCFIfSio2J1Z0g3HMtlcDGNvogfMyrj1e2b+qPNv6DXnDVXfwkgCXW9zFWFC", "iJiFXDBrMwFOGpG8WmWNKc3sGwXbWv8N6fPQac0mMm0=", sb6Var, i2, 29);
        this.h = context;
    }

    @Override // defpackage.gq5
    public final void a() {
        sb6 sb6Var = this.d;
        if (sb6Var.T) {
            sb6Var.h();
            sb6Var.T = false;
        }
        uc5.u0((uc5) sb6Var.S, "E");
        AtomicReference atomicReferenceB = i.b(this.h.getPackageName());
        if (atomicReferenceB.get() == null) {
            synchronized (atomicReferenceB) {
                try {
                    if (atomicReferenceB.get() == null) {
                        atomicReferenceB.set((String) this.e.invoke(null, this.h));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        String str = (String) atomicReferenceB.get();
        synchronized (this.d) {
            sb6 sb6Var2 = this.d;
            String strEncodeToString = Base64.encodeToString(str.getBytes(), 11);
            if (sb6Var2.T) {
                sb6Var2.h();
                sb6Var2.T = false;
            }
            uc5.u0((uc5) sb6Var2.S, strEncodeToString);
        }
    }
}
