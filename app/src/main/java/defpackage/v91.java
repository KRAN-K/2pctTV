package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class v91 extends or {
    public RandomAccessFile V;
    public Uri W;
    public long X;
    public boolean Y;

    @Override // defpackage.bn0
    public final void close() {
        this.W = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.V;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.V = null;
                if (this.Y) {
                    this.Y = false;
                    c();
                }
            } catch (IOException e) {
                throw new u91(2000, e);
            }
        } catch (Throwable th) {
            this.V = null;
            if (this.Y) {
                this.Y = false;
                c();
            }
            throw th;
        }
    }

    @Override // defpackage.bn0
    public final long e(in0 in0Var) throws u91 {
        Uri uri = in0Var.a;
        long j = in0Var.e;
        this.W = uri;
        g();
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.V = randomAccessFile;
            try {
                randomAccessFile.seek(j);
                long length = in0Var.f;
                if (length == -1) {
                    length = this.V.length() - j;
                }
                this.X = length;
                if (length < 0) {
                    throw new u91(null, null, 2008);
                }
                this.Y = true;
                h(in0Var);
                return this.X;
            } catch (IOException e) {
                throw new u91(2000, e);
            }
        } catch (FileNotFoundException e2) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new u91((lw4.a < 21 || !t91.b(e2.getCause())) ? 2005 : 2006, e2);
            }
            String path2 = uri.getPath();
            String query = uri.getQuery();
            String fragment = uri.getFragment();
            StringBuilder sbT = t00.t("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
            sbT.append(fragment);
            throw new u91(sbT.toString(), e2, 1004);
        } catch (SecurityException e3) {
            throw new u91(2006, e3);
        } catch (RuntimeException e4) {
            throw new u91(2000, e4);
        }
    }

    @Override // defpackage.bn0
    public final Uri getUri() {
        return this.W;
    }

    @Override // defpackage.um0
    public final int read(byte[] bArr, int i, int i2) throws u91 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.X;
        if (j == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.V;
            int i3 = lw4.a;
            int i4 = randomAccessFile.read(bArr, i, (int) Math.min(j, i2));
            if (i4 > 0) {
                this.X -= (long) i4;
                a(i4);
            }
            return i4;
        } catch (IOException e) {
            throw new u91(2000, e);
        }
    }
}
