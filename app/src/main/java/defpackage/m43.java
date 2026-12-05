package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.regex.Pattern;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class m43 extends v54 implements rf1 {
    public Object R;
    public IdentityHashMap S;
    public Object T;
    public Object U;
    public Object V;
    public Object W;
    public Object X;
    public ArrayList Y;
    public Object Z;
    public Object a0;
    public Iterator b0;
    public List c0;
    public Iterator d0;
    public m13 e0;
    public File f0;
    public boolean g0;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public long m0;
    public long n0;
    public double o0;
    public int p0;
    public /* synthetic */ Object q0;
    public final /* synthetic */ PlayerActivity r0;
    public final /* synthetic */ String s0;
    public final /* synthetic */ xh3 t0;
    public final /* synthetic */ boolean u0;
    public final /* synthetic */ df1 v0;
    public final /* synthetic */ boolean w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m43(PlayerActivity playerActivity, String str, xh3 xh3Var, boolean z, df1 df1Var, boolean z2, qj0 qj0Var) {
        super(2, qj0Var);
        this.r0 = playerActivity;
        this.s0 = str;
        this.t0 = xh3Var;
        this.u0 = z;
        this.v0 = df1Var;
        this.w0 = z2;
    }

    public static final long d(g43 g43Var) {
        Object next;
        List list = g43Var.b;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a34) next).a <= 45000);
        a34 a34Var = (a34) next;
        if (a34Var == null) {
            a34Var = (a34) ic0.U(list);
        }
        return a34Var.a;
    }

    public static final int f(LinkedHashMap linkedHashMap, g43 g43Var) {
        Collection<List> collectionValues = linkedHashMap.values();
        xv1.e(collectionValues, "<get-values>(...)");
        for (List list : collectionValues) {
            if (list.contains(g43Var)) {
                return list.size();
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final String g(g43 g43Var) {
        int i;
        String strF = sc0.f(g43Var.d, " ", g43Var.f);
        if (t34.a(strF)) {
            return "dvd";
        }
        return (t34.b(strF) || 1 > (i = g43Var.g) || i >= 2010) ? "" : "old";
    }

    public static final long h(List list) {
        Object next;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a34) next).a <= 45000);
        a34 a34Var = (a34) next;
        if (a34Var == null) {
            a34Var = (a34) ic0.U(list);
        }
        return a34Var.a;
    }

    public static final Long j(HashMap map, List list, g43 g43Var) {
        if (map.containsKey(g43Var)) {
            return (Long) map.get(g43Var);
        }
        Long l = null;
        if (list != null) {
            List list2 = g43Var.b;
            ArrayList arrayList = new ArrayList(kc0.B(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((a34) it.next()).a));
            }
            long jMin = Math.min(((Number) ic0.b0(list)).longValue(), ((Number) ic0.b0(arrayList)).longValue());
            List listV = jc0.v(Double.valueOf(0.25d), Double.valueOf(0.5d), Double.valueOf(0.75d));
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listV.iterator();
            while (it2.hasNext()) {
                List list3 = list;
                z24 z24VarD = t76.d(list3, arrayList, (long) (jMin * ((Number) it2.next()).doubleValue()), 15000L);
                Long lValueOf = z24VarD != null ? Long.valueOf(z24VarD.a) : null;
                if (lValueOf != null) {
                    arrayList2.add(lValueOf);
                }
                list = list3;
            }
            if (!arrayList2.isEmpty()) {
                l = (Long) ic0.n0(arrayList2).get(arrayList2.size() / 2);
            }
        }
        map.put(g43Var, l);
        return l;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0237  */
    /* JADX WARN: Code duplicated, block: B:104:0x0254  */
    /* JADX WARN: Code duplicated, block: B:105:0x025b  */
    /* JADX WARN: Code duplicated, block: B:107:0x025e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0270  */
    /* JADX WARN: Code duplicated, block: B:114:0x0286  */
    /* JADX WARN: Code duplicated, block: B:116:0x028b  */
    /* JADX WARN: Code duplicated, block: B:124:0x02a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:127:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:128:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:130:0x02be  */
    /* JADX WARN: Code duplicated, block: B:141:0x02f1 A[LOOP:0: B:59:0x0105->B:141:0x02f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:147:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x0261 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x010b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0129  */
    /* JADX WARN: Code duplicated, block: B:68:0x0139  */
    /* JADX WARN: Code duplicated, block: B:69:0x013c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0153  */
    /* JADX WARN: Code duplicated, block: B:74:0x015a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0162  */
    /* JADX WARN: Code duplicated, block: B:79:0x0190  */
    /* JADX WARN: Code duplicated, block: B:80:0x0195  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e8 A[LOOP:2: B:96:0x01e2->B:98:0x01e8, LOOP_END] */
    public static final double k(xh3 xh3Var, HashMap map, double d, PlayerActivity playerActivity, LinkedHashMap linkedHashMap, HashMap map2, List list, HashMap map3, List list2, g43 g43Var) {
        double d2;
        Object objA;
        Iterator it;
        double d3;
        String strG;
        boolean zFind;
        StreamSource streamSource;
        String provider;
        boolean zFind2;
        Long lJ;
        boolean z;
        double dAbs;
        double d4;
        double dLog10;
        MovieInfo movieInfo;
        String title;
        Object obj;
        ArrayList arrayList;
        Iterator it2;
        long jMin;
        ArrayList arrayList2;
        Iterator it3;
        Long l;
        z24 z24VarD;
        Long lValueOf;
        double d5;
        double d6;
        List list3 = g43Var.b;
        String str = g43Var.d;
        long j = ((a34) ic0.b0(list3)).b;
        long j2 = xh3Var.R;
        double d7 = 0.0d;
        if (j2 > 0) {
            long j3 = j - j2;
            double d8 = (j3 >= 0 ? j3 : 0L) / 1000.0d;
            long j4 = j2 - j;
            if (j4 < 0) {
                j4 = 0;
            }
            double d9 = j4 / 1000.0d;
            double d10 = d8 > 1.0d ? (d8 * 20.0d) + 120.0d : d8 * 4.0d;
            if (d9 > 600.0d) {
                d9 = 600.0d;
            }
            d2 = (d9 * 0.4d) + d10 + 0.0d;
        } else {
            d2 = 0.0d;
        }
        Object objValueOf = map.get(g43Var);
        if (objValueOf == null) {
            try {
                ArrayList arrayList3 = new ArrayList(kc0.B(list3, 10));
                for (Iterator it4 = list3.iterator(); it4.hasNext(); it4 = it4) {
                    arrayList3.add(Long.valueOf(((a34) it4.next()).a));
                }
                j34 j34VarA = jk5.a(arrayList3);
                objA = j34VarA != null ? Double.valueOf(j34VarA.a) : null;
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            Double d11 = (Double) objA;
            objValueOf = Double.valueOf(d11 != null ? d11.doubleValue() : 0.0d);
            map.put(g43Var, objValueOf);
        }
        double dDoubleValue = ((Number) objValueOf).doubleValue();
        if (d <= 1.0d || dDoubleValue <= 1.0d || jk5.c(dDoubleValue, d) == null) {
            if (d > 1.0d && dDoubleValue <= 1.0d) {
                double d12 = g43Var.c;
                d6 = (d12 > 1.0d && Math.abs(d12 - d) > 0.5d) ? 150.0d : 400.0d;
            }
            Collection collectionValues = linkedHashMap.values();
            xv1.e(collectionValues, "<get-values>(...)");
            for (Object obj2 : collectionValues) {
                if (((List) obj2).contains(g43Var)) {
                    xv1.e(obj2, "first(...)");
                    it = ((Iterable) obj2).iterator();
                    while (it.hasNext()) {
                        if (g((g43) it.next()).length() == 0) {
                            d5 = 1.0d;
                        } else {
                            d5 = 0.25d;
                        }
                        d7 += d5;
                    }
                    d3 = d2 - (d7 * 25.0d);
                    strG = g(g43Var);
                    if (strG.equals("dvd")) {
                        d3 += 250.0d;
                    } else if (strG.equals("old")) {
                        d3 += 120.0d;
                    }
                    String lowerCase = sc0.f(str, " ", g43Var.f).toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase, "toLowerCase(...)");
                    Pattern patternCompile = Pattern.compile("web[-. _]?(dl|rip)|\\bweb\\b|amzn|\\bnf\\b|dsnp|hmax|atvp|itunes|netflix");
                    xv1.e(patternCompile, "compile(...)");
                    zFind = patternCompile.matcher(lowerCase).find();
                    streamSource = playerActivity.D0;
                    if (streamSource != null) {
                        provider = streamSource.getProvider();
                    } else {
                        provider = null;
                    }
                    boolean zA = xv1.a(provider, "Cinejoy");
                    Pattern patternCompile2 = Pattern.compile("hdtv|hd[-. ]?tv");
                    xv1.e(patternCompile2, "compile(...)");
                    zFind2 = patternCompile2.matcher(lowerCase).find();
                    if (!zFind && !zA) {
                        d3 -= 45.0d;
                    } else if (zFind2) {
                        d3 += 45.0d;
                    }
                    lJ = j(map2, list, g43Var);
                    if (lJ == null) {
                        obj = map3.get(g43Var);
                        if (obj == null) {
                            if (list2 == null) {
                                z = zFind;
                            } else {
                                arrayList = new ArrayList(kc0.B(list3, 10));
                                it2 = list3.iterator();
                                while (it2.hasNext()) {
                                    arrayList.add(Long.valueOf(((a34) it2.next()).a));
                                }
                                jMin = Math.min(((Number) ic0.b0(list2)).longValue(), ((Number) ic0.b0(arrayList)).longValue());
                                List listV = jc0.v(Double.valueOf(0.25d), Double.valueOf(0.5d), Double.valueOf(0.75d));
                                arrayList2 = new ArrayList();
                                it3 = listV.iterator();
                                while (it3.hasNext()) {
                                    ArrayList arrayList4 = arrayList;
                                    boolean z2 = zFind;
                                    z24VarD = t76.d(list2, arrayList4, (long) (jMin * ((Number) it3.next()).doubleValue()), 15000L);
                                    if (z24VarD != null) {
                                        lValueOf = Long.valueOf(z24VarD.a);
                                    } else {
                                        lValueOf = null;
                                    }
                                    if (lValueOf != null) {
                                        arrayList2.add(lValueOf);
                                    }
                                    zFind = z2;
                                    arrayList = arrayList4;
                                }
                                z = zFind;
                                if (arrayList2.isEmpty()) {
                                    l = (Long) ic0.n0(arrayList2).get(arrayList2.size() / 2);
                                }
                                map3.put(g43Var, l);
                                obj = l;
                            }
                            l = null;
                            map3.put(g43Var, l);
                            obj = l;
                        } else {
                            z = zFind;
                        }
                        lJ = (Long) obj;
                    } else {
                        z = zFind;
                    }
                    if (!z && !zA && (lJ == null || Math.abs(lJ.longValue()) <= 2500)) {
                        d3 -= 120.0d;
                    } else if (lJ != null) {
                        dAbs = Math.abs(lJ.longValue()) / 1000.0d;
                        if (dAbs <= 0.4d) {
                            d4 = -120.0d;
                        } else {
                            if (dAbs > 30.0d) {
                                dAbs = 30.0d;
                            }
                            d4 = dAbs * 40.0d;
                        }
                        d3 += d4;
                    }
                    dLog10 = d3 - (Math.log10(((double) g43Var.e) + 1.0d) * 12.0d);
                    movieInfo = playerActivity.c3;
                    if (movieInfo != null || (title = movieInfo.getTitle()) == null || c24.J(str)) {
                        return dLog10;
                    }
                    fc4 fc4Var = fc4.a;
                    return dLog10 - (fc4.c(fc4.a(title), fc4.a(str)) * 30.0d);
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        d2 += d6;
        Collection collectionValues2 = linkedHashMap.values();
        xv1.e(collectionValues2, "<get-values>(...)");
        while (r0.hasNext()) {
            if (((List) obj2).contains(g43Var)) {
                xv1.e(obj2, "first(...)");
                it = ((Iterable) obj2).iterator();
                while (it.hasNext()) {
                    if (g((g43) it.next()).length() == 0) {
                        d5 = 1.0d;
                    } else {
                        d5 = 0.25d;
                    }
                    d7 += d5;
                }
                d3 = d2 - (d7 * 25.0d);
                strG = g(g43Var);
                if (strG.equals("dvd")) {
                    d3 += 250.0d;
                } else if (strG.equals("old")) {
                    d3 += 120.0d;
                }
                String lowerCase2 = sc0.f(str, " ", g43Var.f).toLowerCase(Locale.ROOT);
                xv1.e(lowerCase2, "toLowerCase(...)");
                Pattern patternCompile3 = Pattern.compile("web[-. _]?(dl|rip)|\\bweb\\b|amzn|\\bnf\\b|dsnp|hmax|atvp|itunes|netflix");
                xv1.e(patternCompile3, "compile(...)");
                zFind = patternCompile3.matcher(lowerCase2).find();
                streamSource = playerActivity.D0;
                if (streamSource != null) {
                    provider = streamSource.getProvider();
                } else {
                    provider = null;
                }
                boolean zA2 = xv1.a(provider, "Cinejoy");
                Pattern patternCompile4 = Pattern.compile("hdtv|hd[-. ]?tv");
                xv1.e(patternCompile4, "compile(...)");
                zFind2 = patternCompile4.matcher(lowerCase2).find();
                if (!zFind) {
                    if (zFind2) {
                        d3 += 45.0d;
                    }
                } else if (zFind2) {
                    d3 += 45.0d;
                }
                lJ = j(map2, list, g43Var);
                if (lJ == null) {
                    obj = map3.get(g43Var);
                    if (obj == null) {
                        if (list2 == null) {
                            z = zFind;
                        } else {
                            arrayList = new ArrayList(kc0.B(list3, 10));
                            it2 = list3.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(Long.valueOf(((a34) it2.next()).a));
                            }
                            jMin = Math.min(((Number) ic0.b0(list2)).longValue(), ((Number) ic0.b0(arrayList)).longValue());
                            List listV2 = jc0.v(Double.valueOf(0.25d), Double.valueOf(0.5d), Double.valueOf(0.75d));
                            arrayList2 = new ArrayList();
                            it3 = listV2.iterator();
                            while (it3.hasNext()) {
                                ArrayList arrayList5 = arrayList;
                                boolean z3 = zFind;
                                z24VarD = t76.d(list2, arrayList5, (long) (jMin * ((Number) it3.next()).doubleValue()), 15000L);
                                if (z24VarD != null) {
                                    lValueOf = Long.valueOf(z24VarD.a);
                                } else {
                                    lValueOf = null;
                                }
                                if (lValueOf != null) {
                                    arrayList2.add(lValueOf);
                                }
                                zFind = z3;
                                arrayList = arrayList5;
                            }
                            z = zFind;
                            if (arrayList2.isEmpty()) {
                                l = (Long) ic0.n0(arrayList2).get(arrayList2.size() / 2);
                            }
                            map3.put(g43Var, l);
                            obj = l;
                        }
                        l = null;
                        map3.put(g43Var, l);
                        obj = l;
                    } else {
                        z = zFind;
                    }
                    lJ = (Long) obj;
                } else {
                    z = zFind;
                }
                if (!z) {
                    if (lJ != null) {
                        dAbs = Math.abs(lJ.longValue()) / 1000.0d;
                        if (dAbs <= 0.4d) {
                            d4 = -120.0d;
                        } else {
                            if (dAbs > 30.0d) {
                                dAbs = 30.0d;
                            }
                            d4 = dAbs * 40.0d;
                        }
                        d3 += d4;
                    }
                } else if (lJ != null) {
                    dAbs = Math.abs(lJ.longValue()) / 1000.0d;
                    if (dAbs <= 0.4d) {
                        d4 = -120.0d;
                    } else {
                        if (dAbs > 30.0d) {
                            dAbs = 30.0d;
                        }
                        d4 = dAbs * 40.0d;
                    }
                    d3 += d4;
                }
                dLog10 = d3 - (Math.log10(((double) g43Var.e) + 1.0d) * 12.0d);
                movieInfo = playerActivity.c3;
                return movieInfo != null ? dLog10 : dLog10;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object l(xh3 xh3Var, PlayerActivity playerActivity, boolean z, IdentityHashMap identityHashMap, String str, sj0 sj0Var) {
        k43 k43Var;
        xh3 xh3Var2;
        a34 a34Var;
        double d;
        if (sj0Var instanceof k43) {
            k43Var = (k43) sj0Var;
            int i = k43Var.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                k43Var.X = i - Integer.MIN_VALUE;
            } else {
                k43Var = new k43(sj0Var);
            }
        } else {
            k43Var = new k43(sj0Var);
        }
        Object objL0 = k43Var.W;
        Object obj = tk0.R;
        int i2 = k43Var.X;
        if (i2 == 0) {
            o56.d(objL0);
            if (xh3Var.R < 0) {
                k43Var.R = xh3Var;
                k43Var.S = identityHashMap;
                k43Var.T = str;
                k43Var.U = xh3Var;
                k43Var.V = z;
                k43Var.X = 1;
                mi3 mi3Var = PlayerActivity.b9;
                objL0 = playerActivity.L0(15000L, k43Var);
                if (objL0 == obj) {
                    return obj;
                }
                xh3Var2 = xh3Var;
            }
            if (xh3Var.R <= 0) {
                return Boolean.TRUE;
            }
            a34Var = (a34) ic0.c0(n(identityHashMap, str));
            if (a34Var != null) {
                return Boolean.FALSE;
            }
            long j = a34Var.b;
            if (z) {
                d = 0.82d;
            } else {
                d = 0.55d;
            }
            double d2 = j;
            double d3 = xh3Var.R;
            return Boolean.valueOf(d2 > 1.03d * d3 && d2 >= d3 * d);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z = k43Var.V;
        xh3Var = k43Var.U;
        str = k43Var.T;
        identityHashMap = k43Var.S;
        xh3Var2 = k43Var.R;
        o56.d(objL0);
        xh3Var.R = ((Number) objL0).longValue();
        xh3Var = xh3Var2;
        if (xh3Var.R <= 0) {
            return Boolean.TRUE;
        }
        a34Var = (a34) ic0.c0(n(identityHashMap, str));
        if (a34Var != null) {
            return Boolean.FALSE;
        }
        long j2 = a34Var.b;
        if (z) {
            d = 0.82d;
        } else {
            d = 0.55d;
        }
        double d4 = j2;
        double d5 = xh3Var.R;
        return Boolean.valueOf(d4 > 1.03d * d5 && d4 >= d5 * d);
    }

    public static final List n(IdentityHashMap identityHashMap, String str) {
        List list;
        synchronized (identityHashMap) {
            list = (List) identityHashMap.get(str);
        }
        if (list != null) {
            return list;
        }
        mi3 mi3Var = b34.k;
        ArrayList arrayListE = w76.e(str);
        synchronized (identityHashMap) {
            identityHashMap.put(str, arrayListE);
        }
        return arrayListE;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00dd, code lost:
    
        if (r4 == r6) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object o(defpackage.xh3 r16, org.clipbox.player.ui.PlayerActivity r17, java.util.IdentityHashMap r18, boolean r19, java.io.File r20, boolean r21, defpackage.sj0 r22) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m43.o(xh3, org.clipbox.player.ui.PlayerActivity, java.util.IdentityHashMap, boolean, java.io.File, boolean, sj0):java.lang.Object");
    }

    public static /* synthetic */ Object p(xh3 xh3Var, PlayerActivity playerActivity, IdentityHashMap identityHashMap, boolean z, File file, m43 m43Var) {
        return o(xh3Var, playerActivity, identityHashMap, z, file, false, m43Var);
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        m43 m43Var = new m43(this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, qj0Var);
        m43Var.q0 = obj;
        return m43Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((m43) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:226:0x0793 -> B:227:0x079c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:260:0x087c -> B:261:0x0882). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:387:0x0cde -> B:388:0x0cff). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:428:0x0eec -> B:429:0x0eff). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 68901. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r68) {
        /*
            Method dump skipped, instruction units count: 6890
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m43.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
