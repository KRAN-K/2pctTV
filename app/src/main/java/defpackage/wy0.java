package defpackage;

import android.media.MediaDrm;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class wy0 {
    public static boolean a(Throwable th) {
        return th instanceof MediaDrm.MediaDrmStateException;
    }

    public static int b(Throwable th) {
        return lw4.t(lw4.u(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
    }
}
