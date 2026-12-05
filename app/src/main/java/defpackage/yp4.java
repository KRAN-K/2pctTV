package defpackage;

import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yp4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TextView S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yp4(TextView textView, int i) {
        super(0);
        this.R = i;
        this.S = textView;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                this.S.requestFocus();
                break;
            default:
                TextView textView = this.S;
                if (textView != null) {
                    textView.requestFocus();
                }
                break;
        }
        return pu4.a;
    }
}
