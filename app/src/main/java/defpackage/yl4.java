package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.WeakHashMap;
import org.clipbox.player.tv.TvAccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yl4 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvAccountActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yl4(TvAccountActivity tvAccountActivity, int i) {
        super(1);
        this.R = i;
        this.S = tvAccountActivity;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        int i2 = 0;
        pu4 pu4Var = pu4.a;
        TvAccountActivity tvAccountActivity = this.S;
        switch (i) {
            case 0:
                xv1.f((e64) obj, TranslateLanguage.ITALIAN);
                tvAccountActivity.N0 = false;
                if (!tvAccountActivity.isFinishing()) {
                    WeakHashMap weakHashMap = cm4.a;
                    cm4.b(tvAccountActivity);
                    tvAccountActivity.F();
                }
                break;
            case 1:
                if (((Number) obj).intValue() == 1 && !tvAccountActivity.N0) {
                    tvAccountActivity.N0 = true;
                    cm4.c(tvAccountActivity);
                    x64 x64Var = x64.a;
                    x64.z(tvAccountActivity, new yl4(tvAccountActivity, i2));
                }
                break;
            default:
                Integer numValueOf = Integer.valueOf(((Number) obj).intValue());
                int i3 = TvAccountActivity.T0;
                tvAccountActivity.A(numValueOf);
                break;
        }
        return pu4Var;
    }
}
