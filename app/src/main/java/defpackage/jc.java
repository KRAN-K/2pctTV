package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jc {
    public static final jc a = new jc();

    public final File a(Context context) {
        xv1.f(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        xv1.e(noBackupFilesDir, "context.noBackupFilesDir");
        return noBackupFilesDir;
    }
}
