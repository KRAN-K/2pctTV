package org.clipbox.player.api;

import androidx.annotation.Keep;
import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.c24;
import defpackage.cd2;
import defpackage.cu3;
import defpackage.d76;
import defpackage.ic0;
import defpackage.ix2;
import defpackage.j93;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.lv1;
import defpackage.me4;
import defpackage.mi3;
import defpackage.mv1;
import defpackage.ne4;
import defpackage.ni3;
import defpackage.o56;
import defpackage.q46;
import defpackage.q82;
import defpackage.qe4;
import defpackage.qj0;
import defpackage.r66;
import defpackage.rw1;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.tw1;
import defpackage.u95;
import defpackage.xv1;
import defpackage.yg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class TmdbExtras {
    private static String peopleFilterTag;
    public static final TmdbExtras INSTANCE = new TmdbExtras();
    private static final Set<Integer> PERSON_SKIP_GENRES = cu3.i(10767, 10763, 10764);
    private static final mi3 SELF_ROLE = new mi3("^\\s*(self|himself|herself|themselves|themself)\\b", ni3.IGNORE_CASE);
    private static final List<String> VIDEO_TYPE_RANK = jc0.v("Trailer", "Teaser", "Clip", "Featurette", "Behind the Scenes", "Opening Credits");
    private static final a personCache = new a(32, 0.75f, true);

    private TmdbExtras() {
    }

    private final void dropPeopleIfFilterChanged() {
        String str;
        ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
        ClipBoxApplication clipBoxApplicationC = r66.c();
        try {
            List list = ix2.a;
            int iA = ix2.h(clipBoxApplicationC) ? ix2.a(clipBoxApplicationC) : -1;
            j93 j93Var = j93.a;
            str = j93.h0(clipBoxApplicationC) + "/" + iA;
        } catch (Throwable unused) {
            str = "?";
        }
        if (xv1.a(str, peopleFilterTag)) {
            return;
        }
        peopleFilterTag = str;
        personCache.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x0295  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:109:0x02b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:117:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:122:0x02f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x0301  */
    /* JADX WARN: Code duplicated, block: B:133:0x0371 A[LOOP:3: B:131:0x036b->B:133:0x0371, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:137:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:143:0x022b A[EDGE_INSN: B:143:0x022b->B:83:0x022b BREAK  A[LOOP:1: B:79:0x0209->B:81:0x0212], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0260 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:? A[LOOP:2: B:89:0x023c->B:146:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0117  */
    /* JADX WARN: Code duplicated, block: B:47:0x011e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0144  */
    /* JADX WARN: Code duplicated, block: B:55:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:58:0x0164  */
    /* JADX WARN: Code duplicated, block: B:61:0x018c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0193  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:81:0x0212 A[LOOP:1: B:79:0x0209->B:81:0x0212, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0226  */
    /* JADX WARN: Code duplicated, block: B:84:0x022d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0238  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0242  */
    /* JADX WARN: Code duplicated, block: B:94:0x0260  */
    /* JADX WARN: Code duplicated, block: B:97:0x0274  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x013b, code lost:
    
        if (r4 == r2) goto L136;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v3, types: [qj0] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v17, types: [j21] */
    /* JADX WARN: Type inference failed for: r15v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r33v0, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v14, types: [tw1] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object personUncached(int r46, defpackage.qj0<? super org.clipbox.player.api.TmdbExtras.PersonInfo> r47) {
        /*
            Method dump skipped, instruction units count: 970
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.api.TmdbExtras.personUncached(int, qj0):java.lang.Object");
    }

    private static final String personUncached$str(tw1 tw1Var, String str) {
        String strW = tw1Var.w(str, "");
        xv1.c(strW);
        if (c24.J(strW) || strW.equals("null")) {
            return null;
        }
        return strW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int trailerYoutubeKey$langRank(String str, tw1 tw1Var) {
        String strW = tw1Var.w("iso_639_1", "");
        if (xv1.a(strW, str)) {
            return 0;
        }
        return xv1.a(strW, TranslateLanguage.ENGLISH) ? 1 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int trailerYoutubeKey$officialRank(tw1 tw1Var) {
        return !tw1Var.p("official", false) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    public static final int trailerYoutubeKey$typeRank(tw1 tw1Var) {
        String strW = tw1Var.w("type", "");
        Iterator<String> it = VIDEO_TYPE_RANK.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (k24.n(it.next(), strW)) {
                if (i >= 0) {
                    return i;
                }
                return VIDEO_TYPE_RANK.size();
            }
            i++;
        }
        i = -1;
        if (i >= 0) {
            return i;
        }
        return VIDEO_TYPE_RANK.size();
    }

    public final PersonInfo cachedPerson(int i) {
        PersonInfo personInfo;
        a aVar = personCache;
        synchronized (aVar) {
            INSTANCE.dropPeopleIfFilterChanged();
            personInfo = (PersonInfo) aVar.get(Integer.valueOf(i));
        }
        return personInfo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object person(int i, qj0<? super PersonInfo> qj0Var) {
        ne4 ne4Var;
        PersonInfo personInfo;
        if (qj0Var instanceof ne4) {
            ne4Var = (ne4) qj0Var;
            int i2 = ne4Var.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ne4Var.U = i2 - Integer.MIN_VALUE;
            } else {
                ne4Var = new ne4(this, qj0Var);
            }
        } else {
            ne4Var = new ne4(this, qj0Var);
        }
        Object objPersonUncached = ne4Var.S;
        Object obj = tk0.R;
        int i3 = ne4Var.U;
        if (i3 == 0) {
            o56.d(objPersonUncached);
            a aVar = personCache;
            synchronized (aVar) {
                INSTANCE.dropPeopleIfFilterChanged();
                personInfo = (PersonInfo) aVar.get(new Integer(i));
            }
            if (personInfo != null) {
                return personInfo;
            }
            ne4Var.R = i;
            ne4Var.U = 1;
            objPersonUncached = personUncached(i, ne4Var);
            if (objPersonUncached == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = ne4Var.R;
            o56.d(objPersonUncached);
        }
        PersonInfo personInfo2 = (PersonInfo) objPersonUncached;
        if (personInfo2 == null) {
            return null;
        }
        a aVar2 = personCache;
        synchronized (aVar2) {
            aVar2.put(new Integer(i), personInfo2);
        }
        return personInfo2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:72:0x0188  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0179 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a1 -> B:29:0x00a5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object similar(int r33, java.lang.String r34, defpackage.qj0<? super java.util.List<org.clipbox.player.api.TmdbMovie>> r35) {
        /*
            Method dump skipped, instruction units count: 435
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.api.TmdbExtras.similar(int, java.lang.String, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object trailerYoutubeKey(int i, String str, qj0<? super String> qj0Var) {
        qe4 qe4Var;
        String str2;
        Object next;
        String strW;
        if (qj0Var instanceof qe4) {
            qe4Var = (qe4) qj0Var;
            int i2 = qe4Var.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qe4Var.U = i2 - Integer.MIN_VALUE;
            } else {
                qe4Var = new qe4(this, qj0Var);
            }
        } else {
            qe4Var = new qe4(this, qj0Var);
        }
        qe4 qe4Var2 = qe4Var;
        Object obj = qe4Var2.S;
        tk0 tk0Var = tk0.R;
        int i3 = qe4Var2.U;
        if (i3 == 0) {
            o56.d(obj);
            String strO = t00.o(xv1.a(str, "tv") ? "/tv/" : "/movie/", i, "/videos");
            me4 me4Var = me4.a;
            String strJ0 = c24.j0(me4.y(), '-');
            String[] strArr = {strJ0, TranslateLanguage.ENGLISH, "null"};
            LinkedHashSet linkedHashSet = new LinkedHashSet(q82.c(3));
            yg.B(strArr, linkedHashSet);
            String strConcat = "&include_video_language=".concat(ic0.a0(linkedHashSet, ",", null, null, null, 62));
            qe4Var2.R = strJ0;
            qe4Var2.U = 1;
            Object objH = me4.H(me4Var, strO, strConcat, null, 0, qe4Var2, 12);
            if (objH == tk0Var) {
                return tk0Var;
            }
            obj = objH;
            str2 = strJ0;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = qe4Var2.R;
            o56.d(obj);
        }
        tw1 tw1Var = (tw1) obj;
        rw1 rw1VarS = tw1Var != null ? tw1Var.s("results") : null;
        if (rw1VarS != null) {
            int i4 = 0;
            mv1 mv1VarH = q46.h(0, rw1VarS.R.size());
            ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
            Iterator it = mv1VarH.iterator();
            while (true) {
                lv1 lv1Var = (lv1) it;
                if (!lv1Var.T) {
                    break;
                }
                arrayList.add(rw1VarS.f(lv1Var.nextInt()));
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj2 = arrayList.get(i5);
                i5++;
                if (k24.n(((tw1) obj2).w("site", ""), "YouTube")) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            while (i4 < size2) {
                Object obj3 = arrayList2.get(i4);
                i4++;
                String strW2 = ((tw1) obj3).w("key", "");
                xv1.e(strW2, "optString(...)");
                if (!c24.J(strW2)) {
                    arrayList3.add(obj3);
                }
            }
            if (!arrayList3.isEmpty()) {
                Iterator it2 = arrayList3.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        tw1 tw1Var2 = (tw1) next;
                        tw1 tw1Var3 = (tw1) next2;
                        int iB = d76.b(Integer.valueOf(trailerYoutubeKey$typeRank(tw1Var2)), Integer.valueOf(trailerYoutubeKey$typeRank(tw1Var3)));
                        if (iB == 0) {
                            iB = d76.b(Integer.valueOf(trailerYoutubeKey$officialRank(tw1Var2)), Integer.valueOf(trailerYoutubeKey$officialRank(tw1Var3)));
                        }
                        if (iB == 0) {
                            iB = d76.b(Integer.valueOf(trailerYoutubeKey$langRank(str2, tw1Var2)), Integer.valueOf(trailerYoutubeKey$langRank(str2, tw1Var3)));
                        }
                        if (iB == 0) {
                            iB = d76.b(tw1Var3.w("published_at", ""), tw1Var2.w("published_at", ""));
                        }
                        if (iB > 0) {
                            next = next2;
                        }
                    }
                } else {
                    next = null;
                }
                tw1 tw1Var4 = (tw1) next;
                if (tw1Var4 != null && (strW = tw1Var4.w("key", "")) != null && !c24.J(strW)) {
                    return strW;
                }
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @Keep
    public static final class PersonInfo {
        private final String biography;
        private final String birthday;
        private final String deathday;
        private final int gender;
        private final int id;
        private final String knownFor;
        private final List<TmdbMovie> movies;
        private final String name;
        private final String placeOfBirth;
        private final String profilePath;

        public PersonInfo(int i, String str, String str2, String str3, String str4, List<TmdbMovie> list, String str5, String str6, String str7, int i2) {
            xv1.f(str, "name");
            xv1.f(str2, "biography");
            xv1.f(str4, "knownFor");
            xv1.f(list, "movies");
            this.id = i;
            this.name = str;
            this.biography = str2;
            this.profilePath = str3;
            this.knownFor = str4;
            this.movies = list;
            this.birthday = str5;
            this.deathday = str6;
            this.placeOfBirth = str7;
            this.gender = i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PersonInfo copy$default(PersonInfo personInfo, int i, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = personInfo.id;
            }
            if ((i3 & 2) != 0) {
                str = personInfo.name;
            }
            if ((i3 & 4) != 0) {
                str2 = personInfo.biography;
            }
            if ((i3 & 8) != 0) {
                str3 = personInfo.profilePath;
            }
            if ((i3 & 16) != 0) {
                str4 = personInfo.knownFor;
            }
            if ((i3 & 32) != 0) {
                list = personInfo.movies;
            }
            if ((i3 & 64) != 0) {
                str5 = personInfo.birthday;
            }
            if ((i3 & 128) != 0) {
                str6 = personInfo.deathday;
            }
            if ((i3 & 256) != 0) {
                str7 = personInfo.placeOfBirth;
            }
            if ((i3 & 512) != 0) {
                i2 = personInfo.gender;
            }
            String str8 = str7;
            int i4 = i2;
            String str9 = str5;
            String str10 = str6;
            String str11 = str4;
            List list2 = list;
            return personInfo.copy(i, str, str2, str3, str11, list2, str9, str10, str8, i4);
        }

        public final int component1() {
            return this.id;
        }

        public final int component10() {
            return this.gender;
        }

        public final String component2() {
            return this.name;
        }

        public final String component3() {
            return this.biography;
        }

        public final String component4() {
            return this.profilePath;
        }

        public final String component5() {
            return this.knownFor;
        }

        public final List<TmdbMovie> component6() {
            return this.movies;
        }

        public final String component7() {
            return this.birthday;
        }

        public final String component8() {
            return this.deathday;
        }

        public final String component9() {
            return this.placeOfBirth;
        }

        public final PersonInfo copy(int i, String str, String str2, String str3, String str4, List<TmdbMovie> list, String str5, String str6, String str7, int i2) {
            xv1.f(str, "name");
            xv1.f(str2, "biography");
            xv1.f(str4, "knownFor");
            xv1.f(list, "movies");
            return new PersonInfo(i, str, str2, str3, str4, list, str5, str6, str7, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PersonInfo)) {
                return false;
            }
            PersonInfo personInfo = (PersonInfo) obj;
            return this.id == personInfo.id && xv1.a(this.name, personInfo.name) && xv1.a(this.biography, personInfo.biography) && xv1.a(this.profilePath, personInfo.profilePath) && xv1.a(this.knownFor, personInfo.knownFor) && xv1.a(this.movies, personInfo.movies) && xv1.a(this.birthday, personInfo.birthday) && xv1.a(this.deathday, personInfo.deathday) && xv1.a(this.placeOfBirth, personInfo.placeOfBirth) && this.gender == personInfo.gender;
        }

        public final String getBiography() {
            return this.biography;
        }

        public final String getBirthday() {
            return this.birthday;
        }

        public final String getDeathday() {
            return this.deathday;
        }

        public final int getGender() {
            return this.gender;
        }

        public final int getId() {
            return this.id;
        }

        public final String getKnownFor() {
            return this.knownFor;
        }

        public final List<TmdbMovie> getMovies() {
            return this.movies;
        }

        public final String getName() {
            return this.name;
        }

        public final String getPlaceOfBirth() {
            return this.placeOfBirth;
        }

        public final String getProfilePath() {
            return this.profilePath;
        }

        public int hashCode() {
            int iC = sc0.c(sc0.c(Integer.hashCode(this.id) * 31, 31, this.name), 31, this.biography);
            String str = this.profilePath;
            int i = cd2.i(this.movies, sc0.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.knownFor), 31);
            String str2 = this.birthday;
            int iHashCode = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.deathday;
            int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.placeOfBirth;
            return Integer.hashCode(this.gender) + ((iHashCode2 + (str4 != null ? str4.hashCode() : 0)) * 31);
        }

        public String toString() {
            int i = this.id;
            String str = this.name;
            String str2 = this.biography;
            String str3 = this.profilePath;
            String str4 = this.knownFor;
            List<TmdbMovie> list = this.movies;
            String str5 = this.birthday;
            String str6 = this.deathday;
            String str7 = this.placeOfBirth;
            int i2 = this.gender;
            StringBuilder sbH = u95.h("PersonInfo(id=", ", name=", str, ", biography=", i);
            sc0.u(sbH, str2, ", profilePath=", str3, ", knownFor=");
            sbH.append(str4);
            sbH.append(", movies=");
            sbH.append(list);
            sbH.append(", birthday=");
            sc0.u(sbH, str5, ", deathday=", str6, ", placeOfBirth=");
            sbH.append(str7);
            sbH.append(", gender=");
            sbH.append(i2);
            sbH.append(")");
            return sbH.toString();
        }

        public /* synthetic */ PersonInfo(int i, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, int i2, int i3, tp0 tp0Var) {
            this(i, str, str2, str3, str4, list, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? null : str6, (i3 & 256) != 0 ? null : str7, (i3 & 512) != 0 ? 0 : i2);
        }
    }
}
