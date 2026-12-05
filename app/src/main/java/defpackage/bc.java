package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.scraper.MovieInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bc {
    public static final bc a = new bc();
    public static final HashMap b = new HashMap();
    public static final HashMap c = new HashMap();
    public static final jo2 d = new jo2();
    public static final Set e = cu3.i("TV", "TV_SHORT", "ONA");

    public static final rb a(int i, String str, String str2) {
        tw1 tw1VarT;
        ck3 ck3Var = new ck3();
        ck3Var.h("https://" + ez3.a("anizip") + "/mappings?" + str);
        ck3Var.d("Accept", "application/json");
        dk3 dk3VarB = ck3Var.b();
        ConcurrentHashMap concurrentHashMap = v04.a;
        ul3 ul3VarG = v04.c().b(dk3VarB).g();
        try {
            int i2 = ul3VarG.U;
            k21 k21Var = k21.R;
            if (i2 == 404) {
                rb rbVar = new rb(new qb(null, null), k21Var);
                ul3VarG.close();
                return rbVar;
            }
            if (!ul3VarG.f()) {
                ul3VarG.close();
                return null;
            }
            wl3 wl3Var = ul3VarG.X;
            String strQ = wl3Var != null ? wl3Var.q() : null;
            if (strQ == null) {
                strQ = "";
            }
            tw1 tw1Var = new tw1(strQ);
            tw1 tw1VarT2 = tw1Var.t("mappings");
            if (tw1VarT2 == null) {
                rb rbVar2 = new rb(new qb(null, null), k21Var);
                ul3VarG.close();
                return rbVar2;
            }
            int iR = tw1VarT2.r(0, "mal_id");
            Integer numValueOf = Integer.valueOf(iR);
            if (iR <= 0) {
                numValueOf = null;
            }
            int iR2 = tw1VarT2.r(0, "anilist_id");
            Integer numValueOf2 = Integer.valueOf(iR2);
            if (iR2 <= 0) {
                numValueOf2 = null;
            }
            qb qbVar = new qb(numValueOf, numValueOf2);
            if (xv1.a(tw1VarT2.w("themoviedb_id", ""), str2)) {
                if ((numValueOf == null && numValueOf2 == null) ? false : true) {
                    tw1 tw1VarT3 = tw1Var.t("episodes");
                    if (tw1VarT3 == null) {
                        rb rbVar3 = new rb(qbVar, k21Var);
                        ul3VarG.close();
                        return rbVar3;
                    }
                    HashMap map = new HashMap();
                    Iterator itN = tw1VarT3.n();
                    xv1.e(itN, "keys(...)");
                    while (itN.hasNext()) {
                        String str3 = (String) itN.next();
                        xv1.c(str3);
                        Integer numK = j24.k(str3);
                        if (numK != null && (tw1VarT = tw1VarT3.t(str3)) != null && tw1VarT.r(-1, "seasonNumber") == i) {
                            int iR3 = tw1VarT.r(0, "episodeNumber");
                            Integer numValueOf3 = Integer.valueOf(iR3);
                            if (iR3 <= 0) {
                                numValueOf3 = null;
                            }
                            if (numValueOf3 != null) {
                                map.put(numValueOf3, numK);
                            }
                        }
                    }
                    rb rbVar4 = new rb(qbVar, map);
                    ul3VarG.close();
                    return rbVar4;
                }
            }
            rb rbVar5 = new rb(qbVar, k21Var);
            ul3VarG.close();
            return rbVar5;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(ul3VarG, th);
                throw th2;
            }
        }
    }

    public static qw2 d(String str) {
        Object objA;
        try {
            tw1 tw1Var = new tw1(str);
            rw1 rw1VarH = tw1Var.h("p");
            Long lValueOf = Long.valueOf(tw1Var.j("t"));
            mv1 mv1VarH = q46.h(0, rw1VarH.R.size());
            ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
            Iterator it = mv1VarH.iterator();
            while (((lv1) it).T) {
                tw1 tw1VarF = rw1VarH.f(((lv1) it).nextInt());
                tw1 tw1VarI = tw1VarF.i("e");
                int iR = tw1VarF.r(0, "m");
                Integer numValueOf = Integer.valueOf(iR);
                if (iR <= 0) {
                    numValueOf = null;
                }
                int iR2 = tw1VarF.r(0, "a");
                Integer numValueOf2 = Integer.valueOf(iR2);
                if (iR2 <= 0) {
                    numValueOf2 = null;
                }
                qb qbVar = new qb(numValueOf, numValueOf2);
                Iterator itN = tw1VarI.n();
                xv1.e(itN, "keys(...)");
                vr3 vr3VarB = as3.b(itN);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (String str2 : (nh0) vr3VarB) {
                    xv1.c(str2);
                    linkedHashMap.put(Integer.valueOf(Integer.parseInt(str2)), Integer.valueOf(tw1VarI.g(str2)));
                }
                arrayList.add(new rb(qbVar, linkedHashMap));
            }
            objA = new qw2(lValueOf, arrayList);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        return (qw2) (objA instanceof dm3 ? null : objA);
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, java.util.Map] */
    public static String f(qw2 qw2Var) {
        tw1 tw1Var = new tw1();
        tw1Var.y(Long.valueOf(((Number) qw2Var.R).longValue()), "t");
        Iterable<rb> iterable = (Iterable) qw2Var.S;
        ArrayList arrayList = new ArrayList(kc0.B(iterable, 10));
        for (rb rbVar : iterable) {
            tw1 tw1Var2 = new tw1();
            Integer num = rbVar.a.a;
            tw1Var2.y(Integer.valueOf(num != null ? num.intValue() : 0), "m");
            Integer num2 = rbVar.a.b;
            tw1Var2.y(Integer.valueOf(num2 != null ? num2.intValue() : 0), "a");
            ?? r2 = rbVar.b;
            LinkedHashMap linkedHashMap = new LinkedHashMap(q82.c(r2.size()));
            for (Map.Entry entry : r2.entrySet()) {
                linkedHashMap.put(String.valueOf(((Number) entry.getKey()).intValue()), entry.getValue());
            }
            tw1Var2.y(new tw1(linkedHashMap), "e");
            arrayList.add(tw1Var2);
        }
        tw1Var.y(new rw1((Collection) arrayList), "p");
        String string = tw1Var.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00db  */
    /* JADX WARN: Code duplicated, block: B:74:0x0105  */
    /* JADX WARN: Code duplicated, block: B:77:0x010c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0111  */
    /* JADX WARN: Code duplicated, block: B:83:0x011b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0130  */
    /* JADX WARN: Code duplicated, block: B:86:0x013c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code duplicated, block: B:91:0x0143  */
    /* JADX WARN: Code duplicated, block: B:95:0x014f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0154  */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.Map] */
    public final Object b(Context context, MovieInfo movieInfo, sj0 sj0Var) {
        yb ybVar;
        bc bcVar;
        int iIntValue;
        int iIntValue2;
        Throwable th;
        int i;
        int i2;
        qb qbVar;
        Object objA;
        Throwable thA;
        List list;
        Iterator it;
        pb pbVar;
        qb qbVar2;
        rb rbVar;
        Integer num;
        if (sj0Var instanceof yb) {
            ybVar = (yb) sj0Var;
            int i3 = ybVar.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ybVar.Y = i3 - Integer.MIN_VALUE;
            } else {
                ybVar = new yb(this, sj0Var);
            }
        } else {
            ybVar = new yb(this, sj0Var);
        }
        yb ybVar2 = ybVar;
        Object objC = ybVar2.W;
        tk0 tk0Var = tk0.R;
        int i4 = ybVar2.Y;
        int iIntValue3 = 1;
        if (i4 == 0) {
            o56.d(objC);
            String tmdbId = movieInfo.getTmdbId();
            ybVar2.R = this;
            ybVar2.S = context;
            ybVar2.T = movieInfo;
            ybVar2.Y = 1;
            objC = c(context, tmdbId, ybVar2);
            if (objC != tk0Var) {
                bcVar = this;
            }
            return tk0Var;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = ybVar2.V;
            i = ybVar2.U;
            qbVar = (qb) ybVar2.R;
            try {
                o56.d(objC);
                objA = (List) objC;
            } catch (Throwable th2) {
                th = th2;
                objA = o56.a(th);
            }
            thA = em3.a(objA);
            if (thA != null) {
                thA.getMessage();
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            list = (List) objA;
            if (list != null) {
                it = list.iterator();
                do {
                    if (it.hasNext()) {
                        pbVar = null;
                        break;
                    }
                    rbVar = (rb) it.next();
                    num = (Integer) rbVar.b.get(new Integer(i2));
                    if (num != null) {
                        pbVar = new pb(rbVar.a, num.intValue());
                    } else {
                        pbVar = null;
                    }
                } while (pbVar == null);
                if (pbVar != null) {
                    qbVar2 = pbVar.a;
                    if (xv1.a(qbVar2, qbVar) || pbVar.b != i2) {
                        Integer num2 = qbVar2.b;
                    }
                    return pbVar;
                }
            }
            if (i <= 1) {
                return new pb(qbVar, i2);
            }
            return null;
        }
        movieInfo = ybVar2.T;
        context = (Context) ybVar2.S;
        bcVar = (bc) ybVar2.R;
        o56.d(objC);
        qb qbVar3 = (qb) objC;
        if (qbVar3 != null) {
            if (!xv1.a(movieInfo.getType(), "tv")) {
                Integer episode = movieInfo.getEpisode();
                if (episode != null) {
                    Integer num3 = episode.intValue() > 0 ? episode : null;
                    if (num3 != null) {
                        iIntValue3 = num3.intValue();
                    }
                }
                return new pb(qbVar3, iIntValue3);
            }
            String tmdbId2 = movieInfo.getTmdbId();
            String string = tmdbId2 != null ? c24.p0(tmdbId2).toString() : null;
            if (string == null) {
                string = "";
            }
            String str = string;
            Integer season = movieInfo.getSeason();
            if (season == null) {
                iIntValue = 1;
            } else {
                if (season.intValue() <= 0) {
                    season = null;
                }
                if (season != null) {
                    iIntValue = season.intValue();
                } else {
                    iIntValue = 1;
                }
            }
            Integer episode2 = movieInfo.getEpisode();
            if (episode2 == null) {
                iIntValue2 = 1;
            } else {
                if (episode2.intValue() <= 0) {
                    episode2 = null;
                }
                if (episode2 != null) {
                    iIntValue2 = episode2.intValue();
                } else {
                    iIntValue2 = 1;
                }
            }
            try {
                ybVar2.R = qbVar3;
                ybVar2.S = str;
                ybVar2.T = null;
                ybVar2.U = iIntValue;
                ybVar2.V = iIntValue2;
                ybVar2.Y = 2;
                objC = bcVar.e(context, str, iIntValue, iIntValue2, qbVar3, ybVar2);
                if (objC != tk0Var) {
                    i = iIntValue;
                    i2 = iIntValue2;
                    qbVar = qbVar3;
                    objA = (List) objC;
                    thA = em3.a(objA);
                    if (thA != null) {
                        thA.getMessage();
                    }
                    if (objA instanceof dm3) {
                        objA = null;
                    }
                    list = (List) objA;
                    if (list != null) {
                        it = list.iterator();
                        do {
                            if (it.hasNext()) {
                                pbVar = null;
                                break;
                            }
                            rbVar = (rb) it.next();
                            num = (Integer) rbVar.b.get(new Integer(i2));
                            if (num != null) {
                                pbVar = new pb(rbVar.a, num.intValue());
                            } else {
                                pbVar = null;
                            }
                        } while (pbVar == null);
                        if (pbVar != null) {
                            qbVar2 = pbVar.a;
                            if (xv1.a(qbVar2, qbVar)) {
                                Integer num4 = qbVar2.b;
                            } else {
                                Integer num5 = qbVar2.b;
                            }
                            return pbVar;
                        }
                    }
                    if (i <= 1) {
                        return new pb(qbVar, i2);
                    }
                }
                return tk0Var;
            } catch (Throwable th3) {
                th = th3;
                i = iIntValue;
                i2 = iIntValue2;
                qbVar = qbVar3;
                objA = o56.a(th);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [qj0] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4 */
    public final Object c(Context context, String str, sj0 sj0Var) {
        zb zbVar;
        String string;
        String str2;
        SharedPreferences sharedPreferences;
        if (sj0Var instanceof zb) {
            zbVar = (zb) sj0Var;
            int i = zbVar.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                zbVar.V = i - Integer.MIN_VALUE;
            } else {
                zbVar = new zb(this, sj0Var);
            }
        } else {
            zbVar = new zb(this, sj0Var);
        }
        Object obj = zbVar.T;
        tk0 tk0Var = tk0.R;
        int i2 = zbVar.V;
        ?? r7 = 0;
        r7 = 0;
        if (i2 == 0) {
            o56.d(obj);
            if (str != null && (string = c24.p0(str).toString()) != null) {
                if (c24.J(string)) {
                    string = null;
                }
                if (string != null) {
                    HashMap map = b;
                    synchronized (map) {
                        if (map.containsKey(string)) {
                            return map.get(string);
                        }
                        SharedPreferences sharedPreferences2 = context.getApplicationContext().getSharedPreferences("anime_ids", 0);
                        String string2 = sharedPreferences2.getString(string, null);
                        if (string2 != null) {
                            if (!k24.u(string2, "none", false)) {
                                if (!k24.u(string2, "none", false)) {
                                    List listA0 = c24.a0(string2, new String[]{":"}, 0, 6);
                                    String str3 = (String) ic0.W(0, listA0);
                                    Integer numK = str3 != null ? j24.k(str3) : null;
                                    String str4 = (String) ic0.W(1, listA0);
                                    Integer numK2 = str4 != null ? j24.k(str4) : null;
                                    qb qbVar = new qb(numK, numK2);
                                    if (numK != null || numK2 != null) {
                                        r7 = qbVar;
                                    }
                                }
                                synchronized (map) {
                                    map.put(string, r7);
                                }
                                return r7;
                            }
                            Long l = j24.l(c24.e0(string2, ':', ""));
                            long jLongValue = l != null ? l.longValue() : 0L;
                            long jCurrentTimeMillis = (System.currentTimeMillis() / ((long) 1000)) - jLongValue;
                            if (jLongValue > 0 && jCurrentTimeMillis < 1209600) {
                                synchronized (map) {
                                    map.put(string, null);
                                }
                                return null;
                            }
                        }
                        zbVar.R = string;
                        zbVar.S = sharedPreferences2;
                        zbVar.V = 1;
                        Object objG = l46.g(jw0.b, new xb(string, r7, 0), zbVar);
                        if (objG == tk0Var) {
                            return tk0Var;
                        }
                        str2 = string;
                        obj = objG;
                        sharedPreferences = sharedPreferences2;
                    }
                }
            }
            return null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        sharedPreferences = zbVar.S;
        str2 = zbVar.R;
        o56.d(obj);
        vb vbVar = (vb) obj;
        if (!(vbVar instanceof tb)) {
            if (!xv1.a(vbVar, ub.a)) {
                if (!xv1.a(vbVar, sb.a)) {
                    throw new ke0();
                }
                return null;
            }
            sharedPreferences.edit().putString(str2, "none:" + (System.currentTimeMillis() / ((long) 1000))).apply();
            HashMap map2 = b;
            synchronized (map2) {
                map2.put(str2, null);
            }
            return null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        tb tbVar = (tb) vbVar;
        qb qbVar2 = tbVar.a;
        Object obj2 = qbVar2.a;
        if (obj2 == null) {
            obj2 = "";
        }
        Object obj3 = qbVar2.b;
        if (obj3 == null) {
            obj3 = "";
        }
        editorEdit.putString(str2, obj2 + ":" + obj3).apply();
        HashMap map3 = b;
        synchronized (map3) {
            map3.put(str2, ((tb) vbVar).a);
        }
        return tbVar.a;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x015f A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:13:0x003f, B:63:0x015b, B:65:0x015f, B:66:0x016b, B:68:0x016f, B:69:0x0170, B:71:0x0181, B:72:0x0182, B:74:0x0185, B:76:0x018b, B:67:0x016c), top: B:87:0x003f, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0183  */
    /* JADX WARN: Code duplicated, block: B:76:0x018b A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #1 {all -> 0x0044, blocks: (B:13:0x003f, B:63:0x015b, B:65:0x015f, B:66:0x016b, B:68:0x016f, B:69:0x0170, B:71:0x0181, B:72:0x0182, B:74:0x0185, B:76:0x018b, B:67:0x016c), top: B:87:0x003f, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:85:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.lang.Object, java.util.Map] */
    public final Object e(Context context, String str, int i, int i2, qb qbVar, sj0 sj0Var) throws Throwable {
        ac acVar;
        String str2;
        qb qbVar2;
        int i3;
        Context context2;
        int i4;
        go2 go2Var;
        go2 go2Var2;
        qw2 qw2Var;
        qw2 qw2VarD;
        String str3;
        SharedPreferences sharedPreferences;
        qw2 qw2Var2;
        long j;
        HashMap map;
        List list;
        qw2 qw2Var3;
        HashMap map2;
        if (sj0Var instanceof ac) {
            acVar = (ac) sj0Var;
            int i5 = acVar.a0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                acVar.a0 = i5 - Integer.MIN_VALUE;
            } else {
                acVar = new ac(this, sj0Var);
            }
        } else {
            acVar = new ac(this, sj0Var);
        }
        Object obj = acVar.Y;
        tk0 tk0Var = tk0.R;
        int i6 = acVar.a0;
        try {
            if (i6 == 0) {
                o56.d(obj);
                jo2 jo2Var = d;
                acVar.R = context;
                str2 = str;
                acVar.S = str2;
                qbVar2 = qbVar;
                acVar.T = qbVar2;
                acVar.U = jo2Var;
                i3 = i;
                acVar.V = i3;
                acVar.W = i2;
                acVar.a0 = 1;
                if (jo2Var.d(acVar) != tk0Var) {
                    context2 = context;
                    i4 = i2;
                    go2Var = jo2Var;
                }
                return tk0Var;
            }
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = acVar.X;
                qw2Var2 = (qw2) acVar.U;
                sharedPreferences = (SharedPreferences) acVar.T;
                str3 = acVar.S;
                go2Var2 = (go2) acVar.R;
                try {
                    o56.d(obj);
                    list = (List) obj;
                    if (list != null) {
                        qw2Var3 = new qw2(new Long(j), list);
                        map2 = c;
                        synchronized (map2) {
                            map2.put(str3, qw2Var3);
                        }
                        sharedPreferences.edit().putString(str3, f(qw2Var3)).apply();
                    } else if (qw2Var2 != null || (list = (List) qw2Var2.S) == null) {
                        list = j21.R;
                    }
                    go2Var = go2Var2;
                    ((jo2) go2Var).e(null);
                    return list;
                } catch (Throwable th) {
                    th = th;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
            }
            i4 = acVar.W;
            int i7 = acVar.V;
            go2 go2Var3 = (go2) acVar.U;
            qbVar2 = (qb) acVar.T;
            String str4 = acVar.S;
            context2 = (Context) acVar.R;
            o56.d(obj);
            i3 = i7;
            go2Var = go2Var3;
            str2 = str4;
            String str5 = "s|" + str2 + "|" + i3;
            long jCurrentTimeMillis = System.currentTimeMillis();
            SharedPreferences sharedPreferences2 = context2.getApplicationContext().getSharedPreferences("anime_ids", 0);
            HashMap map3 = c;
            synchronized (map3) {
                qw2Var = (qw2) map3.get(str5);
            }
            if (qw2Var == null) {
                String string = sharedPreferences2.getString(str5, null);
                qw2VarD = string != null ? d(string) : null;
            } else {
                qw2VarD = qw2Var;
            }
            if (qw2VarD != null) {
                Iterable iterable = (Iterable) qw2VarD.S;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((rb) it.next()).b.containsKey(new Integer(i4))) {
                            }
                        }
                        map = c;
                        synchronized (map) {
                            map.put(str5, qw2VarD);
                        }
                        list = (List) qw2VarD.S;
                        ((jo2) go2Var).e(null);
                        return list;
                    }
                }
                if (jCurrentTimeMillis - ((Number) qw2VarD.R).longValue() < 600000) {
                    map = c;
                    synchronized (map) {
                        map.put(str5, qw2VarD);
                        list = (List) qw2VarD.S;
                    }
                }
                ((jo2) go2Var).e(null);
                return list;
            }
            acVar.R = go2Var;
            acVar.S = str5;
            acVar.T = sharedPreferences2;
            acVar.U = qw2VarD;
            acVar.X = jCurrentTimeMillis;
            acVar.a0 = 2;
            Object objG = l46.g(jw0.b, new wb(qbVar2, str2, i3, i4, null), acVar);
            if (objG != tk0Var) {
                go2 go2Var4 = go2Var;
                str3 = str5;
                obj = objG;
                go2Var2 = go2Var4;
                sharedPreferences = sharedPreferences2;
                qw2Var2 = qw2VarD;
                j = jCurrentTimeMillis;
                list = (List) obj;
                if (list != null) {
                    qw2Var3 = new qw2(new Long(j), list);
                    map2 = c;
                    synchronized (map2) {
                        map2.put(str3, qw2Var3);
                        sharedPreferences.edit().putString(str3, f(qw2Var3)).apply();
                    }
                } else if (qw2Var2 != null) {
                    list = j21.R;
                } else {
                    list = j21.R;
                }
                go2Var = go2Var2;
                ((jo2) go2Var).e(null);
                return list;
            }
            return tk0Var;
        } catch (Throwable th2) {
            th = th2;
            go2Var2 = go2Var;
            ((jo2) go2Var2).e(null);
            throw th;
        }
    }
}
