package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.hardware.camera2.CameraDevice;
import android.net.Uri;
import android.view.MenuItem;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ud implements im2 {
    public Object R;
    public Object S;

    public /* synthetic */ ud(Object obj, Object obj2) {
        this.R = obj;
        this.S = obj2;
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        Context context = (Context) this.R;
        Class cls = (Class) this.S;
        return new ke3(context, r74Var.y(File.class, cls), r74Var.y(Uri.class, cls), cls);
    }

    public void c() {
        td tdVar = (td) this.R;
        if (tdVar != null) {
            try {
                ((xd) this.S).b0.unregisterReceiver(tdVar);
            } catch (IllegalArgumentException unused) {
            }
            this.R = null;
        }
    }

    public void d() {
        yx3 yx3Var = (yx3) this.R;
        h40 h40Var = (h40) this.S;
        HashSet hashSet = yx3Var.e;
        if (hashSet.remove(h40Var) && hashSet.isEmpty()) {
            yx3Var.b();
        }
    }

    public abstract IntentFilter e();

    public abstract int f();

    public MenuItem g(MenuItem menuItem) {
        if (!(menuItem instanceof v44)) {
            return menuItem;
        }
        v44 v44Var = (v44) menuItem;
        if (((vv3) this.S) == null) {
            this.S = new vv3();
        }
        MenuItem menuItem2 = (MenuItem) ((vv3) this.S).getOrDefault(v44Var, null);
        if (menuItem2 != null) {
            return menuItem2;
        }
        hk2 hk2Var = new hk2((Context) this.R, v44Var);
        ((vv3) this.S).put(v44Var, hk2Var);
        return hk2Var;
    }

    public abstract void h();

    public void i() {
        c();
        IntentFilter intentFilterE = e();
        if (intentFilterE.countActions() == 0) {
            return;
        }
        if (((td) this.R) == null) {
            this.R = new td(this, 0);
        }
        ((xd) this.S).b0.registerReceiver((td) this.R, intentFilterE);
    }

    public abstract z26 j(int i, byte[] bArr);

    public void k(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int iPosition = byteBuffer.position();
        z26 z26Var = (z26) this.R;
        z26Var.getClass();
        if (byteBuffer.remaining() < bArr2.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr2);
        if (bArr.length != z26Var.a()) {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + z26Var.a());
        }
        int iRemaining = byteBufferWrap.remaining();
        int i = iRemaining / 64;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            ByteBuffer byteBufferB = z26Var.b(z26Var.b + i3, bArr);
            if (i3 == i) {
                s06.b(byteBuffer, byteBufferWrap, byteBufferB, iRemaining % 64);
            } else {
                s06.b(byteBuffer, byteBufferWrap, byteBufferB, 64);
            }
        }
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        byte[] bArr4 = new byte[32];
        ((z26) this.S).b(0, bArr).get(bArr4);
        int iRemaining2 = byteBuffer.remaining();
        int i4 = iRemaining2 % 16;
        int i5 = i4 == 0 ? iRemaining2 : (iRemaining2 + 16) - i4;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i5 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr3);
        byteBufferOrder.position(0);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i5);
        byteBufferOrder.putLong(0L);
        byteBufferOrder.putLong(iRemaining2);
        byte[] bArrArray = byteBufferOrder.array();
        long jE = xj5.e(0, bArr4) & 67108863;
        long jE2 = (xj5.e(3, bArr4) >> 2) & 67108611;
        int i6 = 6;
        long jE3 = (xj5.e(6, bArr4) >> 4) & 67092735;
        long jE4 = (xj5.e(9, bArr4) >> 6) & 66076671;
        long jE5 = (xj5.e(12, bArr4) >> 8) & 1048575;
        long j = jE2 * 5;
        long j2 = jE3 * 5;
        long j3 = jE4 * 5;
        long j4 = jE5 * 5;
        int i7 = 17;
        byte[] bArr5 = new byte[17];
        int i8 = 0;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        while (true) {
            int length = bArrArray.length;
            if (i8 >= length) {
                long j10 = j5 + (j6 >> 26);
                long j11 = j10 & 67108863;
                long j12 = j7 + (j10 >> 26);
                long j13 = j12 & 67108863;
                long j14 = j8 + (j12 >> 26);
                long j15 = j14 & 67108863;
                long j16 = ((j14 >> 26) * 5) + j9;
                long j17 = j16 & 67108863;
                long j18 = (j6 & 67108863) + (j16 >> 26);
                long j19 = j17 + 5;
                long j20 = j18 + (j19 >> 26);
                long j21 = j11 + (j20 >> 26);
                long j22 = j13 + (j21 >> 26);
                long j23 = (j15 + (j22 >> 26)) - 67108864;
                long j24 = j23 >> 63;
                long j25 = ~j24;
                long j26 = (j18 & j24) | (j20 & 67108863 & j25);
                long j27 = (j11 & j24) | (j21 & 67108863 & j25);
                long j28 = (j13 & j24) | (j22 & 67108863 & j25);
                long jE6 = xj5.e(16, bArr4) + (((j17 & j24) | (j19 & 67108863 & j25) | (j26 << 26)) & 4294967295L);
                long jE7 = xj5.e(20, bArr4) + (((j26 >> i6) | (j27 << 20)) & 4294967295L) + (jE6 >> 32);
                long jE8 = xj5.e(24, bArr4) + (((j27 >> 12) | (j28 << 14)) & 4294967295L) + (jE7 >> 32);
                long jE9 = xj5.e(28, bArr4);
                byte[] bArr6 = new byte[16];
                xj5.f(bArr6, jE6 & 4294967295L, 0);
                xj5.f(bArr6, jE7 & 4294967295L, 4);
                xj5.f(bArr6, jE8 & 4294967295L, 8);
                xj5.f(bArr6, ((((j28 >> 18) | (((j15 & j24) | (j23 & j25)) << 8)) & 4294967295L) + jE9 + (jE8 >> 32)) & 4294967295L, 12);
                byteBuffer.limit(byteBuffer.limit() + 16);
                byteBuffer.put(bArr6);
                return;
            }
            int iMin = Math.min(16, length - i8);
            System.arraycopy(bArrArray, i8, bArr5, 0, iMin);
            bArr5[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr5, iMin + 1, i7, (byte) 0);
            }
            long jE10 = j9 + (xj5.e(0, bArr5) & 67108863);
            long jE11 = j6 + ((xj5.e(3, bArr5) >> 2) & 67108863);
            long jE12 = j5 + ((xj5.e(i6, bArr5) >> 4) & 67108863);
            long jE13 = j7 + ((xj5.e(9, bArr5) >> i6) & 67108863);
            long j29 = jE2;
            long jE14 = j8 + (((xj5.e(12, bArr5) >> 8) & 67108863) | ((long) (bArr5[16] << 24)));
            long j30 = (jE14 * j) + (jE13 * j2) + (jE12 * j3) + (jE11 * j4) + (jE10 * jE);
            long j31 = (jE14 * j2) + (jE13 * j3) + (jE12 * j4) + (jE11 * jE) + (jE10 * j29) + (j30 >> 26);
            long j32 = (jE14 * j3) + (jE13 * j4) + (jE12 * jE) + (jE11 * j29) + (jE10 * jE3) + (j31 >> 26);
            long j33 = (jE14 * j4) + (jE13 * jE) + (jE12 * j29) + (jE11 * jE3) + (jE10 * jE4) + (j32 >> 26);
            long j34 = jE14 * jE;
            long j35 = j34 + (jE13 * j29) + (jE12 * jE3) + (jE11 * jE4) + (jE10 * jE5) + (j33 >> 26);
            long j36 = ((j35 >> 26) * 5) + (j30 & 67108863);
            j9 = j36 & 67108863;
            j6 = (j31 & 67108863) + (j36 >> 26);
            i8 += 16;
            j8 = j35 & 67108863;
            i6 = i6;
            jE2 = j29;
            j7 = j33 & 67108863;
            j5 = j32 & 67108863;
            i7 = 17;
        }
    }

    public ud(Context context) {
        this.R = context;
    }

    public ud(CameraDevice cameraDevice, p20 p20Var) {
        cameraDevice.getClass();
        this.R = cameraDevice;
        this.S = p20Var;
    }

    public ud(xd xdVar) {
        this.S = xdVar;
    }
}
