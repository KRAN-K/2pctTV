package defpackage;

import android.R;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;
import org.clipbox.player.ui.AdPageActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class m6 extends WebChromeClient {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m6(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        int i = 0;
        switch (this.a) {
            case 0:
                q6 q6Var = (q6) this.b;
                f8 f8Var = q6Var.i;
                if (xv1.a(f8Var.g, "block")) {
                    return false;
                }
                if (!f8Var.b(z2 || (q6Var.b && SystemClock.uptimeMillis() < q6Var.k))) {
                    return false;
                }
                String str = f8.y;
                return d26.b(q6Var.a, message, new l6(q6Var, i));
            default:
                AdPageActivity adPageActivity = (AdPageActivity) this.b;
                int i2 = AdPageActivity.D0;
                if (xv1.a(adPageActivity.w().g, "block") || !adPageActivity.w().b(z2)) {
                    return false;
                }
                String str2 = f8.y;
                return d26.b(adPageActivity, message, new b7(adPageActivity, i));
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        switch (this.a) {
            case 1:
                AdPageActivity adPageActivity = (AdPageActivity) this.b;
                View view = adPageActivity.B0;
                if (view != null) {
                    ((ViewGroup) adPageActivity.findViewById(R.id.content)).removeView(view);
                }
                adPageActivity.B0 = null;
                adPageActivity.C0 = null;
                break;
            default:
                super.onHideCustomView();
                break;
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        switch (this.a) {
            case 0:
                if (permissionRequest != null) {
                    permissionRequest.deny();
                }
                break;
            default:
                if (permissionRequest != null) {
                    permissionRequest.deny();
                }
                break;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        switch (this.a) {
            case 1:
                ProgressBar progressBar = ((AdPageActivity) this.b).t0;
                if (progressBar != null) {
                    progressBar.setVisibility(i >= 100 ? 8 : 0);
                    return;
                } else {
                    xv1.q("progress");
                    throw null;
                }
            default:
                super.onProgressChanged(webView, i);
                return;
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        switch (this.a) {
            case 0:
                if (customViewCallback != null) {
                    customViewCallback.onCustomViewHidden();
                }
                break;
            default:
                AdPageActivity adPageActivity = (AdPageActivity) this.b;
                int i = AdPageActivity.D0;
                if (adPageActivity.w().l && view != null) {
                    ViewGroup viewGroup = (ViewGroup) adPageActivity.findViewById(R.id.content);
                    View view2 = adPageActivity.B0;
                    if (view2 != null) {
                        viewGroup.removeView(view2);
                    }
                    adPageActivity.B0 = view;
                    adPageActivity.C0 = customViewCallback;
                    viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
                } else if (customViewCallback != null) {
                    customViewCallback.onCustomViewHidden();
                }
                break;
        }
    }
}
