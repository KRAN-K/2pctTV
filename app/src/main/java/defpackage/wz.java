package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wz {
    public Object a;
    public zz b;
    public zk3 c;
    public boolean d;

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    public final boolean a(Object obj) {
        boolean z = true;
        this.d = true;
        zz zzVar = this.b;
        if (zzVar != null) {
            yz yzVar = zzVar.S;
            yzVar.getClass();
            if (obj == null) {
                obj = f2.X;
            }
            if (f2.W.b(yzVar, null, obj)) {
                f2.c(yzVar);
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final boolean b(Throwable th) {
        this.d = true;
        zz zzVar = this.b;
        boolean z = zzVar != null && zzVar.S.i(th);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final void finalize() {
        zk3 zk3Var;
        zz zzVar = this.b;
        if (zzVar != null) {
            yz yzVar = zzVar.S;
            if (!yzVar.isDone()) {
                yzVar.i(new f0("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, 3));
            }
        }
        if (this.d || (zk3Var = this.c) == null) {
            return;
        }
        zk3Var.j(null);
    }
}
