package defpackage;

import org.clipbox.player.ui.MyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ro2 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ MyListActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ro2(MyListActivity myListActivity, int i) {
        super(0);
        this.R = i;
        this.S = myListActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        MyListActivity myListActivity = this.S;
        switch (i) {
            case 0:
                int i2 = MyListActivity.G0;
                myListActivity.D();
                return pu4Var;
            case 1:
                myListActivity.runOnUiThread(new yo2(myListActivity, 0));
                return pu4Var;
            case 2:
                myListActivity.runOnUiThread(new yo2(myListActivity, 1));
                return pu4Var;
            case 3:
                int i3 = MyListActivity.G0;
                myListActivity.D();
                return pu4Var;
            case 4:
                j93 j93Var = j93.a;
                return Integer.valueOf(j93.D(myListActivity));
            case 5:
                return Integer.valueOf(myListActivity.getIntent().getIntExtra("user_list", 0));
            default:
                myListActivity.runOnUiThread(new yo2(myListActivity, 3));
                return pu4Var;
        }
    }
}
