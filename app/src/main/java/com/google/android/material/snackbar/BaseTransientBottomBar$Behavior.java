package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import defpackage.at;
import defpackage.ct;
import defpackage.m35;
import defpackage.r74;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {
    public final m35 Z;

    public BaseTransientBottomBar$Behavior() {
        m35 m35Var = new m35(11);
        this.W = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.X = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.V = 0;
        this.Z = m35Var;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, defpackage.bk0
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        m35 m35Var = this.Z;
        m35Var.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                r74.U().o0((at) m35Var.S);
            }
        } else if (coordinatorLayout.o(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            r74.U().k0((at) m35Var.S);
        }
        return super.k(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    public final boolean w(View view) {
        this.Z.getClass();
        return view instanceof ct;
    }
}
