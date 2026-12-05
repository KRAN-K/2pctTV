package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ft4 {
    public static final be2 a = new be2(19);

    public static Map a(LinkedHashMap linkedHashMap) {
        if (!(linkedHashMap instanceof a02) || (linkedHashMap instanceof c02)) {
            return linkedHashMap;
        }
        i(linkedHashMap, "kotlin.collections.MutableMap");
        throw null;
    }

    public static void b(int i, Object obj) {
        if (obj == null || g(i, obj)) {
            return;
        }
        i(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }

    public static jv0 c(a70 a70Var, boolean z) {
        int[] iArr;
        int[] iArr2;
        int i;
        mv0 mv0Var;
        int i2;
        lv0 lv0Var;
        iv0 iv0Var;
        int i3;
        mv0 mv0Var2;
        mv0 mv0Var3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iE = a70Var.e();
        int iD = a70Var.d();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        lv0 lv0Var2 = new lv0();
        int i11 = 0;
        lv0Var2.a = 0;
        lv0Var2.b = iE;
        lv0Var2.c = 0;
        lv0Var2.d = iD;
        arrayList2.add(lv0Var2);
        int i12 = iE + iD;
        int i13 = 1;
        int i14 = (((i12 + 1) / 2) * 2) + 1;
        int[] iArr3 = new int[i14];
        int i15 = i14 / 2;
        int[] iArr4 = new int[i14];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            lv0 lv0Var3 = (lv0) arrayList2.remove(arrayList2.size() - i13);
            if (lv0Var3.b() >= i13 && lv0Var3.a() >= i13) {
                int iA = ((lv0Var3.a() + lv0Var3.b()) + i13) / 2;
                int i16 = i13 + i15;
                iArr3[i16] = lv0Var3.a;
                iArr4[i16] = lv0Var3.b;
                int i17 = i11;
                while (true) {
                    if (i17 >= iA) {
                        iArr = iArr4;
                        iArr2 = iArr3;
                        i = i15;
                        mv0Var = null;
                        break;
                    }
                    int i18 = Math.abs(lv0Var3.b() - lv0Var3.a()) % 2 == i13 ? i13 : i11;
                    int iB = lv0Var3.b() - lv0Var3.a();
                    int i19 = -i17;
                    int i20 = i19;
                    while (true) {
                        if (i20 > i17) {
                            iArr = iArr4;
                            iArr2 = iArr3;
                            i3 = i11;
                            i = i15;
                            mv0Var2 = null;
                            break;
                        }
                        if (i20 == i19 || (i20 != i17 && iArr3[i20 + 1 + i15] > iArr3[(i20 - 1) + i15])) {
                            i8 = iArr3[i20 + 1 + i15];
                            i9 = i8;
                        } else {
                            i8 = iArr3[(i20 - 1) + i15];
                            i9 = i8 + 1;
                        }
                        iArr = iArr4;
                        int i21 = ((i9 - lv0Var3.a) + lv0Var3.c) - i20;
                        if (i17 != 0 && i9 == i8) {
                            i21--;
                        }
                        iArr2 = iArr3;
                        int i22 = i9;
                        int i23 = i21;
                        i = i15;
                        while (i22 < lv0Var3.b && i23 < lv0Var3.d && a70Var.b(i22, i23)) {
                            i22++;
                            i23++;
                        }
                        iArr2[i20 + i] = i22;
                        if (i18 != 0) {
                            int i24 = iB - i20;
                            i10 = i20;
                            if (i24 >= i19 + 1 && i24 <= i17 - 1 && iArr[i24 + i] <= i22) {
                                mv0Var2 = new mv0();
                                mv0Var2.a = i8;
                                mv0Var2.b = i21;
                                mv0Var2.c = i22;
                                mv0Var2.d = i23;
                                i3 = 0;
                                mv0Var2.e = false;
                                break;
                            }
                        } else {
                            i10 = i20;
                        }
                        i20 = i10 + 2;
                        i11 = 0;
                        iArr4 = iArr;
                        iArr3 = iArr2;
                        i15 = i;
                    }
                    if (mv0Var2 != null) {
                        mv0Var = mv0Var2;
                        break;
                    }
                    int i25 = (lv0Var3.b() - lv0Var3.a()) % 2 == 0 ? 1 : i3;
                    int iB2 = lv0Var3.b() - lv0Var3.a();
                    int i26 = i19;
                    while (true) {
                        if (i26 > i17) {
                            mv0Var3 = null;
                            break;
                        }
                        if (i26 == i19 || (i26 != i17 && iArr[i26 + 1 + i] < iArr[(i26 - 1) + i])) {
                            i4 = iArr[i26 + 1 + i];
                            i5 = i4;
                        } else {
                            i4 = iArr[(i26 - 1) + i];
                            i5 = i4 - 1;
                        }
                        int i27 = lv0Var3.d - ((lv0Var3.b - i5) - i26);
                        int i28 = (i17 == 0 || i5 != i4) ? i27 : i27 + 1;
                        while (true) {
                            if (i5 > lv0Var3.a && i27 > lv0Var3.c) {
                                i6 = i25;
                                if (!a70Var.b(i5 - 1, i27 - 1)) {
                                    break;
                                }
                                i5--;
                                i27--;
                                i25 = i6;
                            } else {
                                i6 = i25;
                                break;
                            }
                        }
                        iArr[i26 + i] = i5;
                        if (i6 != 0 && (i7 = iB2 - i26) >= i19 && i7 <= i17 && iArr2[i7 + i] >= i5) {
                            mv0Var3 = new mv0();
                            mv0Var3.a = i5;
                            mv0Var3.b = i27;
                            mv0Var3.c = i4;
                            mv0Var3.d = i28;
                            mv0Var3.e = true;
                            break;
                        }
                        i26 += 2;
                        i25 = i6;
                    }
                    if (mv0Var3 != null) {
                        mv0Var = mv0Var3;
                        break;
                    }
                    i17++;
                    iArr4 = iArr;
                    iArr3 = iArr2;
                    i15 = i;
                    i13 = 1;
                    i11 = 0;
                }
            } else {
                iArr = iArr4;
                iArr2 = iArr3;
                i = i15;
                mv0Var = null;
                break;
            }
            if (mv0Var != null) {
                if (mv0Var.a() > 0) {
                    int i29 = mv0Var.d;
                    int i30 = mv0Var.b;
                    int i31 = i29 - i30;
                    int i32 = mv0Var.c;
                    int i33 = mv0Var.a;
                    int i34 = i32 - i33;
                    if (i31 == i34) {
                        iv0Var = new iv0(i33, i30, i34);
                    } else if (mv0Var.e) {
                        iv0Var = new iv0(i33, i30, mv0Var.a());
                    } else {
                        iv0Var = i31 > i34 ? new iv0(i33, i30 + 1, mv0Var.a()) : new iv0(i33 + 1, i30, mv0Var.a());
                    }
                    arrayList.add(iv0Var);
                }
                if (arrayList3.isEmpty()) {
                    lv0Var = new lv0();
                    i2 = 1;
                } else {
                    i2 = 1;
                    lv0Var = (lv0) arrayList3.remove(arrayList3.size() - 1);
                }
                lv0Var.a = lv0Var3.a;
                lv0Var.c = lv0Var3.c;
                lv0Var.b = mv0Var.a;
                lv0Var.d = mv0Var.b;
                arrayList2.add(lv0Var);
                lv0Var3.b = lv0Var3.b;
                lv0Var3.d = lv0Var3.d;
                lv0Var3.a = mv0Var.c;
                lv0Var3.c = mv0Var.d;
                arrayList2.add(lv0Var3);
            } else {
                i2 = 1;
                arrayList3.add(lv0Var3);
            }
            iArr4 = iArr;
            i13 = i2;
            iArr3 = iArr2;
            i15 = i;
            i11 = 0;
        }
        int[] iArr5 = iArr4;
        Collections.sort(arrayList, a);
        return new jv0(a70Var, arrayList, iArr3, iArr5, z);
    }

    public static Object d(AbstractCollection abstractCollection, String str) {
        Iterator it = abstractCollection.iterator();
        return it.hasNext() ? it.next() : str;
    }

    public static Object e(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static Object f(List list) {
        Object next;
        if (list != null) {
            if (list.isEmpty()) {
                return null;
            }
            if (list != null) {
                return list.get(list.size() - 1);
            }
        }
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return null;
        }
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static boolean g(int i, Object obj) {
        int arity;
        if (obj instanceof sf1) {
            if (obj instanceof bg1) {
                arity = ((bg1) obj).getArity();
            } else if (obj instanceof bf1) {
                arity = 0;
            } else if (obj instanceof df1) {
                arity = 1;
            } else if (obj instanceof rf1) {
                arity = 2;
            } else if (obj instanceof tf1) {
                arity = 3;
            } else if (obj instanceof uf1) {
                arity = 4;
            } else {
                arity = obj instanceof wf1 ? 6 : -1;
            }
            if (arity == i) {
                return true;
            }
        }
        return false;
    }

    public static void h(List list, d93 d93Var, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (d93Var.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    public static void i(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(sc0.f(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        xv1.o(classCastException, ft4.class.getName());
        throw classCastException;
    }
}
