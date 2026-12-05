package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ui4 extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, qv2 {
    public final ny3 T;
    public final GestureDetector V;
    public final PointF R = new PointF();
    public final PointF S = new PointF();
    public final float U = 25.0f;
    public volatile float W = 3.1415927f;

    public ui4(Context context, ny3 ny3Var) {
        this.T = ny3Var;
        this.V = new GestureDetector(context, this);
    }

    @Override // defpackage.qv2
    public final void a(float[] fArr, float f) {
        this.W = -f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.R.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = (motionEvent2.getX() - this.R.x) / this.U;
        float y = motionEvent2.getY();
        PointF pointF = this.R;
        float f3 = (y - pointF.y) / this.U;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d = this.W;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        PointF pointF2 = this.S;
        pointF2.x -= (fCos * x) - (fSin * f3);
        float f4 = (fCos * f3) + (fSin * x) + pointF2.y;
        pointF2.y = f4;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f4));
        ny3 ny3Var = this.T;
        PointF pointF3 = this.S;
        synchronized (ny3Var) {
            float f5 = pointF3.y;
            ny3Var.X = f5;
            Matrix.setRotateM(ny3Var.V, 0, -f5, (float) Math.cos(ny3Var.Y), (float) Math.sin(ny3Var.Y), 0.0f);
            Matrix.setRotateM(ny3Var.W, 0, -pointF3.x, 0.0f, 1.0f, 0.0f);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.T.b0.performClick();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.V.onTouchEvent(motionEvent);
    }
}
