package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.media.ImageWriter;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y75 {
    public final e20 a;
    public final z75 b;
    public boolean c = false;
    public final boolean d;
    public final boolean e;
    public m40 f;
    public u40 g;
    public it1 h;
    public ImageWriter i;

    public y75(e20 e20Var) {
        boolean z;
        this.d = false;
        this.e = false;
        this.a = e20Var;
        int[] iArr = (int[]) e20Var.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr == null) {
            z = false;
            break;
        }
        int length = iArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            } else {
                if (iArr[i] == 4) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.d = z;
        this.e = vu0.a.h(ZslDisablerQuirk.class) != null;
        ca4 ca4Var = new ca4(16);
        z75 z75Var = new z75();
        z75Var.S = new Object();
        z75Var.R = new ArrayDeque(3);
        z75Var.T = ca4Var;
        this.b = z75Var;
    }
}
