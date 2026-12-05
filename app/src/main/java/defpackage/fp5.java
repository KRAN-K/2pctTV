package defpackage;

import android.view.View;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fp5 extends gq5 {
    public final /* synthetic */ int h = 0;
    public Object i;

    public /* synthetic */ fp5(sm5 sm5Var, String str, String str2, sb6 sb6Var, int i, int i2) {
        super(sm5Var, str, str2, sb6Var, i, i2);
    }

    @Override // defpackage.gq5
    public final void a() {
        switch (this.h) {
            case 0:
                sb6 sb6Var = this.d;
                if (sb6Var.T) {
                    sb6Var.h();
                    sb6Var.T = false;
                }
                uc5.v0((uc5) sb6Var.S, -1L);
                sb6 sb6Var2 = this.d;
                if (sb6Var2.T) {
                    sb6Var2.h();
                    sb6Var2.T = false;
                }
                uc5.w0((uc5) sb6Var2.S, -1L);
                if (((List) this.i) == null) {
                    this.i = (List) this.e.invoke(null, this.a.a);
                }
                List list = (List) this.i;
                if (list == null || list.size() != 2) {
                    return;
                }
                synchronized (this.d) {
                    sb6 sb6Var3 = this.d;
                    long jLongValue = ((Long) ((List) this.i).get(0)).longValue();
                    if (sb6Var3.T) {
                        sb6Var3.h();
                        sb6Var3.T = false;
                    }
                    uc5.v0((uc5) sb6Var3.S, jLongValue);
                    sb6 sb6Var4 = this.d;
                    long jLongValue2 = ((Long) ((List) this.i).get(1)).longValue();
                    if (sb6Var4.T) {
                        sb6Var4.h();
                        sb6Var4.T = false;
                    }
                    uc5.w0((uc5) sb6Var4.S, jLongValue2);
                    break;
                }
                return;
            case 1:
                StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) this.i;
                if (stackTraceElementArr != null) {
                    mk5 mk5Var = new mk5((String) this.e.invoke(null, stackTraceElementArr));
                    synchronized (this.d) {
                        try {
                            sb6 sb6Var5 = this.d;
                            long jLongValue3 = mk5Var.c.longValue();
                            if (sb6Var5.T) {
                                sb6Var5.h();
                                sb6Var5.T = false;
                            }
                            uc5.u((uc5) sb6Var5.S, jLongValue3);
                            if (((Boolean) mk5Var.d).booleanValue()) {
                                sb6 sb6Var6 = this.d;
                                int i = true != ((Boolean) mk5Var.e).booleanValue() ? 2 : 1;
                                if (sb6Var6.T) {
                                    sb6Var6.h();
                                    sb6Var6.T = false;
                                }
                                uc5.Y((uc5) sb6Var6.S, i);
                            } else {
                                sb6 sb6Var7 = this.d;
                                if (sb6Var7.T) {
                                    sb6Var7.h();
                                    sb6Var7.T = false;
                                }
                                uc5.Y((uc5) sb6Var7.S, 3);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return;
                }
                return;
            default:
                View view = (View) this.i;
                if (view != null) {
                    sr5 sr5Var = at5.u;
                    pr5 pr5Var = pr5.d;
                    Boolean bool = (Boolean) pr5Var.c.a(sr5Var);
                    Boolean bool2 = (Boolean) pr5Var.c.a(at5.w);
                    String str = (String) this.e.invoke(null, view, this.a.a.getResources().getDisplayMetrics(), bool, bool2);
                    bn5 bn5Var = new bn5();
                    HashMap mapI = di5.i(str);
                    if (mapI != null) {
                        bn5Var.b = (Long) mapI.get(0);
                        bn5Var.c = (Long) mapI.get(1);
                        bn5Var.d = (Long) mapI.get(2);
                        bn5Var.e = (Long) mapI.get(3);
                        bn5Var.f = (Long) mapI.get(4);
                    }
                    lb5 lb5VarM = dc5.m();
                    long jLongValue4 = bn5Var.b.longValue();
                    if (lb5VarM.T) {
                        lb5VarM.h();
                        lb5VarM.T = false;
                    }
                    dc5.o((dc5) lb5VarM.S, jLongValue4);
                    long jLongValue5 = bn5Var.c.longValue();
                    if (lb5VarM.T) {
                        lb5VarM.h();
                        lb5VarM.T = false;
                    }
                    dc5.p((dc5) lb5VarM.S, jLongValue5);
                    long jLongValue6 = bn5Var.d.longValue();
                    if (lb5VarM.T) {
                        lb5VarM.h();
                        lb5VarM.T = false;
                    }
                    dc5.q((dc5) lb5VarM.S, jLongValue6);
                    if (bool2.booleanValue()) {
                        long jLongValue7 = bn5Var.f.longValue();
                        if (lb5VarM.T) {
                            lb5VarM.h();
                            lb5VarM.T = false;
                        }
                        dc5.n((dc5) lb5VarM.S, jLongValue7);
                    }
                    if (bool.booleanValue()) {
                        long jLongValue8 = bn5Var.e.longValue();
                        if (lb5VarM.T) {
                            lb5VarM.h();
                            lb5VarM.T = false;
                        }
                        dc5.r((dc5) lb5VarM.S, jLongValue8);
                    }
                    sb6 sb6Var8 = this.d;
                    dc5 dc5Var = (dc5) lb5VarM.e();
                    if (sb6Var8.T) {
                        sb6Var8.h();
                        sb6Var8.T = false;
                    }
                    uc5.D((uc5) sb6Var8.S, dc5Var);
                    return;
                }
                return;
        }
    }

    public fp5(sm5 sm5Var, sb6 sb6Var, int i, View view) {
        super(sm5Var, "xcWDoPM3ZfO4P10VSUmZKRTMvsXPXnglJL31bwAJBgJGdSUy2IQG17s4MILOncV2", "9rXsTdb/WXYONX554dN5CJ2eqpcy9gFPMPi8uAjaHTA=", sb6Var, i, 57);
        this.i = view;
    }

    public fp5(sm5 sm5Var, sb6 sb6Var, int i, StackTraceElement[] stackTraceElementArr) {
        super(sm5Var, "d2tnKFzXPwiZyQGi+81r0jKuUmc/wF2bs8mf3rZLUgisIeswnimQDm/skPYjpEo4", "e/DvqiTz4SkFtBEBn/3V8Pr2h2slHO4xuLOBAItCJ4w=", sb6Var, i, 45);
        this.i = stackTraceElementArr;
    }
}
