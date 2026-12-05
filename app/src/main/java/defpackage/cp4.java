package defpackage;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvMyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cp4 extends u02 implements df1 {
    public final /* synthetic */ TvMyListActivity R;
    public final /* synthetic */ int S;
    public final /* synthetic */ bw4 T;
    public final /* synthetic */ u02 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public cp4(TvMyListActivity tvMyListActivity, int i, bw4 bw4Var, bf1 bf1Var) {
        super(1);
        this.R = tvMyListActivity;
        this.S = i;
        this.T = bw4Var;
        this.U = (u02) bf1Var;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [bf1, u02] */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        bw4 bw4Var = this.T;
        String str = bw4Var.b;
        ?? r3 = this.U;
        int i = this.S;
        TvMyListActivity tvMyListActivity = this.R;
        if (iIntValue == 0) {
            CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
            cw4.k(tvMyListActivity, i, !bw4Var.c);
            r3.invoke();
        } else if (iIntValue == 1) {
            String string = tvMyListActivity.getString(R.string.lists_rename);
            xv1.e(string, "getString(...)");
            bp4 bp4Var = new bp4(tvMyListActivity, i, r3, 0);
            String string2 = tvMyListActivity.getString(R.string.lists_name_hint);
            xv1.e(string2, "getString(...)");
            List listP = v66.p(new yn4(string2, str, 2));
            Integer numValueOf = Integer.valueOf(R.string.lists_create);
            if (str.length() != 0) {
                numValueOf = null;
            }
            String string3 = tvMyListActivity.getString(numValueOf != null ? numValueOf.intValue() : R.string.action_save);
            xv1.e(string3, "getString(...)");
            oi1.x(tvMyListActivity, string, null, listP, string3, new f62(3, bp4Var), 36);
        } else if (iIntValue == 2) {
            String string4 = tvMyListActivity.getString(R.string.lists_delete_confirm_fmt, str);
            xv1.e(string4, "getString(...)");
            v01.A(tvMyListActivity, string4, jc0.v(tvMyListActivity.getString(R.string.lists_delete), tvMyListActivity.getString(android.R.string.cancel)), 1, null, jc0.v(Integer.valueOf(R.drawable.ic_trash), Integer.valueOf(R.drawable.ic_close)), null, new bp4(tvMyListActivity, i, r3, 1), 176);
        }
        return pu4.a;
    }
}
