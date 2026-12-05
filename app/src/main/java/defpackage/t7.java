package defpackage;

import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class t7 extends WebChromeClient {
    public final /* synthetic */ v7 a;
    public final /* synthetic */ FrameLayout b;

    public t7(v7 v7Var, FrameLayout frameLayout) {
        this.a = v7Var;
        this.b = frameLayout;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        v7 v7Var = this.a;
        f8 f8Var = v7Var.E;
        if (!xv1.a(f8Var.g, "block")) {
            if (v7Var.e) {
                z2 = SystemClock.uptimeMillis() < v7Var.u;
            }
            if (f8Var.b(z2)) {
                String str = f8.y;
                return d26.b(v7Var.a, message, new s7(v7Var, 0));
            }
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        if (callback != null) {
            callback.invoke(str, false, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        v7 v7Var = this.a;
        View view = v7Var.F;
        if (view != null) {
            this.b.removeView(view);
        }
        v7Var.F = null;
        v7Var.G = null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        if (permissionRequest != null) {
            permissionRequest.deny();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        v7 v7Var = this.a;
        if (!v7Var.E.l || view == null) {
            if (customViewCallback != null) {
                customViewCallback.onCustomViewHidden();
                return;
            }
            return;
        }
        View view2 = v7Var.F;
        FrameLayout frameLayout = this.b;
        if (view2 != null) {
            frameLayout.removeView(view2);
        }
        v7Var.F = view;
        v7Var.G = customViewCallback;
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
    }
}
