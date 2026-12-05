package defpackage;

import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m00 implements xz {
    public final /* synthetic */ int R;
    public final /* synthetic */ x00 S;

    public /* synthetic */ m00(x00 x00Var, int i) {
        this.R = i;
        this.S = x00Var;
    }

    @Override // defpackage.xz
    public Object D(wz wzVar) {
        switch (this.R) {
            case 0:
                x00 x00Var = this.S;
                try {
                    x00Var.T.execute(new g(x00Var, wzVar, 13));
                    return "isMeteringRepeatingAttached";
                } catch (RejectedExecutionException unused) {
                    wzVar.b(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
                    return "isMeteringRepeatingAttached";
                }
            default:
                x00 x00Var2 = this.S;
                try {
                    ArrayList arrayList = new ArrayList(x00Var2.R.a().b().c);
                    arrayList.add((q20) x00Var2.o0.f);
                    arrayList.add(new q00(x00Var2, wzVar));
                    x00Var2.S.a.w(x00Var2.Z.a, x00Var2.T, j56.a(arrayList));
                    return "configAndCloseTask";
                } catch (SecurityException | l10 e) {
                    x00Var2.t("Unable to open camera for configAndClose: " + e.getMessage());
                    wzVar.b(e);
                    return "configAndCloseTask";
                }
        }
    }
}
