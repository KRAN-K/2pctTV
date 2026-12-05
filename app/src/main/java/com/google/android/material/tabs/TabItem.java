package com.google.android.material.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import defpackage.af3;
import defpackage.l65;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class TabItem extends View {
    public final CharSequence R;
    public final Drawable S;
    public final int T;

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        l65 l65VarD = l65.D(context, attributeSet, af3.K);
        TypedArray typedArray = (TypedArray) l65VarD.T;
        this.R = typedArray.getText(2);
        this.S = l65VarD.n(0);
        this.T = typedArray.getResourceId(1, 0);
        l65VarD.G();
    }
}
