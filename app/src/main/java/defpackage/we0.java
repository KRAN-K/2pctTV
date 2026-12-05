package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class we0 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ zc S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ we0(zc zcVar, int i) {
        super(0);
        this.R = i;
        this.S = zcVar;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                zc zcVar = this.S;
                return new xo3(zcVar.getApplication(), zcVar, zcVar.getIntent() != null ? zcVar.getIntent().getExtras() : null);
            case 1:
                this.S.reportFullyDrawn();
                return pu4.a;
            case 2:
                zc zcVar2 = this.S;
                return new af1(zcVar2.W, new we0(zcVar2, 1));
            case 3:
                zc zcVar3 = this.S;
                hu2 hu2Var = new hu2(new ne0(zcVar3, 1));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (xv1.a(Looper.myLooper(), Looper.getMainLooper())) {
                        zcVar3.R.a(new re0(hu2Var, zcVar3));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new g(zcVar3, hu2Var, 18));
                    }
                }
                return hu2Var;
            default:
                v01.t(this.S);
                return pu4.a;
        }
    }
}
