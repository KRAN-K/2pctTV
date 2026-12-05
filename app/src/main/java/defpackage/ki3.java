package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ki3 implements zs4 {
    public final ea R;
    public final s91 S;
    public final x51 T;
    public final List U;

    public ki3(ea eaVar, s91 s91Var, x51 x51Var, hc0 hc0Var, List list) {
        this.R = eaVar;
        this.S = s91Var;
        this.T = x51Var;
        this.U = list;
    }

    @Override // defpackage.zs4
    public final ys4 a(jj jjVar, gt4 gt4Var) {
        Class<Object> rawType = gt4Var.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        v46.a(this.U);
        return fi3.a.d(rawType) ? new ji3(rawType, b(jjVar, gt4Var, rawType, true)) : new ii3(this.R.m(gt4Var), b(jjVar, gt4Var, rawType, false));
    }

    public final LinkedHashMap b(jj jjVar, gt4 gt4Var, Class cls, boolean z) {
        Method methodA;
        List listSingletonList;
        int i;
        int i2;
        boolean z2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls.isInterface()) {
            gt4 gt4Var2 = gt4Var;
            Class rawType = cls;
            while (rawType != Object.class) {
                Field[] declaredFields = rawType.getDeclaredFields();
                if (rawType != cls && declaredFields.length > 0) {
                    v46.a(this.U);
                }
                int length = declaredFields.length;
                boolean z3 = false;
                int i3 = 0;
                while (i3 < length) {
                    int i4 = length;
                    Field field = declaredFields[i3];
                    boolean zC = this.c(field, true);
                    boolean zC2 = this.c(field, z3);
                    if (zC || zC2) {
                        if (!z) {
                            methodA = null;
                        } else if (Modifier.isStatic(field.getModifiers())) {
                            zC2 = z3;
                            methodA = null;
                        } else {
                            methodA = fi3.a.a(rawType, field);
                            fi3.e(methodA);
                            if (methodA.getAnnotation(ls3.class) != null && field.getAnnotation(ls3.class) == null) {
                                throw new ry1(cd2.p("@SerializedName on ", fi3.d(methodA, z3), " is not supported"));
                            }
                        }
                        if (methodA == null) {
                            fi3.e(field);
                        }
                        boolean z4 = true;
                        Type typeM = c41.m(gt4Var2.getType(), rawType, field.getGenericType(), new HashMap());
                        ls3 ls3Var = (ls3) field.getAnnotation(ls3.class);
                        if (ls3Var == null) {
                            listSingletonList = Collections.singletonList(this.S.b(field));
                        } else {
                            String strValue = ls3Var.value();
                            String[] strArrAlternate = ls3Var.alternate();
                            if (strArrAlternate.length == 0) {
                                listSingletonList = Collections.singletonList(strValue);
                            } else {
                                ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
                                arrayList.add(strValue);
                                Collections.addAll(arrayList, strArrAlternate);
                                listSingletonList = arrayList;
                            }
                        }
                        int size = listSingletonList.size();
                        gi3 gi3Var = null;
                        int i5 = 0;
                        while (i5 < size) {
                            String str = (String) listSingletonList.get(i5);
                            if (i5 != 0) {
                                zC = false;
                            }
                            int i6 = i3;
                            boolean z5 = zC2;
                            gt4 gt4Var3 = gt4.get(typeM);
                            Class<Object> rawType2 = gt4Var3.getRawType();
                            boolean z6 = (rawType2 == null || !rawType2.isPrimitive()) ? false : z4;
                            int modifiers = field.getModifiers();
                            boolean z7 = (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) ? z4 : false;
                            List list = listSingletonList;
                            rx1 rx1Var = (rx1) field.getAnnotation(rx1.class);
                            ys4 ys4VarB = rx1Var != null ? hc0.b(this.R, jjVar, gt4Var3, rx1Var) : null;
                            int i7 = i5;
                            boolean z8 = ys4VarB != null ? z4 : false;
                            if (ys4VarB == null) {
                                ys4VarB = jjVar.f(gt4Var3);
                            }
                            gi3 gi3Var2 = gi3Var;
                            boolean z9 = z4;
                            int i8 = size;
                            boolean z10 = zC;
                            gi3Var = (gi3) linkedHashMap.put(str, new gi3(str, field, z10, z5, methodA, z8, ys4VarB, jjVar, gt4Var3, z6, z7));
                            if (gi3Var2 != null) {
                                gi3Var = gi3Var2;
                            }
                            i5 = i7 + 1;
                            this = this;
                            jjVar = jjVar;
                            zC = z10;
                            zC2 = z5;
                            methodA = methodA;
                            size = i8;
                            i3 = i6;
                            z4 = z9;
                            i4 = i4;
                            listSingletonList = list;
                        }
                        i = i3;
                        i2 = i4;
                        gi3 gi3Var3 = gi3Var;
                        z2 = false;
                        if (gi3Var3 != null) {
                            throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + gi3Var3.a + "'; conflict is caused by fields " + fi3.c(gi3Var3.b) + " and " + fi3.c(field));
                        }
                    } else {
                        z2 = z3;
                        i = i3;
                        i2 = i4;
                    }
                    i3 = i + 1;
                    this = this;
                    jjVar = jjVar;
                    declaredFields = declaredFields;
                    length = i2;
                    z3 = z2;
                }
                gt4Var2 = gt4.get(c41.m(gt4Var2.getType(), rawType, rawType.getGenericSuperclass(), new HashMap()));
                rawType = gt4Var2.getRawType();
            }
        }
        return linkedHashMap;
    }

    public final boolean c(Field field, boolean z) {
        Class<?> type = field.getType();
        x51 x51Var = this.T;
        x51Var.getClass();
        if (x51.c(type)) {
            return false;
        }
        x51Var.b(z);
        if ((136 & field.getModifiers()) != 0 || field.isSynthetic() || x51.c(field.getType())) {
            return false;
        }
        List list = z ? x51Var.R : x51Var.S;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw cd2.k(it);
        }
        return true;
    }
}
