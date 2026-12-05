package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cp extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cp(int i, int i2) {
        super(1);
        this.R = i2;
        this.S = i;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                tw1 tw1Var = (tw1) obj;
                xv1.f(tw1Var, "json");
                rw1 rw1VarH = tw1Var.h("notifications");
                mv1 mv1VarH = q46.h(0, rw1VarH.R.size());
                ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
                Iterator it = mv1VarH.iterator();
                while (true) {
                    lv1 lv1Var = (lv1) it;
                    if (!lv1Var.T) {
                        return new fo(arrayList, tw1Var.u(0L, "lib_ver"), tw1Var.u(0L, "cfg_ver"), this.S);
                    }
                    tw1 tw1VarF = rw1VarH.f(lv1Var.nextInt());
                    long j = tw1VarF.j(TranslateLanguage.INDONESIAN);
                    String strK = tw1VarF.k("title");
                    String strK2 = tw1VarF.k("body");
                    String strW = tw1VarF.w("image_url", "");
                    xv1.e(strW, "optString(...)");
                    arrayList.add(new ko(j, strK, strK2, strW));
                }
                break;
            default:
                ((Number) obj).intValue();
                throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + this.S + '.');
        }
    }
}
