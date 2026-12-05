package defpackage;

import android.net.Uri;
import android.webkit.DownloadListener;
import org.clipbox.player.ui.SupportActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f6 implements DownloadListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f6(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                q6 q6Var = (q6) obj;
                xv1.f(q6Var, "this$0");
                if (q6Var.i.k && !q6Var.b) {
                    Uri uri = Uri.parse(str);
                    xv1.e(uri, "parse(...)");
                    q6Var.f(uri);
                    break;
                }
                break;
            case 1:
                v7 v7Var = (v7) obj;
                xv1.f(v7Var, "this$0");
                if (v7Var.E.k && !v7Var.e) {
                    Uri uri2 = Uri.parse(str);
                    xv1.e(uri2, "parse(...)");
                    v7Var.h(uri2);
                    break;
                }
                break;
            default:
                SupportActivity supportActivity = (SupportActivity) obj;
                int i2 = SupportActivity.v0;
                try {
                    Uri uri3 = Uri.parse(str);
                    xv1.e(uri3, "parse(...)");
                    supportActivity.y(uri3);
                } catch (Throwable th) {
                    o56.a(th);
                }
                break;
        }
    }
}
