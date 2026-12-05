package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bc3 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bc3(Context context, int i) {
        super(0);
        this.R = i;
        this.S = context;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        Context context = this.S;
        switch (i) {
            case 0:
                l46.c(ic3.b, null, new ac3(context, null, 0), 3);
                break;
            case 1:
                x64 x64Var = x64.a;
                xv1.e(context, "$appCtx");
                x64.b(context);
                break;
            case 2:
                x64 x64Var2 = x64.a;
                xv1.e(context, "$appCtx");
                x64.b(context);
                break;
            default:
                x64 x64Var3 = x64.a;
                xv1.e(context, "$appCtx");
                x64.b(context);
                break;
        }
        return pu4Var;
    }
}
