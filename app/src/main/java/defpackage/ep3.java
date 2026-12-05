package defpackage;

import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.clipbox.player.ui.ScanQrActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ep3 extends u02 implements df1 {
    public final /* synthetic */ ScanQrActivity R;
    public final /* synthetic */ FrameLayout S;
    public final /* synthetic */ float T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep3(ScanQrActivity scanQrActivity, FrameLayout frameLayout, float f) {
        super(1);
        this.R = scanQrActivity;
        this.S = frameLayout;
        this.T = f;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        RectF rectF = (RectF) obj;
        xv1.f(rectF, "r");
        ScanQrActivity scanQrActivity = this.R;
        TextView textView = scanQrActivity.r0;
        if (textView == null) {
            xv1.q("hint");
            throw null;
        }
        float height = (28 * this.T) + (rectF.bottom - (this.S.getHeight() / 2.0f));
        TextView textView2 = scanQrActivity.r0;
        if (textView2 != null) {
            textView.setTranslationY((textView2.getHeight() / 2.0f) + height);
            return pu4.a;
        }
        xv1.q("hint");
        throw null;
    }
}
