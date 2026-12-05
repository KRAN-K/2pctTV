package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class xe0 extends Activity implements d32, k02 {
    public final f32 R = new f32(this);

    @Override // defpackage.k02
    public final boolean d(KeyEvent keyEvent) {
        xv1.f(keyEvent, "event");
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        xv1.f(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        xv1.e(decorView, "window.decorView");
        if (rh5.a(decorView, keyEvent)) {
            return true;
        }
        return rh5.b(this, decorView, this, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        xv1.f(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        xv1.e(decorView, "window.decorView");
        if (rh5.a(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = yj3.S;
        wj3.b(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        xv1.f(bundle, "outState");
        r22 r22Var = r22.R;
        this.R.g();
        super.onSaveInstanceState(bundle);
    }
}
