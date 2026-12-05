package defpackage;

import android.app.Dialog;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.ScrollView;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class r extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(int i, Object obj, Object obj2, boolean z) {
        super(0);
        this.R = i;
        this.S = z;
        this.T = obj;
        this.U = obj2;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        Object obj = this.U;
        Object obj2 = this.T;
        boolean z = this.S;
        switch (i) {
            case 0:
                ScrollView scrollView = (ScrollView) ((u4) obj2).d;
                ImageView imageView = (ImageView) obj;
                boolean zCanScrollVertically = true;
                if (!z) {
                    zCanScrollVertically = scrollView.canScrollVertically(1);
                } else if (!scrollView.canScrollVertically(1) && !scrollView.canScrollVertically(-1)) {
                    zCanScrollVertically = false;
                }
                if (!zCanScrollVertically) {
                    if (imageView.getVisibility() == 0) {
                        ViewPropertyAnimator viewPropertyAnimatorAlpha = imageView.animate().alpha(0.0f);
                        xv1.e(viewPropertyAnimatorAlpha, "alpha(...)");
                        e26.a(viewPropertyAnimatorAlpha, 200L).withEndAction(new q(imageView, 0)).start();
                    }
                } else if (imageView.getVisibility() == 8) {
                    imageView.setVisibility(0);
                    imageView.setAlpha(0.0f);
                    ViewPropertyAnimator viewPropertyAnimatorAlpha2 = imageView.animate().alpha(0.85f);
                    xv1.e(viewPropertyAnimatorAlpha2, "alpha(...)");
                    e26.a(viewPropertyAnimatorAlpha2, 200L).start();
                }
                break;
            case 1:
                bf1 bf1Var = (bf1) obj2;
                if (bf1Var != null) {
                    bf1Var.invoke();
                }
                if (z) {
                    ((Dialog) obj).dismiss();
                }
                break;
            case 2:
                if (!z) {
                    PlayerActivity playerActivity = (PlayerActivity) obj;
                    mi3 mi3Var = PlayerActivity.b9;
                    playerActivity.W3(playerActivity.u1());
                } else {
                    ((s) obj2).invoke();
                }
                break;
            default:
                if (z) {
                    ((s) obj2).invoke();
                }
                bf1 bf1Var2 = (bf1) obj;
                if (bf1Var2 != null) {
                    bf1Var2.invoke();
                }
                break;
        }
        return pu4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(bf1 bf1Var, boolean z, Dialog dialog) {
        super(0);
        this.R = 1;
        this.T = bf1Var;
        this.S = z;
        this.U = dialog;
    }
}
