package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class lw1 {
    public static final Rect a = new Rect();

    public static int a(View view, kw1 kw1Var, int i) {
        View viewFindViewById;
        int height;
        int width;
        int width2;
        int width3;
        vi1 vi1Var = (vi1) view.getLayoutParams();
        int i2 = kw1Var.a;
        if (i2 == 0 || (viewFindViewById = view.findViewById(i2)) == null) {
            viewFindViewById = view;
        }
        int paddingBottom = kw1Var.b;
        Rect rect = a;
        if (i != 0) {
            if (kw1Var.d) {
                float f = kw1Var.c;
                if (f == 0.0f) {
                    paddingBottom += viewFindViewById.getPaddingTop();
                } else if (f == 100.0f) {
                    paddingBottom -= viewFindViewById.getPaddingBottom();
                }
            }
            if (kw1Var.c != -1.0f) {
                if (viewFindViewById == view) {
                    vi1Var.getClass();
                    height = (viewFindViewById.getHeight() - vi1Var.f) - vi1Var.h;
                } else {
                    height = viewFindViewById.getHeight();
                }
                paddingBottom += (int) ((height * kw1Var.c) / 100.0f);
            }
            if (view == viewFindViewById) {
                return paddingBottom;
            }
            rect.top = paddingBottom;
            ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewById, rect);
            return rect.top - vi1Var.f;
        }
        if (view.getLayoutDirection() != 1) {
            if (kw1Var.d) {
                float f2 = kw1Var.c;
                if (f2 == 0.0f) {
                    paddingBottom += viewFindViewById.getPaddingLeft();
                } else if (f2 == 100.0f) {
                    paddingBottom -= viewFindViewById.getPaddingRight();
                }
            }
            if (kw1Var.c != -1.0f) {
                if (viewFindViewById == view) {
                    vi1Var.getClass();
                    width = (viewFindViewById.getWidth() - vi1Var.e) - vi1Var.g;
                } else {
                    width = viewFindViewById.getWidth();
                }
                paddingBottom += (int) ((width * kw1Var.c) / 100.0f);
            }
            if (view == viewFindViewById) {
                return paddingBottom;
            }
            rect.left = paddingBottom;
            ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewById, rect);
            return rect.left - vi1Var.e;
        }
        if (viewFindViewById == view) {
            vi1Var.getClass();
            width2 = (viewFindViewById.getWidth() - vi1Var.e) - vi1Var.g;
        } else {
            width2 = viewFindViewById.getWidth();
        }
        int paddingLeft = width2 - paddingBottom;
        if (kw1Var.d) {
            float f3 = kw1Var.c;
            if (f3 == 0.0f) {
                paddingLeft -= viewFindViewById.getPaddingRight();
            } else if (f3 == 100.0f) {
                paddingLeft += viewFindViewById.getPaddingLeft();
            }
        }
        if (kw1Var.c != -1.0f) {
            if (viewFindViewById == view) {
                vi1Var.getClass();
                width3 = (viewFindViewById.getWidth() - vi1Var.e) - vi1Var.g;
            } else {
                width3 = viewFindViewById.getWidth();
            }
            paddingLeft -= (int) ((width3 * kw1Var.c) / 100.0f);
        }
        if (view == viewFindViewById) {
            return paddingLeft;
        }
        rect.right = paddingLeft;
        ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewById, rect);
        return rect.right + vi1Var.g;
    }
}
