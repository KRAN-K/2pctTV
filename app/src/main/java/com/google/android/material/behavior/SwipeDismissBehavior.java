package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import defpackage.bk0;
import defpackage.e05;
import defpackage.hn3;
import defpackage.w54;
import defpackage.x54;
import defpackage.zz4;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends bk0 {
    public e05 R;
    public hn3 S;
    public boolean T;
    public boolean U;
    public int V = 2;
    public float W = 0.0f;
    public float X = 0.5f;
    public final w54 Y = new w54(this);

    @Override // defpackage.bk0
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zO = this.T;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zO = coordinatorLayout.o(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.T = zO;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.T = false;
        }
        if (zO) {
            if (this.R == null) {
                this.R = new e05(coordinatorLayout.getContext(), coordinatorLayout, this.Y);
            }
            if (!this.U && this.R.r(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.bk0
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        WeakHashMap weakHashMap = zz4.a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            zz4.j(1048576, view);
            zz4.h(0, view);
            if (w(view)) {
                zz4.k(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS, new x54(this));
            }
        }
        return false;
    }

    @Override // defpackage.bk0
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.R == null) {
            return false;
        }
        if (this.U && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.R.k(motionEvent);
        return true;
    }

    public boolean w(View view) {
        return true;
    }
}
