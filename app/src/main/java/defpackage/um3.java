package defpackage;

import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class um3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ bf1 S;

    public /* synthetic */ um3(bf1 bf1Var, int i) {
        this.R = i;
        this.S = bf1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.R) {
            case 0:
                bf1 bf1Var = this.S;
                if (bf1Var != null) {
                    bf1Var.invoke();
                }
                break;
            case 1:
                bf1 bf1Var2 = this.S;
                if (bf1Var2 != null) {
                    bf1Var2.invoke();
                }
                break;
            case 2:
                bf1 bf1Var3 = this.S;
                xv1.f(bf1Var3, "$onDone");
                bf1Var3.invoke();
                break;
            case 3:
                bf1 bf1Var4 = this.S;
                xv1.f(bf1Var4, "$onDone");
                bf1Var4.invoke();
                break;
            default:
                this.S.invoke();
                break;
        }
    }
}
