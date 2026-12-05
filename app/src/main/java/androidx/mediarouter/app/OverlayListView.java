package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.widget.ListView;
import defpackage.cw2;
import defpackage.sc0;
import defpackage.tf2;
import defpackage.v06;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class OverlayListView extends ListView {
    public final ArrayList R;

    public OverlayListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.R = new ArrayList();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        super.onDraw(canvas);
        ArrayList arrayList = this.R;
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                cw2 cw2Var = (cw2) it.next();
                BitmapDrawable bitmapDrawable = cw2Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = cw2Var.a;
                Rect rect = cw2Var.c;
                if (cw2Var.k) {
                    z = false;
                } else {
                    float fMax = cw2Var.j ? Math.max(0.0f, Math.min(1.0f, (drawingTime - cw2Var.i) / cw2Var.e)) : 0.0f;
                    Interpolator interpolator = cw2Var.d;
                    float interpolation = interpolator == null ? fMax : interpolator.getInterpolation(fMax);
                    int i = (int) (cw2Var.g * interpolation);
                    Rect rect2 = cw2Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float fB = sc0.b(cw2Var.h, 1.0f, interpolation, 1.0f);
                    cw2Var.b = fB;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (fB * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (cw2Var.j && fMax >= 1.0f) {
                        cw2Var.k = true;
                        v06 v06Var = cw2Var.l;
                        if (v06Var != null) {
                            d dVar = (d) v06Var.T;
                            dVar.A0.remove((tf2) v06Var.S);
                            dVar.w0.notifyDataSetChanged();
                        }
                    }
                    z = !cw2Var.k;
                }
                if (!z) {
                    it.remove();
                }
            }
        }
    }
}
