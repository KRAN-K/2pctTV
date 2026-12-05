package defpackage;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wz4 implements OnReceiveContentListener {
    public final su2 a;

    public wz4(su2 su2Var) {
        this.a = su2Var;
    }

    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        bj0 bj0Var = new bj0(new qk5(contentInfo));
        bj0 bj0VarA = ((qa4) this.a).a(view, bj0Var);
        if (bj0VarA == null) {
            return null;
        }
        if (bj0VarA == bj0Var) {
            return contentInfo;
        }
        ContentInfo contentInfoM = bj0VarA.a.m();
        Objects.requireNonNull(contentInfoM);
        return aj.m(contentInfoM);
    }
}
