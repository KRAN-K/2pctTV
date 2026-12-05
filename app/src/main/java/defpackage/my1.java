package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class my1 extends dg1 implements rf1 {
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ my1(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, obj, cls, str, str2, i2);
        this.R = i3;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                es3 es3Var = (es3) obj;
                int iIntValue = ((Number) obj2).intValue();
                xv1.f(es3Var, "p0");
                ny1 ny1Var = (ny1) this.receiver;
                ny1Var.getClass();
                boolean z = !es3Var.i(iIntValue) && es3Var.h(iIntValue).c();
                ny1Var.b = z;
                return Boolean.valueOf(z);
            case 1:
                Context context = (Context) obj;
                List list = (List) obj2;
                xv1.f(context, "p0");
                xv1.f(list, "p1");
                ((oo2) this.receiver).getClass();
                oo2.h(context, list);
                oo2.f();
                return pu4.a;
            default:
                Context context2 = (Context) obj;
                List list2 = (List) obj2;
                xv1.f(context2, "p0");
                xv1.f(list2, "p1");
                ((f91) this.receiver).getClass();
                f91.e(context2, list2);
                f91.c();
                return pu4.a;
        }
    }
}
