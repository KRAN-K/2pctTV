package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ge1 implements ek1, wo3, o05 {
    public final ed1 R;
    public final n05 S;
    public f32 T = null;
    public sp5 U = null;

    public ge1(ed1 ed1Var, n05 n05Var) {
        this.R = ed1Var;
        this.S = n05Var;
    }

    @Override // defpackage.ek1
    public final ao2 a() {
        Application application;
        ed1 ed1Var = this.R;
        Context applicationContext = ed1Var.F().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        ao2 ao2Var = new ao2(0);
        LinkedHashMap linkedHashMap = ao2Var.a;
        if (application != null) {
            linkedHashMap.put(l05.V, application);
        }
        linkedHashMap.put(xj5.a, this);
        linkedHashMap.put(xj5.b, this);
        Bundle bundle = ed1Var.W;
        if (bundle != null) {
            linkedHashMap.put(xj5.c, bundle);
        }
        return ao2Var;
    }

    @Override // defpackage.o05
    public final n05 b() {
        f();
        return this.S;
    }

    @Override // defpackage.wo3
    public final t65 c() {
        f();
        return (t65) this.U.S;
    }

    public final void d(q22 q22Var) {
        this.T.d(q22Var);
    }

    @Override // defpackage.d32
    public final f32 e() {
        f();
        return this.T;
    }

    public final void f() {
        if (this.T == null) {
            this.T = new f32(this);
            kc2 kc2Var = new kc2(this, new ro3(this, 1));
            this.U = new sp5(kc2Var);
            kc2Var.a();
            xj5.b(this);
        }
    }
}
