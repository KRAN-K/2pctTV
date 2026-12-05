package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n73 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n73(int i, long j) {
        super(1);
        this.R = i;
        this.S = j;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                xv1.f(entry, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(this.S - ((Number) ((qw2) entry.getValue()).R).longValue() > 20000);
            default:
                Map.Entry entry2 = (Map.Entry) obj;
                xv1.f(entry2, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(this.S - ((tx3) entry2.getValue()).b > 240000);
        }
    }
}
