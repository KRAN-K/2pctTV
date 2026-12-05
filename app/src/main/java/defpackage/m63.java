package defpackage;

import com.streamflixreborn.streamflix.providers.Provider;
import java.util.Set;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class m63 extends u02 implements uf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m63(int i, PlayerActivity playerActivity) {
        super(4);
        this.R = i;
        this.S = playerActivity;
    }

    @Override // defpackage.uf1
    public final Object b(Object obj, Object obj2, Object obj3, Object obj4) {
        Set set;
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        int iIntValue = ((Number) obj3).intValue();
        int iIntValue2 = ((Number) obj4).intValue();
        xv1.f(str, "providerName");
        PlayerActivity playerActivity = this.S;
        if (this.R == playerActivity.r1) {
            if (zBooleanValue) {
                zd3 zd3Var = zd3.a;
                Provider providerD = zd3.d(str);
                if (providerD != null && (set = playerActivity.t1) != null) {
                    set.add(zd3.i(providerD));
                }
            }
            playerActivity.x1 = iIntValue;
            playerActivity.y1 = iIntValue2;
            a63 a63Var = playerActivity.G0;
            if (a63Var != null) {
                a63Var.invoke();
            }
            if (zBooleanValue) {
                playerActivity.c3();
            }
        }
        return pu4.a;
    }
}
