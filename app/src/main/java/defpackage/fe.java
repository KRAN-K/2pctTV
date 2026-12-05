package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class fe extends ImageView {
    public final i8 R;
    public final ne1 S;
    public boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        zb4.a(context);
        this.T = false;
        ua4.a(getContext(), this);
        i8 i8Var = new i8(this);
        this.R = i8Var;
        i8Var.l(attributeSet, i);
        ne1 ne1Var = new ne1(this);
        this.S = ne1Var;
        ne1Var.x(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.a();
        }
        ne1 ne1Var = this.S;
        if (ne1Var != null) {
            ne1Var.g();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        i8 i8Var = this.R;
        if (i8Var != null) {
            return i8Var.h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        i8 i8Var = this.R;
        if (i8Var != null) {
            return i8Var.i();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        ah0 ah0Var;
        ne1 ne1Var = this.S;
        if (ne1Var == null || (ah0Var = (ah0) ne1Var.U) == null) {
            return null;
        }
        return (ColorStateList) ah0Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        ah0 ah0Var;
        ne1 ne1Var = this.S;
        if (ne1Var == null || (ah0Var = (ah0) ne1Var.U) == null) {
            return null;
        }
        return (PorterDuff.Mode) ah0Var.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.S.T).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.o(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        ne1 ne1Var = this.S;
        if (ne1Var != null) {
            ne1Var.g();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ne1 ne1Var = this.S;
        if (ne1Var != null && drawable != null && !this.T) {
            ne1Var.S = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (ne1Var != null) {
            ne1Var.g();
            if (this.T) {
                return;
            }
            ImageView imageView = (ImageView) ne1Var.T;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(ne1Var.S);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.T = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        ne1 ne1Var = this.S;
        if (ne1Var != null) {
            ImageView imageView = (ImageView) ne1Var.T;
            if (i != 0) {
                Drawable drawableH = l26.h(imageView.getContext(), i);
                if (drawableH != null) {
                    vx0.a(drawableH);
                }
                imageView.setImageDrawable(drawableH);
            } else {
                imageView.setImageDrawable(null);
            }
            ne1Var.g();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        ne1 ne1Var = this.S;
        if (ne1Var != null) {
            ne1Var.g();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        i8 i8Var = this.R;
        if (i8Var != null) {
            i8Var.u(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        ne1 ne1Var = this.S;
        if (ne1Var != null) {
            if (((ah0) ne1Var.U) == null) {
                ne1Var.U = new ah0();
            }
            ah0 ah0Var = (ah0) ne1Var.U;
            ah0Var.c = colorStateList;
            ah0Var.b = true;
            ne1Var.g();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        ne1 ne1Var = this.S;
        if (ne1Var != null) {
            if (((ah0) ne1Var.U) == null) {
                ne1Var.U = new ah0();
            }
            ah0 ah0Var = (ah0) ne1Var.U;
            ah0Var.d = mode;
            ah0Var.a = true;
            ne1Var.g();
        }
    }
}
