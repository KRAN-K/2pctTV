package defpackage;

import android.net.Uri;
import org.clipbox.player.ui.AccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w2 implements i5, b64 {
    public final /* synthetic */ AccountActivity R;

    public /* synthetic */ w2(AccountActivity accountActivity) {
        this.R = accountActivity;
    }

    @Override // defpackage.b64
    public void a() {
        int i = AccountActivity.x0;
        AccountActivity accountActivity = this.R;
        xv1.f(accountActivity, "this$0");
        if (j93.a.d(accountActivity) != null) {
            accountActivity.B();
            return;
        }
        v4 v4Var = accountActivity.q0;
        if (v4Var != null) {
            v4Var.G.setRefreshing(false);
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    @Override // defpackage.i5
    public void l(Object obj) {
        Uri uri = (Uri) obj;
        int i = AccountActivity.x0;
        if (uri != null) {
            AccountActivity accountActivity = this.R;
            l46.c(pi5.a(accountActivity), null, new j3(accountActivity, uri, (qj0) null, 0), 3);
        }
    }
}
