package defpackage;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ei implements ci {
    public final /* synthetic */ int R = 2;
    public int S;
    public int T;
    public int U;
    public int V;
    public Object W;

    public /* synthetic */ ei() {
    }

    @Override // defpackage.ci
    public int a() {
        return -1;
    }

    @Override // defpackage.ci
    public int b() {
        return this.S;
    }

    @Override // defpackage.ci
    public int c() {
        jx2 jx2Var = (jx2) this.W;
        int i = this.T;
        if (i == 8) {
            return jx2Var.u();
        }
        if (i == 16) {
            return jx2Var.A();
        }
        int i2 = this.U;
        this.U = i2 + 1;
        if (i2 % 2 != 0) {
            return this.V & 15;
        }
        int iU = jx2Var.u();
        this.V = iU;
        return (iU & 240) >> 4;
    }

    public Object d(Object obj) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Object obj2 = ((LinkedHashMap) this.W).get(obj);
                if (obj2 != null) {
                    this.U++;
                    return obj2;
                }
                this.V++;
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object e(Object obj, Object obj2) {
        Object objPut;
        if (obj == null || obj2 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.S++;
                objPut = ((LinkedHashMap) this.W).put(obj, obj2);
                if (objPut != null) {
                    this.S--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g(this.T);
        return objPut;
    }

    public Object f(String str) {
        Object objRemove;
        if (str == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                objRemove = ((LinkedHashMap) this.W).remove(str);
                if (objRemove != null) {
                    this.S--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objRemove;
    }

    public void g(int i) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.S < 0 || (((LinkedHashMap) this.W).isEmpty() && this.S != 0)) {
                        break;
                    }
                    if (this.S > i && !((LinkedHashMap) this.W).isEmpty()) {
                        Map.Entry entry = (Map.Entry) ((LinkedHashMap) this.W).entrySet().iterator().next();
                        Object key = entry.getKey();
                        entry.getValue();
                        ((LinkedHashMap) this.W).remove(key);
                        this.S--;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public synchronized String toString() {
        String str;
        switch (this.R) {
            case 1:
                synchronized (this) {
                    try {
                        int i = this.U;
                        int i2 = this.V + i;
                        int i3 = i2 != 0 ? (i * 100) / i2 : 0;
                        Locale locale = Locale.US;
                        str = "LruCache[maxSize=" + this.T + ",hits=" + this.U + ",misses=" + this.V + ",hitRate=" + i3 + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public ei(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.T = i;
        this.W = new LinkedHashMap(0, 0.75f, true);
    }

    public ei(int i, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.S = i2;
        this.T = i3;
        this.U = i4;
        this.V = i5;
        this.W = bArr;
    }

    public ei(yh yhVar) {
        jx2 jx2Var = yhVar.T;
        this.W = jx2Var;
        jx2Var.G(12);
        this.T = jx2Var.y() & 255;
        this.S = jx2Var.y();
    }
}
