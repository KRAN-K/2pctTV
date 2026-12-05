package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ly3 {
    public static final ly3 a = new ly3();
    public static final mi3 b = new mi3("<[^>]*>|\\{[^}]*\\}|\\[[^\\]]*\\]|\\([^)]*\\)");
    public static final mi3 c = new mi3("(?m)^\\s*[-–]?\\s*[\\p{Lu}][\\p{Lu} '.]{1,20}:\\s*");

    public static ArrayList a(List list, ArrayList arrayList, HashMap map, int i, long j, int i2) {
        int i3;
        ArrayList arrayList2;
        StringBuilder sb;
        ArrayList arrayList3 = new ArrayList();
        if (list.size() >= i2) {
            ArrayList arrayList4 = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (true) {
                i3 = 0;
                if (!it.hasNext()) {
                    break;
                }
                n45 n45Var = (n45) it.next();
                ArrayList arrayListH = h(n45Var.c);
                int size = arrayListH.size();
                while (i3 < size) {
                    Object obj = arrayListH.get(i3);
                    i3++;
                    arrayList4.add(new qw2((String) obj, Long.valueOf(n45Var.a)));
                }
            }
            StringBuilder sb2 = new StringBuilder(64);
            int size2 = arrayList4.size() - i2;
            if (size2 >= 0) {
                int i4 = 0;
                while (true) {
                    sb2.setLength(i3);
                    for (int i5 = i3; i5 < i2; i5++) {
                        if (i5 > 0) {
                            sb2.append(' ');
                        }
                        sb2.append((String) ((qw2) arrayList4.get(i4 + i5)).R);
                    }
                    int[] iArr = (int[]) map.get(sb2.toString());
                    if (iArr == null) {
                        arrayList2 = arrayList4;
                        sb = sb2;
                    } else {
                        long jLongValue = ((Number) ((qw2) arrayList4.get(i4)).S).longValue();
                        int length = iArr.length;
                        int i6 = -1;
                        int i7 = i3;
                        while (true) {
                            if (i7 >= length) {
                                arrayList2 = arrayList4;
                                sb = sb2;
                                break;
                            }
                            int i8 = iArr[i7];
                            arrayList2 = arrayList4;
                            sb = sb2;
                            if (Math.abs(jLongValue - ((jy3) arrayList.get(i8)).b) <= j) {
                                if (i6 >= 0) {
                                    i6 = -2;
                                    break;
                                }
                                i6 = i8;
                            }
                            i7++;
                            arrayList4 = arrayList2;
                            sb2 = sb;
                        }
                        if (i6 >= 0) {
                            long j2 = ((jy3) arrayList.get(i6)).b;
                            String string = sb.toString();
                            xv1.e(string, "toString(...)");
                            arrayList3.add(new zx3(i, string, jLongValue, j2));
                        }
                    }
                    if (i4 == size2) {
                        break;
                    }
                    i4++;
                    arrayList4 = arrayList2;
                    sb2 = sb;
                    i3 = 0;
                }
            }
        }
        return arrayList3;
    }

    public static ArrayList b(ArrayList arrayList) {
        List<zx3> listO0 = ic0.o0(new p42(19), arrayList);
        ArrayList arrayList2 = new ArrayList(listO0.size());
        for (zx3 zx3Var : listO0) {
            zx3 zx3Var2 = (zx3) ic0.c0(arrayList2);
            if (zx3Var2 == null || zx3Var.a - zx3Var2.a >= 1500 || Math.abs(zx3Var.a() - zx3Var2.a()) >= 1500) {
                arrayList2.add(zx3Var);
            }
        }
        return arrayList2;
    }

    public static ArrayList c(String str, ArrayList arrayList) {
        String str2;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((ay3) obj).a.size() >= 10) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        if (str != null) {
            if (!arrayList2.isEmpty()) {
                int size2 = arrayList2.size();
                int i2 = 0;
                do {
                    if (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        str2 = ((ay3) obj2).b;
                        if (str2 == null) {
                            break;
                        }
                    }
                } while (!str2.equalsIgnoreCase(str));
            }
            ic0.a0(arrayList2, "/", null, null, p93.h0, 30);
            return null;
        }
        ArrayList arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
        int size3 = arrayList2.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            ay3 ay3Var = (ay3) obj3;
            List<a34> list = ay3Var.a;
            ArrayList arrayList4 = new ArrayList(list.size() * 8);
            for (a34 a34Var : list) {
                CharSequence charSequence = a34Var.c;
                long j = a34Var.a;
                ArrayList arrayListH = h(charSequence);
                if (!arrayListH.isEmpty()) {
                    long j2 = a34Var.b - j;
                    if (j2 < 1) {
                        j2 = 1;
                    }
                    long jMin = Math.min(j2 / ((long) arrayListH.size()), 330L);
                    int i4 = 0;
                    for (int size4 = arrayListH.size(); i4 < size4; size4 = size4) {
                        arrayList4.add(new jy3((((long) i4) * jMin) + j, (String) arrayListH.get(i4)));
                        i4++;
                        arrayListH = arrayListH;
                    }
                }
            }
            arrayList3.add(new by3(ay3Var, arrayList4, g(4, arrayList4), g(3, arrayList4)));
        }
        return arrayList3;
    }

    public static double d(ArrayList arrayList, double d) {
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(Double.valueOf(Math.abs(((Number) obj).doubleValue() - d)));
        }
        return f(arrayList2);
    }

    public static double f(ArrayList arrayList) {
        List listN0 = ic0.n0(arrayList);
        int size = listN0.size();
        int i = size % 2;
        int i2 = size / 2;
        if (i == 1) {
            return ((Number) listN0.get(i2)).doubleValue();
        }
        return (((Number) listN0.get(i2)).doubleValue() + ((Number) listN0.get(i2 - 1)).doubleValue()) / 2.0d;
    }

    public static HashMap g(int i, ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size() * 2);
        StringBuilder sb = new StringBuilder(64);
        int size = arrayList.size() - i;
        if (size >= 0) {
            int i2 = 0;
            while (true) {
                sb.setLength(0);
                for (int i3 = 0; i3 < i; i3++) {
                    if (i3 > 0) {
                        sb.append(' ');
                    }
                    sb.append(((jy3) arrayList.get(i2 + i3)).a);
                }
                String string = sb.toString();
                xv1.e(string, "toString(...)");
                Object arrayList2 = map.get(string);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(2);
                    map.put(string, arrayList2);
                }
                ((ArrayList) arrayList2).add(Integer.valueOf(i2));
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        HashMap map2 = new HashMap(map.size() * 2);
        for (Map.Entry entry : map.entrySet()) {
            map2.put((String) entry.getKey(), ic0.v0((ArrayList) entry.getValue()));
        }
        return map2;
    }

    public static ArrayList h(CharSequence charSequence) {
        xv1.f(charSequence, "text");
        String strE = c.e(b.e(charSequence.toString(), " "), "");
        ArrayList arrayList = new ArrayList(8);
        StringBuilder sb = new StringBuilder();
        int length = strE.length();
        for (int i = 0; i < length; i++) {
            char lowerCase = Character.toLowerCase(strE.charAt(i));
            if (Character.isLetterOrDigit(lowerCase) || lowerCase == '\'') {
                sb.append(lowerCase);
            } else if (sb.length() > 0) {
                arrayList.add(sb.toString());
                sb.setLength(0);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:178:0x053e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0550 A[LOOP:21: B:179:0x054e->B:180:0x0550, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:183:0x0581  */
    /* JADX WARN: Code duplicated, block: B:185:0x05b1  */
    public static iy3 i(long j, String str, ArrayList arrayList, List list) {
        int i;
        double d;
        long j2;
        long j3;
        long j4;
        ArrayList arrayList2;
        double d2;
        double dF;
        ey3 ey3Var;
        iy3 dy3Var;
        ArrayList arrayList3;
        int size;
        int i2;
        double d3;
        double dF2;
        double d4;
        int i3 = 10;
        ArrayList arrayList4 = new ArrayList(kc0.B(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            by3 by3Var = (by3) it.next();
            ArrayList arrayList5 = new ArrayList();
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj = arrayList.get(i4);
                i4++;
                qw2 qw2Var = (qw2) obj;
                arrayList5.addAll(a((List) qw2Var.S, by3Var.b, by3Var.c, ((Number) qw2Var.R).intValue(), j, 4));
            }
            ArrayList arrayListB = b(arrayList5);
            if (arrayListB.size() < 10) {
                ArrayList arrayList6 = new ArrayList(arrayList5);
                int size3 = arrayList.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    qw2 qw2Var2 = (qw2) obj2;
                    arrayList6.addAll(a((List) qw2Var2.S, by3Var.b, by3Var.d, ((Number) qw2Var2.R).intValue(), j, 3));
                }
                ArrayList arrayListB2 = b(arrayList6);
                if (arrayListB2.size() > arrayListB.size()) {
                    arrayListB.size();
                    arrayListB2.size();
                    arrayListB = arrayListB2;
                }
            }
            arrayList4.add(arrayListB);
        }
        int size4 = list.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size4; i7++) {
            if (((List) arrayList4.get(i7)).size() > ((List) arrayList4.get(i6)).size()) {
                i6 = i7;
            }
        }
        List list2 = (List) arrayList4.get(i6);
        if (list.size() > 1) {
            ic0.a0(arrayList4, ", ", null, null, p93.j0, 30);
            ay3 ay3Var = ((by3) list.get(i6)).a;
            ay3 ay3Var2 = ((by3) list.get(i6)).a;
        }
        if (list2.isEmpty()) {
            int size5 = arrayList.size();
            int i8 = 0;
            while (i8 < size5) {
                Object obj3 = arrayList.get(i8);
                i8++;
                ((List) ((qw2) obj3).S).size();
            }
            ic0.a0(list, "/", null, null, p93.k0, 30);
            ArrayList arrayList7 = new ArrayList();
            int size6 = arrayList.size();
            int i9 = 0;
            while (i9 < size6) {
                Object obj4 = arrayList.get(i9);
                i9++;
                oc0.F((List) ((qw2) obj4).S, arrayList7);
            }
            ic0.a0(ic0.p0(arrayList7, 24), " ", null, null, p93.l0, 30);
        }
        boolean z = arrayList.size() < 2;
        if (list2.size() < 5) {
            list2.size();
            dy3Var = list2.isEmpty() ? fy3.a : new dy3(list2.size(), 0.0d);
            i = i6;
        } else {
            ArrayList arrayList8 = new ArrayList(kc0.B(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList8.add(Double.valueOf(((zx3) it2.next()).a()));
            }
            double dF3 = f(arrayList8);
            int i10 = i6;
            double dMax = Math.max(d(arrayList8, dF3) * 1.4826d, 150.0d);
            ArrayList arrayList9 = new ArrayList();
            for (Object obj5 : list2) {
                ArrayList arrayList10 = arrayList8;
                int i11 = i10;
                if (Math.abs(((zx3) obj5).a() - dF3) <= ((double) 3) * dMax) {
                    arrayList9.add(obj5);
                }
                arrayList8 = arrayList10;
                i10 = i11;
            }
            ArrayList arrayList11 = arrayList8;
            i = i10;
            if (arrayList9.size() < 5) {
                arrayList9.size();
                list2.size();
                dy3Var = new dy3(list2.size(), d(arrayList11, dF3));
            } else {
                ArrayList arrayList12 = new ArrayList(kc0.B(arrayList9, 10));
                int size7 = arrayList9.size();
                int i12 = 0;
                while (i12 < size7) {
                    Object obj6 = arrayList9.get(i12);
                    i12++;
                    arrayList12.add(Integer.valueOf(((zx3) obj6).c));
                }
                if (ic0.O(arrayList12).size() >= 2 || z) {
                    ArrayList arrayList13 = new ArrayList(kc0.B(arrayList9, 10));
                    int size8 = arrayList9.size();
                    int i13 = 0;
                    while (i13 < size8) {
                        Object obj7 = arrayList9.get(i13);
                        i13++;
                        arrayList13.add(Double.valueOf(((zx3) obj7).a()));
                    }
                    double dF4 = f(arrayList13);
                    double d5 = d(arrayList13, dF4);
                    double d6 = 700.0d;
                    if (d5 > 700.0d) {
                        arrayList9.size();
                        dy3Var = new dy3(arrayList9.size(), d5);
                    } else {
                        Iterator it3 = arrayList9.iterator();
                        if (!it3.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        long j5 = ((zx3) it3.next()).a;
                        while (it3.hasNext()) {
                            double d7 = d6;
                            long j6 = ((zx3) it3.next()).a;
                            if (j5 > j6) {
                                j5 = j6;
                            }
                            d6 = d7;
                        }
                        double d8 = d6;
                        Iterator it4 = arrayList9.iterator();
                        if (!it4.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        long j7 = ((zx3) it4.next()).a;
                        while (it4.hasNext()) {
                            long j8 = j5;
                            long j9 = ((zx3) it4.next()).a;
                            if (j7 < j9) {
                                j7 = j9;
                            }
                            j5 = j8;
                        }
                        long j10 = (j5 + j7) / ((long) 2);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        int size9 = arrayList9.size();
                        int i14 = 0;
                        while (i14 < size9) {
                            Object obj8 = arrayList9.get(i14);
                            i14++;
                            Integer numValueOf = Integer.valueOf(((zx3) obj8).c);
                            Object obj9 = linkedHashMap.get(numValueOf);
                            if (obj9 == null) {
                                ArrayList arrayList14 = new ArrayList();
                                linkedHashMap.put(numValueOf, arrayList14);
                                obj9 = arrayList14;
                            }
                            ((List) obj9).add(obj8);
                        }
                        Collection<List> collectionValues = linkedHashMap.values();
                        ArrayList arrayList15 = new ArrayList(kc0.B(collectionValues, 10));
                        for (List list3 : collectionValues) {
                            ArrayList arrayList16 = new ArrayList(kc0.B(list3, i3));
                            Iterator it5 = list3.iterator();
                            while (it5.hasNext()) {
                                arrayList16.add(Double.valueOf(((zx3) it5.next()).a()));
                                arrayList9 = arrayList9;
                            }
                            arrayList15.add(Double.valueOf(f(arrayList16)));
                            i3 = 10;
                        }
                        ArrayList arrayList17 = arrayList9;
                        if (arrayList15.size() < 2) {
                            j2 = 0;
                            d = d5;
                        } else {
                            Iterator it6 = arrayList15.iterator();
                            if (!it6.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            double dDoubleValue = ((Number) it6.next()).doubleValue();
                            while (it6.hasNext()) {
                                dDoubleValue = Math.max(dDoubleValue, ((Number) it6.next()).doubleValue());
                            }
                            Iterator it7 = arrayList15.iterator();
                            if (!it7.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            double dDoubleValue2 = ((Number) it7.next()).doubleValue();
                            while (it7.hasNext()) {
                                dDoubleValue2 = Math.min(dDoubleValue2, ((Number) it7.next()).doubleValue());
                                d5 = d5;
                            }
                            d = d5;
                            j2 = (long) (dDoubleValue - dDoubleValue2);
                        }
                        long j11 = j2;
                        long j12 = (long) dF4;
                        arrayList17.size();
                        list2.size();
                        arrayList17.size();
                        Iterator it8 = arrayList17.iterator();
                        if (!it8.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        long j13 = ((zx3) it8.next()).a;
                        while (it8.hasNext()) {
                            long j14 = ((zx3) it8.next()).a;
                            if (j13 < j14) {
                                j13 = j14;
                            }
                        }
                        Iterator it9 = arrayList17.iterator();
                        if (!it9.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        long j15 = ((zx3) it9.next()).a;
                        while (it9.hasNext()) {
                            long j16 = ((zx3) it9.next()).a;
                            if (j15 > j16) {
                                j15 = j16;
                            }
                        }
                        long j17 = j13 - j15;
                        long j18 = 1000;
                        long j19 = j17 / j18;
                        Iterator it10 = arrayList17.iterator();
                        if (!it10.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        long j20 = ((zx3) it10.next()).a;
                        while (it10.hasNext()) {
                            long j21 = ((zx3) it10.next()).a;
                            if (j20 < j21) {
                                j20 = j21;
                            }
                        }
                        Iterator it11 = arrayList17.iterator();
                        if (!it11.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        long j22 = ((zx3) it11.next()).a;
                        while (it11.hasNext()) {
                            long j23 = ((zx3) it11.next()).a;
                            if (j22 > j23) {
                                j22 = j23;
                            }
                        }
                        long j24 = j20 - j22;
                        if (j24 >= 120000) {
                            ArrayList arrayList18 = new ArrayList();
                            int size10 = arrayList17.size();
                            int i15 = 0;
                            while (i15 < size10) {
                                int i16 = i15 + 1;
                                int size11 = arrayList17.size();
                                int i17 = i16;
                                while (i17 < size11) {
                                    ArrayList arrayList19 = arrayList17;
                                    long j25 = j12;
                                    long j26 = ((zx3) arrayList19.get(i17)).b - ((zx3) arrayList19.get(i15)).b;
                                    if (Math.abs(j26) >= 60000) {
                                        arrayList18.add(Double.valueOf((((zx3) arrayList19.get(i17)).a - ((zx3) arrayList19.get(i15)).a) / j26));
                                    }
                                    i17++;
                                    arrayList17 = arrayList19;
                                    j12 = j25;
                                    j24 = j24;
                                }
                                i15 = i16;
                            }
                            j3 = j12;
                            j4 = j24;
                            arrayList2 = arrayList17;
                            d2 = 1.0d;
                            if (arrayList18.size() >= 3) {
                                dF = f(arrayList18);
                                double dAbs = Math.abs(dF - 1.0d);
                                if (0.005d > dAbs || dAbs > 0.06d) {
                                }
                            }
                            if (dF == d2) {
                                ey3Var = new ey3(j3, arrayList2.size(), d, j10, 1.0d, j11, arrayList15.size());
                            } else {
                                arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
                                size = arrayList2.size();
                                i2 = 0;
                                while (i2 < size) {
                                    Object obj10 = arrayList2.get(i2);
                                    i2++;
                                    zx3 zx3Var = (zx3) obj10;
                                    double d9 = dF;
                                    arrayList3.add(Double.valueOf(zx3Var.a - (((zx3Var.b - j10) * d9) + j10)));
                                    dF = d9;
                                }
                                d3 = dF;
                                dF2 = f(arrayList3);
                                d4 = d(arrayList3, dF2);
                                if (d4 <= d8) {
                                    String.format("%.5f", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                    arrayList2.size();
                                    long j27 = j4 / j18;
                                    ey3Var = new ey3((long) dF2, arrayList2.size(), d4, j10, d3, j11, arrayList15.size());
                                } else {
                                    ey3Var = new ey3(j3, arrayList2.size(), d, j10, 1.0d, j11, arrayList15.size());
                                }
                            }
                            dy3Var = ey3Var;
                        } else {
                            j3 = j12;
                            j4 = j24;
                            arrayList2 = arrayList17;
                            d2 = 1.0d;
                        }
                        dF = d2;
                        if (dF == d2) {
                            ey3Var = new ey3(j3, arrayList2.size(), d, j10, 1.0d, j11, arrayList15.size());
                        } else {
                            arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
                            size = arrayList2.size();
                            i2 = 0;
                            while (i2 < size) {
                                Object obj11 = arrayList2.get(i2);
                                i2++;
                                zx3 zx3Var2 = (zx3) obj11;
                                double d10 = dF;
                                arrayList3.add(Double.valueOf(zx3Var2.a - (((zx3Var2.b - j10) * d10) + j10)));
                                dF = d10;
                            }
                            d3 = dF;
                            dF2 = f(arrayList3);
                            d4 = d(arrayList3, dF2);
                            if (d4 <= d8) {
                                String.format("%.5f", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                                arrayList2.size();
                                long j28 = j4 / j18;
                                ey3Var = new ey3((long) dF2, arrayList2.size(), d4, j10, d3, j11, arrayList15.size());
                            } else {
                                ey3Var = new ey3(j3, arrayList2.size(), d, j10, 1.0d, j11, arrayList15.size());
                            }
                        }
                        dy3Var = ey3Var;
                    }
                } else {
                    dy3Var = new dy3(arrayList9.size(), 0.0d);
                }
            }
        }
        if (!(dy3Var instanceof ey3)) {
            return dy3Var;
        }
        ey3 ey3Var2 = (ey3) dy3Var;
        int i18 = i;
        return new ey3(ey3Var2.a + ((by3) list.get(i18)).a.c, ey3Var2.b, ey3Var2.c, ey3Var2.d, str == null ? "" : str, ey3Var2.f, ey3Var2.g, ey3Var2.h, ((by3) list.get(i18)).a.c);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:219:0x061c -> B:372:0x0627). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:255:0x06f3 -> B:221:0x0629). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:262:0x0716 -> B:261:0x0714). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 22851. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object e(defpackage.l45 r51, defpackage.nj r52, java.util.List r53, int r54, long r55, long r57, java.lang.String r59, long r60, defpackage.q3 r62, defpackage.p43 r63, defpackage.hv0 r64, defpackage.sj0 r65) {
        /*
            Method dump skipped, instruction units count: 2285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly3.e(l45, nj, java.util.List, int, long, long, java.lang.String, long, q3, p43, hv0, sj0):java.lang.Object");
    }
}
