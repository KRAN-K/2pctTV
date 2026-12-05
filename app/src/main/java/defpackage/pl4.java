package defpackage;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pl4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ ImageView S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pl4(ImageView imageView, int i) {
        super(0);
        this.R = i;
        this.S = imageView;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        ImageView imageView = this.S;
        switch (i) {
            case 0:
                ao4 ao4Var = ao4.a;
                Bitmap bitmapE = ao4.e();
                if (bitmapE != null) {
                    imageView.setImageBitmap(bitmapE);
                }
                break;
            case 1:
                ao4 ao4Var2 = ao4.a;
                Bitmap bitmapE2 = ao4.e();
                if (bitmapE2 != null) {
                    imageView.setImageBitmap(bitmapE2);
                }
                break;
            case 2:
                ao4 ao4Var3 = ao4.a;
                Bitmap bitmapE3 = ao4.e();
                if (bitmapE3 != null) {
                    imageView.setImageBitmap(bitmapE3);
                }
                break;
            case 3:
                ao4 ao4Var4 = ao4.a;
                Bitmap bitmapE4 = ao4.e();
                if (bitmapE4 != null) {
                    imageView.setImageBitmap(bitmapE4);
                }
                break;
            case 4:
                ao4 ao4Var5 = ao4.a;
                Bitmap bitmapE5 = ao4.e();
                if (bitmapE5 != null) {
                    imageView.setImageBitmap(bitmapE5);
                }
                break;
            case 5:
                ao4 ao4Var6 = ao4.a;
                Bitmap bitmapE6 = ao4.e();
                if (bitmapE6 != null) {
                    imageView.setImageBitmap(bitmapE6);
                }
                break;
            case 6:
                ao4 ao4Var7 = ao4.a;
                Bitmap bitmapE7 = ao4.e();
                if (bitmapE7 != null) {
                    imageView.setImageBitmap(bitmapE7);
                }
                break;
            default:
                ao4 ao4Var8 = ao4.a;
                Bitmap bitmapE8 = ao4.e();
                if (bitmapE8 != null) {
                    imageView.setImageBitmap(bitmapE8);
                }
                break;
        }
        return pu4Var;
    }
}
