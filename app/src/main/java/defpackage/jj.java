package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jj {
    public final /* synthetic */ int a;
    public boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public Object i;
    public Object j;
    public Object k;

    public jj(PlayerActivity playerActivity, l7 l7Var, ui uiVar, kj kjVar) {
        this.a = 0;
        Context applicationContext = playerActivity.getApplicationContext();
        this.c = applicationContext;
        this.d = l7Var;
        this.k = uiVar;
        this.j = kjVar;
        int i = lw4.a;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, null);
        this.e = handler;
        int i2 = lw4.a;
        this.f = i2 >= 23 ? new hj(this) : null;
        this.g = i2 >= 21 ? new td(this, 1) : null;
        fj fjVar = fj.c;
        String str = lw4.c;
        Uri uriFor = ("Amazon".equals(str) || "Xiaomi".equals(str)) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.h = uriFor != null ? new ij(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    public static void a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public Object b(ky1 ky1Var, Class cls) {
        return p26.d(cls).cast(ky1Var == null ? null : c(new oz1(ky1Var), gt4.get(cls)));
    }

    public Object c(jz1 jz1Var, gt4 gt4Var) {
        boolean z = jz1Var.S;
        boolean z2 = true;
        jz1Var.S = true;
        try {
            try {
                try {
                    try {
                        jz1Var.b0();
                        z2 = false;
                        Object obj = f(gt4Var).read(jz1Var);
                        jz1Var.S = z;
                        return obj;
                    } catch (EOFException e) {
                        if (!z2) {
                            throw new ry1(e);
                        }
                        jz1Var.S = z;
                        return null;
                    }
                } catch (IllegalStateException e2) {
                    throw new ry1(e2);
                }
            } catch (IOException e3) {
                throw new ry1(e3);
            } catch (AssertionError e4) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e4.getMessage(), e4);
            }
        } catch (Throwable th) {
            jz1Var.S = z;
            throw th;
        }
    }

    public Object d(Class cls, String str) {
        return p26.d(cls).cast(e(str, gt4.get(cls)));
    }

    public Object e(String str, gt4 gt4Var) {
        if (str == null) {
            return null;
        }
        jz1 jz1Var = new jz1(new StringReader(str));
        jz1Var.S = false;
        Object objC = c(jz1Var, gt4Var);
        if (objC != null) {
            try {
                if (jz1Var.b0() != kz1.a0) {
                    throw new ry1("JSON document was not fully consumed.");
                }
            } catch (u72 e) {
                throw new ry1(e);
            } catch (IOException e2) {
                throw new ry1(e2);
            }
        }
        return objC;
    }

    public ys4 f(gt4 gt4Var) {
        boolean z;
        ThreadLocal threadLocal = (ThreadLocal) this.c;
        Objects.requireNonNull(gt4Var, "type must not be null");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.d;
        ys4 ys4Var = (ys4) concurrentHashMap.get(gt4Var);
        if (ys4Var != null) {
            return ys4Var;
        }
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z = true;
        } else {
            ys4 ys4Var2 = (ys4) map.get(gt4Var);
            if (ys4Var2 != null) {
                return ys4Var2;
            }
            z = false;
        }
        try {
            bj1 bj1Var = new bj1();
            ys4 ys4VarA = null;
            bj1Var.a = null;
            map.put(gt4Var, bj1Var);
            Iterator it = ((List) this.g).iterator();
            while (it.hasNext()) {
                ys4VarA = ((zs4) it.next()).a(this, gt4Var);
                if (ys4VarA != null) {
                    if (bj1Var.a != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    bj1Var.a = ys4VarA;
                    map.put(gt4Var, ys4VarA);
                    break;
                }
            }
            if (z) {
                threadLocal.remove();
            }
            if (ys4VarA != null) {
                if (z) {
                    concurrentHashMap.putAll(map);
                }
                return ys4VarA;
            }
            throw new IllegalArgumentException("GSON (2.10.1) cannot handle " + gt4Var);
        } catch (Throwable th) {
            if (z) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    public ys4 g(zs4 zs4Var, gt4 gt4Var) {
        List<zs4> list = (List) this.g;
        if (!list.contains(zs4Var)) {
            zs4Var = (hc0) this.f;
        }
        boolean z = false;
        for (zs4 zs4Var2 : list) {
            if (z) {
                ys4 ys4VarA = zs4Var2.a(this, gt4Var);
                if (ys4VarA != null) {
                    return ys4VarA;
                }
            } else if (zs4Var2 == zs4Var) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + gt4Var);
    }

    public void h(fj fjVar) {
        if (!this.b || fjVar.equals((fj) this.i)) {
            return;
        }
        this.i = fjVar;
        np0 np0Var = (np0) ((l7) this.d).S;
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = np0Var.i0;
        if (looper != looperMyLooper) {
            throw new IllegalStateException(cd2.B("Current looper (", looperMyLooper != null ? looperMyLooper.getThread().getName() : "null", ") is not the playback looper (", looper == null ? "null" : looper.getThread().getName(), ")"));
        }
        if (fjVar.equals(np0Var.x)) {
            return;
        }
        np0Var.x = fjVar;
        fk fkVar = np0Var.s;
        if (fkVar != null) {
            fkVar.u();
        }
    }

    public void i(AudioDeviceInfo audioDeviceInfo) {
        kj kjVar = (kj) this.j;
        if (lw4.a(audioDeviceInfo, kjVar == null ? null : kjVar.a)) {
            return;
        }
        kj kjVar2 = audioDeviceInfo != null ? new kj(audioDeviceInfo) : null;
        this.j = kjVar2;
        h(fj.b((Context) this.c, (ui) this.k, kjVar2));
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "{serializeNulls:false,factories:" + ((List) this.g) + ",instanceCreators:" + ((ea) this.e) + "}";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public jj() {
        this.a = 1;
        x51 x51Var = x51.T;
        Map map = Collections.EMPTY_MAP;
        List list = Collections.EMPTY_LIST;
        this(x51Var, s91.R, map, true, true, 1, list, list, list, xe4.R, xe4.S, list);
    }

    public jj(x51 x51Var, l91 l91Var, Map map, boolean z, boolean z2, int i, List list, List list2, List list3, te4 te4Var, ue4 ue4Var, List list4) {
        ws2 ws2Var;
        aj1 aj1Var;
        ws2 ws2Var2;
        this.a = 1;
        this.c = new ThreadLocal();
        this.d = new ConcurrentHashMap();
        this.h = map;
        ea eaVar = new ea(map, z2, list4);
        this.e = eaVar;
        this.b = z;
        this.i = list;
        this.j = list2;
        this.k = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(et4.A);
        if (te4Var == xe4.R) {
            ws2Var = et2.c;
        } else {
            ws2Var = new ws2(te4Var, 1);
        }
        arrayList.add(ws2Var);
        arrayList.add(x51Var);
        arrayList.addAll(list3);
        arrayList.add(et4.p);
        arrayList.add(et4.g);
        arrayList.add(et4.d);
        arrayList.add(et4.e);
        arrayList.add(et4.f);
        if (i == 1) {
            aj1Var = et4.k;
        } else {
            aj1Var = new aj1(2);
        }
        arrayList.add(new bt4(Long.TYPE, Long.class, aj1Var));
        arrayList.add(new bt4(Double.TYPE, Double.class, new aj1(0)));
        arrayList.add(new bt4(Float.TYPE, Float.class, new aj1(1)));
        if (ue4Var == xe4.S) {
            ws2Var2 = mn0.d;
        } else {
            ws2Var2 = new ws2(new mn0(ue4Var), 0);
        }
        arrayList.add(ws2Var2);
        arrayList.add(et4.h);
        arrayList.add(et4.i);
        arrayList.add(new at4(AtomicLong.class, new bz3(aj1Var, 1).nullSafe(), 0));
        int i2 = 0;
        arrayList.add(new at4(AtomicLongArray.class, new bz3(aj1Var, 2).nullSafe(), i2));
        arrayList.add(et4.j);
        arrayList.add(et4.l);
        arrayList.add(et4.q);
        arrayList.add(et4.r);
        arrayList.add(new at4(BigDecimal.class, et4.m, i2));
        arrayList.add(new at4(BigInteger.class, et4.n, i2));
        arrayList.add(new at4(w12.class, et4.o, i2));
        arrayList.add(et4.s);
        arrayList.add(et4.t);
        arrayList.add(et4.v);
        arrayList.add(et4.w);
        arrayList.add(et4.y);
        arrayList.add(et4.u);
        arrayList.add(et4.b);
        arrayList.add(mn0.c);
        arrayList.add(et4.x);
        if (dz3.a) {
            arrayList.add(dz3.e);
            arrayList.add(dz3.d);
            arrayList.add(dz3.f);
        }
        arrayList.add(xg.d);
        arrayList.add(et4.a);
        arrayList.add(new hc0(eaVar, 0));
        arrayList.add(new hc0(eaVar, 2));
        hc0 hc0Var = new hc0(eaVar, 1);
        this.f = hc0Var;
        arrayList.add(hc0Var);
        arrayList.add(et4.B);
        arrayList.add(new ki3(eaVar, l91Var, x51Var, hc0Var, list4));
        this.g = Collections.unmodifiableList(arrayList);
    }
}
