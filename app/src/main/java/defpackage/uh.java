package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uh implements ua2 {
    public static final ArrayDeque X = new ArrayDeque();
    public static final Object Y = new Object();
    public final MediaCodec R;
    public final HandlerThread S;
    public sh T;
    public final AtomicReference U;
    public final dg0 V;
    public boolean W;

    public uh(MediaCodec mediaCodec, HandlerThread handlerThread) {
        dg0 dg0Var = new dg0();
        this.R = mediaCodec;
        this.S = handlerThread;
        this.V = dg0Var;
        this.U = new AtomicReference();
    }

    public static th b() {
        ArrayDeque arrayDeque = X;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new th();
                }
                return (th) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ua2
    public final void A() {
        RuntimeException runtimeException = (RuntimeException) this.U.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // defpackage.ua2
    public final void a(int i, hg0 hg0Var, long j, int i2) {
        A();
        th thVarB = b();
        thVarB.a = i;
        thVarB.b = 0;
        thVarB.d = j;
        thVarB.e = i2;
        MediaCodec.CryptoInfo cryptoInfo = thVarB.c;
        cryptoInfo.numSubSamples = hg0Var.b;
        int[] iArr = (int[]) hg0Var.g;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = (int[]) hg0Var.h;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = (byte[]) hg0Var.f;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = (byte[]) hg0Var.e;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = hg0Var.a;
        if (lw4.a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(hg0Var.c, hg0Var.d));
        }
        this.T.obtainMessage(2, thVarB).sendToTarget();
    }

    @Override // defpackage.ua2
    public final void d(Bundle bundle) {
        A();
        sh shVar = this.T;
        int i = lw4.a;
        shVar.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // defpackage.ua2
    public final void e(int i, int i2, long j, int i3) {
        A();
        th thVarB = b();
        thVarB.a = i;
        thVarB.b = i2;
        thVarB.d = j;
        thVarB.e = i3;
        sh shVar = this.T;
        int i4 = lw4.a;
        shVar.obtainMessage(1, thVarB).sendToTarget();
    }

    @Override // defpackage.ua2
    public final void flush() {
        if (this.W) {
            try {
                sh shVar = this.T;
                shVar.getClass();
                shVar.removeCallbacksAndMessages(null);
                dg0 dg0Var = this.V;
                dg0Var.b();
                sh shVar2 = this.T;
                shVar2.getClass();
                shVar2.obtainMessage(3).sendToTarget();
                dg0Var.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // defpackage.ua2
    public final void shutdown() {
        if (this.W) {
            flush();
            this.S.quit();
        }
        this.W = false;
    }

    @Override // defpackage.ua2
    public final void start() {
        if (this.W) {
            return;
        }
        HandlerThread handlerThread = this.S;
        handlerThread.start();
        this.T = new sh(this, handlerThread.getLooper(), 0);
        this.W = true;
    }
}
