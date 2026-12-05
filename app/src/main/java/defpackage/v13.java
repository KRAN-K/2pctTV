package defpackage;

import android.view.Window;
import android.view.WindowManager;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class v13 extends u02 implements df1 {
    public final /* synthetic */ int R = 1;
    public final /* synthetic */ k9 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v13(k9 k9Var) {
        super(1);
        this.S = k9Var;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                try {
                    this.S.dismiss();
                } catch (Throwable th) {
                    o56.a(th);
                }
                break;
            default:
                float fFloatValue = ((Number) obj).floatValue();
                Window window = this.S.getWindow();
                if (window != null) {
                    try {
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.alpha = fFloatValue;
                        window.setAttributes(attributes);
                    } catch (Throwable th2) {
                        o56.a(th2);
                    }
                }
                break;
        }
        return pu4.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v13(PlayerActivity playerActivity, k9 k9Var) {
        super(1);
        this.S = k9Var;
    }
}
