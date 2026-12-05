package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tm4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ ViewGroup S;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tm4(int i, View view, ViewGroup viewGroup) {
        super(0);
        this.R = i;
        this.S = viewGroup;
        this.T = view;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                this.S.removeView(this.T);
                break;
            case 1:
                this.S.removeView(this.T);
                break;
            case 2:
                this.S.removeView(this.T);
                break;
            case 3:
                this.S.removeView(this.T);
                break;
            default:
                this.S.removeView(this.T);
                break;
        }
        return pu4.a;
    }
}
