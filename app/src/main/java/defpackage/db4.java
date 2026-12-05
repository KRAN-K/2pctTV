package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class db4 implements gb4, im2, ov4 {
    public static final String[] S = {"_data"};
    public final ContentResolver R;

    public /* synthetic */ db4(ContentResolver contentResolver) {
        this.R = contentResolver;
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return new pv4(this);
    }

    @Override // defpackage.gb4
    public Cursor a(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        return this.R.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, S, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
    }

    @Override // defpackage.ov4
    public qm0 c(Uri uri) {
        return new e14(1, uri, this.R);
    }
}
