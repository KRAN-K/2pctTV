package defpackage;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.widget.RemoteViews;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ur2 extends cs2 {
    public int[] a = null;
    public MediaSessionCompat$Token b;

    @Override // defpackage.cs2
    public final void apply(er2 er2Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            gr2.d((Notification.Builder) ((r74) er2Var).T, gr2.b(hr2.a(gr2.a(), null, 0, null, Boolean.FALSE), this.a, this.b));
        } else {
            gr2.d((Notification.Builder) ((r74) er2Var).T, gr2.b(gr2.a(), this.a, this.b));
        }
    }

    @Override // defpackage.cs2
    public final RemoteViews makeBigContentView(er2 er2Var) {
        return null;
    }

    @Override // defpackage.cs2
    public final RemoteViews makeContentView(er2 er2Var) {
        return null;
    }
}
