package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class z40 extends o32 {
    public final /* synthetic */ int p = 1;

    public /* synthetic */ z40(Context context) {
        super(context);
    }

    @Override // defpackage.o32
    public int b(View view, int i) {
        switch (this.p) {
            case 0:
                return 0;
            default:
                return super.b(view, i);
        }
    }

    @Override // defpackage.o32
    public int c(View view, int i) {
        switch (this.p) {
            case 0:
                return 0;
            default:
                return super.c(view, i);
        }
    }

    @Override // defpackage.o32
    public float d(DisplayMetrics displayMetrics) {
        switch (this.p) {
            case 1:
                return 100.0f / displayMetrics.densityDpi;
            default:
                return super.d(displayMetrics);
        }
    }

    @Override // defpackage.o32
    public PointF f(int i) {
        switch (this.p) {
            case 0:
                return null;
            default:
                return super.f(i);
        }
    }

    public z40(CarouselLayoutManager carouselLayoutManager, Context context) {
        super(context);
    }
}
