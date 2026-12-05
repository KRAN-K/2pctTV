package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import defpackage.ee;
import defpackage.x80;
import defpackage.zs;
import defpackage.zz4;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class CheckableImageButton extends ee implements Checkable {
    public static final int[] a0 = {R.attr.state_checked};
    public boolean U;
    public boolean V;
    public boolean W;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, org.clipbox.player.R.attr.imageButtonStyle);
        this.V = true;
        this.W = true;
        zz4.m(this, new zs(this, 2));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.U;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        return this.U ? View.mergeDrawableStates(super.onCreateDrawableState(i + 1), a0) : super.onCreateDrawableState(i);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof x80)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        x80 x80Var = (x80) parcelable;
        super.onRestoreInstanceState(x80Var.R);
        setChecked(x80Var.T);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        x80 x80Var = new x80(super.onSaveInstanceState());
        x80Var.T = this.U;
        return x80Var;
    }

    public void setCheckable(boolean z) {
        if (this.V != z) {
            this.V = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.V || this.U == z) {
            return;
        }
        this.U = z;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z) {
        this.W = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.W) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.U);
    }
}
