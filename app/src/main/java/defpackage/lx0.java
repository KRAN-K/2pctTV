package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lx0 {
    public static final hv2 f = hv2.a(tn0.T, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");
    public static final hv2 g = hv2.a(i93.R, "com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");
    public static final hv2 h;
    public static final hv2 i;
    public static final gl0 j;
    public static final ArrayDeque k;
    public final ju a;
    public final DisplayMetrics b;
    public final b96 c;
    public final ArrayList d;
    public final dk1 e = dk1.a();

    static {
        jx0 jx0Var = jx0.b;
        Boolean bool = Boolean.FALSE;
        h = hv2.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        i = hv2.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        j = new gl0(4);
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
        char[] cArr = jw4.a;
        k = new ArrayDeque(0);
    }

    public lx0(ArrayList arrayList, DisplayMetrics displayMetrics, ju juVar, b96 b96Var) {
        this.d = arrayList;
        j26.c(displayMetrics, "Argument must not be null");
        this.b = displayMetrics;
        this.a = juVar;
        this.c = b96Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        throw r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap c(defpackage.xs1 r8, android.graphics.BitmapFactory.Options r9, defpackage.kx0 r10, defpackage.ju r11) {
        /*
            boolean r0 = r9.inJustDecodeBounds
            if (r0 != 0) goto La
            r10.e()
            r8.u()
        La:
            int r0 = r9.outWidth
            int r1 = r9.outHeight
            java.lang.String r2 = r9.outMimeType
            java.util.concurrent.locks.Lock r3 = defpackage.tj4.b
            r3.lock()
            android.graphics.Bitmap r8 = r8.p(r9)     // Catch: java.lang.IllegalArgumentException -> L1d java.lang.Throwable -> L5e
            r3.unlock()
            return r8
        L1d:
            r3 = move-exception
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L5e
            java.lang.String r5 = "Exception decoding bitmap, outWidth: "
            java.lang.String r6 = ", outHeight: "
            java.lang.String r7 = ", outMimeType: "
            java.lang.StringBuilder r0 = defpackage.sc0.k(r0, r1, r5, r6, r7)     // Catch: java.lang.Throwable -> L5e
            r0.append(r2)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r1 = ", inBitmap: "
            r0.append(r1)     // Catch: java.lang.Throwable -> L5e
            android.graphics.Bitmap r1 = r9.inBitmap     // Catch: java.lang.Throwable -> L5e
            java.lang.String r1 = d(r1)     // Catch: java.lang.Throwable -> L5e
            r0.append(r1)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L5e
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r0 = "Downsampler"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L5e
            android.graphics.Bitmap r0 = r9.inBitmap     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L5d
            r11.d(r0)     // Catch: java.io.IOException -> L5c java.lang.Throwable -> L5e
            r0 = 0
            r9.inBitmap = r0     // Catch: java.io.IOException -> L5c java.lang.Throwable -> L5e
            android.graphics.Bitmap r8 = c(r8, r9, r10, r11)     // Catch: java.io.IOException -> L5c java.lang.Throwable -> L5e
            java.util.concurrent.locks.Lock r9 = defpackage.tj4.b
            r9.unlock()
            return r8
        L5c:
            throw r4     // Catch: java.lang.Throwable -> L5e
        L5d:
            throw r4     // Catch: java.lang.Throwable -> L5e
        L5e:
            r8 = move-exception
            java.util.concurrent.locks.Lock r9 = defpackage.tj4.b
            r9.unlock()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx0.c(xs1, android.graphics.BitmapFactory$Options, kx0, ju):android.graphics.Bitmap");
    }

    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static void e(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final ku a(xs1 xs1Var, int i2, int i3, lv2 lv2Var, kx0 kx0Var) {
        ArrayDeque arrayDeque;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) this.c.e(65536, byte[].class);
        synchronized (lx0.class) {
            arrayDeque = k;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                e(options);
            }
        }
        options.inTempStorage = bArr;
        tn0 tn0Var = (tn0) lv2Var.c(f);
        i93 i93Var = (i93) lv2Var.c(g);
        jx0 jx0Var = (jx0) lv2Var.c(jx0.e);
        boolean zBooleanValue = ((Boolean) lv2Var.c(h)).booleanValue();
        hv2 hv2Var = i;
        try {
            ku kuVarE = ku.e(this.a, b(xs1Var, options, jx0Var, tn0Var, i93Var, lv2Var.c(hv2Var) != null && ((Boolean) lv2Var.c(hv2Var)).booleanValue(), i2, i3, zBooleanValue, kx0Var));
            e(options);
            synchronized (arrayDeque) {
                arrayDeque.offer(options);
            }
            return kuVarE;
        } finally {
            e(options);
            ArrayDeque arrayDeque2 = k;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(options);
                this.c.i(bArr);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0216  */
    /* JADX WARN: Code duplicated, block: B:141:0x025b  */
    /* JADX WARN: Code duplicated, block: B:144:0x0261  */
    /* JADX WARN: Code duplicated, block: B:145:0x026b  */
    /* JADX WARN: Code duplicated, block: B:147:0x026e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0270  */
    /* JADX WARN: Code duplicated, block: B:157:0x028c  */
    /* JADX WARN: Code duplicated, block: B:158:0x028f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0297  */
    /* JADX WARN: Code duplicated, block: B:162:0x029b  */
    /* JADX WARN: Code duplicated, block: B:165:0x02a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:168:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:174:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:176:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:177:0x02be  */
    /* JADX WARN: Code duplicated, block: B:181:0x02e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:183:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:186:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:187:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:189:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:193:0x0308  */
    /* JADX WARN: Code duplicated, block: B:195:0x030e  */
    /* JADX WARN: Code duplicated, block: B:200:0x0320  */
    /* JADX WARN: Code duplicated, block: B:202:0x0323  */
    /* JADX WARN: Code duplicated, block: B:203:0x0328  */
    /* JADX WARN: Code duplicated, block: B:205:0x0334 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:206:0x0336  */
    /* JADX WARN: Code duplicated, block: B:209:0x034e  */
    /* JADX WARN: Code duplicated, block: B:211:0x0362  */
    /* JADX WARN: Code duplicated, block: B:213:0x036c  */
    /* JADX WARN: Code duplicated, block: B:214:0x036f  */
    /* JADX WARN: Code duplicated, block: B:217:0x0380  */
    /* JADX WARN: Code duplicated, block: B:218:0x0384  */
    /* JADX WARN: Code duplicated, block: B:219:0x038d  */
    /* JADX WARN: Code duplicated, block: B:220:0x0391  */
    /* JADX WARN: Code duplicated, block: B:221:0x039a  */
    /* JADX WARN: Code duplicated, block: B:222:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:223:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:226:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:227:0x03db  */
    /* JADX WARN: Code duplicated, block: B:231:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:235:0x0276 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r39v0, types: [kx0] */
    /* JADX WARN: Type inference failed for: r3v10, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r6v1, types: [ju] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Bitmap b(xs1 xs1Var, BitmapFactory.Options options, jx0 jx0Var, tn0 tn0Var, i93 i93Var, boolean z, int i2, int i3, boolean z2, kx0 kx0Var) {
        char c;
        boolean z3;
        float f2;
        int i4;
        dk1 dk1Var;
        boolean z4;
        boolean z5;
        boolean zHasAlpha;
        Bitmap.Config config;
        boolean z6;
        int i5;
        int i6;
        boolean z7;
        float f3;
        int i7;
        ?? r3;
        ?? C;
        Matrix matrix;
        Bitmap.Config config2;
        boolean z8;
        ColorSpace.Named named;
        Bitmap.Config config3;
        int i8;
        boolean z9;
        int i9;
        int i10;
        char c2;
        int iFloor;
        int iFloor2;
        int i11 = x62.a;
        SystemClock.elapsedRealtimeNanos();
        ?? r6 = this.a;
        options.inJustDecodeBounds = true;
        c(xs1Var, options, kx0Var, r6);
        options.inJustDecodeBounds = false;
        int[] iArr = {options.outWidth, options.outHeight};
        int i12 = iArr[0];
        int i13 = iArr[1];
        boolean z10 = (i12 == -1 || i13 == -1) ? false : z;
        int i14 = xs1Var.i();
        switch (i14) {
            case 3:
            case 4:
                c = 180;
                break;
            case 5:
            case 6:
                c = 'Z';
                break;
            case 7:
            case 8:
                c = 270;
                break;
            default:
                c = 0;
                break;
        }
        switch (i14) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z3 = true;
                break;
            default:
                z3 = false;
                break;
        }
        int i15 = i2;
        if (i15 == Integer.MIN_VALUE) {
            i15 = (c == 'Z' || c == 270) ? i13 : i12;
        }
        if (i3 == -2147483648) {
            i3 = (c == 'Z' || c == 270) ? i12 : i13;
        }
        ImageHeaderParser$ImageType imageHeaderParser$ImageTypeB = xs1Var.B();
        boolean z11 = z10;
        if (i12 > 0) {
            if (i13 <= 0) {
                i4 = 3;
                f2 = 1.0f;
            } else {
                f2 = 1.0f;
                if (c == 'Z' || c == 270) {
                    i9 = i13;
                    i10 = i12;
                } else {
                    i10 = i13;
                    i9 = i12;
                }
                i14 = i14;
                float fA = jx0Var.a(i9, i10, i15, i3);
                if (fA <= 0.0f) {
                    StringBuilder sb = new StringBuilder("Cannot scale with factor: ");
                    sb.append(fA);
                    sb.append(" from: ");
                    sb.append(jx0Var);
                    sb.append(", source: [");
                    sc0.t(sb, i12, "x", i13, "], target: [");
                    sb.append(i15);
                    sb.append("x");
                    sb.append(i3);
                    sb.append("]");
                    throw new IllegalArgumentException(sb.toString());
                }
                switch (jx0Var.a) {
                    case 1:
                        if (!jx0.f) {
                            c2 = 1;
                            break;
                        }
                    case 0:
                    default:
                        c2 = 2;
                        break;
                }
                if (c2 == 0) {
                    throw new IllegalArgumentException("Cannot round with null rounding");
                }
                float f4 = i9;
                float f5 = i10;
                int i16 = i9 / ((int) (((double) (fA * f4)) + 0.5d));
                int i17 = i10 / ((int) (((double) (fA * f5)) + 0.5d));
                int iMax = Math.max(1, Integer.highestOneBit(c2 == 1 ? Math.max(i16, i17) : Math.min(i16, i17)));
                if (c2 == 1 && iMax < 1.0f / fA) {
                    iMax <<= 1;
                }
                options.inSampleSize = iMax;
                if (imageHeaderParser$ImageTypeB == ImageHeaderParser$ImageType.JPEG) {
                    float fMin = Math.min(iMax, 8);
                    iFloor = (int) Math.ceil(f4 / fMin);
                    iFloor2 = (int) Math.ceil(f5 / fMin);
                    int i18 = iMax / 8;
                    if (i18 > 0) {
                        iFloor /= i18;
                        iFloor2 /= i18;
                    }
                } else if (imageHeaderParser$ImageTypeB == ImageHeaderParser$ImageType.PNG || imageHeaderParser$ImageTypeB == ImageHeaderParser$ImageType.PNG_A) {
                    float f6 = iMax;
                    iFloor = (int) Math.floor(f4 / f6);
                    iFloor2 = (int) Math.floor(f5 / f6);
                } else if (imageHeaderParser$ImageTypeB == ImageHeaderParser$ImageType.WEBP || imageHeaderParser$ImageTypeB == ImageHeaderParser$ImageType.WEBP_A) {
                    float f7 = iMax;
                    iFloor = Math.round(f4 / f7);
                    iFloor2 = Math.round(f5 / f7);
                } else if (i9 % iMax == 0 && i10 % iMax == 0) {
                    iFloor = i9 / iMax;
                    iFloor2 = i10 / iMax;
                } else {
                    options.inJustDecodeBounds = true;
                    c(xs1Var, options, kx0Var, r6);
                    options.inJustDecodeBounds = false;
                    int[] iArr2 = {options.outWidth, options.outHeight};
                    iFloor = iArr2[0];
                    iFloor2 = iArr2[1];
                }
                double dA = jx0Var.a(iFloor, iFloor2, i15, i3);
                int iRound = (int) Math.round((dA <= 1.0d ? dA : 1.0d / dA) * 2.147483647E9d);
                int i19 = (int) ((((double) iRound) * dA) + 0.5d);
                options.inTargetDensity = (int) (((dA / ((double) (i19 / iRound))) * ((double) i19)) + 0.5d);
                if (dA > 1.0d) {
                    dA = 1.0d / dA;
                }
                int iRound2 = (int) Math.round(dA * 2.147483647E9d);
                options.inDensity = iRound2;
                int i20 = options.inTargetDensity;
                if (i20 <= 0 || iRound2 <= 0 || i20 == iRound2) {
                    options.inTargetDensity = 0;
                    options.inDensity = 0;
                } else {
                    options.inScaled = true;
                }
                Log.isLoggable("Downsampler", 2);
                i12 = i12;
                i13 = i13;
            }
            dk1Var = this.e;
            if (z11) {
                if (!dk1Var.a && Build.VERSION.SDK_INT >= 26 && !z3 && i15 >= (i8 = dk1Var.c) && i3 >= i8) {
                    synchronized (dk1Var) {
                        try {
                            int i21 = dk1Var.d + 1;
                            dk1Var.d = i21;
                            if (i21 >= 50) {
                                dk1Var.d = 0;
                                boolean z12 = dk1.f.list().length < dk1Var.b;
                                dk1Var.e = z12;
                                if (!z12) {
                                    Log.isLoggable("Downsampler", 5);
                                }
                            }
                            z9 = dk1Var.e;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    z4 = z9;
                }
                if (z4) {
                    options.inPreferredConfig = Bitmap.Config.HARDWARE;
                    z5 = false;
                    options.inMutable = false;
                } else {
                    z5 = false;
                }
                if (!z4) {
                    z6 = true;
                } else if (tn0Var != tn0.R) {
                    try {
                        zHasAlpha = xs1Var.B().hasAlpha();
                    } catch (IOException unused) {
                        if (Log.isLoggable("Downsampler", 3)) {
                            Objects.toString(tn0Var);
                        }
                        zHasAlpha = z5;
                    }
                    if (zHasAlpha) {
                        config = Bitmap.Config.ARGB_8888;
                    } else {
                        config = Bitmap.Config.RGB_565;
                    }
                    options.inPreferredConfig = config;
                    if (config == Bitmap.Config.RGB_565) {
                        z6 = true;
                        options.inDither = true;
                    } else {
                        z6 = true;
                    }
                } else {
                    z6 = true;
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                }
                i5 = Build.VERSION.SDK_INT;
                if (i12 >= 0 || i13 < 0 || !z2) {
                    i6 = options.inTargetDensity;
                    if (i6 > 0 || (i7 = options.inDensity) <= 0 || i6 == i7) {
                        z7 = z5;
                    } else {
                        z7 = z6;
                    }
                    if (z7) {
                        f3 = i6 / options.inDensity;
                    } else {
                        f3 = f2;
                    }
                    float f8 = options.inSampleSize;
                    int iCeil = (int) Math.ceil(i12 / f8);
                    int iCeil2 = (int) Math.ceil(i13 / f8);
                    int iRound3 = Math.round(iCeil * f3);
                    i3 = Math.round(iCeil2 * f3);
                    Log.isLoggable("Downsampler", 2);
                    i15 = iRound3;
                }
                r3 = 0;
                if (i15 > 0 && i3 > 0) {
                    if (i5 >= 26) {
                        config3 = null;
                    } else if (options.inPreferredConfig != Bitmap.Config.HARDWARE) {
                        config3 = options.outConfig;
                    }
                    if (config3 == null) {
                        config3 = options.inPreferredConfig;
                    }
                    options.inBitmap = r6.c(i15, i3, config3);
                }
                if (i5 >= 28) {
                    if (i93Var == i93.S || options.outColorSpace == null || !options.outColorSpace.isWideGamut()) {
                        z8 = z5;
                    } else {
                        z8 = z6;
                    }
                    if (z8) {
                        named = ColorSpace.Named.DISPLAY_P3;
                    } else {
                        named = ColorSpace.Named.SRGB;
                    }
                    options.inPreferredColorSpace = ColorSpace.get(named);
                } else if (i5 >= 26) {
                    ColorSpace.Named unused2 = ColorSpace.Named.SRGB;
                    options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                }
                C = c(xs1Var, options, kx0Var, r6);
                kx0Var.h(r6, C);
                if (Log.isLoggable("Downsampler", 2)) {
                    d(C);
                    d(options.inBitmap);
                    Thread.currentThread().getName();
                    SystemClock.elapsedRealtimeNanos();
                }
                if (C != 0) {
                    C.setDensity(this.b.densityDpi);
                    switch (i14) {
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            matrix = new Matrix();
                            switch (i14) {
                                case 2:
                                    matrix.setScale(-1.0f, f2);
                                    break;
                                case 3:
                                    matrix.setRotate(180.0f);
                                    break;
                                case 4:
                                    matrix.setRotate(180.0f);
                                    matrix.postScale(-1.0f, f2);
                                    break;
                                case 5:
                                    matrix.setRotate(90.0f);
                                    matrix.postScale(-1.0f, f2);
                                    break;
                                case 6:
                                    matrix.setRotate(90.0f);
                                    break;
                                case 7:
                                    matrix.setRotate(-90.0f);
                                    matrix.postScale(-1.0f, f2);
                                    break;
                                case 8:
                                    matrix.setRotate(-90.0f);
                                    break;
                            }
                            RectF rectF = new RectF(0.0f, 0.0f, C.getWidth(), C.getHeight());
                            matrix.mapRect(rectF);
                            int iRound4 = Math.round(rectF.width());
                            int iRound5 = Math.round(rectF.height());
                            if (C.getConfig() != null) {
                                config2 = C.getConfig();
                            } else {
                                config2 = Bitmap.Config.ARGB_8888;
                            }
                            Bitmap bitmapG = r6.g(iRound4, iRound5, config2);
                            matrix.postTranslate(-rectF.left, -rectF.top);
                            bitmapG.setHasAlpha(C.hasAlpha());
                            tj4.a(C, bitmapG, matrix);
                            r3 = bitmapG;
                            break;
                        default:
                            r3 = C;
                            break;
                    }
                    if (!C.equals(r3)) {
                        r6.d(C);
                    }
                }
                return r3;
            }
            dk1Var.getClass();
            if (z4) {
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                z5 = false;
                options.inMutable = false;
            } else {
                z5 = false;
            }
            if (!z4) {
                z6 = true;
            } else if (tn0Var != tn0.R) {
                zHasAlpha = xs1Var.B().hasAlpha();
                if (zHasAlpha) {
                    config = Bitmap.Config.ARGB_8888;
                } else {
                    config = Bitmap.Config.RGB_565;
                }
                options.inPreferredConfig = config;
                if (config == Bitmap.Config.RGB_565) {
                    z6 = true;
                    options.inDither = true;
                } else {
                    z6 = true;
                }
            } else {
                z6 = true;
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            }
            i5 = Build.VERSION.SDK_INT;
            if (i12 >= 0) {
                i6 = options.inTargetDensity;
                if (i6 > 0) {
                    z7 = z5;
                } else {
                    z7 = z5;
                }
                if (z7) {
                    f3 = i6 / options.inDensity;
                } else {
                    f3 = f2;
                }
                float f9 = options.inSampleSize;
                int iCeil3 = (int) Math.ceil(i12 / f9);
                int iCeil4 = (int) Math.ceil(i13 / f9);
                int iRound6 = Math.round(iCeil3 * f3);
                i3 = Math.round(iCeil4 * f3);
                Log.isLoggable("Downsampler", 2);
                i15 = iRound6;
            } else {
                i6 = options.inTargetDensity;
                if (i6 > 0) {
                    z7 = z5;
                } else {
                    z7 = z5;
                }
                if (z7) {
                    f3 = i6 / options.inDensity;
                } else {
                    f3 = f2;
                }
                float f10 = options.inSampleSize;
                int iCeil5 = (int) Math.ceil(i12 / f10);
                int iCeil6 = (int) Math.ceil(i13 / f10);
                int iRound7 = Math.round(iCeil5 * f3);
                i3 = Math.round(iCeil6 * f3);
                Log.isLoggable("Downsampler", 2);
                i15 = iRound7;
            }
            r3 = 0;
            if (i15 > 0) {
                if (i5 >= 26) {
                    config3 = null;
                } else if (options.inPreferredConfig != Bitmap.Config.HARDWARE) {
                    config3 = options.outConfig;
                }
                if (config3 == null) {
                    config3 = options.inPreferredConfig;
                }
                options.inBitmap = r6.c(i15, i3, config3);
            }
            if (i5 >= 28) {
                if (i93Var == i93.S) {
                    z8 = z5;
                } else {
                    z8 = z5;
                }
                if (z8) {
                    named = ColorSpace.Named.DISPLAY_P3;
                } else {
                    named = ColorSpace.Named.SRGB;
                }
                options.inPreferredColorSpace = ColorSpace.get(named);
            } else if (i5 >= 26) {
                ColorSpace.Named unused3 = ColorSpace.Named.SRGB;
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            C = c(xs1Var, options, kx0Var, r6);
            kx0Var.h(r6, C);
            if (Log.isLoggable("Downsampler", 2)) {
                d(C);
                d(options.inBitmap);
                Thread.currentThread().getName();
                SystemClock.elapsedRealtimeNanos();
            }
            if (C != 0) {
                C.setDensity(this.b.densityDpi);
                switch (i14) {
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        matrix = new Matrix();
                        switch (i14) {
                            case 2:
                                matrix.setScale(-1.0f, f2);
                                break;
                            case 3:
                                matrix.setRotate(180.0f);
                                break;
                            case 4:
                                matrix.setRotate(180.0f);
                                matrix.postScale(-1.0f, f2);
                                break;
                            case 5:
                                matrix.setRotate(90.0f);
                                matrix.postScale(-1.0f, f2);
                                break;
                            case 6:
                                matrix.setRotate(90.0f);
                                break;
                            case 7:
                                matrix.setRotate(-90.0f);
                                matrix.postScale(-1.0f, f2);
                                break;
                            case 8:
                                matrix.setRotate(-90.0f);
                                break;
                        }
                        RectF rectF2 = new RectF(0.0f, 0.0f, C.getWidth(), C.getHeight());
                        matrix.mapRect(rectF2);
                        int iRound8 = Math.round(rectF2.width());
                        int iRound9 = Math.round(rectF2.height());
                        if (C.getConfig() != null) {
                            config2 = C.getConfig();
                        } else {
                            config2 = Bitmap.Config.ARGB_8888;
                        }
                        Bitmap bitmapG2 = r6.g(iRound8, iRound9, config2);
                        matrix.postTranslate(-rectF2.left, -rectF2.top);
                        bitmapG2.setHasAlpha(C.hasAlpha());
                        tj4.a(C, bitmapG2, matrix);
                        r3 = bitmapG2;
                        break;
                    default:
                        r3 = C;
                        break;
                }
                if (!C.equals(r3)) {
                    r6.d(C);
                }
            }
            return r3;
        }
        f2 = 1.0f;
        i4 = 3;
        if (Log.isLoggable("Downsampler", i4)) {
            Objects.toString(imageHeaderParser$ImageTypeB);
        }
        dk1Var = this.e;
        if (z11) {
            if (!dk1Var.a) {
            }
            if (z4) {
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                z5 = false;
                options.inMutable = false;
            } else {
                z5 = false;
            }
            if (!z4) {
                z6 = true;
            } else if (tn0Var != tn0.R) {
                zHasAlpha = xs1Var.B().hasAlpha();
                if (zHasAlpha) {
                    config = Bitmap.Config.ARGB_8888;
                } else {
                    config = Bitmap.Config.RGB_565;
                }
                options.inPreferredConfig = config;
                if (config == Bitmap.Config.RGB_565) {
                    z6 = true;
                    options.inDither = true;
                } else {
                    z6 = true;
                }
            } else {
                z6 = true;
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            }
            i5 = Build.VERSION.SDK_INT;
            if (i12 >= 0) {
                i6 = options.inTargetDensity;
                if (i6 > 0) {
                    z7 = z5;
                } else {
                    z7 = z5;
                }
                if (z7) {
                    f3 = i6 / options.inDensity;
                } else {
                    f3 = f2;
                }
                float f11 = options.inSampleSize;
                int iCeil7 = (int) Math.ceil(i12 / f11);
                int iCeil8 = (int) Math.ceil(i13 / f11);
                int iRound10 = Math.round(iCeil7 * f3);
                i3 = Math.round(iCeil8 * f3);
                Log.isLoggable("Downsampler", 2);
                i15 = iRound10;
            } else {
                i6 = options.inTargetDensity;
                if (i6 > 0) {
                    z7 = z5;
                } else {
                    z7 = z5;
                }
                if (z7) {
                    f3 = i6 / options.inDensity;
                } else {
                    f3 = f2;
                }
                float f12 = options.inSampleSize;
                int iCeil9 = (int) Math.ceil(i12 / f12);
                int iCeil10 = (int) Math.ceil(i13 / f12);
                int iRound11 = Math.round(iCeil9 * f3);
                i3 = Math.round(iCeil10 * f3);
                Log.isLoggable("Downsampler", 2);
                i15 = iRound11;
            }
            r3 = 0;
            if (i15 > 0) {
                if (i5 >= 26) {
                    config3 = null;
                } else if (options.inPreferredConfig != Bitmap.Config.HARDWARE) {
                    config3 = options.outConfig;
                }
                if (config3 == null) {
                    config3 = options.inPreferredConfig;
                }
                options.inBitmap = r6.c(i15, i3, config3);
            }
            if (i5 >= 28) {
                if (i93Var == i93.S) {
                    z8 = z5;
                } else {
                    z8 = z5;
                }
                if (z8) {
                    named = ColorSpace.Named.DISPLAY_P3;
                } else {
                    named = ColorSpace.Named.SRGB;
                }
                options.inPreferredColorSpace = ColorSpace.get(named);
            } else if (i5 >= 26) {
                ColorSpace.Named unused4 = ColorSpace.Named.SRGB;
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            C = c(xs1Var, options, kx0Var, r6);
            kx0Var.h(r6, C);
            if (Log.isLoggable("Downsampler", 2)) {
                d(C);
                d(options.inBitmap);
                Thread.currentThread().getName();
                SystemClock.elapsedRealtimeNanos();
            }
            if (C != 0) {
                C.setDensity(this.b.densityDpi);
                switch (i14) {
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        matrix = new Matrix();
                        switch (i14) {
                            case 2:
                                matrix.setScale(-1.0f, f2);
                                break;
                            case 3:
                                matrix.setRotate(180.0f);
                                break;
                            case 4:
                                matrix.setRotate(180.0f);
                                matrix.postScale(-1.0f, f2);
                                break;
                            case 5:
                                matrix.setRotate(90.0f);
                                matrix.postScale(-1.0f, f2);
                                break;
                            case 6:
                                matrix.setRotate(90.0f);
                                break;
                            case 7:
                                matrix.setRotate(-90.0f);
                                matrix.postScale(-1.0f, f2);
                                break;
                            case 8:
                                matrix.setRotate(-90.0f);
                                break;
                        }
                        RectF rectF3 = new RectF(0.0f, 0.0f, C.getWidth(), C.getHeight());
                        matrix.mapRect(rectF3);
                        int iRound12 = Math.round(rectF3.width());
                        int iRound13 = Math.round(rectF3.height());
                        if (C.getConfig() != null) {
                            config2 = C.getConfig();
                        } else {
                            config2 = Bitmap.Config.ARGB_8888;
                        }
                        Bitmap bitmapG3 = r6.g(iRound12, iRound13, config2);
                        matrix.postTranslate(-rectF3.left, -rectF3.top);
                        bitmapG3.setHasAlpha(C.hasAlpha());
                        tj4.a(C, bitmapG3, matrix);
                        r3 = bitmapG3;
                        break;
                    default:
                        r3 = C;
                        break;
                }
                if (!C.equals(r3)) {
                    r6.d(C);
                }
            }
            return r3;
        }
        dk1Var.getClass();
        if (z4) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            z5 = false;
            options.inMutable = false;
        } else {
            z5 = false;
        }
        if (!z4) {
            z6 = true;
        } else if (tn0Var != tn0.R) {
            zHasAlpha = xs1Var.B().hasAlpha();
            if (zHasAlpha) {
                config = Bitmap.Config.ARGB_8888;
            } else {
                config = Bitmap.Config.RGB_565;
            }
            options.inPreferredConfig = config;
            if (config == Bitmap.Config.RGB_565) {
                z6 = true;
                options.inDither = true;
            } else {
                z6 = true;
            }
        } else {
            z6 = true;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        }
        i5 = Build.VERSION.SDK_INT;
        if (i12 >= 0) {
            i6 = options.inTargetDensity;
            if (i6 > 0) {
                z7 = z5;
            } else {
                z7 = z5;
            }
            if (z7) {
                f3 = i6 / options.inDensity;
            } else {
                f3 = f2;
            }
            float f13 = options.inSampleSize;
            int iCeil11 = (int) Math.ceil(i12 / f13);
            int iCeil12 = (int) Math.ceil(i13 / f13);
            int iRound14 = Math.round(iCeil11 * f3);
            i3 = Math.round(iCeil12 * f3);
            Log.isLoggable("Downsampler", 2);
            i15 = iRound14;
        } else {
            i6 = options.inTargetDensity;
            if (i6 > 0) {
                z7 = z5;
            } else {
                z7 = z5;
            }
            if (z7) {
                f3 = i6 / options.inDensity;
            } else {
                f3 = f2;
            }
            float f14 = options.inSampleSize;
            int iCeil13 = (int) Math.ceil(i12 / f14);
            int iCeil14 = (int) Math.ceil(i13 / f14);
            int iRound15 = Math.round(iCeil13 * f3);
            i3 = Math.round(iCeil14 * f3);
            Log.isLoggable("Downsampler", 2);
            i15 = iRound15;
        }
        r3 = 0;
        if (i15 > 0) {
            if (i5 >= 26) {
                config3 = null;
            } else if (options.inPreferredConfig != Bitmap.Config.HARDWARE) {
                config3 = options.outConfig;
            }
            if (config3 == null) {
                config3 = options.inPreferredConfig;
            }
            options.inBitmap = r6.c(i15, i3, config3);
        }
        if (i5 >= 28) {
            if (i93Var == i93.S) {
                z8 = z5;
            } else {
                z8 = z5;
            }
            if (z8) {
                named = ColorSpace.Named.DISPLAY_P3;
            } else {
                named = ColorSpace.Named.SRGB;
            }
            options.inPreferredColorSpace = ColorSpace.get(named);
        } else if (i5 >= 26) {
            ColorSpace.Named unused5 = ColorSpace.Named.SRGB;
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        C = c(xs1Var, options, kx0Var, r6);
        kx0Var.h(r6, C);
        if (Log.isLoggable("Downsampler", 2)) {
            d(C);
            d(options.inBitmap);
            Thread.currentThread().getName();
            SystemClock.elapsedRealtimeNanos();
        }
        if (C != 0) {
            C.setDensity(this.b.densityDpi);
            switch (i14) {
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    matrix = new Matrix();
                    switch (i14) {
                        case 2:
                            matrix.setScale(-1.0f, f2);
                            break;
                        case 3:
                            matrix.setRotate(180.0f);
                            break;
                        case 4:
                            matrix.setRotate(180.0f);
                            matrix.postScale(-1.0f, f2);
                            break;
                        case 5:
                            matrix.setRotate(90.0f);
                            matrix.postScale(-1.0f, f2);
                            break;
                        case 6:
                            matrix.setRotate(90.0f);
                            break;
                        case 7:
                            matrix.setRotate(-90.0f);
                            matrix.postScale(-1.0f, f2);
                            break;
                        case 8:
                            matrix.setRotate(-90.0f);
                            break;
                    }
                    RectF rectF4 = new RectF(0.0f, 0.0f, C.getWidth(), C.getHeight());
                    matrix.mapRect(rectF4);
                    int iRound16 = Math.round(rectF4.width());
                    int iRound17 = Math.round(rectF4.height());
                    if (C.getConfig() != null) {
                        config2 = C.getConfig();
                    } else {
                        config2 = Bitmap.Config.ARGB_8888;
                    }
                    Bitmap bitmapG4 = r6.g(iRound16, iRound17, config2);
                    matrix.postTranslate(-rectF4.left, -rectF4.top);
                    bitmapG4.setHasAlpha(C.hasAlpha());
                    tj4.a(C, bitmapG4, matrix);
                    r3 = bitmapG4;
                    break;
                default:
                    r3 = C;
                    break;
            }
            if (!C.equals(r3)) {
                r6.d(C);
            }
        }
        return r3;
    }
}
