package defpackage;

import com.google.mlkit.common.model.RemoteModelManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class am3 extends l16 {
    public final Set a;
    public final Set b;
    public final Set c;
    public final Set d;
    public final ze0 e;

    public am3(me0 me0Var, ze0 ze0Var) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<nt0> set = me0Var.b;
        Set set2 = me0Var.f;
        for (nt0 nt0Var : set) {
            int i = nt0Var.c;
            int i2 = nt0Var.b;
            boolean z = i == 0;
            Class cls = nt0Var.a;
            if (z) {
                if (i2 == 2) {
                    hashSet4.add(cls);
                } else {
                    hashSet.add(cls);
                }
            } else if (i == 2) {
                hashSet3.add(cls);
            } else if (i2 == 2) {
                hashSet5.add(cls);
            } else {
                hashSet2.add(cls);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(ge3.class);
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        Collections.unmodifiableSet(hashSet3);
        this.c = Collections.unmodifiableSet(hashSet4);
        this.d = Collections.unmodifiableSet(hashSet5);
        this.e = ze0Var;
    }

    @Override // defpackage.l16, defpackage.ze0
    public final Object a(Class cls) {
        if (!this.a.contains(cls)) {
            throw new ke0("Attempting to request an undeclared dependency " + cls + ".");
        }
        Object objA = this.e.a(cls);
        if (!cls.equals(ge3.class)) {
            return objA;
        }
        return new zl3();
    }

    @Override // defpackage.ze0
    public final gd3 b(Class cls) {
        if (this.b.contains(cls)) {
            return this.e.b(cls);
        }
        throw new ke0("Attempting to request an undeclared dependency Provider<" + cls + ">.");
    }

    @Override // defpackage.ze0
    public final gd3 c() {
        if (this.d.contains(RemoteModelManager.RemoteModelManagerRegistration.class)) {
            return this.e.c();
        }
        throw new ke0("Attempting to request an undeclared dependency Provider<Set<" + RemoteModelManager.RemoteModelManagerRegistration.class + ">>.");
    }

    @Override // defpackage.l16, defpackage.ze0
    public final Set d() {
        if (this.c.contains(RemoteModelManager.RemoteModelManagerRegistration.class)) {
            return this.e.d();
        }
        throw new ke0("Attempting to request an undeclared dependency Set<" + RemoteModelManager.RemoteModelManagerRegistration.class + ">.");
    }
}
