package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u14 implements hm2 {
    public final /* synthetic */ int a;
    public final hm2 b;

    public /* synthetic */ u14(hm2 hm2Var, int i) {
        this.a = i;
        this.b = hm2Var;
    }

    @Override // defpackage.hm2
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        switch (this.a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }

    @Override // defpackage.hm2
    public final gm2 b(Object obj, int i, int i2, lv2 lv2Var) {
        Uri uriFromFile;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    uriFromFile = null;
                } else if (str.charAt(0) == '/') {
                    uriFromFile = Uri.fromFile(new File(str));
                } else {
                    Uri uri = Uri.parse(str);
                    uriFromFile = uri.getScheme() == null ? Uri.fromFile(new File(str)) : uri;
                }
                if (uriFromFile == null) {
                    return null;
                }
                hm2 hm2Var = this.b;
                if (hm2Var.a(uriFromFile)) {
                    return hm2Var.b(uriFromFile, i, i2, lv2Var);
                }
                return null;
            default:
                return this.b.b(new wh1((URL) obj), i, i2, lv2Var);
        }
    }
}
