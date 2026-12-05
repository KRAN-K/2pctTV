package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jt3 implements lt3 {
    public final SessionConfiguration a;
    public final List b;

    public jt3(ArrayList arrayList, ds3 ds3Var, b20 b20Var) {
        tv2 tv2Var;
        SessionConfiguration sessionConfiguration = new SessionConfiguration(0, mt3.a(arrayList), ds3Var, b20Var);
        this.a = sessionConfiguration;
        List<OutputConfiguration> outputConfigurations = sessionConfiguration.getOutputConfigurations();
        ArrayList arrayList2 = new ArrayList(outputConfigurations.size());
        for (OutputConfiguration outputConfiguration : outputConfigurations) {
            if (outputConfiguration == null) {
                tv2Var = null;
            } else {
                int i = Build.VERSION.SDK_INT;
                tv2Var = new tv2(i >= 33 ? new aw2(outputConfiguration) : i >= 28 ? new zv2(new yv2(outputConfiguration)) : i >= 26 ? new xv2(new wv2(outputConfiguration)) : new vv2(new uv2(outputConfiguration)));
            }
            arrayList2.add(tv2Var);
        }
        this.b = Collections.unmodifiableList(arrayList2);
    }

    @Override // defpackage.lt3
    public final Object a() {
        return this.a;
    }

    @Override // defpackage.lt3
    public final ru1 b() {
        return ru1.a(this.a.getInputConfiguration());
    }

    @Override // defpackage.lt3
    public final Executor c() {
        return this.a.getExecutor();
    }

    @Override // defpackage.lt3
    public final int d() {
        return this.a.getSessionType();
    }

    @Override // defpackage.lt3
    public final CameraCaptureSession.StateCallback e() {
        return this.a.getStateCallback();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jt3) {
            return Objects.equals(this.a, ((jt3) obj).a);
        }
        return false;
    }

    @Override // defpackage.lt3
    public final List f() {
        return this.b;
    }

    @Override // defpackage.lt3
    public final void g(CaptureRequest captureRequest) {
        this.a.setSessionParameters(captureRequest);
    }

    @Override // defpackage.lt3
    public final void h(ru1 ru1Var) {
        this.a.setInputConfiguration(ru1Var.a.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
