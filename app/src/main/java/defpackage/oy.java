package defpackage;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oy implements wm0, gv2 {
    public final ByteBuffer R;

    public oy(ByteBuffer byteBuffer) {
        this.R = byteBuffer;
    }

    @Override // defpackage.gv2
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Long l = (Long) obj;
        messageDigest.update(bArr);
        synchronized (this.R) {
            this.R.position(0);
            messageDigest.update(this.R.putLong(l.longValue()).array());
        }
    }

    @Override // defpackage.wm0
    public Object p() {
        ByteBuffer byteBuffer = this.R;
        byteBuffer.position(0);
        return byteBuffer;
    }

    public oy() {
        this.R = ByteBuffer.allocate(8);
    }

    @Override // defpackage.wm0
    public void c() {
    }
}
