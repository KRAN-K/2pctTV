package defpackage;

import android.content.res.Resources;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fu implements kl3, im2 {
    public final Resources R;

    public /* synthetic */ fu(Resources resources) {
        this.R = resources;
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return new ih(this.R, r74Var.y(Uri.class, InputStream.class));
    }

    @Override // defpackage.kl3
    public al3 v(al3 al3Var, lv2 lv2Var) {
        if (al3Var == null) {
            return null;
        }
        return new ku(this.R, al3Var);
    }
}
