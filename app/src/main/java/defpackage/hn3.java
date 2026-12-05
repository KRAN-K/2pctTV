package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MenuItem;
import android.view.View;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class hn3 implements xi0, ff, ns1, s71, ck2, rz, zs2, u52, xq0, fg1, it2 {
    public static hn3 T;
    public static final in3 U = new in3(0, 0, 0, false, false);
    public static final im3[] V = new im3[0];
    public static final t14 W = new t14(9);
    public static final ml5 X;
    public static final uf6 Y;
    public final /* synthetic */ int R;
    public Object S;

    static {
        int i = 1;
        X = new ml5(i);
        Y = new uf6(i);
    }

    public /* synthetic */ hn3(int i, boolean z) {
        this.R = i;
    }

    public static hn3 s(gg0 gg0Var) {
        hn3 hn3Var = new hn3(14);
        gg0Var.a(new p00(hn3Var, gg0Var, 2));
        return hn3Var;
    }

    public static synchronized hn3 u() {
        try {
            if (T == null) {
                T = new hn3(0, false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return T;
    }

    @Override // defpackage.s71
    public zn2 a() {
        throw null;
    }

    @Override // defpackage.fg1
    public void b(Throwable th) {
        wz wzVar = (wz) this.S;
        if (th instanceof TimeoutException) {
            wzVar.b(th);
        } else {
            wzVar.a(Collections.EMPTY_LIST);
        }
    }

    @Override // defpackage.ck2
    public void c(zj2 zj2Var, MenuItem menuItem) {
        ((e50) this.S).W.removeCallbacksAndMessages(zj2Var);
    }

    @Override // defpackage.xq0
    public int d() {
        return (k() << 8) | k();
    }

    @Override // defpackage.zs2
    public Object i() {
        switch (this.R) {
            case 20:
                Class cls = (Class) this.S;
                try {
                    return cv4.a.a(cls);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e);
                }
            case 21:
                Type type = (Type) this.S;
                if (!(type instanceof ParameterizedType)) {
                    throw new ry1("Invalid EnumSet type: " + type.toString());
                }
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                throw new ry1("Invalid EnumSet type: " + type.toString());
            default:
                Constructor constructor = (Constructor) this.S;
                try {
                    return constructor.newInstance(null);
                } catch (IllegalAccessException e2) {
                    y46 y46Var = fi3.a;
                    throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
                } catch (InstantiationException e3) {
                    throw new RuntimeException("Failed to invoke constructor '" + fi3.b(constructor) + "' with no args", e3);
                } catch (InvocationTargetException e4) {
                    throw new RuntimeException("Failed to invoke constructor '" + fi3.b(constructor) + "' with no args", e4.getCause());
                }
        }
    }

    @Override // defpackage.ck2
    public void j(zj2 zj2Var, dk2 dk2Var) {
        e50 e50Var = (e50) this.S;
        Handler handler = e50Var.W;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = e50Var.Y;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (zj2Var == ((d50) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new c50(this, i2 < arrayList.size() ? (d50) arrayList.get(i2) : null, dk2Var, zj2Var, 0), zj2Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // defpackage.xq0
    public short k() throws IOException {
        int i = ((InputStream) this.S).read();
        if (i != -1) {
            return (short) i;
        }
        throw new wq0();
    }

    @Override // defpackage.it2
    public void l(Object obj) {
        d32 d32Var = (d32) obj;
        dv0 dv0Var = (dv0) this.S;
        if (d32Var == null || !dv0Var.Q0) {
            return;
        }
        View viewG = dv0Var.G();
        if (viewG.getParent() != null) {
            throw new IllegalStateException("DialogFragment can not be attached to a container view");
        }
        if (dv0Var.U0 != null) {
            if (ud1.F(3)) {
                Objects.toString(dv0Var.U0);
            }
            dv0Var.U0.setContentView(viewG);
        }
    }

    public m35 m() {
        return new m35(mv2.d((co2) this.S), 15);
    }

    /* JADX WARN: Code duplicated, block: B:261:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:263:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:290:0x0642  */
    /* JADX WARN: Code duplicated, block: B:292:0x0647 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:293:0x0649  */
    /* JADX WARN: Code duplicated, block: B:294:0x064f  */
    /* JADX WARN: Code duplicated, block: B:313:0x0689  */
    /* JADX WARN: Code duplicated, block: B:315:0x068d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:316:0x068f  */
    /* JADX WARN: Code duplicated, block: B:433:0x0695 A[SYNTHETIC] */
    public rt0 n(v06 v06Var, Map map) throws y80, zq2, nc1 {
        oa1 oa1Var;
        oa1 oa1Var2;
        oa1 oa1Var3;
        float f;
        float f2;
        l9 l9VarT;
        float f3;
        float f4;
        float f5;
        float f6;
        im3[] im3VarArr;
        su3 su3VarP;
        im3[] im3VarArr2;
        boolean z;
        double d;
        int i;
        int i2;
        int iAbs;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        int[] iArr2;
        int[] iArr3;
        hn3 hn3Var = (hn3) this.S;
        int i6 = 3;
        int i7 = 1;
        int i8 = 0;
        if (map == null || !map.containsKey(vn0.R)) {
            du duVarK = v06Var.k();
            qk5 qk5Var = new qk5(duVarK, 23);
            if (map != null && map.get(vn0.V) != null) {
                throw new ClassCastException();
            }
            qa1 qa1Var = new qa1(duVarK, 0);
            ArrayList arrayList = (ArrayList) qa1Var.d;
            boolean z2 = map != null && map.containsKey(vn0.T);
            int i9 = duVarK.S;
            int i10 = duVarK.R;
            int i11 = (i9 * 3) / 388;
            if (i11 < 3 || z2) {
                i11 = 3;
            }
            int[] iArr4 = new int[5];
            int i12 = i11 - 1;
            boolean zT = false;
            while (i12 < i9 && !zT) {
                Arrays.fill(iArr4, i8);
                int i13 = i6;
                int i14 = i8;
                while (i14 < i10) {
                    if (duVarK.b(i14, i12)) {
                        if ((i8 & 1) == i7) {
                            i8++;
                        }
                        iArr4[i8] = iArr4[i8] + i7;
                    } else if ((i8 & 1) == 0) {
                        if (i8 == 4) {
                            if (!qa1.o(iArr4)) {
                                int i15 = i7;
                                iArr4[0] = iArr4[2];
                                iArr4[i15] = iArr4[i13];
                                iArr4[2] = iArr4[4];
                                iArr4[i13] = i15;
                                iArr4[4] = 0;
                            } else if (qa1Var.s(i12, i14, iArr4)) {
                                if (qa1Var.c) {
                                    zT = qa1Var.t();
                                    i2 = 2;
                                } else {
                                    if (arrayList.size() > i7) {
                                        int size = arrayList.size();
                                        int i16 = 0;
                                        oa1 oa1Var4 = null;
                                        while (true) {
                                            if (i16 >= size) {
                                                i = i14;
                                                i2 = 2;
                                                iAbs = 0;
                                                break;
                                            }
                                            Object obj = arrayList.get(i16);
                                            i16++;
                                            oa1 oa1Var5 = (oa1) obj;
                                            i = i14;
                                            if (oa1Var5.d >= 2) {
                                                if (oa1Var4 != null) {
                                                    qa1Var.c = true;
                                                    i2 = 2;
                                                    iAbs = ((int) (Math.abs(oa1Var4.a - oa1Var5.a) - Math.abs(oa1Var4.b - oa1Var5.b))) / 2;
                                                    break;
                                                }
                                                oa1Var4 = oa1Var5;
                                            }
                                            i14 = i;
                                        }
                                    } else {
                                        i = i14;
                                        iAbs = 0;
                                        i2 = 2;
                                    }
                                    int i17 = iArr4[i2];
                                    if (iAbs > i17) {
                                        i12 += (iAbs - i17) - 2;
                                        i14 = i10 - 1;
                                    } else {
                                        i14 = i;
                                    }
                                }
                                Arrays.fill(iArr4, 0);
                                i8 = 0;
                                i11 = i2;
                            } else {
                                iArr4[0] = iArr4[2];
                                iArr4[1] = iArr4[i13];
                                iArr4[2] = iArr4[4];
                                iArr4[i13] = 1;
                                iArr4[4] = 0;
                            }
                            i8 = i13;
                        } else {
                            i14 = i14;
                            int i18 = i8 + 1;
                            iArr4[i18] = iArr4[i18] + 1;
                            i8 = i18;
                        }
                        i14 = i14;
                    } else {
                        iArr4[i8] = iArr4[i8] + 1;
                    }
                    i14++;
                    i7 = 1;
                }
                if (qa1.o(iArr4) && qa1Var.s(i12, i10, iArr4)) {
                    int i19 = iArr4[0];
                    if (qa1Var.c) {
                        i11 = i19;
                        zT = qa1Var.t();
                    } else {
                        i11 = i19;
                    }
                }
                i12 += i11;
                i6 = i13;
                i7 = 1;
                i8 = 0;
            }
            if (arrayList.size() < i6) {
                throw zq2.a();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((oa1) it.next()).d < 2) {
                    it.remove();
                }
            }
            Collections.sort(arrayList, qa1.f);
            oa1[] oa1VarArr = new oa1[3];
            int i20 = 0;
            double d2 = Double.MAX_VALUE;
            for (int i21 = 2; i20 < arrayList.size() - i21; i21 = 2) {
                oa1 oa1Var6 = (oa1) arrayList.get(i20);
                float f7 = oa1Var6.c;
                i20++;
                int i22 = i20;
                while (i22 < arrayList.size() - 1) {
                    oa1 oa1Var7 = (oa1) arrayList.get(i22);
                    double dY = qa1.y(oa1Var6, oa1Var7);
                    i22++;
                    int i23 = i22;
                    while (i23 < arrayList.size()) {
                        oa1 oa1Var8 = (oa1) arrayList.get(i23);
                        oa1[] oa1VarArr2 = oa1VarArr;
                        if (oa1Var8.c <= 1.4f * f7) {
                            double dY2 = qa1.y(oa1Var7, oa1Var8);
                            double dY3 = qa1.y(oa1Var6, oa1Var8);
                            if (dY < dY2) {
                                if (dY2 <= dY3) {
                                    dY3 = dY2;
                                    dY2 = dY3;
                                } else if (dY >= dY3) {
                                    d = dY3;
                                    dY3 = dY;
                                }
                                d = dY;
                            } else {
                                if (dY2 >= dY3) {
                                    d = dY3;
                                    dY3 = dY2;
                                } else if (dY < dY3) {
                                    d = dY2;
                                    dY2 = dY3;
                                    dY3 = dY;
                                } else {
                                    d = dY2;
                                }
                                dY2 = dY;
                            }
                            double dAbs = Math.abs(dY2 - (d * 2.0d)) + Math.abs(dY2 - (dY3 * 2.0d));
                            if (dAbs < d2) {
                                oa1VarArr2[0] = oa1Var6;
                                oa1VarArr2[1] = oa1Var7;
                                oa1VarArr2[2] = oa1Var8;
                                d2 = dAbs;
                            }
                        }
                        i23++;
                        oa1VarArr = oa1VarArr2;
                    }
                }
            }
            oa1[] oa1VarArr3 = oa1VarArr;
            if (d2 == Double.MAX_VALUE) {
                throw zq2.a();
            }
            float fA = im3.a(oa1VarArr3[0], oa1VarArr3[1]);
            float fA2 = im3.a(oa1VarArr3[1], oa1VarArr3[2]);
            float fA3 = im3.a(oa1VarArr3[0], oa1VarArr3[2]);
            if (fA2 >= fA && fA2 >= fA3) {
                oa1Var = oa1VarArr3[0];
                oa1Var2 = oa1VarArr3[1];
                oa1Var3 = oa1VarArr3[2];
            } else if (fA3 < fA2 || fA3 < fA) {
                oa1Var = oa1VarArr3[2];
                oa1Var2 = oa1VarArr3[0];
                oa1Var3 = oa1VarArr3[1];
            } else {
                oa1Var = oa1VarArr3[1];
                oa1Var2 = oa1VarArr3[0];
                oa1Var3 = oa1VarArr3[2];
            }
            float f8 = oa1Var.a;
            float f9 = oa1Var.b;
            if (((oa1Var2.b - f9) * (oa1Var3.a - f8)) - ((oa1Var2.a - f8) * (oa1Var3.b - f9)) < 0.0f) {
                oa1 oa1Var9 = oa1Var3;
                oa1Var3 = oa1Var2;
                oa1Var2 = oa1Var9;
            }
            oa1VarArr3[0] = oa1Var2;
            oa1VarArr3[1] = oa1Var;
            oa1VarArr3[2] = oa1Var3;
            float fS = qk5Var.s(oa1Var, oa1Var3);
            float f10 = oa1Var.a;
            float f11 = oa1Var3.b;
            float f12 = oa1Var3.a;
            float fS2 = qk5Var.s(oa1Var, oa1Var2);
            float f13 = oa1Var2.b;
            float f14 = oa1Var2.a;
            float f15 = (fS2 + fS) / 2.0f;
            if (f15 < 1.0f) {
                throw zq2.a();
            }
            float fA4 = im3.a(oa1Var, oa1Var3) / f15;
            int i24 = (int) (fA4 + (fA4 < 0.0f ? -0.5f : 0.5f));
            float fA5 = im3.a(oa1Var, oa1Var2) / f15;
            int i25 = (((int) (fA5 + (fA5 >= 0.0f ? 0.5f : -0.5f))) + i24) / 2;
            int i26 = i25 + 7;
            int i27 = i26 & 3;
            if (i27 == 0) {
                i26 = i25 + 8;
            } else if (i27 == 2) {
                i26 = i25 + 6;
            } else if (i27 == 3) {
                throw zq2.a();
            }
            int i28 = i26;
            int[] iArr5 = lx4.e;
            if (i28 % 4 != 1) {
                throw nc1.a();
            }
            try {
                lx4 lx4VarC = lx4.c((i28 - 17) / 4);
                int i29 = (lx4VarC.a * 4) + 10;
                if (lx4VarC.b.length > 0) {
                    float f16 = (f12 - f10) + f14;
                    f2 = f12;
                    float f17 = (f11 - f9) + f13;
                    float f18 = 1.0f - (3.0f / i29);
                    int iB = (int) sc0.b(f16, f10, f18, f10);
                    int iB2 = (int) sc0.b(f17, f9, f18, f9);
                    f = f9;
                    int i30 = 4;
                    while (true) {
                        if (i30 <= 16) {
                            try {
                                l9VarT = qk5Var.t(f15, i30, iB, iB2);
                                break;
                            } catch (zq2 unused) {
                                i30 <<= 1;
                            }
                        }
                    }
                    f3 = i28 - 3.5f;
                    if (l9VarT != null) {
                        f4 = l9VarT.a;
                        f5 = l9VarT.b;
                        f6 = f3 - 3.0f;
                    } else {
                        f4 = (f2 - f10) + f14;
                        f5 = (f11 - f) + f13;
                        f6 = f3;
                    }
                    float f19 = f5;
                    float f20 = oa1Var.a;
                    float f21 = oa1Var.b;
                    float f22 = oa1Var3.a;
                    float f23 = oa1Var3.b;
                    float f24 = oa1Var2.a;
                    float f25 = oa1Var2.b;
                    oa1 oa1Var10 = oa1Var;
                    ey2 ey2VarA = ey2.a(3.5f, 3.5f, f3, 3.5f, f6, f6, 3.5f, f3);
                    float f26 = f4;
                    float f27 = ey2VarA.e;
                    float f28 = ey2VarA.i;
                    float f29 = f27 * f28;
                    float f30 = ey2VarA.f;
                    float f31 = ey2VarA.h;
                    float f32 = f29 - (f30 * f31);
                    float f33 = ey2VarA.g;
                    float f34 = f30 * f33;
                    float f35 = ey2VarA.d;
                    float f36 = f34 - (f35 * f28);
                    float f37 = (f35 * f31) - (f27 * f33);
                    float f38 = ey2VarA.c;
                    float f39 = f38 * f31;
                    float f40 = ey2VarA.b;
                    float f41 = f39 - (f40 * f28);
                    float f42 = ey2VarA.a;
                    float f43 = (f28 * f42) - (f38 * f33);
                    float f44 = (f33 * f40) - (f31 * f42);
                    float f45 = (f40 * f30) - (f38 * f27);
                    float f46 = (f38 * f35) - (f30 * f42);
                    float f47 = (f42 * f27) - (f40 * f35);
                    ey2 ey2VarA2 = ey2.a(f20, f21, f22, f23, f26, f19, f24, f25);
                    float f48 = ey2VarA2.a;
                    float f49 = ey2VarA2.d;
                    float f50 = ey2VarA2.g;
                    float f51 = (f50 * f45) + (f49 * f41) + (f48 * f32);
                    float f52 = (f50 * f46) + (f49 * f43) + (f48 * f36);
                    float f53 = (f50 * f47) + (f49 * f44) + (f48 * f37);
                    float f54 = ey2VarA2.b;
                    float f55 = ey2VarA2.e;
                    float f56 = ey2VarA2.h;
                    float f57 = (f56 * f45) + (f55 * f41) + (f54 * f32);
                    float f58 = (f56 * f46) + (f55 * f43) + (f54 * f36);
                    float f59 = (f56 * f47) + (f55 * f44) + (f54 * f37);
                    float f60 = ey2VarA2.c;
                    float f61 = ey2VarA2.f;
                    float f62 = ey2VarA2.i;
                    float f63 = (f45 * f62) + (f41 * f61) + (f32 * f60);
                    float f64 = (f46 * f62) + (f43 * f61) + (f36 * f60);
                    float f65 = (f62 * f47) + (f61 * f44) + (f60 * f37);
                    if (i28 > 0 || i28 <= 0) {
                        throw zq2.a();
                    }
                    du duVar = new du(i28, i28);
                    int i31 = i28 * 2;
                    float[] fArr = new float[i31];
                    int i32 = 0;
                    while (i32 < i28) {
                        oa1 oa1Var11 = oa1Var2;
                        float f66 = i32 + 0.5f;
                        int i33 = 0;
                        while (i33 < i31) {
                            int i34 = i33;
                            fArr[i34] = (i34 / 2) + 0.5f;
                            fArr[i34 + 1] = f66;
                            i33 = i34 + 2;
                        }
                        int i35 = i31 - 1;
                        oa1 oa1Var12 = oa1Var3;
                        for (int i36 = 0; i36 < i35; i36 += 2) {
                            float f67 = fArr[i36];
                            int i37 = i36 + 1;
                            float f68 = fArr[i37];
                            float f69 = (f64 * f68) + (f63 * f67) + f65;
                            fArr[i36] = (((f52 * f68) + (f51 * f67)) + f53) / f69;
                            fArr[i37] = (((f68 * f58) + (f67 * f57)) + f59) / f69;
                        }
                        int i38 = duVarK.S;
                        int i39 = i28;
                        l9 l9Var = l9VarT;
                        int i40 = 0;
                        boolean z3 = true;
                        while (i40 < i35 && z3) {
                            int i41 = (int) fArr[i40];
                            int i42 = i40 + 1;
                            int i43 = i35;
                            int i44 = (int) fArr[i42];
                            int i45 = i40;
                            if (i41 < -1 || i41 > i10 || i44 < -1 || i44 > i38) {
                                throw zq2.a();
                            }
                            if (i41 == -1) {
                                fArr[i45] = 0.0f;
                            } else {
                                if (i41 == i10) {
                                    fArr[i45] = i10 - 1;
                                } else {
                                    z = false;
                                }
                                if (i44 == -1) {
                                    fArr[i42] = 0.0f;
                                } else {
                                    if (i44 == i38) {
                                        fArr[i42] = i38 - 1;
                                    } else {
                                        z3 = z;
                                    }
                                    i40 = i45 + 2;
                                    i35 = i43;
                                }
                                z3 = true;
                                i40 = i45 + 2;
                                i35 = i43;
                            }
                            z = true;
                            if (i44 == -1) {
                                fArr[i42] = 0.0f;
                            } else {
                                if (i44 == i38) {
                                    fArr[i42] = i38 - 1;
                                } else {
                                    z3 = z;
                                }
                                i40 = i45 + 2;
                                i35 = i43;
                            }
                            z3 = true;
                            i40 = i45 + 2;
                            i35 = i43;
                        }
                        int i46 = i31 - 2;
                        boolean z4 = true;
                        while (i46 >= 0 && z4) {
                            int i47 = (int) fArr[i46];
                            int i48 = i46 + 1;
                            int i49 = i46;
                            int i50 = (int) fArr[i48];
                            if (i47 < -1 || i47 > i10 || i50 < -1 || i50 > i38) {
                                throw zq2.a();
                            }
                            if (i47 == -1) {
                                fArr[i49] = 0.0f;
                            } else {
                                if (i47 == i10) {
                                    fArr[i49] = i10 - 1;
                                } else {
                                    z4 = false;
                                }
                                if (i50 == -1) {
                                    fArr[i48] = 0.0f;
                                } else {
                                    if (i50 == i38) {
                                        fArr[i48] = i38 - 1;
                                    }
                                    i46 = i49 - 2;
                                }
                                z4 = true;
                                i46 = i49 - 2;
                            }
                            z4 = true;
                            if (i50 == -1) {
                                fArr[i48] = 0.0f;
                            } else {
                                if (i50 == i38) {
                                    fArr[i48] = i38 - 1;
                                }
                                i46 = i49 - 2;
                            }
                            z4 = true;
                            i46 = i49 - 2;
                        }
                        for (int i51 = 0; i51 < i31; i51 += 2) {
                            try {
                                if (duVarK.b((int) fArr[i51], (int) fArr[i51 + 1])) {
                                    duVar.c(i51 / 2, i32);
                                }
                            } catch (ArrayIndexOutOfBoundsException unused2) {
                                throw zq2.a();
                            }
                        }
                        i32++;
                        oa1Var2 = oa1Var11;
                        oa1Var3 = oa1Var12;
                        i28 = i39;
                        l9VarT = l9Var;
                    }
                    oa1 oa1Var13 = oa1Var2;
                    oa1 oa1Var14 = oa1Var3;
                    l9 l9Var2 = l9VarT;
                    if (l9Var2 == null) {
                        i6 = 3;
                        im3VarArr = new im3[]{oa1Var13, oa1Var10, oa1Var14};
                    } else {
                        i6 = 3;
                        im3VarArr = new im3[]{oa1Var13, oa1Var10, oa1Var14, l9Var2};
                    }
                    su3VarP = hn3Var.p(duVar, map);
                    im3VarArr2 = im3VarArr;
                } else {
                    f = f9;
                    f2 = f12;
                }
                l9VarT = null;
                f3 = i28 - 3.5f;
                if (l9VarT != null) {
                    f4 = l9VarT.a;
                    f5 = l9VarT.b;
                    f6 = f3 - 3.0f;
                } else {
                    f4 = (f2 - f10) + f14;
                    f5 = (f11 - f) + f13;
                    f6 = f3;
                }
                float f110 = f5;
                float f210 = oa1Var.a;
                float f211 = oa1Var.b;
                float f212 = oa1Var3.a;
                float f213 = oa1Var3.b;
                float f214 = oa1Var2.a;
                float f215 = oa1Var2.b;
                oa1 oa1Var15 = oa1Var;
                ey2 ey2VarA3 = ey2.a(3.5f, 3.5f, f3, 3.5f, f6, f6, 3.5f, f3);
                float f216 = f4;
                float f217 = ey2VarA3.e;
                float f218 = ey2VarA3.i;
                float f219 = f217 * f218;
                float f310 = ey2VarA3.f;
                float f311 = ey2VarA3.h;
                float f312 = f219 - (f310 * f311);
                float f313 = ey2VarA3.g;
                float f314 = f310 * f313;
                float f315 = ey2VarA3.d;
                float f316 = f314 - (f315 * f218);
                float f317 = (f315 * f311) - (f217 * f313);
                float f318 = ey2VarA3.c;
                float f319 = f318 * f311;
                float f410 = ey2VarA3.b;
                float f411 = f319 - (f410 * f218);
                float f412 = ey2VarA3.a;
                float f413 = (f218 * f412) - (f318 * f313);
                float f414 = (f313 * f410) - (f311 * f412);
                float f415 = (f410 * f310) - (f318 * f217);
                float f416 = (f318 * f315) - (f310 * f412);
                float f417 = (f412 * f217) - (f410 * f315);
                ey2 ey2VarA4 = ey2.a(f210, f211, f212, f213, f216, f110, f214, f215);
                float f418 = ey2VarA4.a;
                float f419 = ey2VarA4.d;
                float f510 = ey2VarA4.g;
                float f511 = (f510 * f415) + (f419 * f411) + (f418 * f312);
                float f512 = (f510 * f416) + (f419 * f413) + (f418 * f316);
                float f513 = (f510 * f417) + (f419 * f414) + (f418 * f317);
                float f514 = ey2VarA4.b;
                float f515 = ey2VarA4.e;
                float f516 = ey2VarA4.h;
                float f517 = (f516 * f415) + (f515 * f411) + (f514 * f312);
                float f518 = (f516 * f416) + (f515 * f413) + (f514 * f316);
                float f519 = (f516 * f417) + (f515 * f414) + (f514 * f317);
                float f610 = ey2VarA4.c;
                float f611 = ey2VarA4.f;
                float f612 = ey2VarA4.i;
                float f613 = (f415 * f612) + (f411 * f611) + (f312 * f610);
                float f614 = (f416 * f612) + (f413 * f611) + (f316 * f610);
                float f615 = (f612 * f417) + (f611 * f414) + (f610 * f317);
                if (i28 > 0) {
                }
                throw zq2.a();
            } catch (IllegalArgumentException unused3) {
                throw nc1.a();
            }
        }
        du duVarK2 = v06Var.k();
        int i52 = 0;
        while (true) {
            iArr = duVarK2.U;
            i4 = duVarK2.R;
            i5 = duVarK2.T;
            if (i52 >= iArr.length || iArr[i52] != 0) {
                break;
            }
            i52++;
        }
        if (i52 == iArr.length) {
            iArr2 = null;
        } else {
            int i53 = i52 / i5;
            int i54 = (i52 % i5) * 32;
            int i55 = iArr[i52];
            int i56 = 0;
            while ((i55 << (31 - i56)) == 0) {
                i56++;
            }
            iArr2 = new int[]{i54 + i56, i53};
        }
        int[] iArr6 = duVarK2.U;
        int length = iArr6.length - 1;
        while (length >= 0 && iArr6[length] == 0) {
            length--;
        }
        if (length < 0) {
            iArr3 = null;
        } else {
            int i57 = length / i5;
            int i58 = (length % i5) * 32;
            int i59 = iArr6[length];
            int i60 = 31;
            while ((i59 >>> i60) == 0) {
                i60--;
            }
            iArr3 = new int[]{i58 + i60, i57};
        }
        if (iArr2 == null || iArr3 == null) {
            throw zq2.a();
        }
        int i61 = duVarK2.S;
        int i62 = iArr2[0];
        int i63 = iArr2[1];
        boolean z5 = true;
        int i64 = 0;
        while (i62 < i4 && i63 < i61) {
            if (z5 != duVarK2.b(i62, i63)) {
                int i65 = i64 + 1;
                if (i65 == 5) {
                    break;
                }
                z5 = !z5;
                i64 = i65;
            }
            i62++;
            i63++;
        }
        if (i62 == i4 || i63 == i61) {
            throw zq2.a();
        }
        int i66 = iArr2[0];
        float f70 = (i62 - i66) / 7.0f;
        int i67 = iArr2[1];
        int i68 = iArr3[1];
        int i69 = iArr3[0];
        if (i66 >= i69 || i67 >= i68) {
            throw zq2.a();
        }
        int i70 = i68 - i67;
        if (i70 != i69 - i66 && (i69 = i66 + i70) >= i4) {
            throw zq2.a();
        }
        int iRound = Math.round(((i69 - i66) + 1) / f70);
        int iRound2 = Math.round((i70 + 1) / f70);
        if (iRound <= 0 || iRound2 <= 0) {
            throw zq2.a();
        }
        if (iRound2 != iRound) {
            throw zq2.a();
        }
        int i71 = (int) (f70 / 2.0f);
        int i72 = i67 + i71;
        int i73 = i66 + i71;
        int i74 = (((int) ((iRound - 1) * f70)) + i73) - i69;
        if (i74 > 0) {
            if (i74 > i71) {
                throw zq2.a();
            }
            i73 -= i74;
        }
        int i75 = (((int) ((iRound2 - 1) * f70)) + i72) - i68;
        if (i75 > 0) {
            if (i75 > i71) {
                throw zq2.a();
            }
            i72 -= i75;
        }
        du duVar2 = new du(iRound, iRound2);
        for (int i76 = 0; i76 < iRound2; i76++) {
            int i77 = ((int) (i76 * f70)) + i72;
            for (int i78 = 0; i78 < iRound; i78++) {
                if (duVarK2.b(((int) (i78 * f70)) + i73, i77)) {
                    duVar2.c(i78, i76);
                }
            }
        }
        su3VarP = hn3Var.p(duVar2, map);
        im3VarArr2 = V;
        int i79 = su3VarP.a;
        if (((im0) su3VarP.h) != null && im3VarArr2.length >= i6) {
            im3 im3Var = im3VarArr2[0];
            im3VarArr2[0] = im3VarArr2[2];
            im3VarArr2[2] = im3Var;
        }
        rt0 rt0Var = new rt0((String) su3VarP.d);
        List list = (List) su3VarP.e;
        if (list != null) {
            rt0Var.C(hm3.R, list);
        }
        String str = (String) su3VarP.f;
        if (str != null) {
            rt0Var.C(hm3.S, str);
        }
        if (i79 >= 0 && (i3 = su3VarP.b) >= 0) {
            rt0Var.C(hm3.U, Integer.valueOf(i3));
            rt0Var.C(hm3.V, Integer.valueOf(i79));
        }
        rt0Var.C(hm3.T, (Integer) su3VarP.g);
        rt0Var.C(hm3.W, "]Q" + su3VarP.c);
        return rt0Var;
    }

    @Override // defpackage.rz
    public void o(mz mzVar, Throwable th) {
        ((de0) this.S).completeExceptionally(th);
    }

    @Override // defpackage.u52
    public void onLoadCanceled(x52 x52Var, long j, long j2, boolean z) {
        ((jm0) this.S).n((px2) x52Var, j2);
    }

    @Override // defpackage.u52
    public void onLoadCompleted(x52 x52Var, long j, long j2) {
        px2 px2Var = (px2) x52Var;
        jm0 jm0Var = (jm0) this.S;
        long j3 = px2Var.R;
        k04 k04Var = px2Var.U;
        r52 r52Var = new r52(j3, k04Var.T, k04Var.U, j2, k04Var.S);
        jm0Var.W.getClass();
        jm0Var.a0.e(r52Var, px2Var.T, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        xl0 xl0Var = (xl0) px2Var.W;
        xl0 xl0Var2 = jm0Var.r0;
        int size = xl0Var2 == null ? 0 : xl0Var2.m.size();
        long j4 = xl0Var.b(0).b;
        int i = 0;
        while (i < size && jm0Var.r0.b(i).b < j4) {
            i++;
        }
        if (xl0Var.d) {
            if (size - i > xl0Var.m.size()) {
                qi5.g("Loaded out of sync manifest");
            } else {
                long j5 = jm0Var.x0;
                if (j5 == -9223372036854775807L || xl0Var.h * 1000 > j5) {
                    jm0Var.w0 = 0;
                } else {
                    qi5.g("Loaded stale dynamic manifest: " + xl0Var.h + ", " + jm0Var.x0);
                }
            }
            int i2 = jm0Var.w0;
            jm0Var.w0 = i2 + 1;
            if (i2 < jm0Var.W.m(px2Var.T)) {
                jm0Var.n0.postDelayed(jm0Var.f0, Math.min((jm0Var.w0 - 1) * 1000, 5000));
                return;
            } else {
                jm0Var.m0 = new am0();
                return;
            }
        }
        jm0Var.r0 = xl0Var;
        jm0Var.s0 = xl0Var.d & jm0Var.s0;
        jm0Var.t0 = j - j2;
        jm0Var.u0 = j;
        jm0Var.y0 += i;
        synchronized (jm0Var.d0) {
            try {
                if (px2Var.S.a == jm0Var.p0) {
                    Uri uri = jm0Var.r0.k;
                    if (uri == null) {
                        uri = px2Var.U.T;
                    }
                    jm0Var.p0 = uri;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        xl0 xl0Var3 = jm0Var.r0;
        if (!xl0Var3.d || jm0Var.v0 != -9223372036854775807) {
            jm0Var.q(true);
            return;
        }
        rt0 rt0Var = xl0Var3.i;
        if (rt0Var == null) {
            jm0Var.l();
            return;
        }
        String str = (String) rt0Var.S;
        if (lw4.a(str, "urn:mpeg:dash:utc:direct:2014") || lw4.a(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                jm0Var.v0 = lw4.T((String) rt0Var.T) - jm0Var.u0;
                jm0Var.q(true);
                return;
            } catch (nx2 e) {
                jm0Var.p(e);
                return;
            }
        }
        if (lw4.a(str, "urn:mpeg:dash:utc:http-iso:2014") || lw4.a(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            px2 px2Var2 = new px2(jm0Var.j0, Uri.parse((String) rt0Var.T), 5, new hm0());
            jm0Var.k0.f(px2Var2, new gm0(jm0Var), 1);
            jm0Var.a0.j(new r52(px2Var2.R, px2Var2.S), px2Var2.T, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        } else if (lw4.a(str, "urn:mpeg:dash:utc:http-xsdate:2014") || lw4.a(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            px2 px2Var3 = new px2(jm0Var.j0, Uri.parse((String) rt0Var.T), 5, new im0(0));
            jm0Var.k0.f(px2Var3, new gm0(jm0Var), 1);
            jm0Var.a0.j(new r52(px2Var3.R, px2Var3.S), px2Var3.T, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        } else if (lw4.a(str, "urn:mpeg:dash:utc:ntp:2014") || lw4.a(str, "urn:mpeg:dash:utc:ntp:2012")) {
            jm0Var.l();
        } else {
            jm0Var.p(new IOException("Unsupported UTC timing scheme"));
        }
    }

    @Override // defpackage.u52
    public v52 onLoadError(x52 x52Var, long j, long j2, IOException iOException, int i) {
        px2 px2Var = (px2) x52Var;
        jm0 jm0Var = (jm0) this.S;
        long j3 = px2Var.R;
        k04 k04Var = px2Var.U;
        r52 r52Var = new r52(j3, k04Var.T, k04Var.U, j2, k04Var.S);
        int i2 = px2Var.T;
        long j4 = jm0Var.W.j(new jf4(iOException, i, 7));
        v52 v52Var = j4 == -9223372036854775807L ? a62.f : new v52(0, j4);
        jm0Var.a0.h(r52Var, i2, iOException, !v52Var.a());
        return v52Var;
    }

    @Override // defpackage.fg1
    public void onSuccess(Object obj) {
        List list = (List) obj;
        list.getClass();
        ((wz) this.S).a(new ArrayList(list));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b A[Catch: nc1 | y80 -> 0x0055, TryCatch #0 {nc1 | y80 -> 0x0055, blocks: (B:9:0x0012, B:10:0x0027, B:12:0x002b, B:13:0x002e, B:15:0x0032, B:17:0x003c, B:18:0x0042, B:20:0x0047), top: B:25:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0032 A[Catch: nc1 | y80 -> 0x0055, TryCatch #0 {nc1 | y80 -> 0x0055, blocks: (B:9:0x0012, B:10:0x0027, B:12:0x002b, B:13:0x002e, B:15:0x0032, B:17:0x003c, B:18:0x0042, B:20:0x0047), top: B:25:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x003c A[Catch: nc1 | y80 -> 0x0055, TryCatch #0 {nc1 | y80 -> 0x0055, blocks: (B:9:0x0012, B:10:0x0027, B:12:0x002b, B:13:0x002e, B:15:0x0032, B:17:0x003c, B:18:0x0042, B:20:0x0047), top: B:25:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0042 A[SYNTHETIC] */
    public su3 p(du duVar, Map map) throws y80, nc1 {
        y80 y80Var;
        nc1 e;
        du duVar2;
        int i;
        int i2;
        qa1 qa1Var = new qa1(duVar, 1);
        try {
            return q(qa1Var, map);
        } catch (nc1 e2) {
            e = e2;
            y80Var = null;
            try {
                qa1Var.x();
                qa1Var.d = null;
                qa1Var.e = null;
                qa1Var.c = true;
                qa1Var.w();
                qa1Var.v();
                duVar2 = (du) qa1Var.b;
                i = 0;
                while (i < duVar2.R) {
                    int i3 = i + 1;
                    for (i2 = i3; i2 < duVar2.S; i2++) {
                        if (duVar2.b(i, i2) != duVar2.b(i2, i)) {
                            duVar2.a(i2, i);
                            duVar2.a(i, i2);
                        }
                    }
                    i = i3;
                }
                su3 su3VarQ = q(qa1Var, map);
                su3VarQ.h = new im0(24);
                return su3VarQ;
            } catch (nc1 | y80 unused) {
                if (e != null) {
                    throw e;
                }
                throw y80Var;
            }
        } catch (y80 e3) {
            y80Var = e3;
            e = null;
            qa1Var.x();
            qa1Var.d = null;
            qa1Var.e = null;
            qa1Var.c = true;
            qa1Var.w();
            qa1Var.v();
            duVar2 = (du) qa1Var.b;
            i = 0;
            while (i < duVar2.R) {
                int i4 = i + 1;
                while (i2 < duVar2.S) {
                    if (duVar2.b(i, i2) != duVar2.b(i2, i)) {
                        duVar2.a(i2, i);
                        duVar2.a(i, i2);
                    }
                }
                i = i4;
            }
            su3 su3VarQ2 = q(qa1Var, map);
            su3VarQ2.h = new im0(24);
            return su3VarQ2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:211:0x038c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x038e  */
    /* JADX WARN: Code duplicated, block: B:213:0x0390 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x0392  */
    /* JADX WARN: Code duplicated, block: B:215:0x0394  */
    /* JADX WARN: Code duplicated, block: B:216:0x0396 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x0398  */
    /* JADX WARN: Code duplicated, block: B:218:0x039a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x039c  */
    /* JADX WARN: Code duplicated, block: B:220:0x039e  */
    /* JADX WARN: Code duplicated, block: B:223:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:224:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:227:0x03bd A[LOOP:21: B:234:0x0241->B:227:0x03bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:277:0x038a A[SYNTHETIC] */
    public su3 q(qa1 qa1Var, Map map) throws y80, nc1 {
        int iD;
        dm2 dm2Var;
        int i;
        t80 t80Var;
        int i2;
        ArrayList arrayList;
        int iD2;
        lx4 lx4VarW = qa1Var.w();
        p41 p41Var = qa1Var.v().a;
        oc1 oc1VarV = qa1Var.v();
        lx4 lx4VarW2 = qa1Var.w();
        int i3 = t00.E(8)[oc1VarV.b];
        du duVar = (du) qa1Var.b;
        int i4 = duVar.S;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            for (int i7 = 0; i7 < i4; i7++) {
                if (sc0.a(i3, i6, i7)) {
                    duVar.a(i7, i6);
                }
            }
        }
        int i8 = lx4VarW2.a * 4;
        int i9 = i8 + 17;
        int i10 = lx4VarW2.d;
        du duVar2 = new du(i9, i9);
        duVar2.e(0, 0, 9, 9);
        int i11 = i8 + 9;
        duVar2.e(i11, 0, 8, 9);
        duVar2.e(0, i11, 9, 8);
        int[] iArr = lx4VarW2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            for (int i14 = i5; i14 < length; i14++) {
                if ((i12 != 0 || (i14 != 0 && i14 != length - 1)) && (i12 != length - 1 || i14 != 0)) {
                    duVar2.e(iArr[i14] - 2, i13, 5, 5);
                }
            }
            i12++;
            i5 = 0;
        }
        int i15 = 2;
        int i16 = 6;
        int i17 = 1;
        duVar2.e(6, 9, 1, i8);
        duVar2.e(9, 6, i8, 1);
        if (lx4VarW2.a > 6) {
            int i18 = i8 + 6;
            duVar2.e(i18, 0, 3, 6);
            duVar2.e(0, i18, 6, 3);
        }
        byte[] bArr = new byte[i10];
        int i19 = i4 - 1;
        int i20 = i19;
        boolean z = true;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i20 > 0) {
            if (i20 == i16) {
                i20--;
            }
            int i24 = 0;
            while (i24 < i4) {
                int i25 = z ? i19 - i24 : i24;
                int i26 = i17;
                int i27 = 0;
                for (int i28 = i15; i27 < i28; i28 = 2) {
                    int i29 = i20 - i27;
                    if (!duVar2.b(i29, i25)) {
                        i22++;
                        i23 <<= 1;
                        if (duVar.b(i29, i25)) {
                            i23 |= 1;
                        }
                        if (i22 == 8) {
                            bArr[i21] = (byte) i23;
                            i21++;
                            i22 = 0;
                            i23 = 0;
                        }
                    }
                    i27++;
                }
                i24++;
                i17 = i26;
                i15 = 2;
            }
            z = !z;
            i20 -= 2;
            i16 = 6;
            i15 = 2;
        }
        int i30 = i17;
        if (i21 != i10) {
            throw nc1.a();
        }
        if (i10 != lx4VarW.d) {
            throw new IllegalArgumentException();
        }
        jf4 jf4Var = lx4VarW.c[p41Var.ordinal()];
        ru0[] ru0VarArr = (ru0[]) jf4Var.T;
        int i31 = jf4Var.S;
        int i32 = 0;
        for (ru0 ru0Var : ru0VarArr) {
            i32 += ru0Var.a;
        }
        jf4[] jf4VarArr = new jf4[i32];
        int i33 = 0;
        for (ru0 ru0Var2 : ru0VarArr) {
            int i34 = 0;
            while (i34 < ru0Var2.a) {
                int i35 = ru0Var2.b;
                jf4VarArr[i33] = new jf4(i35, new byte[i31 + i35], 2);
                i34++;
                i33++;
                p41Var = p41Var;
            }
        }
        p41 p41Var2 = p41Var;
        int length2 = ((byte[]) jf4VarArr[0].T).length;
        int i36 = i32 - 1;
        while (i36 >= 0 && ((byte[]) jf4VarArr[i36].T).length != length2) {
            i36--;
        }
        int i37 = i36 + 1;
        int i38 = length2 - i31;
        int i39 = 0;
        int i40 = 0;
        while (i39 < i38) {
            int i41 = i40;
            int i42 = 0;
            while (i42 < i33) {
                ((byte[]) jf4VarArr[i42].T)[i39] = bArr[i41];
                i42++;
                i41++;
            }
            i39++;
            i40 = i41;
        }
        int i43 = i37;
        while (i43 < i33) {
            ((byte[]) jf4VarArr[i43].T)[i38] = bArr[i40];
            i43++;
            i40++;
        }
        boolean z2 = false;
        int length3 = ((byte[]) jf4VarArr[0].T).length;
        while (i38 < length3) {
            int i44 = i40;
            int i45 = 0;
            while (i45 < i33) {
                ((byte[]) jf4VarArr[i45].T)[i45 < i37 ? i38 : i38 + 1] = bArr[i44];
                i45++;
                i44++;
            }
            i38++;
            i40 = i44;
        }
        int i46 = 0;
        for (int i47 = 0; i47 < i32; i47++) {
            i46 += jf4VarArr[i47].S;
        }
        byte[] bArr2 = new byte[i46];
        int i48 = 0;
        int i49 = 0;
        for (int i50 = 0; i50 < i32; i50++) {
            jf4 jf4Var2 = jf4VarArr[i50];
            byte[] bArr3 = (byte[]) jf4Var2.T;
            int i51 = jf4Var2.S;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i52 = 0; i52 < length4; i52++) {
                iArr2[i52] = bArr3[i52] & 255;
            }
            try {
                int iE = ((ze1) this.S).e(iArr2, bArr3.length - i51);
                for (int i53 = 0; i53 < i51; i53++) {
                    bArr3[i53] = (byte) iArr2[i53];
                }
                i48 += iE;
                int i54 = 0;
                while (i54 < i51) {
                    bArr2[i49] = bArr3[i54];
                    i54++;
                    i49++;
                }
            } catch (sh3 unused) {
                y80 y80Var = y80.T;
                if (ag3.R) {
                    throw new y80();
                }
                throw y80.T;
            }
        }
        char[] cArr = yn0.a;
        uw4 uw4Var = new uw4(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList2 = new ArrayList(i30);
        int iD3 = -1;
        int iD4 = -1;
        boolean z3 = false;
        boolean z4 = false;
        t80 t80Var2 = null;
        while (true) {
            try {
                int iC = uw4Var.c();
                dm2 dm2Var2 = dm2.TERMINATOR;
                if (iC < 4 || (iD = uw4Var.d(4)) == 0) {
                    dm2Var = dm2Var2;
                } else if (iD == 1) {
                    dm2Var = dm2.NUMERIC;
                } else if (iD == 2) {
                    dm2Var = dm2.ALPHANUMERIC;
                } else if (iD == 3) {
                    dm2Var = dm2.STRUCTURED_APPEND;
                } else if (iD == 4) {
                    dm2Var = dm2.BYTE;
                } else if (iD == 5) {
                    dm2Var = dm2.FNC1_FIRST_POSITION;
                } else if (iD == 7) {
                    dm2Var = dm2.ECI;
                } else if (iD == 8) {
                    dm2Var = dm2.KANJI;
                } else if (iD == 9) {
                    dm2Var = dm2.FNC1_SECOND_POSITION;
                } else {
                    if (iD != 13) {
                        throw new IllegalArgumentException();
                    }
                    dm2Var = dm2.HANZI;
                }
                int iOrdinal = dm2Var.ordinal();
                if (iOrdinal != 0) {
                    i = i48;
                    if (iOrdinal == 3) {
                        dm2Var2 = dm2Var2;
                        if (uw4Var.c() < 16) {
                            throw nc1.a();
                        }
                        iD3 = uw4Var.d(8);
                        iD4 = uw4Var.d(8);
                        t80 t80Var3 = t80Var2;
                        iD3 = iD3;
                        t80Var = t80Var3;
                    } else if (iOrdinal == 5) {
                        int iD5 = uw4Var.d(8);
                        if ((iD5 & 128) == 0) {
                            iD2 = iD5 & 127;
                        } else if ((iD5 & 192) == 128) {
                            iD2 = ((iD5 & 63) << 8) | uw4Var.d(8);
                        } else {
                            if ((iD5 & 224) != 192) {
                                throw nc1.a();
                            }
                            iD2 = uw4Var.d(16) | ((iD5 & 31) << 16);
                        }
                        HashMap map2 = t80.T;
                        if (iD2 < 0 || iD2 >= 900) {
                            throw nc1.a();
                        }
                        t80 t80Var4 = (t80) t80.T.get(Integer.valueOf(iD2));
                        if (t80Var4 == null) {
                            throw nc1.a();
                        }
                        t80Var = t80Var4;
                    } else if (iOrdinal == 7) {
                        t80Var = t80Var2;
                        z4 = true;
                        z2 = true;
                    } else if (iOrdinal != 8) {
                        if (iOrdinal != 9) {
                            int iD6 = uw4Var.d(dm2Var.a(lx4VarW));
                            int iOrdinal2 = dm2Var.ordinal();
                            if (iOrdinal2 == 1) {
                                dm2Var2 = dm2Var2;
                                yn0.e(uw4Var, sb, iD6);
                            } else if (iOrdinal2 == 2) {
                                dm2Var2 = dm2Var2;
                                yn0.a(uw4Var, sb, iD6, z4);
                            } else if (iOrdinal2 == 4) {
                                dm2Var2 = dm2Var2;
                                yn0.b(uw4Var, sb, iD6, t80Var2, arrayList2, map);
                            } else {
                                if (iOrdinal2 != 6) {
                                    throw nc1.a();
                                }
                                yn0.d(uw4Var, sb, iD6);
                            }
                        } else {
                            dm2Var2 = dm2Var2;
                            int iD7 = uw4Var.d(4);
                            int iD8 = uw4Var.d(dm2Var.a(lx4VarW));
                            if (iD7 == 1) {
                                yn0.c(uw4Var, sb, iD8);
                            }
                        }
                        t80 t80Var5 = t80Var2;
                        iD3 = iD3;
                        t80Var = t80Var5;
                    } else {
                        dm2Var2 = dm2Var2;
                        t80 t80Var6 = t80Var2;
                        iD3 = iD3;
                        t80Var = t80Var6;
                        z3 = true;
                        z4 = true;
                    }
                    if (dm2Var == dm2Var2) {
                        if (t80Var != null) {
                            if (z2) {
                                i2 = 4;
                            } else if (z3) {
                                i2 = 6;
                            } else {
                                i2 = 2;
                            }
                        } else if (z2) {
                            i2 = 3;
                        } else if (z3) {
                            i2 = 5;
                        } else {
                            i2 = 1;
                        }
                        String string = sb.toString();
                        if (arrayList2.isEmpty()) {
                            arrayList = null;
                        } else {
                            arrayList = arrayList2;
                        }
                        su3 su3Var = new su3(bArr2, string, arrayList, p41Var2.toString(), iD3, iD4, i2);
                        su3Var.g = Integer.valueOf(i);
                        return su3Var;
                    }
                    int i55 = iD3;
                    t80Var2 = t80Var;
                    iD3 = i55;
                    i48 = i;
                } else {
                    i = i48;
                }
                dm2Var2 = dm2Var2;
                t80 t80Var7 = t80Var2;
                iD3 = iD3;
                t80Var = t80Var7;
                if (dm2Var == dm2Var2) {
                    if (t80Var != null) {
                        if (z2) {
                            i2 = 4;
                        } else if (z3) {
                            i2 = 6;
                        } else {
                            i2 = 2;
                        }
                    } else if (z2) {
                        i2 = 3;
                    } else if (z3) {
                        i2 = 5;
                    } else {
                        i2 = 1;
                    }
                    String string2 = sb.toString();
                    if (arrayList2.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = arrayList2;
                    }
                    su3 su3Var2 = new su3(bArr2, string2, arrayList, p41Var2.toString(), iD3, iD4, i2);
                    su3Var2.g = Integer.valueOf(i);
                    return su3Var2;
                }
                int i56 = iD3;
                t80Var2 = t80Var;
                iD3 = i56;
                i48 = i;
            } catch (IllegalArgumentException unused2) {
                throw nc1.a();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    public ArrayList r() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = (Context) this.S;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) MlKitComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Objects.toString(MlKitComponentDiscoveryService.class);
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (bundle == null) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new bf0((String) it.next(), 0));
        }
        return arrayList2;
    }

    @Override // defpackage.xq0
    public long skip(long j) throws IOException {
        InputStream inputStream = (InputStream) this.S;
        if (j < 0) {
            return 0L;
        }
        long j2 = j;
        while (j2 > 0) {
            long jSkip = inputStream.skip(j2);
            if (jSkip <= 0) {
                if (inputStream.read() == -1) {
                    break;
                }
                jSkip = 1;
            }
            j2 -= jSkip;
        }
        return j - j2;
    }

    public j05 t(Class cls) {
        String str;
        xa0 xa0VarA = bi3.a(cls);
        r74 r74Var = (r74) this.S;
        HashMap map = xa0.T;
        Class cls2 = xa0VarA.R;
        xv1.f(cls2, "jClass");
        String canonicalName = null;
        if (!cls2.isAnonymousClass() && !cls2.isLocalClass()) {
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                if (componentType.isPrimitive() && (str = (String) map.get(componentType.getName())) != null) {
                    canonicalName = str.concat("Array");
                }
                if (canonicalName == null) {
                    canonicalName = "kotlin.Array";
                }
            } else {
                canonicalName = (String) map.get(cls2.getName());
                if (canonicalName == null) {
                    canonicalName = cls2.getCanonicalName();
                }
            }
        }
        if (canonicalName != null) {
            return r74Var.X(xa0VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public void v(View view) {
        if (view.getParent() != null) {
            view.setVisibility(8);
        }
        ((dt) this.S).a(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0071, code lost:
    
        if (r0 >= 26) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0076, code lost:
    
        if (r0 >= 34) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int w(defpackage.mc1 r7) {
        /*
            r6 = this;
            java.lang.String r0 = r7.m
            r1 = 0
            if (r0 == 0) goto L82
            boolean r0 = defpackage.nl2.k(r0)
            if (r0 != 0) goto Ld
            goto L82
        Ld:
            java.lang.String r7 = r7.m
            int r0 = defpackage.lw4.a
            r7.getClass()
            int r2 = r7.hashCode()
            r3 = 4
            r4 = 1
            r5 = -1
            switch(r2) {
                case -1487656890: goto L61;
                case -1487464693: goto L56;
                case -1487464690: goto L4b;
                case -1487394660: goto L40;
                case -1487018032: goto L35;
                case -879272239: goto L2a;
                case -879258763: goto L1f;
                default: goto L1e;
            }
        L1e:
            goto L6b
        L1f:
            java.lang.String r2 = "image/png"
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto L28
            goto L6b
        L28:
            r5 = 6
            goto L6b
        L2a:
            java.lang.String r2 = "image/bmp"
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto L33
            goto L6b
        L33:
            r5 = 5
            goto L6b
        L35:
            java.lang.String r2 = "image/webp"
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto L3e
            goto L6b
        L3e:
            r5 = r3
            goto L6b
        L40:
            java.lang.String r2 = "image/jpeg"
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto L49
            goto L6b
        L49:
            r5 = 3
            goto L6b
        L4b:
            java.lang.String r2 = "image/heif"
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto L54
            goto L6b
        L54:
            r5 = 2
            goto L6b
        L56:
            java.lang.String r2 = "image/heic"
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto L5f
            goto L6b
        L5f:
            r5 = r4
            goto L6b
        L61:
            java.lang.String r2 = "image/avif"
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto L6a
            goto L6b
        L6a:
            r5 = r1
        L6b:
            switch(r5) {
                case 0: goto L74;
                case 1: goto L6f;
                case 2: goto L6f;
                case 3: goto L78;
                case 4: goto L78;
                case 5: goto L78;
                case 6: goto L78;
                default: goto L6e;
            }
        L6e:
            goto L7d
        L6f:
            r7 = 26
            if (r0 < r7) goto L7d
            goto L78
        L74:
            r7 = 34
            if (r0 < r7) goto L7d
        L78:
            int r7 = defpackage.ms.a(r3, r1, r1, r1)
            return r7
        L7d:
            int r7 = defpackage.ms.a(r4, r1, r1, r1)
            return r7
        L82:
            int r7 = defpackage.ms.a(r1, r1, r1, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn3.w(mc1):int");
    }

    @Override // defpackage.rz
    public void z(mz mzVar, tl3 tl3Var) {
        ((de0) this.S).complete(tl3Var);
    }

    public /* synthetic */ hn3(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    public hn3(int i) {
        mo5 mo5Var;
        ih6 ih6Var;
        this.R = i;
        switch (i) {
            case 3:
                try {
                    mo5Var = (mo5) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    mo5Var = X;
                }
                xn5 xn5Var = new xn5(ml5.b, mo5Var);
                Charset charset = im5.a;
                this.S = xn5Var;
                break;
            case 4:
                try {
                    ih6Var = (ih6) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    ih6Var = Y;
                }
                ah6 ah6Var = new ah6(uf6.b, ih6Var);
                Charset charset2 = ig6.a;
                this.S = ah6Var;
                break;
            case 8:
                this.S = new AtomicReference(null);
                break;
            case 9:
                this.S = new CopyOnWriteArrayList();
                break;
            case 11:
                this.S = new i2(5);
                break;
            case 14:
                this.S = co2.j();
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                this.S = new ze1(yg1.h, 16);
                break;
            case 29:
                this.S = (SmallDisplaySizeQuirk) vu0.a.h(SmallDisplaySizeQuirk.class);
                break;
            default:
                this.S = new hn3(24);
                break;
        }
    }

    public void f(int i) {
    }

    public void g(int i) {
    }

    public hn3(n05 n05Var, m05 m05Var) {
        this.R = 2;
        xv1.f(n05Var, "store");
        al0 al0Var = al0.b;
        xv1.f(al0Var, "defaultCreationExtras");
        this.S = new r74(n05Var, m05Var, al0Var);
    }

    public hn3(Context context, jv5 jv5Var) {
        this.R = 19;
        this.S = context;
    }

    public void h(int i, float f) {
    }
}
