package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uu1 implements vu1 {
    public final InputContentInfo R;

    public uu1(Object obj) {
        this.R = (InputContentInfo) obj;
    }

    @Override // defpackage.vu1
    public final Uri g() {
        return this.R.getContentUri();
    }

    @Override // defpackage.vu1
    public final ClipDescription getDescription() {
        return this.R.getDescription();
    }

    @Override // defpackage.vu1
    public final void j() {
        this.R.requestPermission();
    }

    @Override // defpackage.vu1
    public final Uri k() {
        return this.R.getLinkUri();
    }

    @Override // defpackage.vu1
    public final Object t() {
        return this.R;
    }

    public uu1(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.R = new InputContentInfo(uri, clipDescription, uri2);
    }
}
