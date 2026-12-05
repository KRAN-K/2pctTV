package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class uc1 implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final float R;
    public final int S;
    public final int T;
    public final View U;
    public tc1 V;
    public tc1 W;
    public boolean X;
    public int Y;
    public final int[] Z = new int[2];

    public uc1(View view) {
        this.U = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.R = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.S = tapTimeout;
        this.T = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        tc1 tc1Var = this.W;
        View view = this.U;
        if (tc1Var != null) {
            view.removeCallbacks(tc1Var);
        }
        tc1 tc1Var2 = this.V;
        if (tc1Var2 != null) {
            view.removeCallbacks(tc1Var2);
        }
    }

    public abstract nv3 b();

    public abstract boolean c();

    public boolean d() {
        nv3 nv3VarB = b();
        if (nv3VarB == null || !nv3VarB.a()) {
            return true;
        }
        nv3VarB.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        dz0 dz0VarK;
        boolean z2 = this.X;
        View view2 = this.U;
        if (z2) {
            nv3 nv3VarB = b();
            if (nv3VarB != null && nv3VarB.a() && (dz0VarK = nv3VarB.k()) != null && dz0VarK.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.Z;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                dz0VarK.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = dz0VarK.b(motionEventObtainNoHistory, this.Y);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z3 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z3) {
                    z = true;
                } else if (d()) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (d()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.Y = motionEvent.getPointerId(0);
                    if (this.V == null) {
                        this.V = new tc1(this, 0);
                    }
                    view2.postDelayed(this.V, this.S);
                    if (this.W == null) {
                        this.W = new tc1(this, 1);
                    }
                    view2.postDelayed(this.W, this.T);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.Y);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f = this.R;
                        float f2 = -f;
                        if (x < f2 || y < f2 || x >= (view2.getRight() - view2.getLeft()) + f || y >= (view2.getBottom() - view2.getTop()) + f) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (c()) {
                                z = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
                z = false;
            } else {
                z = false;
            }
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.X = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.X = false;
        this.Y = -1;
        tc1 tc1Var = this.V;
        if (tc1Var != null) {
            this.U.removeCallbacks(tc1Var);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
