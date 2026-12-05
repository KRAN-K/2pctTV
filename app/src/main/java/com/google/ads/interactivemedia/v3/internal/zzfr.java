package com.google.ads.interactivemedia.v3.internal;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzfr implements Runnable {
    private zzfr() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        try {
            zzfs.zzd = MessageDigest.getInstance("MD5");
            countDownLatch = zzfs.zzb;
        } catch (NoSuchAlgorithmException unused) {
            countDownLatch = zzfs.zzb;
        } catch (Throwable th) {
            zzfs.zzb.countDown();
            throw th;
        }
        countDownLatch.countDown();
    }

    public /* synthetic */ zzfr(zzfq zzfqVar) {
    }
}
