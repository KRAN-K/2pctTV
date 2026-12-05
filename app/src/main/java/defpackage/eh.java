package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class eh extends or {
    public final AssetManager V;
    public Uri W;
    public InputStream X;
    public long Y;
    public boolean Z;

    public eh(Context context) {
        super(false);
        this.V = context.getAssets();
    }

    @Override // defpackage.bn0
    public final void close() {
        this.W = null;
        try {
            try {
                InputStream inputStream = this.X;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.X = null;
                if (this.Z) {
                    this.Z = false;
                    c();
                }
            } catch (IOException e) {
                throw new dh(2000, e);
            }
        } catch (Throwable th) {
            this.X = null;
            if (this.Z) {
                this.Z = false;
                c();
            }
            throw th;
        }
    }

    @Override // defpackage.bn0
    public final long e(in0 in0Var) throws dh {
        try {
            Uri uri = in0Var.a;
            long j = in0Var.e;
            this.W = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            g();
            InputStream inputStreamOpen = this.V.open(path, 1);
            this.X = inputStreamOpen;
            if (inputStreamOpen.skip(j) < j) {
                throw new dh(2008, null);
            }
            long j2 = in0Var.f;
            if (j2 != -1) {
                this.Y = j2;
            } else {
                long jAvailable = this.X.available();
                this.Y = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.Y = -1L;
                }
            }
            this.Z = true;
            h(in0Var);
            return this.Y;
        } catch (dh e) {
            throw e;
        } catch (IOException e2) {
            throw new dh(e2 instanceof FileNotFoundException ? 2005 : 2000, e2);
        }
    }

    @Override // defpackage.bn0
    public final Uri getUri() {
        return this.W;
    }

    @Override // defpackage.um0
    public final int read(byte[] bArr, int i, int i2) throws dh {
        if (i2 == 0) {
            return 0;
        }
        long j = this.Y;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new dh(2000, e);
                }
            }
            InputStream inputStream = this.X;
            int i3 = lw4.a;
            int i4 = inputStream.read(bArr, i, i2);
            if (i4 != -1) {
                long j2 = this.Y;
                if (j2 != -1) {
                    this.Y = j2 - ((long) i4);
                }
                a(i4);
                return i4;
            }
        }
        return -1;
    }
}
