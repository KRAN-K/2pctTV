package defpackage;

import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ny implements vm0 {
    public final /* synthetic */ int a;

    public /* synthetic */ ny(int i) {
        this.a = i;
    }

    @Override // defpackage.vm0
    public final Class a() {
        switch (this.a) {
            case 0:
                return ByteBuffer.class;
            case 1:
                throw new UnsupportedOperationException("Not implemented");
            default:
                return ParcelFileDescriptor.class;
        }
    }

    @Override // defpackage.vm0
    public final wm0 b(Object obj) {
        switch (this.a) {
            case 0:
                return new oy((ByteBuffer) obj);
            case 1:
                return new xm0(obj);
            default:
                return new qd1((ParcelFileDescriptor) obj);
        }
    }
}
