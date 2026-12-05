package defpackage;

import android.app.Notification;
import android.widget.RemoteViews;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tr2 extends cs2 {
    @Override // defpackage.cs2
    public final void apply(er2 er2Var) {
        ((Notification.Builder) ((r74) er2Var).T).setStyle(sr2.a());
    }

    @Override // defpackage.cs2
    public final boolean displayCustomViewInline() {
        return true;
    }

    @Override // defpackage.cs2
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
    }

    @Override // defpackage.cs2
    public final RemoteViews makeBigContentView(er2 er2Var) {
        return null;
    }

    @Override // defpackage.cs2
    public final RemoteViews makeContentView(er2 er2Var) {
        return null;
    }

    @Override // defpackage.cs2
    public final RemoteViews makeHeadsUpContentView(er2 er2Var) {
        return null;
    }
}
