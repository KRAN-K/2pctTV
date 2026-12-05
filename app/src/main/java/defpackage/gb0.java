package defpackage;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gb0 extends s31 {
    public final int e;
    public final int f;
    public final TimeInterpolator g;
    public final TimeInterpolator h;
    public EditText i;
    public final i j;
    public final db0 k;
    public AnimatorSet l;
    public ValueAnimator m;

    public gb0(r31 r31Var) {
        super(r31Var);
        this.j = new i(this, 5);
        this.k = new db0(this, 0);
        this.e = o06.c(r31Var.getContext(), R.attr.motionDurationShort3, 100);
        this.f = o06.c(r31Var.getContext(), R.attr.motionDurationShort3, 150);
        this.g = o06.d(r31Var.getContext(), R.attr.motionEasingLinearInterpolator, ab.a);
        this.h = o06.d(r31Var.getContext(), R.attr.motionEasingEmphasizedInterpolator, ab.d);
    }

    @Override // defpackage.s31
    public final void a() {
        if (this.b.j0 != null) {
            return;
        }
        s(t());
    }

    @Override // defpackage.s31
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // defpackage.s31
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // defpackage.s31
    public final View.OnFocusChangeListener e() {
        return this.k;
    }

    @Override // defpackage.s31
    public final View.OnClickListener f() {
        return this.j;
    }

    @Override // defpackage.s31
    public final View.OnFocusChangeListener g() {
        return this.k;
    }

    @Override // defpackage.s31
    public final void l(EditText editText) {
        this.i = editText;
        this.a.setEndIconVisible(t());
    }

    @Override // defpackage.s31
    public final void o(boolean z) {
        if (this.b.j0 == null) {
            return;
        }
        s(z);
    }

    @Override // defpackage.s31
    public final void q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.h);
        valueAnimatorOfFloat.setDuration(this.f);
        final int i = 1;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: eb0
            public final /* synthetic */ gb0 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i) {
                    case 0:
                        gb0 gb0Var = this.b;
                        gb0Var.getClass();
                        gb0Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        gb0 gb0Var2 = this.b;
                        gb0Var2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = gb0Var2.d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i2 = this.e;
        valueAnimatorOfFloat2.setDuration(i2);
        final int i3 = 0;
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: eb0
            public final /* synthetic */ gb0 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i3) {
                    case 0:
                        gb0 gb0Var = this.b;
                        gb0Var.getClass();
                        gb0Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        gb0 gb0Var2 = this.b;
                        gb0Var2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = gb0Var2.d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.l.addListener(new fb0(this, i3));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i2);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: eb0
            public final /* synthetic */ gb0 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i3) {
                    case 0:
                        gb0 gb0Var = this.b;
                        gb0Var.getClass();
                        gb0Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        gb0 gb0Var2 = this.b;
                        gb0Var2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = gb0Var2.d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        this.m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new fb0(this, i));
    }

    @Override // defpackage.s31
    public final void r() {
        EditText editText = this.i;
        if (editText != null) {
            editText.post(new d3(this, 22));
        }
    }

    public final void s(boolean z) {
        boolean z2 = this.b.d() == z;
        if (z && !this.l.isRunning()) {
            this.m.cancel();
            this.l.start();
            if (z2) {
                this.l.end();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        this.l.cancel();
        this.m.start();
        if (z2) {
            this.m.end();
        }
    }

    public final boolean t() {
        EditText editText = this.i;
        if (editText != null) {
            return (editText.hasFocus() || this.d.hasFocus()) && this.i.getText().length() > 0;
        }
        return false;
    }
}
