package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hl3 implements im2 {
    public final /* synthetic */ int R;
    public final Resources S;

    public /* synthetic */ hl3(Resources resources, int i) {
        this.R = i;
        this.S = resources;
    }

    @Override // defpackage.im2
    public final hm2 S(r74 r74Var) {
        switch (this.R) {
            case 0:
                return new ih(this.S, r74Var.y(Uri.class, AssetFileDescriptor.class));
            default:
                return new ih(this.S, qu4.b);
        }
    }
}
