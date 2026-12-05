package defpackage;

import androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lx2 {
    public static final lx2 c = new lx2(false, false);
    public static final lx2 d = new lx2(true, true);
    public final boolean a;
    public final boolean b;

    public lx2(rk1 rk1Var, int i) {
        switch (i) {
            case 2:
                rk1Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = rk1Var.a;
                int size = arrayList2.size();
                boolean z = false;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    qe3 qe3Var = (qe3) obj;
                    if (CaptureIntentPreviewQuirk.class.isAssignableFrom(qe3Var.getClass())) {
                        arrayList.add(qe3Var);
                    }
                }
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    if (((CaptureIntentPreviewQuirk) obj2).a()) {
                        z = true;
                        this.a = z;
                        this.b = rk1Var.g(ImageCaptureFailedForVideoSnapshotQuirk.class);
                        break;
                    }
                }
                this.a = z;
                this.b = rk1Var.g(ImageCaptureFailedForVideoSnapshotQuirk.class);
                break;
            default:
                this.a = rk1Var.g(ImageCaptureFailWithAutoFlashQuirk.class);
                this.b = vu0.a.h(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
                break;
        }
    }

    public void a(qi qiVar) {
        if (qiVar == null || this.b) {
            return;
        }
        for (int i = 0; i < qiVar.R; i++) {
            String str = qiVar.S[i];
            if (!qi.q(str)) {
                qiVar.S[i] = y06.a(str);
            }
        }
    }

    public lx2(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }
}
