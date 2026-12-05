package org.clipbox.player.ui;

import android.content.Context;
import android.util.AttributeSet;
import defpackage.bf1;
import defpackage.xv1;
import defpackage.zd2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ClipBoxCastButton extends zd2 {
    public bf1 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipBoxCastButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xv1.f(context, "context");
    }

    public final bf1 getOnCustomClick() {
        return this.m0;
    }

    @Override // defpackage.zd2, android.view.View
    public final boolean performClick() {
        bf1 bf1Var = this.m0;
        if (bf1Var == null) {
            return super.performClick();
        }
        bf1Var.invoke();
        return true;
    }

    public final void setOnCustomClick(bf1 bf1Var) {
        this.m0 = bf1Var;
    }
}
