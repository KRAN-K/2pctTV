package defpackage;

import android.app.Notification;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class af implements Runnable {
    public final /* synthetic */ int R;
    public final int S;
    public final Object T;
    public final Object U;

    public /* synthetic */ af(Object obj, int i, Object obj2, int i2) {
        this.R = i2;
        this.U = obj;
        this.S = i;
        this.T = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        wz wzVar;
        ArrayList arrayList2;
        switch (this.R) {
            case 0:
                ((TextView) this.T).setTypeface((Typeface) this.U, this.S);
                return;
            case 1:
                ((BottomSheetBehavior) this.U).N((View) this.T, this.S, false);
                return;
            case 2:
                c42 c42Var = (c42) this.U;
                int i = this.S;
                s42 s42Var = (s42) this.T;
                boolean z = c42Var.T;
                AtomicInteger atomicInteger = c42Var.U;
                ArrayList arrayList3 = c42Var.S;
                if (c42Var.isDone() || arrayList3 == null) {
                    n26.f("Future was done before all dependencies completed", z);
                    return;
                }
                try {
                    n26.f("Tried to set value from future which is not done", s42Var.isDone());
                    arrayList3.set(i, di5.b(s42Var));
                    int iDecrementAndGet = atomicInteger.decrementAndGet();
                    n26.f("Less than 0 remaining futures", iDecrementAndGet >= 0);
                    if (iDecrementAndGet == 0) {
                        if (arrayList != null) {
                            wzVar = c42Var.W;
                            arrayList2 = new ArrayList(arrayList);
                            wzVar.a(arrayList2);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (CancellationException unused) {
                    if (z) {
                        c42Var.cancel(false);
                    }
                    int iDecrementAndGet2 = atomicInteger.decrementAndGet();
                    n26.f("Less than 0 remaining futures", iDecrementAndGet2 >= 0);
                    if (iDecrementAndGet2 == 0) {
                        if (arrayList != null) {
                            wzVar = c42Var.W;
                            arrayList2 = new ArrayList(arrayList);
                        }
                        return;
                    }
                    return;
                } catch (ExecutionException e) {
                    if (z) {
                        c42Var.W.b(e.getCause());
                    }
                    int iDecrementAndGet3 = atomicInteger.decrementAndGet();
                    n26.f("Less than 0 remaining futures", iDecrementAndGet3 >= 0);
                    if (iDecrementAndGet3 == 0) {
                        if (arrayList != null) {
                            wzVar = c42Var.W;
                            arrayList2 = new ArrayList(arrayList);
                        }
                        return;
                    }
                    return;
                } catch (Error e2) {
                    c42Var.W.b(e2);
                    int iDecrementAndGet4 = atomicInteger.decrementAndGet();
                    n26.f("Less than 0 remaining futures", iDecrementAndGet4 >= 0);
                    if (iDecrementAndGet4 == 0) {
                        if (arrayList != null) {
                            wzVar = c42Var.W;
                            arrayList2 = new ArrayList(arrayList);
                        }
                        return;
                    }
                    return;
                } catch (RuntimeException e3) {
                    if (z) {
                        c42Var.W.b(e3);
                    }
                    int iDecrementAndGet5 = atomicInteger.decrementAndGet();
                    n26.f("Less than 0 remaining futures", iDecrementAndGet5 >= 0);
                    if (iDecrementAndGet5 == 0) {
                        if (arrayList != null) {
                            wzVar = c42Var.W;
                            arrayList2 = new ArrayList(arrayList);
                        }
                        return;
                    }
                    return;
                } finally {
                    int iDecrementAndGet6 = atomicInteger.decrementAndGet();
                    n26.f("Less than 0 remaining futures", iDecrementAndGet6 >= 0);
                    if (iDecrementAndGet6 == 0) {
                        arrayList = c42Var.S;
                        if (arrayList != null) {
                            c42Var.W.a(new ArrayList(arrayList));
                        } else {
                            n26.f(null, c42Var.isDone());
                        }
                    }
                }
            case 3:
                ((h74) this.T).a((Intent) this.U, this.S);
                return;
            case 4:
                ((SystemForegroundService) this.U).V.notify(this.S, (Notification) this.T);
                return;
            case 5:
                zg5 zg5Var = (zg5) this.T;
                jf2 jf2Var = (jf2) this.U;
                int i2 = this.S;
                synchronized (zg5Var.i) {
                    zg5Var.C0(jf2Var, i2);
                    break;
                }
                return;
            default:
                gs5 gs5Var = (gs5) this.T;
                p46 p46Var = (p46) this.U;
                int i3 = this.S;
                n46 n46VarN = p46.n(p46Var);
                String str = gs5Var.d;
                n46VarN.c();
                p46.v((p46) n46VarN.S, str);
                n46VarN.c();
                p46.w((p46) n46VarN.S, str);
                Long l = gs5Var.e;
                if (l != null) {
                    int iLongValue = (int) l.longValue();
                    n46VarN.c();
                    p46.x((p46) n46VarN.S, iLongValue);
                }
                p46 p46Var2 = (p46) n46VarN.a();
                int i4 = gs5Var.h;
                int i5 = i4 - 1;
                ul ulVar = null;
                if (i4 == 0) {
                    throw null;
                }
                if (i5 == 0) {
                    ulVar = new ul(Integer.valueOf(i3 - 1), p46Var2, ra3.S);
                } else if (i5 == 1) {
                    ulVar = new ul(Integer.valueOf(i3 - 1), p46Var2, ra3.R);
                }
                gs5.i.a("analytics event: %s", ulVar);
                k26.h(ulVar);
                pk4 pk4Var = gs5Var.g;
                if (pk4Var != null) {
                    pk4Var.a(ulVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ af(Object obj, Object obj2, int i, int i2) {
        this.R = i2;
        this.T = obj;
        this.U = obj2;
        this.S = i;
    }

    public af(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        this.R = 1;
        this.U = bottomSheetBehavior;
        this.T = view;
        this.S = i;
    }
}
