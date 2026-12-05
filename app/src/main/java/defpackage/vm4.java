package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vm4 extends yt2 {
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ View f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vm4(KeyEvent.Callback callback, View view, Object obj, int i) {
        super(true);
        this.d = i;
        this.e = callback;
        this.f = view;
        this.g = obj;
    }

    @Override // defpackage.yt2
    public final void a() {
        switch (this.d) {
            case 0:
                v01.d((ViewGroup) this.e, this.f, this, (View) this.g);
                break;
            case 1:
                ViewGroup viewGroup = (ViewGroup) this.e;
                View view = (View) this.g;
                b();
                View view2 = this.f;
                ha6.e(view2);
                if (view == null || !view.isAttachedToWindow()) {
                    view = null;
                }
                if (view != null && !view.requestFocus()) {
                    view.post(new w5(25, view));
                }
                oa6.a(view2, new tm4(4, view2, viewGroup));
                break;
            default:
                ra6.c((PlayerActivity) this.e, this.f);
                ((a7) this.g).invoke();
                break;
        }
    }
}
