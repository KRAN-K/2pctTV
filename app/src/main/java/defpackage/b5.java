package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b5 implements s22 {
    public boolean R;
    public boolean S;
    public Object T = Collections.newSetFromMap(new WeakHashMap());

    public void a() {
        this.S = true;
        ArrayList arrayListD = jw4.d((Set) this.T);
        int size = arrayListD.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListD.get(i);
            i++;
            ((b32) obj).d();
        }
    }

    public void b() {
        this.R = true;
        ArrayList arrayListD = jw4.d((Set) this.T);
        int size = arrayListD.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListD.get(i);
            i++;
            ((b32) obj).j();
        }
    }

    @Override // defpackage.s22
    public void c(b32 b32Var) {
        ((Set) this.T).remove(b32Var);
    }

    @Override // defpackage.s22
    public void d(b32 b32Var) {
        ((Set) this.T).add(b32Var);
        if (this.S) {
            b32Var.d();
        } else if (this.R) {
            b32Var.j();
        } else {
            b32Var.e();
        }
    }

    public void e() {
        int i = 0;
        this.R = false;
        ArrayList arrayListD = jw4.d((Set) this.T);
        int size = arrayListD.size();
        while (i < size) {
            Object obj = arrayListD.get(i);
            i++;
            ((b32) obj).e();
        }
    }
}
