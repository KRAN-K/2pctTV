package defpackage;

import android.os.Handler;
import android.os.Message;
import androidx.media3.ui.PlayerNotificationManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a52 implements Handler.Callback {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ a52(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.R) {
            case 0:
                e52 e52Var = (e52) this.S;
                for (d52 d52Var : e52Var.d) {
                    c52 c52Var = e52Var.c;
                    if (!d52Var.d && d52Var.c) {
                        db1 db1VarE = d52Var.b.e();
                        d52Var.b = new ka(4);
                        d52Var.c = false;
                        c52Var.e(d52Var.a, db1VarE);
                    }
                    if (e52Var.b.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                return ((PlayerNotificationManager) this.S).handleMessage(message);
        }
    }
}
