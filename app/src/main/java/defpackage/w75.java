package defpackage;

import android.view.ScaleGestureDetector;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w75 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ x75 a;

    public w75(x75 x75Var) {
        this.a = x75Var;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        xv1.f(scaleGestureDetector, "d");
        x75 x75Var = this.a;
        x75Var.f(scaleGestureDetector.getScaleFactor() * x75Var.b0, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
        return true;
    }
}
