package defpackage;

import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ws2 implements zs4 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ ws2(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.zs4
    public final ys4 a(jj jjVar, gt4 gt4Var) {
        switch (this.R) {
            case 0:
                if (gt4Var.getRawType() == Number.class) {
                    return (mn0) this.S;
                }
                return null;
            case 1:
                if (gt4Var.getRawType() == Object.class) {
                    return new et2(jjVar, (xe4) this.S);
                }
                return null;
            default:
                Class<Object> rawType = gt4Var.getRawType();
                if (rawType == Calendar.class || rawType == GregorianCalendar.class) {
                    return (aj1) this.S;
                }
                return null;
        }
    }

    public String toString() {
        switch (this.R) {
            case 2:
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + ((aj1) this.S) + "]";
            default:
                return super.toString();
        }
    }
}
