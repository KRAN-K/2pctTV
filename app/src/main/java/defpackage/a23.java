package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Map;
import java.util.Set;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class a23 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a23(int i, PlayerActivity playerActivity) {
        super(1);
        this.R = i;
        this.S = playerActivity;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                xv1.f(entry, TranslateLanguage.ITALIAN);
                Set set = this.S.j5;
                Object key = entry.getKey();
                xv1.e(key, "<get-key>(...)");
                String str = (String) key;
                return Integer.valueOf(set.contains(c24.p0(c24.f0(str, "] ", str)).toString()) ? 0 : 1);
            case 1:
                m13 m13Var = (m13) obj;
                xv1.f(m13Var, TranslateLanguage.ITALIAN);
                return PlayerActivity.W(this.S, m13Var);
            case 2:
                m13 m13Var2 = (m13) obj;
                xv1.f(m13Var2, TranslateLanguage.ITALIAN);
                return PlayerActivity.W(this.S, m13Var2);
            case 3:
                m13 m13Var3 = (m13) obj;
                xv1.f(m13Var3, TranslateLanguage.ITALIAN);
                return PlayerActivity.W(this.S, m13Var3);
            case 4:
                PlayerActivity.B4(((Number) obj).intValue(), this.S);
                return pu4.a;
            default:
                m13 m13Var4 = (m13) obj;
                xv1.f(m13Var4, TranslateLanguage.ITALIAN);
                return PlayerActivity.W(this.S, m13Var4);
        }
    }
}
