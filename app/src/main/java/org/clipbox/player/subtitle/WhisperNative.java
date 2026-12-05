package org.clipbox.player.subtitle;

import defpackage.di5;
import defpackage.f74;
import defpackage.ic4;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class WhisperNative {
    public static final WhisperNative a = new WhisperNative();
    public static final f74 b = di5.e(ic4.q0);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long nativeInit(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeRelease(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public final native String[] nativeTranscribe(long j, float[] fArr, String str, int i);
}
