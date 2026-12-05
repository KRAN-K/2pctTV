package defpackage;

import android.net.Uri;
import com.google.mlkit.nl.translate.TranslateLanguage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s7 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ v7 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s7(v7 v7Var, int i) {
        super(1);
        this.R = i;
        this.S = v7Var;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                Uri uri = (Uri) obj;
                xv1.f(uri, "u");
                v7 v7Var = this.S;
                v7.a(v7Var, uri, xv1.a(v7Var.E.g, "inapp"));
                break;
            default:
                Uri uri2 = (Uri) obj;
                xv1.f(uri2, TranslateLanguage.ITALIAN);
                v7.a(this.S, uri2, false);
                break;
        }
        return pu4.a;
    }
}
