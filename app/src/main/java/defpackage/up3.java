package defpackage;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class up3 extends View {
    public Window R;
    public tp3 S;

    private float getBrightness() {
        Window window = this.R;
        if (window != null) {
            return window.getAttributes().screenBrightness;
        }
        ej5.b("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
        return Float.NaN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness(float f) {
        if (this.R == null) {
            ej5.b("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
            return;
        }
        if (Float.isNaN(f)) {
            ej5.b("ScreenFlashView", "setBrightness: value is NaN!");
            return;
        }
        WindowManager.LayoutParams attributes = this.R.getAttributes();
        attributes.screenBrightness = f;
        this.R.setAttributes(attributes);
        ej5.a("ScreenFlashView");
    }

    private void setScreenFlashUiInfo(is1 is1Var) {
        ej5.a("ScreenFlashView");
    }

    public is1 getScreenFlash() {
        return this.S;
    }

    public long getVisibilityRampUpAnimationDurationMillis() {
        return 1000L;
    }

    public void setController(l20 l20Var) {
        a96.a();
    }

    public void setScreenFlashWindow(Window window) {
        a96.a();
        if (this.R != window) {
            this.S = window == null ? null : new tp3(this);
        }
        this.R = window;
        setScreenFlashUiInfo(getScreenFlash());
    }
}
