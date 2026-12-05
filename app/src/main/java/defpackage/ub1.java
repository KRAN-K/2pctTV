package defpackage;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ub1 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ qc0 d;
    public final /* synthetic */ int e;

    public /* synthetic */ ub1(String str, Context context, qc0 qc0Var, int i, int i2) {
        this.a = i2;
        this.b = str;
        this.c = context;
        this.d = qc0Var;
        this.e = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return wb1.a(this.b, this.c, this.d, this.e);
            default:
                try {
                    return wb1.a(this.b, this.c, this.d, this.e);
                } catch (Throwable unused) {
                    return new vb1(-3);
                }
        }
    }
}
