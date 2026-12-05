package defpackage;

import android.util.ArrayMap;
import java.util.HashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h00 extends m10 {
    public final /* synthetic */ int a = 0;
    public Object b;
    public Object c;

    public /* synthetic */ h00() {
    }

    @Override // defpackage.m10
    public void a(int i) {
        switch (this.a) {
            case 0:
                for (m10 m10Var : (HashSet) this.b) {
                    try {
                        ((Executor) ((ArrayMap) this.c).get(m10Var)).execute(new oj(m10Var, i, 1));
                    } catch (RejectedExecutionException e) {
                        ej5.c("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e);
                    }
                }
                break;
        }
    }

    @Override // defpackage.m10
    public final void b(int i, s10 s10Var) {
        switch (this.a) {
            case 0:
                for (m10 m10Var : (HashSet) this.b) {
                    try {
                        ((Executor) ((ArrayMap) this.c).get(m10Var)).execute(new k7(m10Var, i, s10Var, 2));
                    } catch (RejectedExecutionException e) {
                        ej5.c("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e);
                    }
                }
                break;
            default:
                ((wz) this.b).a(null);
                ((v20) this.c).k(this);
                break;
        }
    }

    @Override // defpackage.m10
    public void c(int i, rv5 rv5Var) {
        switch (this.a) {
            case 0:
                for (m10 m10Var : (HashSet) this.b) {
                    try {
                        ((Executor) ((ArrayMap) this.c).get(m10Var)).execute(new k7(m10Var, i, rv5Var, 1));
                    } catch (RejectedExecutionException e) {
                        ej5.c("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e);
                    }
                }
                break;
        }
    }

    public h00(wz wzVar, v20 v20Var) {
        this.b = wzVar;
        this.c = v20Var;
    }
}
