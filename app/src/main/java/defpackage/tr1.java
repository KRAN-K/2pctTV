package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tr1 implements gt3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tr1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.gt3
    public final void a(it3 it3Var) {
        switch (this.a) {
            case 0:
                yr1 yr1Var = (yr1) this.b;
                if (yr1Var.b() == null) {
                    return;
                }
                a96.a();
                ft3 ft3Var = yr1Var.t;
                if (ft3Var != null) {
                    ft3Var.b();
                    yr1Var.t = null;
                }
                it1 it1Var = yr1Var.s;
                if (it1Var != null) {
                    it1Var.a();
                    yr1Var.s = null;
                }
                yr1Var.o.c();
                yr1Var.d();
                ds1 ds1Var = (ds1) yr1Var.f;
                nm nmVar = yr1Var.g;
                nmVar.getClass();
                et3 et3VarB = yr1Var.B(ds1Var, nmVar);
                yr1Var.r = et3VarB;
                Object[] objArr = {et3VarB.c()};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                yr1Var.A(Collections.unmodifiableList(arrayList));
                yr1Var.n();
                return;
            case 1:
                ks1 ks1Var = (ks1) this.b;
                if (ks1Var.b() == null) {
                    return;
                }
                z84 z84Var = ks1Var.u;
                z84Var.getClass();
                a96.a();
                z84Var.U = true;
                ks1Var.B(true);
                String strD = ks1Var.d();
                ls1 ls1Var = (ls1) ks1Var.f;
                nm nmVar2 = ks1Var.g;
                nmVar2.getClass();
                et3 et3VarC = ks1Var.C(strD, ls1Var, nmVar2);
                ks1Var.s = et3VarC;
                Object[] objArr2 = {et3VarC.c()};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr2[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                ks1Var.A(Collections.unmodifiableList(arrayList2));
                ks1Var.n();
                z84 z84Var2 = ks1Var.u;
                z84Var2.getClass();
                a96.a();
                z84Var2.U = false;
                z84Var2.c();
                return;
            case 2:
                jl2 jl2Var = (jl2) this.b;
                jl2Var.b = jl2Var.g();
                m00 m00Var = (m00) jl2Var.e;
                if (m00Var != null) {
                    x00 x00Var = m00Var.S;
                    try {
                        if (((Boolean) f56.a(new m00(x00Var, 0)).S.get()).booleanValue()) {
                            jl2 jl2Var2 = x00Var.n0;
                            it3 it3Var2 = (it3) jl2Var2.b;
                            il2 il2Var = (il2) jl2Var2.c;
                            x00Var.T.execute(new o00(x00Var, x00.w(jl2Var2), it3Var2, il2Var, null, Collections.singletonList(zv4.W), 0));
                            return;
                        }
                        return;
                    } catch (InterruptedException | ExecutionException e) {
                        throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e);
                    }
                }
                return;
            case 3:
                y93 y93Var = (y93) this.b;
                if (y93Var.b() == null) {
                    return;
                }
                y93Var.D((z93) y93Var.f, y93Var.g);
                y93Var.n();
                return;
            default:
                ArrayList arrayList3 = ((ht3) this.b).l;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    ((gt3) obj3).a(it3Var);
                }
                return;
        }
    }
}
