package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vn5 extends gq5 {
    public final /* synthetic */ int h = 0;
    public final View i;
    public final Object j;

    public vn5(sm5 sm5Var, sb6 sb6Var, int i, View view, Activity activity) {
        super(sm5Var, "uJ6tafbdnitpIiJcEDt3zh4lzBZEYeFsW45S60suhbKyZNy2K2MuNEbuksualim4", "Cv/m6MvBjdOit7tT7cC+xPCpFEqovwYj4XIOcXUxCMs=", sb6Var, i, 62);
        this.i = view;
        this.j = activity;
    }

    @Override // defpackage.gq5
    public final void a() {
        switch (this.h) {
            case 0:
                if (this.i == null) {
                    return;
                }
                Boolean bool = (Boolean) pr5.d.c.a(at5.i);
                boolean zBooleanValue = bool.booleanValue();
                Object[] objArr = (Object[]) this.e.invoke(null, this.i, (Activity) this.j, bool);
                synchronized (this.d) {
                    try {
                        sb6 sb6Var = this.d;
                        long jLongValue = ((Long) objArr[0]).longValue();
                        if (sb6Var.T) {
                            sb6Var.h();
                            sb6Var.T = false;
                        }
                        uc5.H((uc5) sb6Var.S, jLongValue);
                        sb6 sb6Var2 = this.d;
                        long jLongValue2 = ((Long) objArr[1]).longValue();
                        if (sb6Var2.T) {
                            sb6Var2.h();
                            sb6Var2.T = false;
                        }
                        uc5.I((uc5) sb6Var2.S, jLongValue2);
                        if (zBooleanValue) {
                            sb6 sb6Var3 = this.d;
                            String str = (String) objArr[2];
                            if (sb6Var3.T) {
                                sb6Var3.h();
                                sb6Var3.T = false;
                            }
                            uc5.J((uc5) sb6Var3.S, str);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                Map map = (Map) this.j;
                long jLongValue3 = map.containsKey(1) ? ((Long) map.get(1)).longValue() : Long.MIN_VALUE;
                Map map2 = (Map) this.j;
                long[] jArr = (long[]) this.e.invoke(null, new long[]{jLongValue3, map2.containsKey(2) ? ((Long) map2.get(2)).longValue() : Long.MIN_VALUE}, this.a.a, this.i);
                long j = jArr[0];
                ((Map) this.j).put(1, Long.valueOf(jArr[1]));
                long j2 = jArr[2];
                ((Map) this.j).put(2, Long.valueOf(jArr[3]));
                synchronized (this.d) {
                    sb6 sb6Var4 = this.d;
                    if (sb6Var4.T) {
                        sb6Var4.h();
                        sb6Var4.T = false;
                    }
                    uc5.O((uc5) sb6Var4.S, j);
                    sb6 sb6Var5 = this.d;
                    if (sb6Var5.T) {
                        sb6Var5.h();
                        sb6Var5.T = false;
                    }
                    uc5.P((uc5) sb6Var5.S, j2);
                    break;
                }
                return;
        }
    }

    public vn5(sm5 sm5Var, sb6 sb6Var, int i, HashMap map, View view) {
        super(sm5Var, "RKC3mFMqGi7xOgQ7s39JMoZe9bnzGCFipcdUUf0vlgHDkBg7SvMkVmBGpwLs06ia", "8Xr1ilYJHo+oWZQAYAG91DIHBuqEmXK8yHtxL6KkyfU=", sb6Var, i, 85);
        this.j = map;
        this.i = view;
    }
}
