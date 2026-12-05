package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class et3 extends dt3 {
    public static et3 d(xv4 xv4Var, Size size) {
        if (((i10) xv4Var.b(xv4.H, null)) == null) {
            throw new IllegalStateException("Implementation is missing option unpacker for " + ((String) xv4Var.b(c94.C, xv4Var.toString())));
        }
        et3 et3Var = new et3();
        it3 it3Var = (it3) xv4Var.b(xv4.F, null);
        mv2 mv2Var = mv2.T;
        int i = it3.a().g.c;
        if (it3Var != null) {
            i = it3Var.g.c;
            for (CameraDevice.StateCallback stateCallback : it3Var.c) {
                ArrayList arrayList = et3Var.c;
                if (!arrayList.contains(stateCallback)) {
                    arrayList.add(stateCallback);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback2 : it3Var.d) {
                ArrayList arrayList2 = et3Var.d;
                if (!arrayList2.contains(stateCallback2)) {
                    arrayList2.add(stateCallback2);
                }
            }
            et3Var.b.a(it3Var.g.d);
            mv2Var = it3Var.g.b;
        }
        m40 m40Var = et3Var.b;
        m40Var.getClass();
        m40Var.U = co2.k(mv2Var);
        if (xv4Var instanceof z93) {
            Rational rational = aa3.a;
            if (((PreviewPixelHDRnetQuirk) vu0.a.h(PreviewPixelHDRnetQuirk.class)) != null && !aa3.a.equals(new Rational(size.getWidth(), size.getHeight()))) {
                co2 co2VarJ = co2.j();
                co2VarJ.m(h10.L(CaptureRequest.TONEMAP_MODE), 2);
                et3Var.b.c(new h10(mv2.d(co2VarJ), 15));
            }
        }
        et3Var.b.R = ((Integer) xv4Var.b(h10.U, Integer.valueOf(i))).intValue();
        CameraDevice.StateCallback stateCallback3 = (CameraDevice.StateCallback) xv4Var.b(h10.W, new r20());
        ArrayList arrayList3 = et3Var.c;
        if (!arrayList3.contains(stateCallback3)) {
            arrayList3.add(stateCallback3);
        }
        CameraCaptureSession.StateCallback stateCallback4 = (CameraCaptureSession.StateCallback) xv4Var.b(h10.X, new c20());
        ArrayList arrayList4 = et3Var.d;
        if (!arrayList4.contains(stateCallback4)) {
            arrayList4.add(stateCallback4);
        }
        l40 l40Var = new l40((CameraCaptureSession.CaptureCallback) xv4Var.b(h10.Y, new b10()));
        et3Var.b.b(l40Var);
        ArrayList arrayList5 = et3Var.e;
        if (!arrayList5.contains(l40Var)) {
            arrayList5.add(l40Var);
        }
        pl plVar = xv4.P;
        Integer num = (Integer) xv4Var.b(plVar, 0);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            m40 m40Var2 = et3Var.b;
            m40Var2.getClass();
            if (iIntValue != 0) {
                ((co2) m40Var2.U).m(plVar, num);
            }
        }
        int iB = xv4Var.B();
        if (iB != 0) {
            m40 m40Var3 = et3Var.b;
            m40Var3.getClass();
            if (iB != 0) {
                ((co2) m40Var3.U).m(xv4.O, Integer.valueOf(iB));
            }
        }
        co2 co2VarJ2 = co2.j();
        pl plVar2 = h10.Z;
        co2VarJ2.m(plVar2, (String) xv4Var.b(plVar2, null));
        pl plVar3 = h10.V;
        Long l = (Long) xv4Var.b(plVar3, -1L);
        l.getClass();
        co2VarJ2.m(plVar3, l);
        et3Var.b.c(co2VarJ2);
        et3Var.b.c(hn3.s(xv4Var).m());
        return et3Var;
    }

    public final void a(gg0 gg0Var) {
        this.b.c(gg0Var);
    }

    public final void b(zs0 zs0Var, e01 e01Var, int i) {
        qc0 qc0VarA = lm.a(zs0Var);
        if (e01Var == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        qc0VarA.W = e01Var;
        qc0VarA.U = Integer.valueOf(i);
        this.a.add(qc0VarA.b());
        ((HashSet) this.b.T).add(zs0Var);
    }

    public final it3 c() {
        return new it3(new ArrayList(this.a), new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.e), this.b.d(), this.f, this.g, this.h);
    }
}
