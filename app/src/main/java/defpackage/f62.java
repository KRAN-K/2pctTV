package defpackage;

import android.os.SystemClock;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class f62 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ u02 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f62(int i, df1 df1Var) {
        super(1);
        this.R = i;
        switch (i) {
            case 1:
                this.S = (u02) df1Var;
                super(1);
                break;
            case 2:
            default:
                this.S = (u02) df1Var;
                break;
            case 3:
                this.S = (u02) df1Var;
                super(1);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r0v2, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r1v0, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r5v10, types: [bf1, u02] */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        String string;
        switch (this.R) {
            case 0:
                int iIndexOf = g62.b.indexOf(this.S.invoke(obj));
                if (iIndexOf < 0) {
                    iIndexOf = Integer.MAX_VALUE;
                }
                return Integer.valueOf(iIndexOf);
            case 1:
                String lowerCase = ((String) this.S.invoke(obj)).toLowerCase(Locale.ROOT);
                xv1.e(lowerCase, "toLowerCase(...)");
                return lowerCase;
            case 2:
                xv1.f((String) obj, TranslateLanguage.ITALIAN);
                s26.a = SystemClock.elapsedRealtime() + 60000;
                this.S.invoke();
                return pu4.a;
            default:
                List list = (List) obj;
                xv1.f(list, "values");
                String str = (String) ic0.V(list);
                if (str != null && (string = c24.p0(str).toString()) != null) {
                    if (string.length() <= 0) {
                        string = null;
                    }
                    if (string != null) {
                        this.S.invoke(string);
                    }
                }
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f62(bf1 bf1Var) {
        super(1);
        this.R = 2;
        this.S = (u02) bf1Var;
    }
}
