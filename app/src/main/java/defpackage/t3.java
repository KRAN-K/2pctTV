package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class t3 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t3(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(0);
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
        this.V = obj4;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        Object obj = this.V;
        Object obj2 = this.U;
        Object obj3 = this.T;
        Object obj4 = this.S;
        switch (i) {
            case 0:
                AccountActivity accountActivity = (AccountActivity) obj3;
                String string = ((EditText) obj4).getText().toString();
                if (!c24.J(string)) {
                    l46.c(pi5.a(accountActivity), null, new o3((String) obj2, string, (yh3) obj, accountActivity, (qj0) null), 3);
                } else {
                    df6.o(accountActivity, R.string.account_current_password_hint, false);
                }
                break;
            case 1:
                Context context = (Context) obj2;
                p60 p60Var = (p60) obj4;
                if (!((Boolean) p60Var.c.invoke()).booleanValue()) {
                    ((n60) obj3).itemView.performHapticFeedback(3);
                    j93 j93Var = j93.a;
                    j93.E(context);
                    TmdbMovie tmdbMovie = (TmdbMovie) obj;
                    df6.q(context, tmdbMovie, p60Var.f, new o60(p60Var, tmdbMovie, 2));
                }
                break;
            case 2:
                MyListActivity myListActivity = (MyListActivity) obj2;
                int bindingAdapterPosition = ((so2) obj4).getBindingAdapterPosition();
                if (bindingAdapterPosition != -1 && bindingAdapterPosition != 0) {
                    ((View) obj3).performHapticFeedback(3);
                    w16.d(myListActivity, ((bw4) ((to2) obj).b.get(bindingAdapterPosition - 1)).a, new ro2(myListActivity, 0));
                }
                break;
            case 3:
                ((fq4) obj4).a();
                int i2 = ((wh3) obj2).R;
                int number = ((TmdbApi$TmdbEpisode) obj).getNumber();
                mi3 mi3Var = PlayerActivity.b9;
                ((PlayerActivity) obj3).p0(i2, number);
                break;
            default:
                ((y83) obj4).itemView.performHapticFeedback(3);
                j93 j93Var2 = j93.a;
                Context context2 = (Context) obj3;
                j93.E(context2);
                df6.s(context2, (TmdbMovie) obj2, ((sn3) obj).c, 8);
                break;
        }
        return pu4Var;
    }
}
