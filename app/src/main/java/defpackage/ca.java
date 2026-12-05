package defpackage;

import android.graphics.Matrix;
import android.media.Image;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ca implements ws1 {
    public final Image R;
    public final qk5[] S;
    public final zl T;

    public ca(Image image) {
        this.R = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.S = new qk5[planes.length];
            for (int i = 0; i < planes.length; i++) {
                this.S[i] = new qk5(planes[i], 5);
            }
        } else {
            this.S = new qk5[0];
        }
        this.T = new zl(x84.b, image.getTimestamp(), 0, new Matrix());
    }

    @Override // defpackage.ws1
    public final rs1 D() {
        return this.T;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.R.close();
    }

    @Override // defpackage.ws1
    public final qk5[] e() {
        return this.S;
    }

    @Override // defpackage.ws1
    public final int getFormat() {
        return this.R.getFormat();
    }

    @Override // defpackage.ws1
    public final int getHeight() {
        return this.R.getHeight();
    }

    @Override // defpackage.ws1
    public final int getWidth() {
        return this.R.getWidth();
    }
}
