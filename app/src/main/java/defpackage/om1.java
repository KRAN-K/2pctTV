package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class om1 extends u02 implements df1 {
    public static final om1 R = new om1(1);

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        y82 y82Var = (y82) obj;
        xv1.f(y82Var, TranslateLanguage.ITALIAN);
        return (String) ((z82) ((b92) y82Var).a()).get(1);
    }
}
