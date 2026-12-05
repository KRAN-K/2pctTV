package defpackage;

import android.hardware.display.DisplayManager;
import android.view.Display;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class da3 implements DisplayManager.DisplayListener {
    public final /* synthetic */ ha3 a;

    public da3(ha3 ha3Var) {
        this.a = ha3Var;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        ha3 ha3Var = this.a;
        Display display = ha3Var.getDisplay();
        if (display == null || display.getDisplayId() != i) {
            return;
        }
        ha3Var.a();
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
