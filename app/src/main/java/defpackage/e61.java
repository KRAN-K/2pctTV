package defpackage;

import android.util.Log;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class e61 {
    public final int a;
    public final int b;
    public final long c;
    public final byte[] d;

    public e61(int i, byte[] bArr, int i2) {
        this(-1L, bArr, i, i2);
    }

    public static e61 a(String str) {
        byte[] bytes = str.concat("\u0000").getBytes(i61.O);
        return new e61(2, bytes, bytes.length);
    }

    public static e61 b(long j, ByteOrder byteOrder) {
        long[] jArr = {j};
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[i61.F[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j2 : jArr) {
            byteBufferWrap.putInt((int) j2);
        }
        return new e61(4, byteBufferWrap.array(), jArr.length);
    }

    public static e61 c(g61[] g61VarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[i61.F[5] * g61VarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (g61 g61Var : g61VarArr) {
            byteBufferWrap.putInt((int) g61Var.a);
            byteBufferWrap.putInt((int) g61Var.b);
        }
        return new e61(5, byteBufferWrap.array(), g61VarArr.length);
    }

    public static e61 d(int i, ByteOrder byteOrder) {
        int[] iArr = {i};
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[i61.F[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i2 : iArr) {
            byteBufferWrap.putShort((short) i2);
        }
        return new e61(3, byteBufferWrap.array(), iArr.length);
    }

    public final double e(ByteOrder byteOrder) throws Throwable {
        Object objH = h(byteOrder);
        if (objH == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objH instanceof String) {
            return Double.parseDouble((String) objH);
        }
        if (objH instanceof long[]) {
            long[] jArr = (long[]) objH;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objH instanceof int[]) {
            int[] iArr = (int[]) objH;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objH instanceof double[]) {
            double[] dArr = (double[]) objH;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objH instanceof g61[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        g61[] g61VarArr = (g61[]) objH;
        if (g61VarArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        g61 g61Var = g61VarArr[0];
        return g61Var.a / g61Var.b;
    }

    public final int f(ByteOrder byteOrder) throws Throwable {
        Object objH = h(byteOrder);
        if (objH == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objH instanceof String) {
            return Integer.parseInt((String) objH);
        }
        if (objH instanceof long[]) {
            long[] jArr = (long[]) objH;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objH instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objH;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String g(ByteOrder byteOrder) throws Throwable {
        Object objH = h(byteOrder);
        if (objH == null) {
            return null;
        }
        if (objH instanceof String) {
            return (String) objH;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (objH instanceof long[]) {
            long[] jArr = (long[]) objH;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objH instanceof int[]) {
            int[] iArr = (int[]) objH;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objH instanceof double[]) {
            double[] dArr = (double[]) objH;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(objH instanceof g61[])) {
            return null;
        }
        g61[] g61VarArr = (g61[]) objH;
        while (i < g61VarArr.length) {
            sb.append(g61VarArr[i].a);
            sb.append('/');
            sb.append(g61VarArr[i].b);
            i++;
            if (i != g61VarArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v20, types: [int[]] */
    /* JADX WARN: Type inference failed for: r14v21, types: [long[]] */
    /* JADX WARN: Type inference failed for: r14v22, types: [g61[]] */
    /* JADX WARN: Type inference failed for: r14v23, types: [int[]] */
    /* JADX WARN: Type inference failed for: r14v24, types: [int[]] */
    /* JADX WARN: Type inference failed for: r14v25, types: [g61[]] */
    /* JADX WARN: Type inference failed for: r14v26, types: [double[]] */
    /* JADX WARN: Type inference failed for: r14v27, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r14v28, types: [double[]] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.String] */
    public final Serializable h(ByteOrder byteOrder) throws Throwable {
        d61 d61Var;
        ?? str;
        byte b;
        byte[] bArr = this.d;
        d61 d61Var2 = null;
        try {
            d61Var = new d61(bArr);
            try {
                d61Var.S = byteOrder;
                int i = this.a;
                int length = 0;
                int i2 = this.b;
                switch (i) {
                    case 1:
                    case 6:
                        if (bArr.length == 1 && (b = bArr[0]) >= 0 && b <= 1) {
                            String str2 = new String(new char[]{(char) (b + 48)});
                            try {
                                d61Var.close();
                                return str2;
                            } catch (IOException e) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                return str2;
                            }
                        }
                        str = new String(bArr, i61.O);
                        break;
                        break;
                    case 2:
                    case 7:
                        if (i2 >= i61.G.length) {
                            int i3 = 0;
                            while (true) {
                                byte[] bArr2 = i61.G;
                                if (i3 >= bArr2.length) {
                                    length = bArr2.length;
                                } else if (bArr[i3] == bArr2[i3]) {
                                    i3++;
                                }
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        while (length < i2) {
                            byte b2 = bArr[length];
                            if (b2 == 0) {
                                str = sb.toString();
                            } else {
                                if (b2 >= 32) {
                                    sb.append((char) b2);
                                } else {
                                    sb.append('?');
                                }
                                length++;
                            }
                            break;
                        }
                        str = sb.toString();
                        break;
                    case 3:
                        str = new int[i2];
                        while (length < i2) {
                            str[length] = d61Var.readUnsignedShort();
                            length++;
                        }
                        break;
                    case 4:
                        str = new long[i2];
                        while (length < i2) {
                            str[length] = ((long) d61Var.readInt()) & 4294967295L;
                            length++;
                        }
                        break;
                    case 5:
                        str = new g61[i2];
                        while (length < i2) {
                            str[length] = new g61(((long) d61Var.readInt()) & 4294967295L, ((long) d61Var.readInt()) & 4294967295L);
                            length++;
                        }
                        break;
                    case 8:
                        str = new int[i2];
                        while (length < i2) {
                            str[length] = d61Var.readShort();
                            length++;
                        }
                        break;
                    case 9:
                        str = new int[i2];
                        while (length < i2) {
                            str[length] = d61Var.readInt();
                            length++;
                        }
                        break;
                    case 10:
                        str = new g61[i2];
                        while (length < i2) {
                            str[length] = new g61(d61Var.readInt(), d61Var.readInt());
                            length++;
                        }
                        break;
                    case 11:
                        str = new double[i2];
                        while (length < i2) {
                            str[length] = d61Var.readFloat();
                            length++;
                        }
                        break;
                    case 12:
                        str = new double[i2];
                        while (length < i2) {
                            str[length] = d61Var.readDouble();
                            length++;
                        }
                        break;
                    default:
                        try {
                            d61Var.close();
                            return null;
                        } catch (IOException e2) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                            return null;
                        }
                }
                try {
                    d61Var.close();
                    return str;
                } catch (IOException e3) {
                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                    return str;
                }
            } catch (IOException unused) {
                if (d61Var != null) {
                    try {
                        d61Var.close();
                    } catch (IOException e4) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                d61Var2 = d61Var;
                if (d61Var2 != null) {
                    try {
                        d61Var2.close();
                    } catch (IOException e5) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
            d61Var = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(i61.E[this.a]);
        sb.append(", data length:");
        return sc0.h(sb, this.d.length, ")");
    }

    public e61(long j, byte[] bArr, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = bArr;
    }
}
