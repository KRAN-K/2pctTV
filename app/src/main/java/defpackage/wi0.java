package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wi0 extends or {
    public final ContentResolver V;
    public Uri W;
    public AssetFileDescriptor X;
    public FileInputStream Y;
    public long Z;
    public boolean a0;

    public wi0(Context context) {
        super(false);
        this.V = context.getContentResolver();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // defpackage.bn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void close() {
        /*
            r5 = this;
            r0 = 0
            r5.W = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.Y     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            if (r3 == 0) goto L12
            r3.close()     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            goto L12
        Le:
            r3 = move-exception
            goto L44
        L10:
            r3 = move-exception
            goto L3e
        L12:
            r5.Y = r0
            android.content.res.AssetFileDescriptor r3 = r5.X     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            if (r3 == 0) goto L20
            r3.close()     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            goto L20
        L1c:
            r1 = move-exception
            goto L32
        L1e:
            r3 = move-exception
            goto L2c
        L20:
            r5.X = r0
            boolean r0 = r5.a0
            if (r0 == 0) goto L2b
            r5.a0 = r2
            r5.c()
        L2b:
            return
        L2c:
            vi0 r4 = new vi0     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r1, r3)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L1c
        L32:
            r5.X = r0
            boolean r0 = r5.a0
            if (r0 == 0) goto L3d
            r5.a0 = r2
            r5.c()
        L3d:
            throw r1
        L3e:
            vi0 r4 = new vi0     // Catch: java.lang.Throwable -> Le
            r4.<init>(r1, r3)     // Catch: java.lang.Throwable -> Le
            throw r4     // Catch: java.lang.Throwable -> Le
        L44:
            r5.Y = r0
            android.content.res.AssetFileDescriptor r4 = r5.X     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            if (r4 == 0) goto L52
            r4.close()     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            goto L52
        L4e:
            r1 = move-exception
            goto L64
        L50:
            r3 = move-exception
            goto L5e
        L52:
            r5.X = r0
            boolean r0 = r5.a0
            if (r0 == 0) goto L5d
            r5.a0 = r2
            r5.c()
        L5d:
            throw r3
        L5e:
            vi0 r4 = new vi0     // Catch: java.lang.Throwable -> L4e
            r4.<init>(r1, r3)     // Catch: java.lang.Throwable -> L4e
            throw r4     // Catch: java.lang.Throwable -> L4e
        L64:
            r5.X = r0
            boolean r0 = r5.a0
            if (r0 == 0) goto L6f
            r5.a0 = r2
            r5.c()
        L6f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi0.close():void");
    }

    @Override // defpackage.bn0
    public final long e(in0 in0Var) throws vi0 {
        int i;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            try {
                Uri uri = in0Var.a;
                long j = in0Var.f;
                long j2 = in0Var.e;
                Uri uriNormalizeScheme = uri.normalizeScheme();
                this.W = uriNormalizeScheme;
                g();
                boolean zEquals = "content".equals(uriNormalizeScheme.getScheme());
                ContentResolver contentResolver = this.V;
                if (zEquals) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
                } else {
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriNormalizeScheme, "r");
                }
                this.X = assetFileDescriptorOpenAssetFileDescriptor;
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    i = 2000;
                    try {
                        throw new vi0(2000, new IOException("Could not open file descriptor for: " + uriNormalizeScheme));
                    } catch (IOException e) {
                        e = e;
                        if (e instanceof FileNotFoundException) {
                            i = 2005;
                        }
                        throw new vi0(i, e);
                    }
                }
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                this.Y = fileInputStream;
                if (length != -1 && j2 > length) {
                    throw new vi0(2008, null);
                }
                long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j2) - startOffset;
                if (jSkip != j2) {
                    throw new vi0(2008, null);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.Z = -1L;
                    } else {
                        long jPosition = size - channel.position();
                        this.Z = jPosition;
                        if (jPosition < 0) {
                            throw new vi0(2008, null);
                        }
                    }
                } else {
                    long j3 = length - jSkip;
                    this.Z = j3;
                    if (j3 < 0) {
                        throw new vi0(2008, null);
                    }
                }
                if (j != -1) {
                    long j4 = this.Z;
                    this.Z = j4 == -1 ? j : Math.min(j4, j);
                }
                this.a0 = true;
                h(in0Var);
                return j != -1 ? j : this.Z;
            } catch (IOException e2) {
                e = e2;
                i = 2000;
            }
        } catch (vi0 e3) {
            throw e3;
        }
    }

    @Override // defpackage.bn0
    public final Uri getUri() {
        return this.W;
    }

    @Override // defpackage.um0
    public final int read(byte[] bArr, int i, int i2) throws vi0 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.Z;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new vi0(2000, e);
                }
            }
            FileInputStream fileInputStream = this.Y;
            int i3 = lw4.a;
            int i4 = fileInputStream.read(bArr, i, i2);
            if (i4 != -1) {
                long j2 = this.Z;
                if (j2 != -1) {
                    this.Z = j2 - ((long) i4);
                }
                a(i4);
                return i4;
            }
        }
        return -1;
    }
}
