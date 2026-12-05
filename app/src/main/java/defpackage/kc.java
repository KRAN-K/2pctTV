package defpackage;

import android.app.Application;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kc {
    public static final kc a = new kc();

    public final String a() {
        String processName = Application.getProcessName();
        xv1.e(processName, "getProcessName()");
        return processName;
    }
}
