package defpackage;

import android.graphics.Bitmap;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vy implements al3 {
    public final /* synthetic */ int R = 2;
    public final Object S;

    public vy(byte[] bArr) {
        j26.c(bArr, "Argument must not be null");
        this.S = bArr;
    }

    @Override // defpackage.al3
    public final void b() {
        int i = this.R;
    }

    @Override // defpackage.al3
    public final int c() {
        switch (this.R) {
            case 0:
                return ((byte[]) this.S).length;
            case 1:
                return 1;
            default:
                return jw4.c((Bitmap) this.S);
        }
    }

    @Override // defpackage.al3
    public final Class d() {
        switch (this.R) {
            case 0:
                return byte[].class;
            case 1:
                return ((File) this.S).getClass();
            default:
                return Bitmap.class;
        }
    }

    @Override // defpackage.al3
    public final Object get() {
        switch (this.R) {
            case 0:
                return (byte[]) this.S;
            case 1:
                return (File) this.S;
            default:
                return (Bitmap) this.S;
        }
    }

    public vy(File file) {
        j26.c(file, "Argument must not be null");
        this.S = file;
    }

    public vy(Bitmap bitmap) {
        this.S = bitmap;
    }

    private final void a() {
    }

    private final void e() {
    }

    private final void f() {
    }
}
