package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class aa5 {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ tr c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ tr f;

    public aa5(tr trVar, int i, Bundle bundle) {
        this.f = trVar;
        Boolean bool = Boolean.TRUE;
        this.c = trVar;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract void a(yg0 yg0Var);

    public abstract boolean b();

    public final void c() {
        synchronized (this) {
            this.a = null;
        }
        synchronized (this.c.zzt) {
            this.c.zzt.remove(this);
        }
    }
}
