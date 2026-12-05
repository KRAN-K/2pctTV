package defpackage;

import android.app.NotificationChannel;
import java.nio.file.attribute.AclEntryPermission;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class ai3 {
    public static /* synthetic */ NotificationChannel a(String str) {
        return new NotificationChannel("cast_media_notification", str, 2);
    }

    public static /* bridge */ /* synthetic */ Class f() {
        return AclEntryPermission.class;
    }
}
