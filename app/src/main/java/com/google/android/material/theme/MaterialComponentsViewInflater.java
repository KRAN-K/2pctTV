package com.google.android.material.theme;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import com.google.android.material.button.MaterialButton;
import defpackage.ad;
import defpackage.af3;
import defpackage.ba2;
import defpackage.cd;
import defpackage.e92;
import defpackage.ha2;
import defpackage.ie;
import defpackage.jf;
import defpackage.kk5;
import defpackage.qj5;
import defpackage.rf;
import defpackage.si5;
import defpackage.tj5;
import defpackage.wf0;
import defpackage.x92;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends rf {
    @Override // defpackage.rf
    public final ad a(Context context, AttributeSet attributeSet) {
        return new e92(context, attributeSet);
    }

    @Override // defpackage.rf
    public final AppCompatButton b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // defpackage.rf
    public final cd c(Context context, AttributeSet attributeSet) {
        return new x92(context, attributeSet);
    }

    @Override // defpackage.rf
    public final ie d(Context context, AttributeSet attributeSet) {
        ba2 ba2Var = new ba2(si5.c(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = ba2Var.getContext();
        TypedArray typedArrayL = kk5.l(context2, attributeSet, af3.w, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayL.hasValue(0)) {
            wf0.c(ba2Var, tj5.b(context2, typedArrayL, 0));
        }
        ba2Var.W = typedArrayL.getBoolean(1, false);
        typedArrayL.recycle();
        return ba2Var;
    }

    @Override // defpackage.rf
    public final jf e(Context context, AttributeSet attributeSet) {
        ha2 ha2Var = new ha2(si5.c(context, attributeSet, android.R.attr.textViewStyle, 0), attributeSet, android.R.attr.textViewStyle);
        Context context2 = ha2Var.getContext();
        if (qj5.c(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = af3.z;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
            int[] iArr2 = {1, 2};
            int iC = -1;
            for (int i = 0; i < 2 && iC < 0; i++) {
                iC = tj5.c(context2, typedArrayObtainStyledAttributes, iArr2[i], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iC == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, af3.y);
                    Context context3 = ha2Var.getContext();
                    int[] iArr3 = {1, 2};
                    int iC2 = -1;
                    for (int i2 = 0; i2 < 2 && iC2 < 0; i2++) {
                        iC2 = tj5.c(context3, typedArrayObtainStyledAttributes3, iArr3[i2], -1);
                    }
                    typedArrayObtainStyledAttributes3.recycle();
                    if (iC2 >= 0) {
                        ha2Var.setLineHeight(iC2);
                    }
                }
            }
        }
        return ha2Var;
    }
}
