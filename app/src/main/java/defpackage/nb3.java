package defpackage;

import android.app.Activity;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nb3 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Activity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nb3(Activity activity, int i) {
        super(1);
        this.R = i;
        this.S = activity;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        Activity activity = this.S;
        switch (i) {
            case 0:
                String str = (String) obj;
                xv1.f(str, TranslateLanguage.ITALIAN);
                List list = ix2.a;
                return Boolean.valueOf(ix2.d(activity, str));
            default:
                String str2 = (String) obj;
                xv1.f(str2, TranslateLanguage.ITALIAN);
                List list2 = ix2.a;
                return Boolean.valueOf(ix2.d(activity, str2));
        }
    }
}
