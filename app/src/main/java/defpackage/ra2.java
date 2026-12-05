package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface ra2 {
    void a(int i, hg0 hg0Var, long j, int i2);

    void d(Bundle bundle);

    void e(int i, int i2, long j, int i3);

    default boolean f(bb2 bb2Var) {
        return false;
    }

    void flush();

    MediaFormat h();

    void l(int i, long j);

    int m();

    void n(mb2 mb2Var, Handler handler);

    int o(MediaCodec.BufferInfo bufferInfo);

    void q(int i, boolean z);

    void release();

    void s(int i);

    ByteBuffer w(int i);

    void x(Surface surface);

    ByteBuffer y(int i);
}
