package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ClockFaceView R;

    public b(ClockFaceView clockFaceView) {
        this.R = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.R;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.n0.U) - clockFaceView.v0;
        if (height != clockFaceView.l0) {
            clockFaceView.l0 = height;
            clockFaceView.m();
            ClockHandView clockHandView = clockFaceView.n0;
            clockHandView.f0 = clockFaceView.l0;
            clockHandView.invalidate();
        }
        return true;
    }
}
