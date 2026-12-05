package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class j84 extends LinearLayout {
    public static final /* synthetic */ int T = 0;
    public ValueAnimator R;
    public final /* synthetic */ TabLayout S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j84(TabLayout tabLayout, Context context) {
        super(context);
        this.S = tabLayout;
        setWillNotDraw(false);
    }

    public final void a(int i) {
        TabLayout tabLayout = this.S;
        if (tabLayout.H0 == 0 || (tabLayout.getTabSelectedIndicator().getBounds().left == -1 && tabLayout.getTabSelectedIndicator().getBounds().right == -1)) {
            View childAt = getChildAt(i);
            n34 n34Var = tabLayout.C0;
            Drawable drawable = tabLayout.i0;
            n34Var.getClass();
            RectF rectFA = n34.a(tabLayout, childAt);
            drawable.setBounds((int) rectFA.left, drawable.getBounds().top, (int) rectFA.right, drawable.getBounds().bottom);
            tabLayout.R = i;
        }
    }

    public final void b(int i) {
        TabLayout tabLayout = this.S;
        Rect bounds = tabLayout.i0.getBounds();
        tabLayout.i0.setBounds(bounds.left, 0, bounds.right, i);
        requestLayout();
    }

    public final void c(View view, View view2, float f) {
        TabLayout tabLayout = this.S;
        if (view == null || view.getWidth() <= 0) {
            Drawable drawable = tabLayout.i0;
            drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.i0.getBounds().bottom);
        } else {
            tabLayout.C0.f(tabLayout, view, view2, f, tabLayout.i0);
        }
        WeakHashMap weakHashMap = zz4.a;
        postInvalidateOnAnimation();
    }

    public final void d(int i, int i2, boolean z) {
        TabLayout tabLayout = this.S;
        if (tabLayout.R == i) {
            return;
        }
        View childAt = getChildAt(tabLayout.getSelectedTabPosition());
        View childAt2 = getChildAt(i);
        if (childAt2 == null) {
            a(tabLayout.getSelectedTabPosition());
            return;
        }
        tabLayout.R = i;
        i84 i84Var = new i84(this, childAt, childAt2);
        if (!z) {
            this.R.removeAllUpdateListeners();
            this.R.addUpdateListener(i84Var);
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.R = valueAnimator;
        valueAnimator.setInterpolator(tabLayout.D0);
        valueAnimator.setDuration(i2);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(i84Var);
        valueAnimator.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int height;
        TabLayout tabLayout = this.S;
        int iHeight = tabLayout.i0.getBounds().height();
        if (iHeight < 0) {
            iHeight = tabLayout.i0.getIntrinsicHeight();
        }
        int i = tabLayout.v0;
        if (i == 0) {
            height = getHeight() - iHeight;
            iHeight = getHeight();
        } else if (i != 1) {
            height = 0;
            if (i != 2) {
                iHeight = i != 3 ? 0 : getHeight();
            }
        } else {
            height = (getHeight() - iHeight) / 2;
            iHeight = (getHeight() + iHeight) / 2;
        }
        if (tabLayout.i0.getBounds().width() > 0) {
            Rect bounds = tabLayout.i0.getBounds();
            tabLayout.i0.setBounds(bounds.left, height, bounds.right, iHeight);
            tabLayout.i0.draw(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ValueAnimator valueAnimator = this.R;
        TabLayout tabLayout = this.S;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            d(tabLayout.getSelectedTabPosition(), -1, false);
            return;
        }
        if (tabLayout.R == -1) {
            tabLayout.R = tabLayout.getSelectedTabPosition();
        }
        a(tabLayout.R);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            return;
        }
        TabLayout tabLayout = this.S;
        boolean z = true;
        if (tabLayout.t0 == 1 || tabLayout.w0 == 2) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0) {
                    iMax = Math.max(iMax, childAt.getMeasuredWidth());
                }
            }
            if (iMax <= 0) {
                return;
            }
            if (iMax * childCount <= getMeasuredWidth() - (((int) sc6.b(getContext(), 16)) * 2)) {
                boolean z2 = false;
                for (int i4 = 0; i4 < childCount; i4++) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i4).getLayoutParams();
                    if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                        layoutParams.width = iMax;
                        layoutParams.weight = 0.0f;
                        z2 = true;
                    }
                }
                z = z2;
            } else {
                tabLayout.t0 = 0;
                tabLayout.m(false);
            }
            if (z) {
                super.onMeasure(i, i2);
            }
        }
    }
}
