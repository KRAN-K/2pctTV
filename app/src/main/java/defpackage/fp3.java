package defpackage;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import org.clipbox.player.R;
import org.clipbox.player.ui.ScanQrActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fp3 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ ScanQrActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fp3(ScanQrActivity scanQrActivity, int i) {
        super(0);
        this.R = i;
        this.S = scanQrActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                ScanQrActivity scanQrActivity = this.S;
                u22 u22Var = scanQrActivity.u0;
                if (u22Var != null) {
                    boolean z = !scanQrActivity.v0;
                    scanQrActivity.v0 = z;
                    u22Var.T.g0.f(z);
                    ImageView imageView = scanQrActivity.t0;
                    if (imageView == null) {
                        xv1.q("torch");
                        throw null;
                    }
                    imageView.setBackgroundResource(scanQrActivity.v0 ? R.drawable.scan_round_on : R.drawable.scan_round_bg);
                    ImageView imageView2 = scanQrActivity.t0;
                    if (imageView2 == null) {
                        xv1.q("torch");
                        throw null;
                    }
                    imageView2.setImageTintList(ColorStateList.valueOf(scanQrActivity.v0 ? -15658735 : -1));
                }
                return pu4.a;
            case 1:
                this.S.finish();
                return pu4.a;
            default:
                return Boolean.valueOf(xv1.a(this.S.getIntent().getStringExtra("mode"), "voucher"));
        }
    }
}
