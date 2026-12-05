package defpackage;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cs0 extends ud {
    public boolean T;
    public boolean U;
    public h93 V;

    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8 A[Catch: RuntimeException -> 0x00ee, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x00ee, blocks: (B:77:0x00e2, B:79:0x00e8), top: B:90:0x00e2 }] */
    public final h93 l(Context context) {
        int i;
        h93 h93Var;
        Animator animatorLoadAnimator;
        int iB;
        if (this.U) {
            return this.V;
        }
        yx3 yx3Var = (yx3) this.R;
        ed1 ed1Var = yx3Var.c;
        boolean z = yx3Var.a == 2;
        boolean z2 = this.T;
        dd1 dd1Var = ed1Var.y0;
        int i2 = dd1Var == null ? 0 : dd1Var.f;
        if (z2) {
            if (z) {
                if (dd1Var == null) {
                    i = 0;
                } else {
                    i = dd1Var.d;
                }
            } else if (dd1Var == null) {
                i = 0;
            } else {
                i = dd1Var.e;
            }
        } else if (z) {
            if (dd1Var == null) {
                i = 0;
            } else {
                i = dd1Var.b;
            }
        } else if (dd1Var == null) {
            i = 0;
        } else {
            i = dd1Var.c;
        }
        ed1Var.H(0, 0, 0, 0);
        ViewGroup viewGroup = ed1Var.u0;
        h93 h93Var2 = null;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            ed1Var.u0.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = ed1Var.u0;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            if (i == 0 && i2 != 0) {
                if (i2 == 4097) {
                    iB = z ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                } else if (i2 == 8194) {
                    iB = z ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
                } else if (i2 == 8197) {
                    iB = z ? yb6.b(context, android.R.attr.activityCloseEnterAnimation) : yb6.b(context, android.R.attr.activityCloseExitAnimation);
                } else if (i2 == 4099) {
                    iB = z ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
                } else if (i2 != 4100) {
                    iB = -1;
                } else {
                    iB = z ? yb6.b(context, android.R.attr.activityOpenEnterAnimation) : yb6.b(context, android.R.attr.activityOpenExitAnimation);
                }
                i = iB;
            }
            if (i != 0) {
                boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(i));
                if (zEquals) {
                    try {
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i);
                        if (animationLoadAnimation != null) {
                            h93Var = new h93(9, (Object) animationLoadAnimation, false);
                            h93Var2 = h93Var;
                        }
                    } catch (Resources.NotFoundException e) {
                        throw e;
                    } catch (RuntimeException unused) {
                        try {
                            animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
                            if (animatorLoadAnimator != null) {
                                h93Var = new h93(animatorLoadAnimator);
                                h93Var2 = h93Var;
                            }
                        } catch (RuntimeException e2) {
                            if (zEquals) {
                                throw e2;
                            }
                            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i);
                            if (animationLoadAnimation2 != null) {
                                h93Var2 = new h93(9, (Object) animationLoadAnimation2, false);
                            }
                        }
                    }
                } else {
                    animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
                    if (animatorLoadAnimator != null) {
                        h93Var = new h93(animatorLoadAnimator);
                        h93Var2 = h93Var;
                    }
                }
            }
        }
        this.V = h93Var2;
        this.U = true;
        return h93Var2;
    }
}
