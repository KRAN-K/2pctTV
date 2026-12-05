package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cd3 implements bt2 {
    public static final Charset f = Charset.forName("UTF-8");
    public static final j91 g;
    public static final j91 h;
    public static final ay1 i;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final at2 d;
    public final dd3 e = new dd3(this, 0);

    static {
        wh whVar = new wh(1);
        HashMap map = new HashMap();
        map.put(bd3.class, whVar);
        g = new j91("key", t00.w(map));
        wh whVar2 = new wh(2);
        HashMap map2 = new HashMap();
        map2.put(bd3.class, whVar2);
        h = new j91("value", t00.w(map2));
        i = new ay1(1);
    }

    public cd3(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, at2 at2Var) {
        this.a = byteArrayOutputStream;
        this.b = map;
        this.c = map2;
        this.d = at2Var;
    }

    public static int d(j91 j91Var) {
        bd3 bd3Var = (bd3) j91Var.b(bd3.class);
        if (bd3Var != null) {
            return ((wh) bd3Var).a;
        }
        throw new o31("Field has no @Protobuf config");
    }

    public final void a(j91 j91Var, int i2, boolean z) {
        if (z && i2 == 0) {
            return;
        }
        bd3 bd3Var = (bd3) j91Var.b(bd3.class);
        if (bd3Var == null) {
            throw new o31("Field has no @Protobuf config");
        }
        e(((wh) bd3Var).a << 3);
        e(i2);
    }

    @Override // defpackage.bt2
    public final bt2 add(j91 j91Var, Object obj) {
        b(j91Var, obj, true);
        return this;
    }

    public final void b(j91 j91Var, Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            e((d(j91Var) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f);
            e(bytes.length);
            this.a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                b(j91Var, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                c(i, j91Var, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z && dDoubleValue == 0.0d) {
                return;
            }
            e((d(j91Var) << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z && fFloatValue == 0.0f) {
                return;
            }
            e((d(j91Var) << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            long jLongValue = ((Number) obj).longValue();
            if (z && jLongValue == 0) {
                return;
            }
            bd3 bd3Var = (bd3) j91Var.b(bd3.class);
            if (bd3Var == null) {
                throw new o31("Field has no @Protobuf config");
            }
            e(((wh) bd3Var).a << 3);
            f(jLongValue);
            return;
        }
        if (obj instanceof Boolean) {
            a(j91Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return;
            }
            e((d(j91Var) << 3) | 2);
            e(bArr.length);
            this.a.write(bArr);
            return;
        }
        at2 at2Var = (at2) this.b.get(obj.getClass());
        if (at2Var != null) {
            c(at2Var, j91Var, obj, z);
            return;
        }
        sw4 sw4Var = (sw4) this.c.get(obj.getClass());
        if (sw4Var != null) {
            dd3 dd3Var = this.e;
            dd3Var.b = false;
            dd3Var.d = j91Var;
            dd3Var.c = z;
            sw4Var.encode(obj, dd3Var);
            return;
        }
        if (obj instanceof t62) {
            a(j91Var, ((t62) obj).R, true);
        } else if (obj instanceof Enum) {
            a(j91Var, ((Enum) obj).ordinal(), true);
        } else {
            c(this.d, j91Var, obj, z);
        }
    }

    public final void c(at2 at2Var, j91 j91Var, Object obj, boolean z) throws IOException {
        k22 k22Var = new k22(0);
        k22Var.S = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = k22Var;
            try {
                at2Var.encode(obj, this);
                this.a = outputStream;
                long j = k22Var.S;
                k22Var.close();
                if (z && j == 0) {
                    return;
                }
                e((d(j91Var) << 3) | 2);
                f(j);
                at2Var.encode(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                k22Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void e(int i2) throws IOException {
        while ((i2 & (-128)) != 0) {
            this.a.write((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.a.write(i2 & 127);
    }

    public final void f(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.a.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.a.write(((int) j) & 127);
    }

    @Override // defpackage.bt2
    public final bt2 add(j91 j91Var, long j) throws IOException {
        if (j == 0) {
            return this;
        }
        bd3 bd3Var = (bd3) j91Var.b(bd3.class);
        if (bd3Var == null) {
            throw new o31("Field has no @Protobuf config");
        }
        e(((wh) bd3Var).a << 3);
        f(j);
        return this;
    }
}
