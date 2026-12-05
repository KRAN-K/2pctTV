package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ly implements qm0 {
    public final /* synthetic */ int R;
    public final Object S;

    public /* synthetic */ ly(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.qm0
    public final Class a() {
        switch (this.R) {
            case 0:
                return ByteBuffer.class;
            default:
                return this.S.getClass();
        }
    }

    @Override // defpackage.qm0
    public final void c() {
        int i = this.R;
    }

    @Override // defpackage.qm0
    public final void cancel() {
        int i = this.R;
    }

    @Override // defpackage.qm0
    public final void d(sa3 sa3Var, pm0 pm0Var) {
        switch (this.R) {
            case 0:
                try {
                    pm0Var.g(qy.a((File) this.S));
                } catch (IOException e) {
                    Log.isLoggable("ByteBufferFileLoader", 3);
                    pm0Var.f(e);
                    return;
                }
                break;
            default:
                pm0Var.g(this.S);
                break;
        }
    }

    @Override // defpackage.qm0
    public final int e() {
        switch (this.R) {
        }
        return 1;
    }

    private final void b() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }
}
