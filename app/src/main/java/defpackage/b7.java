package defpackage;

import android.net.Uri;
import android.webkit.WebView;
import com.google.mlkit.nl.translate.TranslateLanguage;
import org.clipbox.player.ui.AdPageActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class b7 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ AdPageActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b7(AdPageActivity adPageActivity, int i) {
        super(1);
        this.R = i;
        this.S = adPageActivity;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                Uri uri = (Uri) obj;
                xv1.f(uri, "u");
                if (xv1.a(uri.getScheme(), "https") || xv1.a(uri.getScheme(), "http")) {
                    WebView webView = this.S.q0;
                    if (webView == null) {
                        xv1.q("web");
                        throw null;
                    }
                    webView.loadUrl(uri.toString());
                }
                return pu4.a;
            default:
                Uri uri2 = (Uri) obj;
                xv1.f(uri2, TranslateLanguage.ITALIAN);
                WebView webView2 = this.S.q0;
                if (webView2 != null) {
                    webView2.loadUrl(uri2.toString());
                    return pu4.a;
                }
                xv1.q("web");
                throw null;
        }
    }
}
