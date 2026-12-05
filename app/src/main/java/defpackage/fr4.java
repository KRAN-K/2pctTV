package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fr4 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ th3 R;
    public final /* synthetic */ View S;
    public final /* synthetic */ wh3 T;
    public final /* synthetic */ wh3 U;
    public final /* synthetic */ wh3 V;
    public final /* synthetic */ wh3 W;
    public final /* synthetic */ wh3 X;
    public final /* synthetic */ bf1 Y;

    public fr4(th3 th3Var, View view, wh3 wh3Var, wh3 wh3Var2, wh3 wh3Var3, wh3 wh3Var4, wh3 wh3Var5, bf1 bf1Var) {
        this.R = th3Var;
        this.S = view;
        this.T = wh3Var;
        this.U = wh3Var2;
        this.V = wh3Var3;
        this.W = wh3Var4;
        this.X = wh3Var5;
        this.Y = bf1Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View childAt;
        th3 th3Var = this.R;
        if (!th3Var.R) {
            View view = this.S;
            if (!xv1.a(view.getTag(R.id.tv_reveal_dismissing), Boolean.TRUE)) {
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                if (viewGroup != null) {
                    int childCount = viewGroup.getChildCount();
                    int i = 0;
                    while (true) {
                        if (i >= childCount) {
                            childAt = view;
                            break;
                        }
                        childAt = viewGroup.getChildAt(i);
                        if (childAt.getVisibility() == 0) {
                            break;
                        }
                        i++;
                    }
                } else {
                    childAt = view;
                    break;
                }
                int width = childAt.getWidth();
                int height = childAt.getHeight();
                int left = childAt.getLeft();
                int top = childAt.getTop();
                wh3 wh3Var = this.T;
                int i2 = wh3Var.R;
                wh3 wh3Var2 = this.W;
                wh3 wh3Var3 = this.V;
                wh3 wh3Var4 = this.U;
                boolean z = width == i2 && height == wh3Var4.R && left == wh3Var3.R && top == wh3Var2.R && width > 0 && height > 0;
                wh3Var.R = width;
                wh3Var4.R = height;
                wh3Var3.R = left;
                wh3Var2.R = top;
                wh3 wh3Var5 = this.X;
                int i3 = z ? wh3Var5.R + 1 : 0;
                wh3Var5.R = i3;
                if (i3 < 1) {
                    view.postInvalidateOnAnimation();
                    return false;
                }
                th3Var.R = true;
                if (view.getViewTreeObserver().isAlive()) {
                    view.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                view.animate().cancel();
                view.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new DecelerateInterpolator()).withEndAction(new er4(this.Y, 1)).start();
                return true;
            }
            th3Var.R = true;
            if (view.getViewTreeObserver().isAlive()) {
                view.getViewTreeObserver().removeOnPreDrawListener(this);
            }
        }
        return true;
    }
}
