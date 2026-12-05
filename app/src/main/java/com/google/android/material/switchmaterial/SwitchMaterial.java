package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.SwitchCompat;
import defpackage.af3;
import defpackage.g11;
import defpackage.kk5;
import defpackage.nz4;
import defpackage.si5;
import defpackage.sj5;
import defpackage.zz4;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class SwitchMaterial extends SwitchCompat {
    public static final int[][] R0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public final g11 N0;
    public ColorStateList O0;
    public ColorStateList P0;
    public boolean Q0;

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        super(si5.c(context, attributeSet, org.clipbox.player.R.attr.switchStyle, org.clipbox.player.R.style.Widget_MaterialComponents_CompoundButton_Switch), attributeSet, 0);
        Context context2 = getContext();
        this.N0 = new g11(context2);
        kk5.a(context2, attributeSet, org.clipbox.player.R.attr.switchStyle, org.clipbox.player.R.style.Widget_MaterialComponents_CompoundButton_Switch);
        int[] iArr = af3.J;
        kk5.b(context2, attributeSet, iArr, org.clipbox.player.R.attr.switchStyle, org.clipbox.player.R.style.Widget_MaterialComponents_CompoundButton_Switch, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, org.clipbox.player.R.attr.switchStyle, org.clipbox.player.R.style.Widget_MaterialComponents_CompoundButton_Switch);
        this.Q0 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.O0 == null) {
            int iB = sj5.b(org.clipbox.player.R.attr.colorSurface, this);
            int iB2 = sj5.b(org.clipbox.player.R.attr.colorControlActivated, this);
            float dimension = getResources().getDimension(org.clipbox.player.R.dimen.mtrl_switch_thumb_elevation);
            g11 g11Var = this.N0;
            if (g11Var.a) {
                float fI = 0.0f;
                for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
                    WeakHashMap weakHashMap = zz4.a;
                    fI += nz4.i((View) parent);
                }
                dimension += fI;
            }
            int iA = g11Var.a(dimension, iB);
            this.O0 = new ColorStateList(R0, new int[]{sj5.f(iB, 1.0f, iB2), iA, sj5.f(iB, 0.38f, iB2), iA});
        }
        return this.O0;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.P0 == null) {
            int iB = sj5.b(org.clipbox.player.R.attr.colorSurface, this);
            int iB2 = sj5.b(org.clipbox.player.R.attr.colorControlActivated, this);
            int iB3 = sj5.b(org.clipbox.player.R.attr.colorOnSurface, this);
            this.P0 = new ColorStateList(R0, new int[]{sj5.f(iB, 0.54f, iB2), sj5.f(iB, 0.32f, iB3), sj5.f(iB, 0.12f, iB2), sj5.f(iB, 0.12f, iB3)});
        }
        return this.P0;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.Q0 && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.Q0 && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.Q0 = z;
        if (z) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList(null);
            setTrackTintList(null);
        }
    }
}
