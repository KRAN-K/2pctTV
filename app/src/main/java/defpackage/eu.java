package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class eu implements dl3 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ eu(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.dl3
    public final boolean a(Object obj, lv2 lv2Var) {
        switch (this.a) {
            case 0:
                return ((dl3) this.b).a(obj, lv2Var);
            case 1:
                return "android.resource".equals(((Uri) obj).getScheme());
            default:
                ((lx0) this.b).getClass();
                return true;
        }
    }

    @Override // defpackage.dl3
    public final al3 b(Object obj, int i, int i2, lv2 lv2Var) {
        boolean z;
        tg3 tg3Var;
        r51 r51Var;
        switch (this.a) {
            case 0:
                al3 al3VarB = ((dl3) this.b).b(obj, i, i2, lv2Var);
                Resources resources = (Resources) this.c;
                if (al3VarB == null) {
                    return null;
                }
                return new ku(resources, al3VarB);
            case 1:
                al3 al3VarC = ((lh1) this.b).c((Uri) obj);
                if (al3VarC == null) {
                    return null;
                }
                return a85.c((ju) this.c, (Drawable) ((eh1) al3VarC).get(), i, i2);
            default:
                InputStream inputStream = (InputStream) obj;
                if (inputStream instanceof tg3) {
                    tg3Var = (tg3) inputStream;
                    z = false;
                } else {
                    z = true;
                    tg3Var = new tg3(inputStream, (b96) this.c);
                }
                ArrayDeque arrayDeque = r51.T;
                synchronized (arrayDeque) {
                    r51Var = (r51) arrayDeque.poll();
                    break;
                }
                if (r51Var == null) {
                    r51Var = new r51();
                }
                r51 r51Var2 = r51Var;
                r51Var2.R = tg3Var;
                r82 r82Var = new r82(r51Var2);
                sp5 sp5Var = new sp5(tg3Var, r51Var2);
                try {
                    lx0 lx0Var = (lx0) this.b;
                    ku kuVarA = lx0Var.a(new ah2((InputStream) r82Var, lx0Var.d, lx0Var.c), i, i2, lv2Var, sp5Var);
                    r51Var2.S = null;
                    r51Var2.R = null;
                    synchronized (arrayDeque) {
                        arrayDeque.offer(r51Var2);
                        break;
                    }
                    return kuVarA;
                } finally {
                    r51Var2.S = null;
                    r51Var2.R = null;
                    ArrayDeque arrayDeque2 = r51.T;
                    synchronized (arrayDeque2) {
                        arrayDeque2.offer(r51Var2);
                        if (z) {
                            tg3Var.d();
                        }
                    }
                }
        }
    }

    public eu(Resources resources, dl3 dl3Var) {
        this.a = 0;
        this.c = resources;
        this.b = dl3Var;
    }
}
