package defpackage;

import android.webkit.ValueCallback;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i35 implements ValueCallback {
    public final /* synthetic */ f40 a;

    public i35(f40 f40Var) {
        this.a = f40Var;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        Object objA;
        String str = (String) obj;
        f40 f40Var = this.a;
        if (f40Var.a()) {
            List list = j35.a;
            Object objU = null;
            if (str != null && !c24.J(str) && !str.equals("null")) {
                try {
                    Object objE = new ww1(str).e();
                    objA = objE instanceof String ? (String) objE : null;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                objU = (String) (objA instanceof dm3 ? null : objA);
                if (objU == null) {
                    objU = c24.U(c24.p0(str).toString(), "\"");
                }
            }
            f40Var.resumeWith(objU);
        }
    }
}
