package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import defpackage.uh0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {
    public boolean R;

    public Guideline(Context context) {
        super(context);
        this.R = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.R = z;
    }

    public void setGuidelineBegin(int i) {
        uh0 uh0Var = (uh0) getLayoutParams();
        if (this.R && uh0Var.a == i) {
            return;
        }
        uh0Var.a = i;
        setLayoutParams(uh0Var);
    }

    public void setGuidelineEnd(int i) {
        uh0 uh0Var = (uh0) getLayoutParams();
        if (this.R && uh0Var.b == i) {
            return;
        }
        uh0Var.b = i;
        setLayoutParams(uh0Var);
    }

    public void setGuidelinePercent(float f) {
        uh0 uh0Var = (uh0) getLayoutParams();
        if (this.R && uh0Var.c == f) {
            return;
        }
        uh0Var.c = f;
        setLayoutParams(uh0Var);
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.R = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}
