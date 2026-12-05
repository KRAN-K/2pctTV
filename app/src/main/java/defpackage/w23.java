package defpackage;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w23 extends v54 implements rf1 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ int T;
    public final /* synthetic */ PlayerActivity U;
    public final /* synthetic */ ArrayList V;
    public final /* synthetic */ int W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w23(int i, PlayerActivity playerActivity, ArrayList arrayList, int i2, String str, String str2, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = i;
        this.U = playerActivity;
        this.V = arrayList;
        this.W = i2;
        this.X = str;
        this.Y = str2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        w23 w23Var = new w23(this.T, this.U, this.V, this.W, this.X, this.Y, qj0Var);
        w23Var.S = obj;
        return w23Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((w23) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00e4  */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object next;
        Object objA;
        n13 n13Var;
        Object objA2;
        qw2 qw2Var;
        tk0 tk0Var = tk0.R;
        int i = this.R;
        if (i == 0) {
            o56.d(obj);
            int i2 = this.T;
            PlayerActivity playerActivity = this.U;
            int iMin = Math.min(i2, playerActivity.u8);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = this.V;
            int size = arrayList2.size();
            int i3 = 0;
            while (true) {
                next = null;
                if (i3 >= size) {
                    break;
                }
                int i4 = i3 + 1;
                n13 n13Var2 = (n13) arrayList2.get(i3);
                try {
                    mi3 mi3Var = x34.a;
                    String str = n13Var2.a;
                    xv1.f(str, "text");
                    objA = as3.o(as3.k(mi3.c(x34.b, str), p93.t0));
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    objA = j21.R;
                }
                try {
                    n13Var = n13Var2;
                    try {
                        objA2 = nj.h(playerActivity.N7, (List) objA, iMin, AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH, true, null, iMin, 48);
                    } catch (Throwable th2) {
                        th = th2;
                        objA2 = o56.a(th);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    n13Var = n13Var2;
                }
                if (objA2 instanceof dm3) {
                    objA2 = null;
                }
                lj ljVar = (lj) objA2;
                n13Var.a.getClass();
                if (ljVar != null) {
                    String str2 = "delta=" + ljVar.a + "ms peakZ=" + String.format("%.2f", Arrays.copyOf(new Object[]{new Double(ljVar.b)}, 1));
                }
                if (ljVar == null) {
                    qw2Var = null;
                } else {
                    if (ljVar.b < playerActivity.v8 || Math.abs(ljVar.a) > playerActivity.x8) {
                        ljVar = null;
                    }
                    if (ljVar != null) {
                        qw2Var = new qw2(n13Var, ljVar);
                    } else {
                        qw2Var = null;
                    }
                }
                if (qw2Var != null) {
                    arrayList.add(qw2Var);
                }
                i3 = i4;
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    double d = ((lj) ((qw2) next).S).b;
                    do {
                        Object next2 = it.next();
                        double d2 = ((lj) ((qw2) next2).S).b;
                        if (Double.compare(d, d2) < 0) {
                            next = next2;
                            d = d2;
                        }
                    } while (it.hasNext());
                }
            }
            yr0 yr0Var = jw0.a;
            vj1 vj1Var = r72.a;
            n3 n3Var = new n3((qw2) next, arrayList2, playerActivity, this.W, this.X, this.Y, (qj0) null);
            this.R = 1;
            if (l46.g(vj1Var, n3Var, this) == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        return pu4.a;
    }
}
