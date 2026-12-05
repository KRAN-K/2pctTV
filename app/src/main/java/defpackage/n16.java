package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class n16 implements zn0, hf0 {
    public static float[] C(float[] fArr, int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i, length);
        float[] fArr2 = new float[i];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7 A[SYNTHETIC] */
    public static vx2[] D(String str) {
        int i;
        String strTrim;
        float[] fArrC;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i4 < str.length()) {
            while (i4 < str.length()) {
                char cCharAt = str.charAt(i4);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i3, i4).trim();
                        if (strTrim.isEmpty()) {
                            if (strTrim.charAt(i2) != 'z' || strTrim.charAt(i2) == 'Z') {
                                fArrC = new float[i2];
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i5 = i2;
                                    int i6 = 1;
                                    while (i6 < length) {
                                        int i7 = i2;
                                        int i8 = i7;
                                        int i9 = i8;
                                        int i10 = i9;
                                        for (int i11 = i6; i11 < strTrim.length(); i11++) {
                                            char cCharAt2 = strTrim.charAt(i11);
                                            if (cCharAt2 == ' ') {
                                                i7 = 0;
                                                i9 = 1;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        i7 = 0;
                                                        i9 = 1;
                                                        break;
                                                    case '-':
                                                        if (i11 == i6 || i7 != 0) {
                                                            i7 = 0;
                                                        } else {
                                                            i7 = 0;
                                                            i9 = 1;
                                                            i10 = 1;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (i8 == 0) {
                                                            i7 = 0;
                                                            i8 = 1;
                                                        } else {
                                                            i7 = 0;
                                                            i9 = 1;
                                                            i10 = 1;
                                                        }
                                                        break;
                                                    default:
                                                        i7 = 0;
                                                        break;
                                                }
                                            } else {
                                                i7 = 1;
                                            }
                                            if (i9 != 0) {
                                                if (i6 < i11) {
                                                    fArr[i5] = Float.parseFloat(strTrim.substring(i6, i11));
                                                    i5++;
                                                }
                                                if (i10 != 0) {
                                                    i6 = i11;
                                                } else {
                                                    i6 = i11 + 1;
                                                }
                                                i2 = 0;
                                            }
                                        }
                                        if (i6 < i11) {
                                            fArr[i5] = Float.parseFloat(strTrim.substring(i6, i11));
                                            i5++;
                                        }
                                        if (i10 != 0) {
                                            i6 = i11;
                                        } else {
                                            i6 = i11 + 1;
                                        }
                                        i2 = 0;
                                    }
                                    fArrC = C(fArr, i5);
                                    i2 = 0;
                                } catch (NumberFormatException e) {
                                    throw new RuntimeException(cd2.p("error in parsing \"", strTrim, "\""), e);
                                }
                            }
                            arrayList.add(new vx2(strTrim.charAt(i2), fArrC));
                        }
                        i3 = i4;
                        i4++;
                        i2 = 0;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i4++;
            }
            strTrim = str.substring(i3, i4).trim();
            if (strTrim.isEmpty()) {
                if (strTrim.charAt(i2) != 'z') {
                    fArrC = new float[i2];
                } else {
                    fArrC = new float[i2];
                }
                arrayList.add(new vx2(strTrim.charAt(i2), fArrC));
            }
            i3 = i4;
            i4++;
            i2 = 0;
        }
        if (i4 - i3 != 1 || i3 >= str.length()) {
            i = 0;
        } else {
            i = 0;
            arrayList.add(new vx2(str.charAt(i3), new float[0]));
        }
        return (vx2[]) arrayList.toArray(new vx2[i]);
    }

    public static vx2[] F(vx2[] vx2VarArr) {
        vx2[] vx2VarArr2 = new vx2[vx2VarArr.length];
        for (int i = 0; i < vx2VarArr.length; i++) {
            vx2VarArr2[i] = new vx2(vx2VarArr[i]);
        }
        return vx2VarArr2;
    }

    @Override // defpackage.zn0
    public float A() {
        E();
        throw null;
    }

    @Override // defpackage.zn0
    public double B() {
        E();
        throw null;
    }

    public void E() {
        throw new ks3(bi3.a(getClass()) + " can't retrieve untyped values");
    }

    @Override // defpackage.zn0
    public Object a(e02 e02Var) {
        xv1.f(e02Var, "deserializer");
        return e02Var.deserialize(this);
    }

    @Override // defpackage.hf0
    public zn0 b(la3 la3Var, int i) {
        xv1.f(la3Var, "descriptor");
        return o(la3Var.h(i));
    }

    @Override // defpackage.zn0
    public boolean c() {
        E();
        throw null;
    }

    @Override // defpackage.zn0
    public char d() {
        E();
        throw null;
    }

    @Override // defpackage.hf0
    public double f(la3 la3Var, int i) {
        xv1.f(la3Var, "descriptor");
        return B();
    }

    @Override // defpackage.hf0
    public char g(la3 la3Var, int i) {
        xv1.f(la3Var, "descriptor");
        return d();
    }

    @Override // defpackage.hf0
    public float h(la3 la3Var, int i) {
        xv1.f(la3Var, "descriptor");
        return A();
    }

    @Override // defpackage.hf0
    public byte i(la3 la3Var, int i) {
        xv1.f(la3Var, "descriptor");
        return y();
    }

    @Override // defpackage.hf0
    public String j(es3 es3Var, int i) {
        xv1.f(es3Var, "descriptor");
        return r();
    }

    @Override // defpackage.zn0
    public abstract int k();

    @Override // defpackage.hf0
    public short l(la3 la3Var, int i) {
        xv1.f(la3Var, "descriptor");
        return z();
    }

    @Override // defpackage.hf0
    public void m(es3 es3Var) {
        xv1.f(es3Var, "descriptor");
    }

    @Override // defpackage.zn0
    public zn0 o(es3 es3Var) {
        xv1.f(es3Var, "descriptor");
        return this;
    }

    @Override // defpackage.hf0
    public Object p(es3 es3Var, int i, e02 e02Var, Object obj) {
        xv1.f(es3Var, "descriptor");
        xv1.f(e02Var, "deserializer");
        return a(e02Var);
    }

    @Override // defpackage.hf0
    public int q(es3 es3Var, int i) {
        xv1.f(es3Var, "descriptor");
        return k();
    }

    @Override // defpackage.zn0
    public String r() {
        E();
        throw null;
    }

    @Override // defpackage.zn0
    public hf0 s(es3 es3Var) {
        xv1.f(es3Var, "descriptor");
        return this;
    }

    @Override // defpackage.zn0
    public abstract long t();

    @Override // defpackage.zn0
    public boolean u() {
        return true;
    }

    @Override // defpackage.hf0
    public Object v(es3 es3Var, int i, e02 e02Var, Object obj) {
        xv1.f(es3Var, "descriptor");
        xv1.f(e02Var, "deserializer");
        if (e02Var.getDescriptor().c() || u()) {
            return a(e02Var);
        }
        return null;
    }

    @Override // defpackage.hf0
    public long w(la3 la3Var, int i) {
        xv1.f(la3Var, "descriptor");
        return t();
    }

    @Override // defpackage.hf0
    public boolean x(es3 es3Var, int i) {
        xv1.f(es3Var, "descriptor");
        return c();
    }

    @Override // defpackage.zn0
    public abstract byte y();

    @Override // defpackage.zn0
    public abstract short z();
}
