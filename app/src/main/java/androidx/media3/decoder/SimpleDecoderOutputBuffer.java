package androidx.media3.decoder;

import androidx.media3.decoder.ffmpeg.a;
import defpackage.jo0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends jo0 {
    public final a W;
    public ByteBuffer X;

    public SimpleDecoderOutputBuffer(a aVar) {
        this.W = aVar;
    }

    @Override // defpackage.jo0
    public final void x() {
        super.x();
        ByteBuffer byteBuffer = this.X;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // defpackage.jo0
    public final void y() {
        this.W.a.m(this);
    }
}
