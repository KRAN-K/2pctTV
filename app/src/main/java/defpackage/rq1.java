package defpackage;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;
import android.view.KeyEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface rq1 extends IInterface {
    void A(boolean z);

    int B();

    void C(int i);

    void D();

    List E();

    void F();

    void G(long j);

    gx2 H();

    void I(int i);

    String J();

    void N(vf3 vf3Var, Bundle bundle);

    void Q(vf3 vf3Var);

    void a();

    void c(long j);

    void d(float f);

    nz2 e();

    void e0(nq1 nq1Var);

    void f();

    void g(int i);

    Bundle getExtras();

    String getTag();

    long h();

    int i();

    void j(String str, Bundle bundle);

    void k(Uri uri, Bundle bundle);

    boolean l();

    void l0(String str, Bundle bundle, xg2 xg2Var);

    PendingIntent m();

    int n();

    void next();

    void o(String str, Bundle bundle);

    void p(int i, int i2);

    void pause();

    void previous();

    CharSequence q();

    ed2 r();

    void r0(dc2 dc2Var);

    void s(String str, Bundle bundle);

    void stop();

    Bundle t();

    void t0(nq1 nq1Var);

    void u(String str, Bundle bundle);

    void v(String str, Bundle bundle);

    void v0(dc2 dc2Var, int i);

    void w(int i, int i2);

    void x();

    void x0(dc2 dc2Var);

    void y(Uri uri, Bundle bundle);

    boolean z(KeyEvent keyEvent);
}
