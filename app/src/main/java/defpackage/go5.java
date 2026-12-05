package defpackage;

import android.provider.Settings;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class go5 extends gq5 {
    public static volatile Long i;
    public static volatile Long k;
    public static volatile String m;
    public static volatile Long o;
    public final /* synthetic */ int h;
    public static final Object j = new Object();
    public static final Object l = new Object();
    public static final Object n = new Object();
    public static final Object p = new Object();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ go5(sm5 sm5Var, String str, String str2, sb6 sb6Var, int i2, int i3, int i4) {
        super(sm5Var, str, str2, sb6Var, i2, i3);
        this.h = i4;
    }

    private final void c() {
        sb6 sb6Var = this.d;
        if (sb6Var.T) {
            sb6Var.h();
            sb6Var.T = false;
        }
        uc5.i0((uc5) sb6Var.S, -1L);
        sb6 sb6Var2 = this.d;
        if (sb6Var2.T) {
            sb6Var2.h();
            sb6Var2.T = false;
        }
        uc5.j0((uc5) sb6Var2.S, -1L);
        int[] iArr = (int[]) this.e.invoke(null, this.a.a);
        synchronized (this.d) {
            try {
                sb6 sb6Var3 = this.d;
                long j2 = iArr[0];
                if (sb6Var3.T) {
                    sb6Var3.h();
                    sb6Var3.T = false;
                }
                uc5.i0((uc5) sb6Var3.S, j2);
                sb6 sb6Var4 = this.d;
                long j3 = iArr[1];
                if (sb6Var4.T) {
                    sb6Var4.h();
                    sb6Var4.T = false;
                }
                uc5.j0((uc5) sb6Var4.S, j3);
                int i2 = iArr[2];
                if (i2 != Integer.MIN_VALUE) {
                    sb6 sb6Var5 = this.d;
                    long j4 = i2;
                    if (sb6Var5.T) {
                        sb6Var5.h();
                        sb6Var5.T = false;
                    }
                    uc5.E((uc5) sb6Var5.S, j4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void d() {
        if (k == null) {
            synchronized (l) {
                try {
                    if (k == null) {
                        k = (Long) this.e.invoke(null, null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (this.d) {
            sb6 sb6Var = this.d;
            long jLongValue = k.longValue();
            if (sb6Var.T) {
                sb6Var.h();
                sb6Var.T = false;
            }
            uc5.r0((uc5) sb6Var.S, jLongValue);
        }
    }

    private final void e() {
        sb6 sb6Var = this.d;
        if (sb6Var.T) {
            sb6Var.h();
            sb6Var.T = false;
        }
        uc5.f0((uc5) sb6Var.S, "E");
        if (m == null) {
            synchronized (n) {
                try {
                    if (m == null) {
                        m = (String) this.e.invoke(null, null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (this.d) {
            sb6 sb6Var2 = this.d;
            String str = m;
            if (sb6Var2.T) {
                sb6Var2.h();
                sb6Var2.T = false;
            }
            uc5.f0((uc5) sb6Var2.S, str);
        }
    }

    private final void f() {
        Boolean bool = (Boolean) pr5.d.c.a(at5.m);
        bool.getClass();
        String str = (String) this.e.invoke(null, this.a.a, bool);
        hl5 hl5Var = new hl5();
        hl5Var.b = -1L;
        hl5Var.c = -1L;
        HashMap mapI = di5.i(str);
        if (mapI != null) {
            hl5Var.b = ((Long) mapI.get(0)).longValue();
            hl5Var.c = ((Long) mapI.get(1)).longValue();
        }
        synchronized (this.d) {
            sb6 sb6Var = this.d;
            long j2 = hl5Var.b;
            if (sb6Var.T) {
                sb6Var.h();
                sb6Var.T = false;
            }
            uc5.h0((uc5) sb6Var.S, j2);
            sb6 sb6Var2 = this.d;
            long j3 = hl5Var.c;
            if (sb6Var2.T) {
                sb6Var2.h();
                sb6Var2.T = false;
            }
            uc5.F((uc5) sb6Var2.S, j3);
        }
    }

    private final void g() {
        synchronized (this.d) {
            String str = (String) this.e.invoke(null, null);
            hm5 hm5Var = new hm5();
            HashMap mapI = di5.i(str);
            if (mapI != null) {
                hm5Var.b = (Long) mapI.get(0);
                hm5Var.c = (Long) mapI.get(1);
            }
            sb6 sb6Var = this.d;
            long jLongValue = hm5Var.b.longValue();
            if (sb6Var.T) {
                sb6Var.h();
                sb6Var.T = false;
            }
            uc5.x((uc5) sb6Var.S, jLongValue);
            sb6 sb6Var2 = this.d;
            long jLongValue2 = hm5Var.c.longValue();
            if (sb6Var2.T) {
                sb6Var2.h();
                sb6Var2.T = false;
            }
            uc5.y((uc5) sb6Var2.S, jLongValue2);
        }
    }

    private final void h() {
        if (o == null) {
            synchronized (p) {
                try {
                    if (o == null) {
                        o = (Long) this.e.invoke(null, null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (this.d) {
            sb6 sb6Var = this.d;
            long jLongValue = o.longValue();
            if (sb6Var.T) {
                sb6Var.h();
                sb6Var.T = false;
            }
            uc5.x0((uc5) sb6Var.S, jLongValue);
        }
    }

    @Override // defpackage.gq5
    public final void a() throws InvocationTargetException {
        switch (this.h) {
            case 0:
                if (i == null) {
                    synchronized (j) {
                        try {
                            if (i == null) {
                                i = (Long) this.e.invoke(null, null);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                synchronized (this.d) {
                    sb6 sb6Var = this.d;
                    long jLongValue = i.longValue();
                    if (sb6Var.T) {
                        sb6Var.h();
                        sb6Var.T = false;
                    }
                    uc5.t((uc5) sb6Var.S, jLongValue);
                    break;
                }
                return;
            case 1:
                d();
                return;
            case 2:
                e();
                return;
            case 3:
                h();
                return;
            case 4:
                String str = (String) this.e.invoke(null, null);
                synchronized (this.d) {
                    sb6 sb6Var2 = this.d;
                    if (sb6Var2.T) {
                        sb6Var2.h();
                        sb6Var2.T = false;
                    }
                    uc5.Q((uc5) sb6Var2.S, str);
                    break;
                }
                return;
            case 5:
                sb6 sb6Var3 = this.d;
                if (sb6Var3.T) {
                    sb6Var3.h();
                    sb6Var3.T = false;
                }
                uc5.X((uc5) sb6Var3.S, 3);
                try {
                    int i2 = 1;
                    if (true == ((Boolean) this.e.invoke(null, this.a.a)).booleanValue()) {
                        i2 = 2;
                    }
                    if (sb6Var3.T) {
                        sb6Var3.h();
                        sb6Var3.T = false;
                    }
                    uc5.X((uc5) sb6Var3.S, i2);
                    return;
                } catch (InvocationTargetException e) {
                    if (!(e.getTargetException() instanceof Settings.SettingNotFoundException)) {
                        throw e;
                    }
                    return;
                }
            case 6:
                c();
                return;
            case 7:
                boolean zBooleanValue = ((Boolean) this.e.invoke(null, this.a.a)).booleanValue();
                sb6 sb6Var4 = this.d;
                int i3 = true == zBooleanValue ? 2 : 1;
                if (sb6Var4.T) {
                    sb6Var4.h();
                    sb6Var4.T = false;
                }
                uc5.a0((uc5) sb6Var4.S, i3);
                return;
            case 8:
                sb6 sb6Var5 = this.d;
                if (sb6Var5.T) {
                    sb6Var5.h();
                    sb6Var5.T = false;
                }
                uc5.l0((uc5) sb6Var5.S, -1L);
                long jLongValue2 = ((Long) this.e.invoke(null, this.a.a)).longValue();
                if (sb6Var5.T) {
                    sb6Var5.h();
                    sb6Var5.T = false;
                }
                uc5.l0((uc5) sb6Var5.S, jLongValue2);
                return;
            case 9:
                f();
                return;
            case 10:
                sb6 sb6Var6 = this.d;
                try {
                    int i4 = 1;
                    if (true == ((Boolean) this.e.invoke(null, this.a.a)).booleanValue()) {
                        i4 = 2;
                    }
                    if (sb6Var6.T) {
                        sb6Var6.h();
                        sb6Var6.T = false;
                    }
                    uc5.Z((uc5) sb6Var6.S, i4);
                    return;
                } catch (InvocationTargetException unused) {
                    if (sb6Var6.T) {
                        sb6Var6.h();
                        sb6Var6.T = false;
                    }
                    uc5.Z((uc5) sb6Var6.S, 3);
                    return;
                }
            case 11:
                g();
                return;
            default:
                this.d.j(3);
                boolean zBooleanValue2 = ((Boolean) this.e.invoke(null, this.a.a)).booleanValue();
                synchronized (this.d) {
                    try {
                        if (zBooleanValue2) {
                            this.d.j(2);
                        } else {
                            this.d.j(1);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go5(sm5 sm5Var, sb6 sb6Var, int i2, int i3) {
        super(sm5Var, "XFxH1z0dBuMDP7aWA+P/3WKwW9qr8sC2ASjEfciaKHfSLryjCNl4cmJgfsh2Tylb", "r0MNv9zqwvoUwASL1pBJjOA1OkDa8Kcs5NaA6VOkJEI=", sb6Var, i2, 44);
        this.h = i3;
        switch (i3) {
            case 1:
                super(sm5Var, "N0mA2OgFUnHXhnZTWHrO10/LZw/fChWm76LMkbZzvR9G3lxQkMoE65IWMn9zBWSu", "uxIInGM9FQ+1gujg5A7z9IJxIqStl6tvqqzSbuEi494=", sb6Var, i2, 22);
                break;
            case 2:
                super(sm5Var, "Cv0JAL9ptzpRvgIi9AFTFGn0l5MhpPgpRN4VfZybymKMuiqBn9AG0bgJaX/QotAk", "/xONYRXeBwNZknPQ1yARx5KZSPQPbfL2mKAb1nbkf2s=", sb6Var, i2, 1);
                break;
            case 3:
            case 7:
            case 10:
            default:
                break;
            case 4:
                super(sm5Var, "w1mRpvC09hSNbQ10UvFXagm2P4TWR/T2KztJ+buPFQZnRnjxpdFVScAm9trUP6jM", "1tXSieficgPhud4YihA+CzunTIb+yA05iyb1BkAzMoc=", sb6Var, i2, 89);
                break;
            case 5:
                super(sm5Var, "6vt+8E5GP5AwoxquDM0Y7lVJzS23/VCjNo5D8xB8rgAaaF6IhToGZhlIAUkgigHl", "jx9F7EAIAhvEI8G+/hWsHBitt0z+K8moFRn7/w45eYc=", sb6Var, i2, 49);
                break;
            case 6:
                super(sm5Var, "C6OPKdOx6rUdfDdOmaUimt8yM1FrOv7bKCITdJ0Uo74WwXDfvXouJ4oz4kHBjTSk", "dTWRHHPyYq/fNXOTAS/wjayGzv2SlrSwyDcB+vX+h5Q=", sb6Var, i2, 5);
                break;
            case 8:
                super(sm5Var, "Ls+ZUCEdSGy+47NpfWc5WNy2WCTB2lhysvWY8PCvkdyqiw8HkO3XVSxwPIsY4tvv", "1yJaDnXEM3em29nHb3kYjIOvpW6Mkce5Fji3syGd7T0=", sb6Var, i2, 12);
                break;
            case 9:
                super(sm5Var, "vkfQoQl1Rxr7/uvSSRcOrQI31A6S/KAPW33nf5P0hYbuVy6BLjHzjUB4OEnneXoS", "SfaCE2ReDSQ3+KDKcvA6SSrX7nuWYsM/FN3ZFmlH0dA=", sb6Var, i2, 3);
                break;
            case 11:
                super(sm5Var, "sdX902x/AS9226TxUXaqji9wP1uHqRQA8nkg2YMN1TcruTTaw008l9z5V3jZGjLO", "z3i9M2k4RJ/f7GArNBcGbUcpUFpuRmLev6S20UO7Vqs=", sb6Var, i2, 51);
                break;
            case 12:
                super(sm5Var, "6CWPidOWJZFxRWI8V7yi3OiMbOhIWZX/jTayTGRwqCM0W8dtKHQOPe60TuQicfhG", "gYPijpNio6OwLgbzbH6IuWSNtvp7bCV5UMbKZJCVNdg=", sb6Var, i2, 48);
                break;
        }
    }
}
