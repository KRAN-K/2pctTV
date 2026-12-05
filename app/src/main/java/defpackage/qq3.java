package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qq3 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ yh3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qq3(yh3 yh3Var, int i) {
        super(1);
        this.R = i;
        this.S = yh3Var;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                String str = (String) obj;
                xv1.f(str, TranslateLanguage.ITALIAN);
                this.S.R = str;
                break;
            default:
                String str2 = (String) obj;
                xv1.f(str2, "c");
                this.S.R = str2;
                break;
        }
        return pu4.a;
    }
}
