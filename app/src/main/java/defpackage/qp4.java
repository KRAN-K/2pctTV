package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qp4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ ViewGroup S;
    public final /* synthetic */ View T;
    public final /* synthetic */ View U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qp4(View view, ViewGroup viewGroup, View view2, int i) {
        super(0);
        this.R = i;
        this.T = view;
        this.S = viewGroup;
        this.U = view2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    @Override // defpackage.bf1
    public final Object invoke() {
        boolean z;
        View viewFindViewById;
        switch (this.R) {
            case 0:
                if (this.T.getParent() == this.S) {
                    this.U.requestFocus();
                }
                break;
            case 1:
                ViewGroup viewGroup = this.S;
                viewGroup.removeView(this.T);
                View viewFindViewById2 = viewGroup.findViewById(R.id.tvHeroPlay);
                View view = this.U;
                if (view == null || (viewFindViewById = viewGroup.findViewById(R.id.tvNav)) == null) {
                    z = false;
                } else {
                    boolean z2 = xn4.a;
                    if (xn4.o(view, viewFindViewById)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (viewFindViewById2 != null && (view == null || z || !view.isAttachedToWindow())) {
                    viewGroup.post(new w5(21, viewFindViewById2));
                } else if (view == null) {
                    viewGroup.post(new w5(22, viewFindViewById2));
                } else {
                    if (!view.isAttachedToWindow()) {
                        view = null;
                    }
                    if (view == null || !view.requestFocus()) {
                        viewGroup.post(new w5(22, viewFindViewById2));
                    }
                }
                break;
            default:
                if (this.T.getParent() == this.S) {
                    this.U.requestFocus();
                }
                break;
        }
        return pu4.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp4(ViewGroup viewGroup, View view, View view2) {
        super(0);
        this.R = 1;
        this.S = viewGroup;
        this.T = view;
        this.U = view2;
    }
}
