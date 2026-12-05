package defpackage;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ok1 extends p05 {
    public xh0 T;
    public OverScroller U;
    public boolean V;
    public int W;
    public int X;
    public int Y;
    public VelocityTracker Z;

    public final void A(CoordinatorLayout coordinatorLayout, View view, int i) {
        z(coordinatorLayout, view, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:35:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5  */
    @Override // defpackage.bk0
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int y;
        boolean z;
        OverScroller overScroller;
        View view2;
        int iFindPointerIndex;
        if (this.Y < 0) {
            this.Y = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.V) {
            int i = this.W;
            if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                int y2 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y2 - this.X) > this.Y) {
                    this.X = y2;
                    return true;
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.W = -1;
                    int x = (int) motionEvent.getX();
                    y = (int) motionEvent.getY();
                    WeakReference weakReference = ((AppBarLayout.BaseBehavior) this).e0;
                    if (weakReference == null) {
                    }
                    this.V = z;
                    if (z) {
                        this.X = y;
                        this.W = motionEvent.getPointerId(0);
                        if (this.Z == null) {
                            this.Z = VelocityTracker.obtain();
                        }
                        overScroller = this.U;
                        if (overScroller != null) {
                            this.U.abortAnimation();
                            return true;
                        }
                    }
                }
                velocityTracker = this.Z;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                this.W = -1;
                int x2 = (int) motionEvent.getX();
                y = (int) motionEvent.getY();
                WeakReference weakReference2 = ((AppBarLayout.BaseBehavior) this).e0;
                z = !(weakReference2 == null && ((view2 = (View) weakReference2.get()) == null || !view2.isShown() || view2.canScrollVertically(-1))) && coordinatorLayout.o(view, x2, y);
                this.V = z;
                if (z) {
                    this.X = y;
                    this.W = motionEvent.getPointerId(0);
                    if (this.Z == null) {
                        this.Z = VelocityTracker.obtain();
                    }
                    overScroller = this.U;
                    if (overScroller != null && !overScroller.isFinished()) {
                        this.U.abortAnimation();
                        return true;
                    }
                }
            }
            velocityTracker = this.Z;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fc A[ADDED_TO_REGION] */
    @Override // defpackage.bk0
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.W);
                if (iFindPointerIndex != -1) {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i = this.X - y;
                    this.X = y;
                    AppBarLayout appBarLayout = (AppBarLayout) view;
                    z(coordinatorLayout, view, y() - i, appBarLayout.getTopInset() + (-appBarLayout.getDownNestedScrollRange()), 0);
                }
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i2 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.W = motionEvent.getPointerId(i2);
                    this.X = (int) (motionEvent.getY(i2) + 0.5f);
                }
            }
            z = false;
            velocityTracker2 = this.Z;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.V || z;
        }
        VelocityTracker velocityTracker3 = this.Z;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.Z.computeCurrentVelocity(1000);
            float yVelocity = this.Z.getYVelocity(this.W);
            AppBarLayout appBarLayout2 = (AppBarLayout) view;
            int i3 = -appBarLayout2.getTotalScrollRange();
            Runnable runnable = this.T;
            if (runnable != null) {
                view.removeCallbacks(runnable);
                this.T = null;
            }
            if (this.U == null) {
                this.U = new OverScroller(view.getContext());
            }
            this.U.fling(0, w(), 0, Math.round(yVelocity), 0, 0, i3, 0);
            if (this.U.computeScrollOffset()) {
                xh0 xh0Var = new xh0(this, coordinatorLayout, view);
                this.T = xh0Var;
                WeakHashMap weakHashMap = zz4.a;
                view.postOnAnimation(xh0Var);
            } else {
                ((AppBarLayout.BaseBehavior) this).G(coordinatorLayout, appBarLayout2);
                if (appBarLayout2.e0) {
                    appBarLayout2.e(appBarLayout2.f(AppBarLayout.BaseBehavior.D(coordinatorLayout)));
                }
            }
            z = true;
        }
        this.V = false;
        this.W = -1;
        velocityTracker = this.Z;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.Z = null;
        }
        velocityTracker2 = this.Z;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.V) {
        }
        z = false;
        this.V = false;
        this.W = -1;
        velocityTracker = this.Z;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.Z = null;
        }
        velocityTracker2 = this.Z;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.V) {
        }
    }

    public abstract int y();

    public abstract int z(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3);
}
