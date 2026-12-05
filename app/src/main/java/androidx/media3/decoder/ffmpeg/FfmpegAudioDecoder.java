package androidx.media3.decoder.ffmpeg;

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import defpackage.go0;
import defpackage.h91;
import defpackage.io0;
import defpackage.jo0;
import defpackage.jx2;
import defpackage.lw4;
import defpackage.mc1;
import defpackage.r26;
import defpackage.xv3;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class FfmpegAudioDecoder extends xv3 {
    public final String o;
    public final byte[] p;
    public final int q;
    public int r;
    public long s;
    public boolean t;
    public volatile int u;
    public volatile int v;

    public FfmpegAudioDecoder(int i, mc1 mc1Var, boolean z) throws h91 {
        byte[] bArr;
        byte[] bArrArray;
        super(new io0[16], new SimpleDecoderOutputBuffer[16]);
        if (!FfmpegLibrary.d()) {
            throw new h91("Failed to load decoder native libraries.");
        }
        String str = mc1Var.m;
        str.getClass();
        String strA = FfmpegLibrary.a(str);
        strA.getClass();
        this.o = strA;
        List list = mc1Var.p;
        switch (str) {
            case "audio/vorbis":
                byte[] bArr2 = (byte[]) list.get(0);
                byte[] bArr3 = (byte[]) list.get(1);
                byte[] bArr4 = new byte[bArr2.length + bArr3.length + 6];
                bArr4[0] = (byte) (bArr2.length >> 8);
                bArr4[1] = (byte) (bArr2.length & 255);
                System.arraycopy(bArr2, 0, bArr4, 2, bArr2.length);
                bArr4[bArr2.length + 2] = 0;
                bArr4[bArr2.length + 3] = 0;
                bArr4[bArr2.length + 4] = (byte) (bArr3.length >> 8);
                bArr4[bArr2.length + 5] = (byte) (bArr3.length & 255);
                System.arraycopy(bArr3, 0, bArr4, bArr2.length + 6, bArr3.length);
                bArr = bArr4;
                break;
            case "audio/mp4a-latm":
            case "audio/opus":
                bArrArray = (byte[]) list.get(0);
                bArr = bArrArray;
                break;
            case "audio/alac":
                byte[] bArr5 = (byte[]) list.get(0);
                int length = bArr5.length + 12;
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
                byteBufferAllocate.putInt(length);
                byteBufferAllocate.putInt(1634492771);
                byteBufferAllocate.putInt(0);
                byteBufferAllocate.put(bArr5, 0, bArr5.length);
                bArrArray = byteBufferAllocate.array();
                bArr = bArrArray;
                break;
            default:
                bArrArray = null;
                bArr = bArrArray;
                break;
        }
        this.p = bArr;
        this.q = z ? 4 : 2;
        this.r = z ? 131070 : 65535;
        long jFfmpegInitialize = ffmpegInitialize(strA, bArr, z, mc1Var.B, mc1Var.A);
        this.s = jFfmpegInitialize;
        if (jFfmpegInitialize == 0) {
            throw new h91("Initialization failed.");
        }
        int i2 = this.g;
        io0[] io0VarArr = this.e;
        r26.g(i2 == io0VarArr.length);
        for (io0 io0Var : io0VarArr) {
            io0Var.z(i);
        }
    }

    private native int ffmpegDecode(long j, ByteBuffer byteBuffer, int i, SimpleDecoderOutputBuffer simpleDecoderOutputBuffer, ByteBuffer byteBuffer2, int i2);

    private native int ffmpegGetChannelCount(long j);

    private native int ffmpegGetSampleRate(long j);

    private native long ffmpegInitialize(String str, byte[] bArr, boolean z, int i, int i2);

    private native void ffmpegRelease(long j);

    private native long ffmpegReset(long j, byte[] bArr);

    private ByteBuffer growOutputBuffer(SimpleDecoderOutputBuffer simpleDecoderOutputBuffer, int i) {
        this.r = i;
        ByteBuffer byteBuffer = simpleDecoderOutputBuffer.X;
        byteBuffer.getClass();
        r26.c(i >= byteBuffer.limit());
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(iPosition);
        byteBufferOrder.limit(i);
        simpleDecoderOutputBuffer.X = byteBufferOrder;
        return byteBufferOrder;
    }

    @Override // defpackage.xv3
    public final io0 f() {
        return new io0(2, FfmpegLibrary.b());
    }

    @Override // defpackage.xv3
    public final jo0 g() {
        return new SimpleDecoderOutputBuffer(new a(this));
    }

    @Override // defpackage.xv3
    public final go0 h(Throwable th) {
        return new h91("Unexpected decode error", th);
    }

    @Override // defpackage.xv3
    public final go0 i(io0 io0Var, jo0 jo0Var, boolean z) {
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = (SimpleDecoderOutputBuffer) jo0Var;
        if (z) {
            long jFfmpegReset = ffmpegReset(this.s, this.p);
            this.s = jFfmpegReset;
            if (jFfmpegReset == 0) {
                return new h91("Error resetting (see logcat).");
            }
        }
        ByteBuffer byteBuffer = io0Var.V;
        int i = lw4.a;
        int iLimit = byteBuffer.limit();
        long j = io0Var.X;
        int i2 = this.r;
        simpleDecoderOutputBuffer.T = j;
        ByteBuffer byteBuffer2 = simpleDecoderOutputBuffer.X;
        if (byteBuffer2 == null || byteBuffer2.capacity() < i2) {
            simpleDecoderOutputBuffer.X = ByteBuffer.allocateDirect(i2).order(ByteOrder.nativeOrder());
        }
        simpleDecoderOutputBuffer.X.position(0);
        simpleDecoderOutputBuffer.X.limit(i2);
        int iFfmpegDecode = ffmpegDecode(this.s, byteBuffer, iLimit, simpleDecoderOutputBuffer, simpleDecoderOutputBuffer.X, this.r);
        if (iFfmpegDecode == -2) {
            return new h91("Error decoding (see logcat).");
        }
        if (iFfmpegDecode == -1) {
            simpleDecoderOutputBuffer.V = true;
            return null;
        }
        if (iFfmpegDecode == 0) {
            simpleDecoderOutputBuffer.V = true;
            return null;
        }
        if (!this.t) {
            this.u = ffmpegGetChannelCount(this.s);
            this.v = ffmpegGetSampleRate(this.s);
            if (this.v == 0 && "alac".equals(this.o)) {
                this.p.getClass();
                jx2 jx2Var = new jx2(this.p);
                jx2Var.G(this.p.length - 4);
                this.v = jx2Var.y();
            }
            this.t = true;
        }
        ByteBuffer byteBuffer3 = simpleDecoderOutputBuffer.X;
        byteBuffer3.getClass();
        byteBuffer3.position(0);
        byteBuffer3.limit(iFfmpegDecode);
        return null;
    }

    public final String n() {
        return "ffmpeg" + FfmpegLibrary.c() + "-" + this.o;
    }

    @Override // defpackage.xv3, defpackage.ao0
    public final void release() {
        super.release();
        ffmpegRelease(this.s);
        this.s = 0L;
    }
}
