package defpackage;

import android.os.RemoteException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class di {
    public int a;
    public int b;
    public Object c;
    public Object d;

    public di() {
        this.c = new long[10];
        this.d = new Object[10];
    }

    public synchronized void a(Object obj, long j) {
        int i = this.b;
        if (i > 0) {
            if (j <= ((long[]) this.c)[((this.a + i) - 1) % ((Object[]) this.d).length]) {
                b();
            }
        }
        c();
        int i2 = this.a;
        int i3 = this.b;
        Object[] objArr = (Object[]) this.d;
        int length = (i2 + i3) % objArr.length;
        ((long[]) this.c)[length] = j;
        objArr[length] = obj;
        this.b = i3 + 1;
    }

    public synchronized void b() {
        this.a = 0;
        this.b = 0;
        Arrays.fill((Object[]) this.d, (Object) null);
    }

    public void c() {
        int length = ((Object[]) this.d).length;
        if (this.b < length) {
            return;
        }
        int i = length * 2;
        long[] jArr = new long[i];
        Object[] objArr = new Object[i];
        int i2 = this.a;
        int i3 = length - i2;
        System.arraycopy((long[]) this.c, i2, jArr, 0, i3);
        System.arraycopy((Object[]) this.d, this.a, objArr, 0, i3);
        int i4 = this.a;
        if (i4 > 0) {
            System.arraycopy((long[]) this.c, 0, jArr, i3, i4);
            System.arraycopy((Object[]) this.d, 0, objArr, i3, this.a);
        }
        this.c = jArr;
        this.d = objArr;
        this.a = 0;
    }

    public Object d(long j, boolean z) {
        Object objG = null;
        long j2 = Long.MAX_VALUE;
        while (this.b > 0) {
            long j3 = j - ((long[]) this.c)[this.a];
            if (j3 < 0 && (z || (-j3) >= j2)) {
                break;
            }
            objG = g();
            j2 = j3;
        }
        return objG;
    }

    public synchronized Object e() {
        return this.b == 0 ? null : g();
    }

    public synchronized Object f(long j) {
        return d(j, true);
    }

    public Object g() {
        r26.g(this.b > 0);
        Object[] objArr = (Object[]) this.d;
        int i = this.a;
        Object obj = objArr[i];
        objArr[i] = null;
        this.a = (i + 1) % objArr.length;
        this.b--;
        return obj;
    }

    public synchronized int h() {
        return this.b;
    }

    public synchronized void i() {
        try {
            ka kaVar = (ka) this.d;
            if (kaVar.R) {
                ((bv5) kaVar.S).zzj((byte[]) this.c);
                ((bv5) ((ka) this.d).S).zzi(this.a);
                ((bv5) ((ka) this.d).S).zzg(this.b);
                ((bv5) ((ka) this.d).S).zzh();
                ((bv5) ((ka) this.d).S).zzf();
            }
        } catch (RemoteException unused) {
        }
    }

    public di(int i, float[] fArr, float[] fArr2, int i2) {
        this.a = i;
        r26.c(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
        this.c = fArr;
        this.d = fArr2;
        this.b = i2;
    }
}
