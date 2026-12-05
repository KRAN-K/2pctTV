package defpackage;

import android.webkit.ServiceWorkerClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class x63 extends ServiceWorkerClient {
    public final /* synthetic */ PlayerActivity a;

    public x63(PlayerActivity playerActivity) {
        this.a = playerActivity;
    }

    @Override // android.webkit.ServiceWorkerClient
    public final WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
        xv1.f(webResourceRequest, "request");
        try {
            y43 y43Var = this.a.q4;
            if (y43Var == null) {
                return null;
            }
            y43Var.invoke(webResourceRequest);
            return null;
        } catch (Throwable th) {
            o56.a(th);
            return null;
        }
    }
}
