package defpackage;

import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class wk5 {
    public final a72 a;
    public final String b;
    public j45 c;
    public final List d;

    public wk5(String str) {
        z50.b(str);
        this.b = str;
        this.a = new a72("MediaControlChannel", null);
        this.d = Collections.synchronizedList(new ArrayList());
    }

    public final void a(jf5 jf5Var) {
        this.d.add(jf5Var);
    }

    public final long b() {
        j45 j45Var = this.c;
        if (j45Var != null) {
            return ((AtomicLong) j45Var.T).getAndIncrement();
        }
        a72 a72Var = this.a;
        Log.e(a72Var.a, a72Var.d("Attempt to generate requestId without a sink", new Object[0]));
        return 0L;
    }

    public final void c(long j, String str) {
        j45 j45Var = this.c;
        if (j45Var == null) {
            a72 a72Var = this.a;
            Log.e(a72Var.a, a72Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        tb6 tb6Var = (tb6) j45Var.S;
        if (tb6Var == null) {
            throw new IllegalStateException("Device is not connected");
        }
        mi5 mi5Var = (mi5) tb6Var;
        String str2 = this.b;
        z50.b(str2);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("The message payload cannot be null or empty");
        }
        if (str.length() > 524288) {
            mi5.w.d("Message send failed. Message exceeds maximum size", new Object[0]);
            throw new IllegalArgumentException("Message exceeds maximum size524288");
        }
        cv cvVarA = h94.a();
        cvVarA.d = new vg5(mi5Var, str2, str, 1);
        cvVarA.b = 8405;
        mi5Var.doWrite(cvVarA.a()).d(new c90(j45Var, j, 7));
    }
}
