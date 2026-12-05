package defpackage;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class aw implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ ImageView S;
    public final /* synthetic */ Bitmap T;

    public /* synthetic */ aw(fw fwVar, ImageView imageView, Bitmap bitmap, int i) {
        this.R = i;
        this.S = imageView;
        this.T = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ImageView imageView = this.S;
                Bitmap bitmap = this.T;
                fw.a(imageView, bitmap);
                fw.b(imageView, bitmap);
                break;
            case 1:
                ImageView imageView2 = this.S;
                Bitmap bitmap2 = this.T;
                fw.a(imageView2, bitmap2);
                fw.b(imageView2, bitmap2);
                break;
            default:
                ImageView imageView3 = this.S;
                xv1.f(imageView3, "$imgView");
                imageView3.setImageBitmap(this.T);
                break;
        }
    }

    public /* synthetic */ aw(ImageView imageView, Bitmap bitmap) {
        this.R = 2;
        this.S = imageView;
        this.T = bitmap;
    }
}
