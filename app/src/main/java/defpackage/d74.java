package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d74 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ e74 S;

    public /* synthetic */ d74(e74 e74Var, int i) {
        this.R = i;
        this.S = e74Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                e74 e74Var = this.S;
                e74Var.g(e74Var);
                return;
            default:
                e74 e74Var2 = this.S;
                e74Var2.l("Session call super.close()");
                n26.e(e74Var2.g, "Need to call openCaptureSession before using this API.");
                jl2 jl2Var = e74Var2.b;
                synchronized (jl2Var.b) {
                    ((LinkedHashSet) jl2Var.d).add(e74Var2);
                    break;
                }
                ((CameraCaptureSession) ((sp5) e74Var2.g.S).R).close();
                e74Var2.d.execute(new d74(e74Var2, 0));
                return;
        }
    }
}
