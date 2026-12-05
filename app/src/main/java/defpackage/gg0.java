package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface gg0 {
    static void r(co2 co2Var, gg0 gg0Var, gg0 gg0Var2, pl plVar) {
        if (!Objects.equals(plVar, us1.v)) {
            co2Var.l(plVar, gg0Var2.i(plVar), gg0Var2.e(plVar));
            return;
        }
        vk3 vk3Var = (vk3) gg0Var2.b(plVar, null);
        vk3 vk3Var2 = (vk3) gg0Var.b(plVar, null);
        fg0 fg0VarI = gg0Var2.i(plVar);
        if (vk3Var == null) {
            vk3Var = vk3Var2;
        } else if (vk3Var2 != null) {
            v01 v01Var = vk3Var2.a;
            wk3 wk3Var = vk3Var2.b;
            v01 v01Var2 = vk3Var.a;
            if (v01Var2 != null) {
                v01Var = v01Var2;
            }
            wk3 wk3Var2 = vk3Var.b;
            if (wk3Var2 != null) {
                wk3Var = wk3Var2;
            }
            vk3Var = new vk3(v01Var, wk3Var);
        }
        co2Var.l(plVar, fg0VarI, vk3Var);
    }

    static mv2 t(gg0 gg0Var, gg0 gg0Var2) {
        if (gg0Var == null && gg0Var2 == null) {
            return mv2.T;
        }
        co2 co2VarK = gg0Var2 != null ? co2.k(gg0Var2) : co2.j();
        if (gg0Var != null) {
            Iterator it = gg0Var.c().iterator();
            while (it.hasNext()) {
                r(co2VarK, gg0Var2, gg0Var, (pl) it.next());
            }
        }
        return mv2.d(co2VarK);
    }

    void a(p00 p00Var);

    Object b(pl plVar, Object obj);

    Set c();

    Object e(pl plVar);

    Set f(pl plVar);

    Object g(pl plVar, fg0 fg0Var);

    boolean h(pl plVar);

    fg0 i(pl plVar);
}
