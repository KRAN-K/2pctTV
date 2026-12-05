package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ze1 implements fg1, im2, wm0, q34, mb3, xt2, u52, g40, j31, qk3, xj2, gv2 {
    public final /* synthetic */ int R;
    public Object S;

    public /* synthetic */ ze1(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.xt2
    public r55 E(View view, r55 r55Var) {
        NavigationView navigationView = (NavigationView) this.S;
        if (navigationView.S == null) {
            navigationView.S = new Rect();
        }
        Rect rect = navigationView.S;
        int iB = r55Var.b();
        p55 p55Var = r55Var.a;
        rect.set(iB, r55Var.d(), r55Var.c(), r55Var.a());
        qp2 qp2Var = navigationView.c0;
        qp2Var.getClass();
        int iD = r55Var.d();
        if (qp2Var.q0 != iD) {
            qp2Var.q0 = iD;
            int i = (qp2Var.S.getChildCount() <= 0 && qp2Var.o0) ? qp2Var.q0 : 0;
            NavigationMenuView navigationMenuView = qp2Var.R;
            navigationMenuView.setPadding(0, i, 0, navigationMenuView.getPaddingBottom());
        }
        NavigationMenuView navigationMenuView2 = qp2Var.R;
        navigationMenuView2.setPadding(0, navigationMenuView2.getPaddingTop(), 0, r55Var.a());
        zz4.b(qp2Var.S, r55Var);
        navigationView.setWillNotDraw(p55Var.j().equals(bv1.e) || navigationView.R == null);
        navigationView.postInvalidateOnAnimation();
        return p55Var.c();
    }

    @Override // defpackage.xj2
    public void K(zj2 zj2Var) {
        Toolbar toolbar = (Toolbar) this.S;
        k4 k4Var = toolbar.R.n0;
        if (k4Var == null || !k4Var.k()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.A0.S).iterator();
            while (it.hasNext()) {
                ((nd1) it.next()).a.t();
            }
        }
        f34 f34Var = toolbar.I0;
        if (f34Var != null) {
            f34Var.K(zj2Var);
        }
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        switch (this.R) {
            case 2:
                return new tp1((qd1) this.S);
            default:
                return new ih((Resources) this.S, r74Var.y(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public void a(ll2... ll2VarArr) {
        xv1.f(ll2VarArr, "migrations");
        for (ll2 ll2Var : ll2VarArr) {
            int i = ll2Var.a;
            int i2 = ll2Var.b;
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.S;
            Integer numValueOf = Integer.valueOf(i);
            Object treeMap = linkedHashMap.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                linkedHashMap.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i2))) {
                Objects.toString(treeMap2.get(Integer.valueOf(i2)));
                ll2Var.toString();
            }
            treeMap2.put(Integer.valueOf(i2), ll2Var);
        }
    }

    @Override // defpackage.fg1
    public void b(Throwable th) {
        switch (this.R) {
            case 1:
                ((wz) this.S).b(th);
                return;
            default:
                e74 e74Var = (e74) this.S;
                synchronized (e74Var.a) {
                    try {
                        List list = e74Var.k;
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((zs0) it.next()).b();
                            }
                            e74Var.k = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                e74Var.u.d();
                jl2 jl2Var = e74Var.b;
                jl2Var.i(e74Var);
                synchronized (jl2Var.b) {
                    ((LinkedHashSet) jl2Var.e).remove(e74Var);
                    break;
                }
                return;
        }
    }

    @Override // defpackage.wm0
    public void c() {
        ((tg3) this.S).d();
    }

    @Override // defpackage.gv2
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.S)) {
            ((ByteBuffer) this.S).position(0);
            messageDigest.update(((ByteBuffer) this.S).putInt(num.intValue()).array());
        }
    }

    public int e(int[] iArr, int i) throws sh3 {
        int[] iArr2;
        int[] iArr3;
        int iC;
        int i2;
        yg1 yg1Var = (yg1) this.S;
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            iArr2 = iArr;
        } else {
            int i3 = 1;
            while (i3 < length && iArr[i3] == 0) {
                i3++;
            }
            if (i3 == length) {
                iArr2 = new int[]{0};
            } else {
                int i4 = length - i3;
                int[] iArr4 = new int[i4];
                System.arraycopy(iArr, i3, iArr4, 0, i4);
                iArr2 = iArr4;
            }
        }
        int[] iArr5 = new int[i];
        boolean z = true;
        for (int i5 = 0; i5 < i; i5++) {
            int i6 = yg1Var.a[yg1Var.g + i5];
            if (i6 == 0) {
                i2 = iArr2[iArr2.length - 1];
            } else {
                if (i6 == 1) {
                    iC = 0;
                    for (int i7 : iArr2) {
                        yg1 yg1Var2 = yg1.h;
                        iC ^= i7;
                    }
                } else {
                    iC = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i8 = 1; i8 < length2; i8++) {
                        iC = yg1Var.c(i6, iC) ^ iArr2[i8];
                    }
                }
                i2 = iC;
            }
            iArr5[(i - 1) - i5] = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            return 0;
        }
        zg1 zg1Var = new zg1(yg1Var, iArr5);
        zg1 zg1VarA = yg1Var.a(i, 1);
        zg1 zg1Var2 = yg1Var.c;
        if (zg1VarA.d() >= zg1Var.d()) {
            zg1VarA = zg1Var;
            zg1Var = zg1VarA;
        }
        zg1 zg1Var3 = yg1Var.d;
        zg1 zg1Var4 = zg1VarA;
        zg1 zg1VarA2 = zg1Var;
        zg1 zg1Var5 = zg1Var4;
        zg1 zg1Var6 = zg1Var2;
        while (zg1Var5.d() * 2 >= i) {
            if (zg1Var5.e()) {
                throw new sh3("r_{i-1} was zero");
            }
            int iB = yg1Var.b(zg1Var5.c(zg1Var5.d()));
            zg1 zg1VarA3 = zg1Var2;
            while (zg1VarA2.d() >= zg1Var5.d() && !zg1VarA2.e()) {
                int iD = zg1VarA2.d() - zg1Var5.d();
                int iC2 = yg1Var.c(zg1VarA2.c(zg1VarA2.d()), iB);
                zg1VarA3 = zg1VarA3.a(yg1Var.a(iD, iC2));
                zg1VarA2 = zg1VarA2.a(zg1Var5.h(iD, iC2));
            }
            zg1 zg1VarA4 = zg1VarA3.g(zg1Var3).a(zg1Var6);
            if (zg1VarA2.d() >= zg1Var5.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + zg1VarA2 + ", rLast: " + zg1Var5);
            }
            zg1 zg1Var7 = zg1VarA2;
            zg1VarA2 = zg1Var5;
            zg1Var5 = zg1Var7;
            zg1Var6 = zg1Var3;
            zg1Var3 = zg1VarA4;
        }
        int iC3 = zg1Var3.c(0);
        if (iC3 == 0) {
            throw new sh3("sigmaTilde(0) was zero");
        }
        int iB2 = yg1Var.b(iC3);
        zg1[] zg1VarArr = {zg1Var3.f(iB2), zg1Var5.f(iB2)};
        zg1 zg1Var8 = zg1VarArr[0];
        zg1 zg1Var9 = zg1VarArr[1];
        int iD2 = zg1Var8.d();
        if (iD2 == 1) {
            iArr3 = new int[]{zg1Var8.c(1)};
        } else {
            int[] iArr6 = new int[iD2];
            int i9 = 0;
            for (int i10 = 1; i10 < yg1Var.e && i9 < iD2; i10++) {
                if (zg1Var8.b(i10) == 0) {
                    iArr6[i9] = yg1Var.b(i10);
                    i9++;
                }
            }
            if (i9 != iD2) {
                throw new sh3("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i11 = 0; i11 < length3; i11++) {
            int iB3 = yg1Var.b(iArr3[i11]);
            int iC4 = 1;
            for (int i12 = 0; i12 < length3; i12++) {
                if (i11 != i12) {
                    int iC5 = yg1Var.c(iArr3[i12], iB3);
                    iC4 = yg1Var.c(iC4, (iC5 & 1) == 0 ? iC5 | 1 : iC5 & (-2));
                }
            }
            int iC6 = yg1Var.c(zg1Var9.b(iB3), yg1Var.b(iC4));
            iArr7[i11] = iC6;
            if (yg1Var.g != 0) {
                iArr7[i11] = yg1Var.c(iC6, iB3);
            }
        }
        for (int i13 = 0; i13 < iArr3.length; i13++) {
            int length4 = iArr.length - 1;
            int i14 = iArr3[i13];
            if (i14 == 0) {
                throw new IllegalArgumentException();
            }
            int i15 = length4 - yg1Var.b[i14];
            if (i15 < 0) {
                throw new sh3("Bad error location");
            }
            iArr[i15] = iArr[i15] ^ iArr7[i13];
        }
        return iArr3.length;
    }

    @Override // defpackage.mb3
    public void f(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        }
        ((ProfileInstallReceiver) this.S).setResultCode(i);
    }

    @Override // defpackage.xj2
    public boolean j(zj2 zj2Var, MenuItem menuItem) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // defpackage.j31
    public boolean l(Object obj, File file, lv2 lv2Var) throws Throwable {
        InputStream inputStream = (InputStream) obj;
        b96 b96Var = (b96) this.S;
        byte[] bArr = (byte[]) b96Var.e(65536, byte[].class);
        boolean z = false;
        ?? r2 = 0;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i = inputStream.read(bArr);
                        r2 = -1;
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    } catch (IOException unused) {
                        fileOutputStream = fileOutputStream2;
                        Log.isLoggable("StreamEncoder", 3);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        b96Var.i(bArr);
                        r2 = fileOutputStream;
                    } catch (Throwable th) {
                        th = th;
                        r2 = fileOutputStream2;
                        if (r2 != 0) {
                            try {
                                r2.close();
                            } catch (IOException unused3) {
                            }
                        }
                        b96Var.i(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused4) {
                }
                b96Var.i(bArr);
                z = true;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused5) {
        }
        return z;
    }

    @Override // defpackage.g40
    public void onCancel() {
        ((yx3) this.S).a();
    }

    @Override // defpackage.u52
    public void onLoadCompleted(x52 x52Var, long j, long j2) {
        boolean z;
        em0 em0Var = (em0) this.S;
        synchronized (ck5.b) {
            z = ck5.c;
        }
        if (z) {
            em0Var.b();
        } else {
            em0Var.a.p(new IOException(new ConcurrentModificationException()));
        }
    }

    @Override // defpackage.u52
    public v52 onLoadError(x52 x52Var, long j, long j2, IOException iOException, int i) {
        ((em0) this.S).a.p(iOException);
        return a62.e;
    }

    @Override // defpackage.fg1
    public void onSuccess(Object obj) {
        switch (this.R) {
            case 1:
                wz wzVar = (wz) this.S;
                try {
                    wzVar.a(obj);
                } catch (Throwable th) {
                    wzVar.b(th);
                    return;
                }
                break;
            default:
                break;
        }
    }

    @Override // defpackage.wm0
    public Object p() {
        tg3 tg3Var = (tg3) this.S;
        tg3Var.reset();
        return tg3Var;
    }

    @Override // defpackage.q34
    public void q(byte[] bArr, int i, int i2, p34 p34Var, ri0 ri0Var) {
        fl0 fl0VarA;
        jx2 jx2Var = (jx2) this.S;
        jx2Var.E(i + i2, bArr);
        jx2Var.G(i);
        ArrayList arrayList = new ArrayList();
        while (jx2Var.a() > 0) {
            r26.b("Incomplete Mp4Webvtt Top Level box header found.", jx2Var.a() >= 8);
            int iG = jx2Var.g();
            if (jx2Var.g() == 1987343459) {
                int i3 = iG - 8;
                CharSequence charSequenceF = null;
                el0 el0VarA = null;
                while (i3 > 0) {
                    r26.b("Incomplete vtt cue box header found.", i3 >= 8);
                    int iG2 = jx2Var.g();
                    int iG3 = jx2Var.g();
                    int i4 = iG2 - 8;
                    byte[] bArr2 = jx2Var.a;
                    int i5 = jx2Var.b;
                    int i6 = lw4.a;
                    String str = new String(bArr2, i5, i4, v80.c);
                    jx2Var.H(i4);
                    i3 = (i3 - 8) - i4;
                    if (iG3 == 1937011815) {
                        f45 f45Var = new f45();
                        g45.e(str, f45Var);
                        el0VarA = f45Var.a();
                    } else if (iG3 == 1885436268) {
                        charSequenceF = g45.f(null, str.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequenceF == null) {
                    charSequenceF = "";
                }
                if (el0VarA != null) {
                    el0VarA.a = charSequenceF;
                    fl0VarA = el0VarA.a();
                } else {
                    Pattern pattern = g45.a;
                    f45 f45Var2 = new f45();
                    f45Var2.c = charSequenceF;
                    fl0VarA = f45Var2.a().a();
                }
                arrayList.add(fl0VarA);
            } else {
                jx2Var.H(iG - 8);
            }
        }
        ri0Var.accept(new kl0(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // defpackage.q34
    public int s() {
        return 2;
    }

    public String toString() {
        switch (this.R) {
            case 23:
                return super.toString() + "{fragment=" + ((w44) this.S) + "}";
            default:
                return super.toString();
        }
    }

    public ze1(InputStream inputStream, b96 b96Var) {
        this.R = 3;
        tg3 tg3Var = new tg3(inputStream, b96Var);
        this.S = tg3Var;
        tg3Var.mark(5242880);
    }

    public ze1(Context context) {
        this.R = 4;
        this.S = new n8(context, false);
    }

    public ze1(int i) {
        this.R = i;
        switch (i) {
            case 2:
                this.S = new qd1(15);
                break;
            case 10:
                this.S = new jx2();
                break;
            case 18:
                this.S = new LinkedHashMap();
                break;
            case 27:
                break;
            case 28:
                this.S = ByteBuffer.allocate(4);
                break;
            default:
                this.S = new ye1(5, 1.0f, false, 0);
                break;
        }
    }

    public ze1(Context context, zg2 zg2Var) {
        this.R = 7;
        yg2 yg2Var = zg2Var.a.c;
        if (yg2Var != null) {
            Collections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.S = new tb2(context, yg2Var);
                return;
            } else {
                this.S = new sb2(context, yg2Var);
                return;
            }
        }
        throw new IllegalArgumentException("sessionToken must not be null");
    }

    @Override // defpackage.u52
    public void onLoadCanceled(x52 x52Var, long j, long j2, boolean z) {
    }
}
