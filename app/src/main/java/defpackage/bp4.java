package defpackage;

import java.util.concurrent.CopyOnWriteArrayList;
import org.clipbox.player.tv.TvMyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bp4 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvMyListActivity S;
    public final /* synthetic */ int T;
    public final /* synthetic */ u02 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public bp4(TvMyListActivity tvMyListActivity, int i, bf1 bf1Var, int i2) {
        super(1);
        this.R = i2;
        switch (i2) {
            case 1:
                this.S = tvMyListActivity;
                this.T = i;
                this.U = (u02) bf1Var;
                super(1);
                break;
            default:
                this.S = tvMyListActivity;
                this.T = i;
                this.U = (u02) bf1Var;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [bf1, u02] */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        ?? r2 = this.U;
        int i2 = this.T;
        TvMyListActivity tvMyListActivity = this.S;
        switch (i) {
            case 0:
                String str = (String) obj;
                xv1.f(str, "name");
                CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
                cw4.h(tvMyListActivity, i2, str);
                r2.invoke();
                break;
            default:
                if (((Number) obj).intValue() == 0) {
                    CopyOnWriteArrayList copyOnWriteArrayList2 = cw4.a;
                    cw4.d(tvMyListActivity, i2);
                    r2.invoke();
                }
                break;
        }
        return pu4Var;
    }
}
