package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.security.AccessController;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b82 extends ys4 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final Object d;

    public b82(jj jjVar, ys4 ys4Var, Type type) {
        this.a = 1;
        this.b = jjVar;
        this.c = ys4Var;
        this.d = type;
    }

    @Override // defpackage.ys4
    public final Object read(jz1 jz1Var) throws IOException {
        switch (this.a) {
            case 0:
                ys4 ys4Var = (ys4) ((b82) this.c).c;
                ys4 ys4Var2 = (ys4) ((b82) this.b).c;
                kz1 kz1VarB0 = jz1Var.b0();
                if (kz1VarB0 == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                Map map = (Map) ((zs2) this.d).i();
                if (kz1VarB0 == kz1.R) {
                    jz1Var.a();
                    while (jz1Var.G()) {
                        jz1Var.a();
                        Object obj = ys4Var2.read(jz1Var);
                        if (map.put(obj, ys4Var.read(jz1Var)) != null) {
                            throw new ry1("duplicate key: " + obj);
                        }
                        jz1Var.n();
                    }
                    jz1Var.n();
                } else {
                    jz1Var.d();
                    while (jz1Var.G()) {
                        oi1.Z.getClass();
                        if (jz1Var instanceof oz1) {
                            oz1 oz1Var = (oz1) jz1Var;
                            oz1Var.j0(kz1.V);
                            Map.Entry entry = (Map.Entry) ((Iterator) oz1Var.n0()).next();
                            oz1Var.p0(entry.getValue());
                            oz1Var.p0(new hz1((String) entry.getKey()));
                        } else {
                            int iK = jz1Var.Y;
                            if (iK == 0) {
                                iK = jz1Var.k();
                            }
                            if (iK == 13) {
                                jz1Var.Y = 9;
                            } else if (iK == 12) {
                                jz1Var.Y = 8;
                            } else {
                                if (iK != 14) {
                                    throw new IllegalStateException("Expected a name but was " + jz1Var.b0() + jz1Var.K());
                                }
                                jz1Var.Y = 10;
                            }
                        }
                        Object obj2 = ys4Var2.read(jz1Var);
                        if (map.put(obj2, ys4Var.read(jz1Var)) != null) {
                            throw new ry1("duplicate key: " + obj2);
                        }
                    }
                    jz1Var.q();
                }
                return map;
            case 1:
                return ((ys4) this.c).read(jz1Var);
            default:
                if (jz1Var.b0() == kz1.Z) {
                    jz1Var.X();
                    return null;
                }
                String strZ = jz1Var.Z();
                Enum r0 = (Enum) ((HashMap) this.b).get(strZ);
                return r0 == null ? (Enum) ((HashMap) this.c).get(strZ) : r0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    @Override // defpackage.ys4
    public final void write(tz1 tz1Var, Object obj) throws IOException {
        ys4 ys4VarA;
        switch (this.a) {
            case 0:
                Map map = (Map) obj;
                b82 b82Var = (b82) this.c;
                if (map == null) {
                    tz1Var.z();
                } else {
                    tz1Var.f();
                    for (Map.Entry entry : map.entrySet()) {
                        tz1Var.r(String.valueOf(entry.getKey()));
                        b82Var.write(tz1Var, entry.getValue());
                    }
                    tz1Var.q();
                }
                break;
            case 1:
                ys4 ys4Var = (ys4) this.c;
                Type type = (Type) this.d;
                Type type2 = (obj == null || !((type instanceof Class) || (type instanceof TypeVariable))) ? type : obj.getClass();
                if (type2 != type) {
                    ys4 ys4VarF = ((jj) this.b).f(gt4.get(type2));
                    if (ys4VarF instanceof hi3) {
                        ys4 ys4Var2 = ys4Var;
                        while ((ys4Var2 instanceof js3) && (ys4VarA = ((js3) ys4Var2).a()) != ys4Var2) {
                            ys4Var2 = ys4VarA;
                        }
                        if (ys4Var2 instanceof hi3) {
                            ys4Var = ys4VarF;
                        }
                    } else {
                        ys4Var = ys4VarF;
                    }
                }
                ys4Var.write(tz1Var, obj);
                break;
            default:
                Enum r6 = (Enum) obj;
                tz1Var.T(r6 == null ? null : (String) ((HashMap) this.d).get(r6));
                break;
        }
    }

    public b82(hc0 hc0Var, jj jjVar, Type type, ys4 ys4Var, Type type2, ys4 ys4Var2, zs2 zs2Var) {
        this.a = 0;
        this.b = new b82(jjVar, ys4Var, type);
        this.c = new b82(jjVar, ys4Var2, type2);
        this.d = zs2Var;
    }

    public b82(Class cls) {
        this.a = 2;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        try {
            for (Field field : (Field[]) AccessController.doPrivileged(new dt4(cls))) {
                Enum r4 = (Enum) field.get(null);
                String strName = r4.name();
                String string = r4.toString();
                ls3 ls3Var = (ls3) field.getAnnotation(ls3.class);
                if (ls3Var != null) {
                    strName = ls3Var.value();
                    for (String str : ls3Var.alternate()) {
                        ((HashMap) this.b).put(str, r4);
                    }
                }
                ((HashMap) this.b).put(strName, r4);
                ((HashMap) this.c).put(string, r4);
                ((HashMap) this.d).put(r4, strName);
            }
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }
}
