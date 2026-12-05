package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.ClipBoxApplication;
import org.clipbox.player.api.CastMember;
import org.clipbox.player.api.TmdbDetail;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tc4 extends v54 implements rf1 {
    public Object R;
    public Object S;
    public Object T;
    public Object U;
    public boolean V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc4(int i, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.Y = i;
        this.Z = str;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        tc4 tc4Var = new tc4(this.Y, this.Z, qj0Var);
        tc4Var.X = obj;
        return tc4Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((tc4) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:102:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:106:0x02f9 A[LOOP:2: B:104:0x02f2->B:106:0x02f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x0314  */
    /* JADX WARN: Code duplicated, block: B:110:0x031b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0320  */
    /* JADX WARN: Code duplicated, block: B:114:0x0327  */
    /* JADX WARN: Code duplicated, block: B:118:0x0347 A[LOOP:3: B:116:0x033e->B:118:0x0347, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:131:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:132:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:134:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:142:0x0426  */
    /* JADX WARN: Code duplicated, block: B:145:0x042b  */
    /* JADX WARN: Code duplicated, block: B:148:0x0445  */
    /* JADX WARN: Code duplicated, block: B:149:0x0446 A[Catch: all -> 0x047c, TryCatch #3 {all -> 0x047c, blocks: (B:146:0x042d, B:149:0x0446, B:150:0x0452, B:152:0x0458, B:154:0x0467), top: B:237:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0458 A[Catch: all -> 0x047c, TryCatch #3 {all -> 0x047c, blocks: (B:146:0x042d, B:149:0x0446, B:150:0x0452, B:152:0x0458, B:154:0x0467), top: B:237:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:160:0x048c  */
    /* JADX WARN: Code duplicated, block: B:163:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:165:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:166:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:167:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:169:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:176:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:180:0x04fd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:182:0x0502  */
    /* JADX WARN: Code duplicated, block: B:186:0x053c A[Catch: all -> 0x05d9, TryCatch #2 {all -> 0x05d9, blocks: (B:184:0x050a, B:186:0x053c, B:190:0x0548, B:193:0x0556, B:200:0x0568, B:202:0x0577, B:203:0x057a, B:205:0x0580, B:207:0x0589, B:211:0x0594, B:220:0x05bf, B:214:0x05a2, B:216:0x05ab, B:218:0x05b9, B:219:0x05bc, B:221:0x05c2, B:223:0x05ca), top: B:236:0x050a }] */
    /* JADX WARN: Code duplicated, block: B:188:0x0544  */
    /* JADX WARN: Code duplicated, block: B:189:0x0547  */
    /* JADX WARN: Code duplicated, block: B:192:0x0554 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x0556 A[Catch: all -> 0x05d9, TryCatch #2 {all -> 0x05d9, blocks: (B:184:0x050a, B:186:0x053c, B:190:0x0548, B:193:0x0556, B:200:0x0568, B:202:0x0577, B:203:0x057a, B:205:0x0580, B:207:0x0589, B:211:0x0594, B:220:0x05bf, B:214:0x05a2, B:216:0x05ab, B:218:0x05b9, B:219:0x05bc, B:221:0x05c2, B:223:0x05ca), top: B:236:0x050a }] */
    /* JADX WARN: Code duplicated, block: B:195:0x055f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0562  */
    /* JADX WARN: Code duplicated, block: B:199:0x0566  */
    /* JADX WARN: Code duplicated, block: B:200:0x0568 A[Catch: all -> 0x05d9, TryCatch #2 {all -> 0x05d9, blocks: (B:184:0x050a, B:186:0x053c, B:190:0x0548, B:193:0x0556, B:200:0x0568, B:202:0x0577, B:203:0x057a, B:205:0x0580, B:207:0x0589, B:211:0x0594, B:220:0x05bf, B:214:0x05a2, B:216:0x05ab, B:218:0x05b9, B:219:0x05bc, B:221:0x05c2, B:223:0x05ca), top: B:236:0x050a }] */
    /* JADX WARN: Code duplicated, block: B:202:0x0577 A[Catch: all -> 0x05d9, TryCatch #2 {all -> 0x05d9, blocks: (B:184:0x050a, B:186:0x053c, B:190:0x0548, B:193:0x0556, B:200:0x0568, B:202:0x0577, B:203:0x057a, B:205:0x0580, B:207:0x0589, B:211:0x0594, B:220:0x05bf, B:214:0x05a2, B:216:0x05ab, B:218:0x05b9, B:219:0x05bc, B:221:0x05c2, B:223:0x05ca), top: B:236:0x050a }] */
    /* JADX WARN: Code duplicated, block: B:205:0x0580 A[Catch: all -> 0x05d9, TryCatch #2 {all -> 0x05d9, blocks: (B:184:0x050a, B:186:0x053c, B:190:0x0548, B:193:0x0556, B:200:0x0568, B:202:0x0577, B:203:0x057a, B:205:0x0580, B:207:0x0589, B:211:0x0594, B:220:0x05bf, B:214:0x05a2, B:216:0x05ab, B:218:0x05b9, B:219:0x05bc, B:221:0x05c2, B:223:0x05ca), top: B:236:0x050a }] */
    /* JADX WARN: Code duplicated, block: B:207:0x0589 A[Catch: all -> 0x05d9, TryCatch #2 {all -> 0x05d9, blocks: (B:184:0x050a, B:186:0x053c, B:190:0x0548, B:193:0x0556, B:200:0x0568, B:202:0x0577, B:203:0x057a, B:205:0x0580, B:207:0x0589, B:211:0x0594, B:220:0x05bf, B:214:0x05a2, B:216:0x05ab, B:218:0x05b9, B:219:0x05bc, B:221:0x05c2, B:223:0x05ca), top: B:236:0x050a }] */
    /* JADX WARN: Code duplicated, block: B:208:0x0590  */
    /* JADX WARN: Code duplicated, block: B:211:0x0594 A[Catch: all -> 0x05d9, TryCatch #2 {all -> 0x05d9, blocks: (B:184:0x050a, B:186:0x053c, B:190:0x0548, B:193:0x0556, B:200:0x0568, B:202:0x0577, B:203:0x057a, B:205:0x0580, B:207:0x0589, B:211:0x0594, B:220:0x05bf, B:214:0x05a2, B:216:0x05ab, B:218:0x05b9, B:219:0x05bc, B:221:0x05c2, B:223:0x05ca), top: B:236:0x050a }] */
    /* JADX WARN: Code duplicated, block: B:213:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:214:0x05a2 A[Catch: all -> 0x05d9, TryCatch #2 {all -> 0x05d9, blocks: (B:184:0x050a, B:186:0x053c, B:190:0x0548, B:193:0x0556, B:200:0x0568, B:202:0x0577, B:203:0x057a, B:205:0x0580, B:207:0x0589, B:211:0x0594, B:220:0x05bf, B:214:0x05a2, B:216:0x05ab, B:218:0x05b9, B:219:0x05bc, B:221:0x05c2, B:223:0x05ca), top: B:236:0x050a }] */
    /* JADX WARN: Code duplicated, block: B:216:0x05ab A[Catch: all -> 0x05d9, TryCatch #2 {all -> 0x05d9, blocks: (B:184:0x050a, B:186:0x053c, B:190:0x0548, B:193:0x0556, B:200:0x0568, B:202:0x0577, B:203:0x057a, B:205:0x0580, B:207:0x0589, B:211:0x0594, B:220:0x05bf, B:214:0x05a2, B:216:0x05ab, B:218:0x05b9, B:219:0x05bc, B:221:0x05c2, B:223:0x05ca), top: B:236:0x050a }] */
    /* JADX WARN: Code duplicated, block: B:218:0x05b9 A[Catch: all -> 0x05d9, TryCatch #2 {all -> 0x05d9, blocks: (B:184:0x050a, B:186:0x053c, B:190:0x0548, B:193:0x0556, B:200:0x0568, B:202:0x0577, B:203:0x057a, B:205:0x0580, B:207:0x0589, B:211:0x0594, B:220:0x05bf, B:214:0x05a2, B:216:0x05ab, B:218:0x05b9, B:219:0x05bc, B:221:0x05c2, B:223:0x05ca), top: B:236:0x050a }] */
    /* JADX WARN: Code duplicated, block: B:223:0x05ca A[Catch: all -> 0x05d9, TRY_LEAVE, TryCatch #2 {all -> 0x05d9, blocks: (B:184:0x050a, B:186:0x053c, B:190:0x0548, B:193:0x0556, B:200:0x0568, B:202:0x0577, B:203:0x057a, B:205:0x0580, B:207:0x0589, B:211:0x0594, B:220:0x05bf, B:214:0x05a2, B:216:0x05ab, B:218:0x05b9, B:219:0x05bc, B:221:0x05c2, B:223:0x05ca), top: B:236:0x050a }] */
    /* JADX WARN: Code duplicated, block: B:225:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:226:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:227:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:239:0x0397 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x05bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x030c A[EDGE_INSN: B:246:0x030c->B:107:0x030c BREAK  A[LOOP:2: B:104:0x02f2->B:106:0x02f9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x0384 A[EDGE_INSN: B:247:0x0384->B:119:0x0384 BREAK  A[LOOP:3: B:116:0x033e->B:118:0x0347], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x040f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x041b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x03fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x03fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x0467 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0452 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x01cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:68:0x01db  */
    /* JADX WARN: Code duplicated, block: B:74:0x0215  */
    /* JADX WARN: Code duplicated, block: B:77:0x0221  */
    /* JADX WARN: Code duplicated, block: B:79:0x0230  */
    /* JADX WARN: Code duplicated, block: B:82:0x0257  */
    /* JADX WARN: Code duplicated, block: B:88:0x028e  */
    /* JADX WARN: Code duplicated, block: B:90:0x029b  */
    /* JADX WARN: Code duplicated, block: B:93:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:97:0x02c9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r0v88 */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v91 */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v4, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r31v3 */
    /* JADX WARN: Type inference failed for: r31v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r31v5 */
    /* JADX WARN: Type inference failed for: r31v6 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        String str;
        int i;
        String str2;
        String str3;
        boolean z;
        String str4;
        Object obj2;
        int i2;
        qj0 qj0Var;
        Object objH;
        Object objA2;
        boolean z2;
        Object objH2;
        tw1 tw1Var;
        TmdbMovie tmdbMovie;
        String str5;
        tw1 tw1Var2;
        TmdbMovie tmdbMovieCopy;
        String str6;
        tw1 tw1Var3;
        TmdbMovie tmdbMovieCopy2;
        String strW;
        TmdbMovie tmdbMovie2;
        Object objG;
        tw1 tw1Var4;
        String strW2;
        String str7;
        String strW3;
        Object objG2;
        tw1 tw1Var5;
        rw1 rw1VarS;
        int size;
        ArrayList arrayList;
        Iterator it;
        lv1 lv1Var;
        tw1 tw1VarT;
        rw1 rw1VarS2;
        int size2;
        ArrayList arrayList2;
        Iterator it2;
        lv1 lv1Var2;
        Object objA3;
        Object obj3;
        ArrayList arrayList3;
        int size3;
        int i3;
        rw1 rw1VarS3;
        Object objB;
        tw1 tw1Var6;
        String string;
        Iterator itN;
        String str8;
        Integer numK;
        Object obj4;
        CastMember castMember;
        TmdbMovie tmdbMovie3;
        List list;
        Object obj5;
        String strW4;
        int i4;
        String str9;
        String str10;
        ?? r28;
        String str11;
        ?? r31;
        String str12;
        boolean zContains;
        ArrayList arrayList4;
        String strY;
        tw1 tw1VarT2;
        int size4;
        int i5;
        String str13;
        rw1 rw1VarS4;
        int size5;
        int i6;
        String strY2;
        ?? r0;
        String strY3;
        ?? r7;
        ?? r1;
        tw1 tw1VarT3;
        tk0 tk0Var = tk0.R;
        int i7 = this.W;
        String str14 = "name";
        String str15 = "en-US";
        if (i7 == 0) {
            o56.d(obj);
            sk0 sk0Var = (sk0) this.X;
            int i8 = this.Y;
            String str16 = this.Z;
            try {
                me4 me4Var = me4.a;
                objA = me4.y();
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = "en-US";
            }
            str = i8 + "_" + str16 + "_" + objA;
            TmdbDetail tmdbDetail = (TmdbDetail) me4.f.get(str);
            if (tmdbDetail != null) {
                return tmdbDetail;
            }
            String str17 = xv1.a(this.Z, "tv") ? "&append_to_response=credits,content_ratings,external_ids" : "&append_to_response=credits,release_dates";
            if (xv1.a(this.Z, "tv")) {
                i = this.Y;
                str2 = "/tv/";
            } else {
                i = this.Y;
                str2 = "/movie/";
            }
            String strL = cd2.l(i, str2);
            String str18 = str17;
            me4 me4Var2 = me4.a;
            this.X = sk0Var;
            this.R = str;
            this.S = strL;
            this.W = 1;
            str3 = strL;
            z = true;
            str4 = "";
            obj2 = "tv";
            i2 = 2;
            qj0Var = null;
            objH = me4.H(me4Var2, str3, str18, null, 0, this, 12);
            if (objH != tk0Var) {
            }
            return tk0Var;
        }
        if (i7 == 1) {
            String str19 = (String) this.S;
            String str20 = (String) this.R;
            o56.d(obj);
            obj2 = "tv";
            str = str20;
            str4 = "";
            i2 = 2;
            qj0Var = null;
            str3 = str19;
            objH = obj;
            z = true;
        } else {
            if (i7 == 2) {
                boolean z3 = this.V;
                str5 = (String) this.T;
                TmdbMovie tmdbMovie4 = (TmdbMovie) this.S;
                tw1 tw1Var7 = (tw1) this.R;
                String str21 = (String) this.X;
                o56.d(obj);
                z2 = z3;
                obj2 = "tv";
                str4 = "";
                tmdbMovie = tmdbMovie4;
                tw1Var = tw1Var7;
                str = str21;
                qj0Var = null;
                objH2 = obj;
                z = true;
                tw1Var3 = (tw1) objH2;
                if (tw1Var3 != null) {
                    if (z2) {
                        strW2 = tw1Var3.w("title", str4);
                        if (c24.J(strW2)) {
                            strW2 = tw1Var3.w("name", str4);
                        }
                        xv1.c(strW2);
                        if (!c24.J(strW2) || strW2.equals(tmdbMovie.getTitle())) {
                            tmdbMovieCopy2 = tmdbMovie;
                        } else {
                            tmdbMovieCopy2 = tmdbMovie.copy((8189 & 1) != 0 ? tmdbMovie.id : 0, (8189 & 2) != 0 ? tmdbMovie.title : strW2, (8189 & 4) != 0 ? tmdbMovie.posterPath : null, (8189 & 8) != 0 ? tmdbMovie.backdropPath : null, (8189 & 16) != 0 ? tmdbMovie.overview : null, (8189 & 32) != 0 ? tmdbMovie.releaseDate : null, (8189 & 64) != 0 ? tmdbMovie.voteAverage : 0.0d, (8189 & 128) != 0 ? tmdbMovie.mediaType : null, (8189 & 256) != 0 ? tmdbMovie.genreIds : null, (8189 & 512) != 0 ? tmdbMovie.voteCount : 0, (8189 & 1024) != 0 ? tmdbMovie.adult : false, (8189 & 2048) != 0 ? tmdbMovie.originalLanguage : null, (8189 & 4096) != 0 ? tmdbMovie.originalTitle : null);
                        }
                    } else {
                        tmdbMovieCopy2 = tmdbMovie;
                    }
                    if (c24.J(tmdbMovieCopy2.getOverview())) {
                        strW = tw1Var3.w("overview", str4);
                        xv1.c(strW);
                        if (!c24.J(strW)) {
                            me4 me4Var3 = me4.a;
                            String strY4 = me4.y();
                            this.X = str;
                            this.R = tw1Var;
                            this.S = str5;
                            this.T = tw1Var3;
                            this.U = tmdbMovieCopy2;
                            this.W = 3;
                            tmdbMovie2 = tmdbMovieCopy2;
                            objG = l46.g(jw0.b, new so(14, strY4, strW, qj0Var), this);
                            if (objG != tk0Var) {
                                tw1Var4 = tw1Var3;
                                tmdbMovieCopy = tmdbMovie2.copy((8189 & 1) != 0 ? tmdbMovie2.id : 0, (8189 & 2) != 0 ? tmdbMovie2.title : null, (8189 & 4) != 0 ? tmdbMovie2.posterPath : null, (8189 & 8) != 0 ? tmdbMovie2.backdropPath : null, (8189 & 16) != 0 ? tmdbMovie2.overview : (String) objG, (8189 & 32) != 0 ? tmdbMovie2.releaseDate : null, (8189 & 64) != 0 ? tmdbMovie2.voteAverage : 0.0d, (8189 & 128) != 0 ? tmdbMovie2.mediaType : null, (8189 & 256) != 0 ? tmdbMovie2.genreIds : null, (8189 & 512) != 0 ? tmdbMovie2.voteCount : 0, (8189 & 1024) != 0 ? tmdbMovie2.adult : false, (8189 & 2048) != 0 ? tmdbMovie2.originalLanguage : null, (8189 & 4096) != 0 ? tmdbMovie2.originalTitle : null);
                                tw1Var3 = tw1Var4;
                                str7 = str;
                                xv1.c(str5);
                                if (c24.J(str5)) {
                                    strW3 = tw1Var3.w("tagline", str4);
                                    xv1.c(strW3);
                                    if (!c24.J(strW3)) {
                                        me4 me4Var4 = me4.a;
                                        String strY5 = me4.y();
                                        this.X = str7;
                                        this.R = tw1Var;
                                        this.S = tmdbMovieCopy;
                                        this.T = null;
                                        this.U = null;
                                        this.W = 4;
                                        objG2 = l46.g(jw0.b, new so(14, strY5, strW3, null), this);
                                        if (objG2 != tk0Var) {
                                            tw1Var5 = tw1Var;
                                            str5 = (String) objG2;
                                            tw1Var2 = tw1Var5;
                                            str6 = str7;
                                            rw1VarS = tw1Var2.s("genres");
                                            if (rw1VarS != null) {
                                                size = rw1VarS.R.size();
                                            } else {
                                                size = 0;
                                            }
                                            mv1 mv1VarH = q46.h(0, size);
                                            arrayList = new ArrayList(kc0.B(mv1VarH, 10));
                                            it = mv1VarH.iterator();
                                            while (true) {
                                                lv1Var = (lv1) it;
                                                if (lv1Var.T) {
                                                    break;
                                                    break;
                                                }
                                                int iNextInt = lv1Var.nextInt();
                                                xv1.c(rw1VarS);
                                                arrayList.add(rw1VarS.f(iNextInt).k("name"));
                                            }
                                            tw1VarT = tw1Var2.t("credits");
                                            if (tw1VarT != null) {
                                                rw1VarS2 = tw1VarT.s("cast");
                                            } else {
                                                rw1VarS2 = null;
                                            }
                                            me4 me4Var5 = me4.a;
                                            if (rw1VarS2 != null) {
                                                size2 = rw1VarS2.R.size();
                                            } else {
                                                size2 = 0;
                                            }
                                            mv1 mv1VarH2 = q46.h(0, Math.min(size2, 10));
                                            arrayList2 = new ArrayList(kc0.B(mv1VarH2, 10));
                                            it2 = mv1VarH2.iterator();
                                            while (true) {
                                                lv1Var2 = (lv1) it2;
                                                if (lv1Var2.T) {
                                                    break;
                                                    break;
                                                }
                                                int iNextInt2 = lv1Var2.nextInt();
                                                xv1.c(rw1VarS2);
                                                tw1 tw1VarF = rw1VarS2.f(iNextInt2);
                                                rw1 rw1Var = rw1VarS2;
                                                Iterator it3 = it2;
                                                int iR = tw1VarF.r(0, TranslateLanguage.INDONESIAN);
                                                String strW5 = tw1VarF.w(str14, str4);
                                                xv1.e(strW5, "optString(...)");
                                                String str22 = str14;
                                                String strW6 = tw1VarF.w("character", str4);
                                                xv1.e(strW6, "optString(...)");
                                                arrayList2.add(new CastMember(iR, strW5, strW6, tw1VarF.w("profile_path", str4)));
                                                rw1VarS2 = rw1Var;
                                                it2 = it3;
                                                str14 = str22;
                                            }
                                            this.X = str6;
                                            this.R = tw1Var2;
                                            this.S = tmdbMovieCopy;
                                            this.T = str5;
                                            this.U = arrayList;
                                            this.W = 5;
                                            if (arrayList2.isEmpty()) {
                                                rw1VarS3 = null;
                                                objB = arrayList2;
                                            } else {
                                                objA3 = me4.y();
                                                obj3 = str15;
                                                if (!(objA3 instanceof dm3)) {
                                                    obj3 = objA3;
                                                }
                                                if (cu3.i(TranslateLanguage.CHINESE, TranslateLanguage.JAPANESE, TranslateLanguage.KOREAN, TranslateLanguage.ARABIC, TranslateLanguage.PERSIAN, TranslateLanguage.HEBREW, "iw", TranslateLanguage.RUSSIAN, TranslateLanguage.UKRAINIAN, TranslateLanguage.BULGARIAN, "sr", TranslateLanguage.GREEK, TranslateLanguage.HINDI, TranslateLanguage.BENGALI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, "ml", TranslateLanguage.MARATHI, TranslateLanguage.GUJARATI, "pa", "or", TranslateLanguage.URDU, TranslateLanguage.THAI, "am").contains(c24.j0((String) obj3, '-'))) {
                                                    rw1VarS3 = null;
                                                    objB = arrayList2;
                                                } else {
                                                    arrayList3 = new ArrayList();
                                                    size3 = arrayList2.size();
                                                    i3 = 0;
                                                    while (i3 < size3) {
                                                        obj4 = arrayList2.get(i3);
                                                        i3++;
                                                        castMember = (CastMember) obj4;
                                                        if (!c24.J(castMember.getName())) {
                                                            me4 me4Var6 = me4.a;
                                                            if (!me4.T(castMember.getName())) {
                                                                arrayList3.add(obj4);
                                                            }
                                                        }
                                                    }
                                                    if (arrayList3.isEmpty()) {
                                                        rw1VarS3 = null;
                                                        objB = arrayList2;
                                                    } else {
                                                        if (!me4.w) {
                                                            me4.w = z;
                                                            ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
                                                            string = r66.c().getSharedPreferences("tmdb_latin_names", 0).getString("data", null);
                                                            if (string == null) {
                                                                tw1Var6 = new tw1(string);
                                                                itN = tw1Var6.n();
                                                                xv1.e(itN, "keys(...)");
                                                                while (itN.hasNext()) {
                                                                    str8 = (String) itN.next();
                                                                    xv1.c(str8);
                                                                    numK = j24.k(str8);
                                                                    if (numK != null) {
                                                                        int iIntValue = numK.intValue();
                                                                        ConcurrentHashMap concurrentHashMap = me4.v;
                                                                        Integer numValueOf = Integer.valueOf(iIntValue);
                                                                        String strW7 = tw1Var6.w(str8, str4);
                                                                        xv1.e(strW7, "optString(...)");
                                                                        concurrentHashMap.put(numValueOf, strW7);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        rw1VarS3 = null;
                                                        objB = e86.b(new le4(arrayList3, arrayList2, false ? 1 : 0, 2), this);
                                                    }
                                                }
                                            }
                                            if (objB != tk0Var) {
                                                tmdbMovie3 = tmdbMovieCopy;
                                                list = arrayList;
                                            }
                                        }
                                    }
                                }
                                tw1Var2 = tw1Var;
                                str6 = str7;
                                rw1VarS = tw1Var2.s("genres");
                                if (rw1VarS != null) {
                                    size = rw1VarS.R.size();
                                } else {
                                    size = 0;
                                }
                                mv1 mv1VarH3 = q46.h(0, size);
                                arrayList = new ArrayList(kc0.B(mv1VarH3, 10));
                                it = mv1VarH3.iterator();
                                while (true) {
                                    lv1Var = (lv1) it;
                                    if (lv1Var.T) {
                                        break;
                                        break;
                                    }
                                    int iNextInt3 = lv1Var.nextInt();
                                    xv1.c(rw1VarS);
                                    arrayList.add(rw1VarS.f(iNextInt3).k("name"));
                                }
                                tw1VarT = tw1Var2.t("credits");
                                if (tw1VarT != null) {
                                    rw1VarS2 = tw1VarT.s("cast");
                                } else {
                                    rw1VarS2 = null;
                                }
                                me4 me4Var7 = me4.a;
                                if (rw1VarS2 != null) {
                                    size2 = rw1VarS2.R.size();
                                } else {
                                    size2 = 0;
                                }
                                mv1 mv1VarH4 = q46.h(0, Math.min(size2, 10));
                                arrayList2 = new ArrayList(kc0.B(mv1VarH4, 10));
                                it2 = mv1VarH4.iterator();
                                while (true) {
                                    lv1Var2 = (lv1) it2;
                                    if (lv1Var2.T) {
                                        break;
                                        break;
                                    }
                                    int iNextInt4 = lv1Var2.nextInt();
                                    xv1.c(rw1VarS2);
                                    tw1 tw1VarF2 = rw1VarS2.f(iNextInt4);
                                    rw1 rw1Var2 = rw1VarS2;
                                    Iterator it4 = it2;
                                    int iR2 = tw1VarF2.r(0, TranslateLanguage.INDONESIAN);
                                    String strW8 = tw1VarF2.w(str14, str4);
                                    xv1.e(strW8, "optString(...)");
                                    String str23 = str14;
                                    String strW9 = tw1VarF2.w("character", str4);
                                    xv1.e(strW9, "optString(...)");
                                    arrayList2.add(new CastMember(iR2, strW8, strW9, tw1VarF2.w("profile_path", str4)));
                                    rw1VarS2 = rw1Var2;
                                    it2 = it4;
                                    str14 = str23;
                                }
                                this.X = str6;
                                this.R = tw1Var2;
                                this.S = tmdbMovieCopy;
                                this.T = str5;
                                this.U = arrayList;
                                this.W = 5;
                                if (arrayList2.isEmpty()) {
                                    objA3 = me4.y();
                                    obj3 = str15;
                                    if (!(objA3 instanceof dm3)) {
                                        obj3 = objA3;
                                    }
                                    if (cu3.i(TranslateLanguage.CHINESE, TranslateLanguage.JAPANESE, TranslateLanguage.KOREAN, TranslateLanguage.ARABIC, TranslateLanguage.PERSIAN, TranslateLanguage.HEBREW, "iw", TranslateLanguage.RUSSIAN, TranslateLanguage.UKRAINIAN, TranslateLanguage.BULGARIAN, "sr", TranslateLanguage.GREEK, TranslateLanguage.HINDI, TranslateLanguage.BENGALI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, "ml", TranslateLanguage.MARATHI, TranslateLanguage.GUJARATI, "pa", "or", TranslateLanguage.URDU, TranslateLanguage.THAI, "am").contains(c24.j0((String) obj3, '-'))) {
                                        rw1VarS3 = null;
                                        objB = arrayList2;
                                    } else {
                                        arrayList3 = new ArrayList();
                                        size3 = arrayList2.size();
                                        i3 = 0;
                                        while (i3 < size3) {
                                            obj4 = arrayList2.get(i3);
                                            i3++;
                                            castMember = (CastMember) obj4;
                                            if (!c24.J(castMember.getName())) {
                                                me4 me4Var8 = me4.a;
                                                if (!me4.T(castMember.getName())) {
                                                    arrayList3.add(obj4);
                                                }
                                            }
                                        }
                                        if (arrayList3.isEmpty()) {
                                            rw1VarS3 = null;
                                            objB = arrayList2;
                                        } else {
                                            if (!me4.w) {
                                                me4.w = z;
                                                ClipBoxApplication clipBoxApplication2 = ClipBoxApplication.Z;
                                                string = r66.c().getSharedPreferences("tmdb_latin_names", 0).getString("data", null);
                                                if (string == null) {
                                                    tw1Var6 = new tw1(string);
                                                    itN = tw1Var6.n();
                                                    xv1.e(itN, "keys(...)");
                                                    while (itN.hasNext()) {
                                                        str8 = (String) itN.next();
                                                        xv1.c(str8);
                                                        numK = j24.k(str8);
                                                        if (numK != null) {
                                                            int iIntValue2 = numK.intValue();
                                                            ConcurrentHashMap concurrentHashMap2 = me4.v;
                                                            Integer numValueOf2 = Integer.valueOf(iIntValue2);
                                                            String strW10 = tw1Var6.w(str8, str4);
                                                            xv1.e(strW10, "optString(...)");
                                                            concurrentHashMap2.put(numValueOf2, strW10);
                                                        }
                                                    }
                                                }
                                            }
                                            rw1VarS3 = null;
                                            objB = e86.b(new le4(arrayList3, arrayList2, false ? 1 : 0, 2), this);
                                        }
                                    }
                                } else {
                                    rw1VarS3 = null;
                                    objB = arrayList2;
                                }
                                if (objB != tk0Var) {
                                    tmdbMovie3 = tmdbMovieCopy;
                                    list = arrayList;
                                }
                            }
                        }
                    }
                    tmdbMovieCopy = tmdbMovieCopy2;
                    str7 = str;
                    xv1.c(str5);
                    if (c24.J(str5)) {
                        strW3 = tw1Var3.w("tagline", str4);
                        xv1.c(strW3);
                        if (!c24.J(strW3)) {
                            me4 me4Var9 = me4.a;
                            String strY6 = me4.y();
                            this.X = str7;
                            this.R = tw1Var;
                            this.S = tmdbMovieCopy;
                            this.T = null;
                            this.U = null;
                            this.W = 4;
                            objG2 = l46.g(jw0.b, new so(14, strY6, strW3, null), this);
                            if (objG2 != tk0Var) {
                                tw1Var5 = tw1Var;
                                str5 = (String) objG2;
                                tw1Var2 = tw1Var5;
                                str6 = str7;
                                rw1VarS = tw1Var2.s("genres");
                                if (rw1VarS != null) {
                                    size = rw1VarS.R.size();
                                } else {
                                    size = 0;
                                }
                                mv1 mv1VarH5 = q46.h(0, size);
                                arrayList = new ArrayList(kc0.B(mv1VarH5, 10));
                                it = mv1VarH5.iterator();
                                while (true) {
                                    lv1Var = (lv1) it;
                                    if (lv1Var.T) {
                                        break;
                                        break;
                                    }
                                    int iNextInt5 = lv1Var.nextInt();
                                    xv1.c(rw1VarS);
                                    arrayList.add(rw1VarS.f(iNextInt5).k("name"));
                                }
                                tw1VarT = tw1Var2.t("credits");
                                if (tw1VarT != null) {
                                    rw1VarS2 = tw1VarT.s("cast");
                                } else {
                                    rw1VarS2 = null;
                                }
                                me4 me4Var10 = me4.a;
                                if (rw1VarS2 != null) {
                                    size2 = rw1VarS2.R.size();
                                } else {
                                    size2 = 0;
                                }
                                mv1 mv1VarH6 = q46.h(0, Math.min(size2, 10));
                                arrayList2 = new ArrayList(kc0.B(mv1VarH6, 10));
                                it2 = mv1VarH6.iterator();
                                while (true) {
                                    lv1Var2 = (lv1) it2;
                                    if (lv1Var2.T) {
                                        break;
                                        break;
                                    }
                                    int iNextInt6 = lv1Var2.nextInt();
                                    xv1.c(rw1VarS2);
                                    tw1 tw1VarF3 = rw1VarS2.f(iNextInt6);
                                    rw1 rw1Var3 = rw1VarS2;
                                    Iterator it5 = it2;
                                    int iR3 = tw1VarF3.r(0, TranslateLanguage.INDONESIAN);
                                    String strW11 = tw1VarF3.w(str14, str4);
                                    xv1.e(strW11, "optString(...)");
                                    String str24 = str14;
                                    String strW12 = tw1VarF3.w("character", str4);
                                    xv1.e(strW12, "optString(...)");
                                    arrayList2.add(new CastMember(iR3, strW11, strW12, tw1VarF3.w("profile_path", str4)));
                                    rw1VarS2 = rw1Var3;
                                    it2 = it5;
                                    str14 = str24;
                                }
                                this.X = str6;
                                this.R = tw1Var2;
                                this.S = tmdbMovieCopy;
                                this.T = str5;
                                this.U = arrayList;
                                this.W = 5;
                                if (arrayList2.isEmpty()) {
                                    objA3 = me4.y();
                                    obj3 = str15;
                                    if (!(objA3 instanceof dm3)) {
                                        obj3 = objA3;
                                    }
                                    if (cu3.i(TranslateLanguage.CHINESE, TranslateLanguage.JAPANESE, TranslateLanguage.KOREAN, TranslateLanguage.ARABIC, TranslateLanguage.PERSIAN, TranslateLanguage.HEBREW, "iw", TranslateLanguage.RUSSIAN, TranslateLanguage.UKRAINIAN, TranslateLanguage.BULGARIAN, "sr", TranslateLanguage.GREEK, TranslateLanguage.HINDI, TranslateLanguage.BENGALI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, "ml", TranslateLanguage.MARATHI, TranslateLanguage.GUJARATI, "pa", "or", TranslateLanguage.URDU, TranslateLanguage.THAI, "am").contains(c24.j0((String) obj3, '-'))) {
                                        rw1VarS3 = null;
                                        objB = arrayList2;
                                    } else {
                                        arrayList3 = new ArrayList();
                                        size3 = arrayList2.size();
                                        i3 = 0;
                                        while (i3 < size3) {
                                            obj4 = arrayList2.get(i3);
                                            i3++;
                                            castMember = (CastMember) obj4;
                                            if (!c24.J(castMember.getName())) {
                                                me4 me4Var11 = me4.a;
                                                if (!me4.T(castMember.getName())) {
                                                    arrayList3.add(obj4);
                                                }
                                            }
                                        }
                                        if (arrayList3.isEmpty()) {
                                            rw1VarS3 = null;
                                            objB = arrayList2;
                                        } else {
                                            if (!me4.w) {
                                                me4.w = z;
                                                ClipBoxApplication clipBoxApplication3 = ClipBoxApplication.Z;
                                                string = r66.c().getSharedPreferences("tmdb_latin_names", 0).getString("data", null);
                                                if (string == null) {
                                                    tw1Var6 = new tw1(string);
                                                    itN = tw1Var6.n();
                                                    xv1.e(itN, "keys(...)");
                                                    while (itN.hasNext()) {
                                                        str8 = (String) itN.next();
                                                        xv1.c(str8);
                                                        numK = j24.k(str8);
                                                        if (numK != null) {
                                                            int iIntValue3 = numK.intValue();
                                                            ConcurrentHashMap concurrentHashMap3 = me4.v;
                                                            Integer numValueOf3 = Integer.valueOf(iIntValue3);
                                                            String strW13 = tw1Var6.w(str8, str4);
                                                            xv1.e(strW13, "optString(...)");
                                                            concurrentHashMap3.put(numValueOf3, strW13);
                                                        }
                                                    }
                                                }
                                            }
                                            rw1VarS3 = null;
                                            objB = e86.b(new le4(arrayList3, arrayList2, false ? 1 : 0, 2), this);
                                        }
                                    }
                                } else {
                                    rw1VarS3 = null;
                                    objB = arrayList2;
                                }
                                if (objB != tk0Var) {
                                    tmdbMovie3 = tmdbMovieCopy;
                                    list = arrayList;
                                }
                            }
                        }
                    }
                    tw1Var2 = tw1Var;
                    str6 = str7;
                    rw1VarS = tw1Var2.s("genres");
                    if (rw1VarS != null) {
                        size = rw1VarS.R.size();
                    } else {
                        size = 0;
                    }
                    mv1 mv1VarH7 = q46.h(0, size);
                    arrayList = new ArrayList(kc0.B(mv1VarH7, 10));
                    it = mv1VarH7.iterator();
                    while (true) {
                        lv1Var = (lv1) it;
                        if (lv1Var.T) {
                            break;
                            break;
                        }
                        int iNextInt7 = lv1Var.nextInt();
                        xv1.c(rw1VarS);
                        arrayList.add(rw1VarS.f(iNextInt7).k("name"));
                    }
                    tw1VarT = tw1Var2.t("credits");
                    if (tw1VarT != null) {
                        rw1VarS2 = tw1VarT.s("cast");
                    } else {
                        rw1VarS2 = null;
                    }
                    me4 me4Var12 = me4.a;
                    if (rw1VarS2 != null) {
                        size2 = rw1VarS2.R.size();
                    } else {
                        size2 = 0;
                    }
                    mv1 mv1VarH8 = q46.h(0, Math.min(size2, 10));
                    arrayList2 = new ArrayList(kc0.B(mv1VarH8, 10));
                    it2 = mv1VarH8.iterator();
                    while (true) {
                        lv1Var2 = (lv1) it2;
                        if (lv1Var2.T) {
                            break;
                            break;
                        }
                        int iNextInt8 = lv1Var2.nextInt();
                        xv1.c(rw1VarS2);
                        tw1 tw1VarF4 = rw1VarS2.f(iNextInt8);
                        rw1 rw1Var4 = rw1VarS2;
                        Iterator it6 = it2;
                        int iR4 = tw1VarF4.r(0, TranslateLanguage.INDONESIAN);
                        String strW14 = tw1VarF4.w(str14, str4);
                        xv1.e(strW14, "optString(...)");
                        String str25 = str14;
                        String strW15 = tw1VarF4.w("character", str4);
                        xv1.e(strW15, "optString(...)");
                        arrayList2.add(new CastMember(iR4, strW14, strW15, tw1VarF4.w("profile_path", str4)));
                        rw1VarS2 = rw1Var4;
                        it2 = it6;
                        str14 = str25;
                    }
                    this.X = str6;
                    this.R = tw1Var2;
                    this.S = tmdbMovieCopy;
                    this.T = str5;
                    this.U = arrayList;
                    this.W = 5;
                    if (arrayList2.isEmpty()) {
                        objA3 = me4.y();
                        obj3 = str15;
                        if (!(objA3 instanceof dm3)) {
                            obj3 = objA3;
                        }
                        if (cu3.i(TranslateLanguage.CHINESE, TranslateLanguage.JAPANESE, TranslateLanguage.KOREAN, TranslateLanguage.ARABIC, TranslateLanguage.PERSIAN, TranslateLanguage.HEBREW, "iw", TranslateLanguage.RUSSIAN, TranslateLanguage.UKRAINIAN, TranslateLanguage.BULGARIAN, "sr", TranslateLanguage.GREEK, TranslateLanguage.HINDI, TranslateLanguage.BENGALI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, "ml", TranslateLanguage.MARATHI, TranslateLanguage.GUJARATI, "pa", "or", TranslateLanguage.URDU, TranslateLanguage.THAI, "am").contains(c24.j0((String) obj3, '-'))) {
                            rw1VarS3 = null;
                            objB = arrayList2;
                        } else {
                            arrayList3 = new ArrayList();
                            size3 = arrayList2.size();
                            i3 = 0;
                            while (i3 < size3) {
                                obj4 = arrayList2.get(i3);
                                i3++;
                                castMember = (CastMember) obj4;
                                if (!c24.J(castMember.getName())) {
                                    me4 me4Var13 = me4.a;
                                    if (!me4.T(castMember.getName())) {
                                        arrayList3.add(obj4);
                                    }
                                }
                            }
                            if (arrayList3.isEmpty()) {
                                rw1VarS3 = null;
                                objB = arrayList2;
                            } else {
                                if (!me4.w) {
                                    me4.w = z;
                                    ClipBoxApplication clipBoxApplication4 = ClipBoxApplication.Z;
                                    string = r66.c().getSharedPreferences("tmdb_latin_names", 0).getString("data", null);
                                    if (string == null) {
                                        tw1Var6 = new tw1(string);
                                        itN = tw1Var6.n();
                                        xv1.e(itN, "keys(...)");
                                        while (itN.hasNext()) {
                                            str8 = (String) itN.next();
                                            xv1.c(str8);
                                            numK = j24.k(str8);
                                            if (numK != null) {
                                                int iIntValue4 = numK.intValue();
                                                ConcurrentHashMap concurrentHashMap4 = me4.v;
                                                Integer numValueOf4 = Integer.valueOf(iIntValue4);
                                                String strW16 = tw1Var6.w(str8, str4);
                                                xv1.e(strW16, "optString(...)");
                                                concurrentHashMap4.put(numValueOf4, strW16);
                                            }
                                        }
                                    }
                                }
                                rw1VarS3 = null;
                                objB = e86.b(new le4(arrayList3, arrayList2, false ? 1 : 0, 2), this);
                            }
                        }
                    } else {
                        rw1VarS3 = null;
                        objB = arrayList2;
                    }
                    if (objB != tk0Var) {
                        tmdbMovie3 = tmdbMovieCopy;
                        list = arrayList;
                    }
                } else {
                    tw1Var2 = tw1Var;
                    str6 = str;
                    tmdbMovieCopy = tmdbMovie;
                    rw1VarS = tw1Var2.s("genres");
                    if (rw1VarS != null) {
                        size = rw1VarS.R.size();
                    } else {
                        size = 0;
                    }
                    mv1 mv1VarH9 = q46.h(0, size);
                    arrayList = new ArrayList(kc0.B(mv1VarH9, 10));
                    it = mv1VarH9.iterator();
                    while (true) {
                        lv1Var = (lv1) it;
                        if (lv1Var.T) {
                            break;
                            break;
                        }
                        int iNextInt9 = lv1Var.nextInt();
                        xv1.c(rw1VarS);
                        arrayList.add(rw1VarS.f(iNextInt9).k("name"));
                    }
                    tw1VarT = tw1Var2.t("credits");
                    if (tw1VarT != null) {
                        rw1VarS2 = tw1VarT.s("cast");
                    } else {
                        rw1VarS2 = null;
                    }
                    me4 me4Var14 = me4.a;
                    if (rw1VarS2 != null) {
                        size2 = rw1VarS2.R.size();
                    } else {
                        size2 = 0;
                    }
                    mv1 mv1VarH10 = q46.h(0, Math.min(size2, 10));
                    arrayList2 = new ArrayList(kc0.B(mv1VarH10, 10));
                    it2 = mv1VarH10.iterator();
                    while (true) {
                        lv1Var2 = (lv1) it2;
                        if (lv1Var2.T) {
                            break;
                            break;
                        }
                        int iNextInt10 = lv1Var2.nextInt();
                        xv1.c(rw1VarS2);
                        tw1 tw1VarF5 = rw1VarS2.f(iNextInt10);
                        rw1 rw1Var5 = rw1VarS2;
                        Iterator it7 = it2;
                        int iR5 = tw1VarF5.r(0, TranslateLanguage.INDONESIAN);
                        String strW17 = tw1VarF5.w(str14, str4);
                        xv1.e(strW17, "optString(...)");
                        String str26 = str14;
                        String strW18 = tw1VarF5.w("character", str4);
                        xv1.e(strW18, "optString(...)");
                        arrayList2.add(new CastMember(iR5, strW17, strW18, tw1VarF5.w("profile_path", str4)));
                        rw1VarS2 = rw1Var5;
                        it2 = it7;
                        str14 = str26;
                    }
                    this.X = str6;
                    this.R = tw1Var2;
                    this.S = tmdbMovieCopy;
                    this.T = str5;
                    this.U = arrayList;
                    this.W = 5;
                    if (arrayList2.isEmpty()) {
                        objA3 = me4.y();
                        obj3 = str15;
                        if (!(objA3 instanceof dm3)) {
                            obj3 = objA3;
                        }
                        if (cu3.i(TranslateLanguage.CHINESE, TranslateLanguage.JAPANESE, TranslateLanguage.KOREAN, TranslateLanguage.ARABIC, TranslateLanguage.PERSIAN, TranslateLanguage.HEBREW, "iw", TranslateLanguage.RUSSIAN, TranslateLanguage.UKRAINIAN, TranslateLanguage.BULGARIAN, "sr", TranslateLanguage.GREEK, TranslateLanguage.HINDI, TranslateLanguage.BENGALI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, "ml", TranslateLanguage.MARATHI, TranslateLanguage.GUJARATI, "pa", "or", TranslateLanguage.URDU, TranslateLanguage.THAI, "am").contains(c24.j0((String) obj3, '-'))) {
                            rw1VarS3 = null;
                            objB = arrayList2;
                        } else {
                            arrayList3 = new ArrayList();
                            size3 = arrayList2.size();
                            i3 = 0;
                            while (i3 < size3) {
                                obj4 = arrayList2.get(i3);
                                i3++;
                                castMember = (CastMember) obj4;
                                if (!c24.J(castMember.getName())) {
                                    me4 me4Var15 = me4.a;
                                    if (!me4.T(castMember.getName())) {
                                        arrayList3.add(obj4);
                                    }
                                }
                            }
                            if (arrayList3.isEmpty()) {
                                rw1VarS3 = null;
                                objB = arrayList2;
                            } else {
                                if (!me4.w) {
                                    me4.w = z;
                                    ClipBoxApplication clipBoxApplication5 = ClipBoxApplication.Z;
                                    string = r66.c().getSharedPreferences("tmdb_latin_names", 0).getString("data", null);
                                    if (string == null) {
                                        tw1Var6 = new tw1(string);
                                        itN = tw1Var6.n();
                                        xv1.e(itN, "keys(...)");
                                        while (itN.hasNext()) {
                                            str8 = (String) itN.next();
                                            xv1.c(str8);
                                            numK = j24.k(str8);
                                            if (numK != null) {
                                                int iIntValue5 = numK.intValue();
                                                ConcurrentHashMap concurrentHashMap5 = me4.v;
                                                Integer numValueOf5 = Integer.valueOf(iIntValue5);
                                                String strW19 = tw1Var6.w(str8, str4);
                                                xv1.e(strW19, "optString(...)");
                                                concurrentHashMap5.put(numValueOf5, strW19);
                                            }
                                        }
                                    }
                                }
                                rw1VarS3 = null;
                                objB = e86.b(new le4(arrayList3, arrayList2, false ? 1 : 0, 2), this);
                            }
                        }
                    } else {
                        rw1VarS3 = null;
                        objB = arrayList2;
                    }
                    if (objB != tk0Var) {
                        tmdbMovie3 = tmdbMovieCopy;
                        list = arrayList;
                    }
                }
                return tk0Var;
            }
            if (i7 == 3) {
                TmdbMovie tmdbMovie5 = (TmdbMovie) this.U;
                tw1Var4 = (tw1) this.T;
                str5 = (String) this.S;
                tw1Var = (tw1) this.R;
                str = (String) this.X;
                o56.d(obj);
                tmdbMovie2 = tmdbMovie5;
                obj2 = "tv";
                str4 = "";
                objG = obj;
                z = true;
                tmdbMovieCopy = tmdbMovie2.copy((8189 & 1) != 0 ? tmdbMovie2.id : 0, (8189 & 2) != 0 ? tmdbMovie2.title : null, (8189 & 4) != 0 ? tmdbMovie2.posterPath : null, (8189 & 8) != 0 ? tmdbMovie2.backdropPath : null, (8189 & 16) != 0 ? tmdbMovie2.overview : (String) objG, (8189 & 32) != 0 ? tmdbMovie2.releaseDate : null, (8189 & 64) != 0 ? tmdbMovie2.voteAverage : 0.0d, (8189 & 128) != 0 ? tmdbMovie2.mediaType : null, (8189 & 256) != 0 ? tmdbMovie2.genreIds : null, (8189 & 512) != 0 ? tmdbMovie2.voteCount : 0, (8189 & 1024) != 0 ? tmdbMovie2.adult : false, (8189 & 2048) != 0 ? tmdbMovie2.originalLanguage : null, (8189 & 4096) != 0 ? tmdbMovie2.originalTitle : null);
                tw1Var3 = tw1Var4;
                str7 = str;
                xv1.c(str5);
                if (c24.J(str5)) {
                    strW3 = tw1Var3.w("tagline", str4);
                    xv1.c(strW3);
                    if (!c24.J(strW3)) {
                        me4 me4Var16 = me4.a;
                        String strY7 = me4.y();
                        this.X = str7;
                        this.R = tw1Var;
                        this.S = tmdbMovieCopy;
                        this.T = null;
                        this.U = null;
                        this.W = 4;
                        objG2 = l46.g(jw0.b, new so(14, strY7, strW3, null), this);
                        if (objG2 != tk0Var) {
                            tw1Var5 = tw1Var;
                            str5 = (String) objG2;
                            tw1Var2 = tw1Var5;
                            str6 = str7;
                            rw1VarS = tw1Var2.s("genres");
                            if (rw1VarS != null) {
                                size = rw1VarS.R.size();
                            } else {
                                size = 0;
                            }
                            mv1 mv1VarH11 = q46.h(0, size);
                            arrayList = new ArrayList(kc0.B(mv1VarH11, 10));
                            it = mv1VarH11.iterator();
                            while (true) {
                                lv1Var = (lv1) it;
                                if (lv1Var.T) {
                                    break;
                                    break;
                                }
                                int iNextInt11 = lv1Var.nextInt();
                                xv1.c(rw1VarS);
                                arrayList.add(rw1VarS.f(iNextInt11).k("name"));
                            }
                            tw1VarT = tw1Var2.t("credits");
                            if (tw1VarT != null) {
                                rw1VarS2 = tw1VarT.s("cast");
                            } else {
                                rw1VarS2 = null;
                            }
                            me4 me4Var17 = me4.a;
                            if (rw1VarS2 != null) {
                                size2 = rw1VarS2.R.size();
                            } else {
                                size2 = 0;
                            }
                            mv1 mv1VarH12 = q46.h(0, Math.min(size2, 10));
                            arrayList2 = new ArrayList(kc0.B(mv1VarH12, 10));
                            it2 = mv1VarH12.iterator();
                            while (true) {
                                lv1Var2 = (lv1) it2;
                                if (lv1Var2.T) {
                                    break;
                                    break;
                                }
                                int iNextInt12 = lv1Var2.nextInt();
                                xv1.c(rw1VarS2);
                                tw1 tw1VarF6 = rw1VarS2.f(iNextInt12);
                                rw1 rw1Var6 = rw1VarS2;
                                Iterator it8 = it2;
                                int iR6 = tw1VarF6.r(0, TranslateLanguage.INDONESIAN);
                                String strW110 = tw1VarF6.w(str14, str4);
                                xv1.e(strW110, "optString(...)");
                                String str27 = str14;
                                String strW111 = tw1VarF6.w("character", str4);
                                xv1.e(strW111, "optString(...)");
                                arrayList2.add(new CastMember(iR6, strW110, strW111, tw1VarF6.w("profile_path", str4)));
                                rw1VarS2 = rw1Var6;
                                it2 = it8;
                                str14 = str27;
                            }
                            this.X = str6;
                            this.R = tw1Var2;
                            this.S = tmdbMovieCopy;
                            this.T = str5;
                            this.U = arrayList;
                            this.W = 5;
                            if (arrayList2.isEmpty()) {
                                objA3 = me4.y();
                                obj3 = str15;
                                if (!(objA3 instanceof dm3)) {
                                    obj3 = objA3;
                                }
                                if (cu3.i(TranslateLanguage.CHINESE, TranslateLanguage.JAPANESE, TranslateLanguage.KOREAN, TranslateLanguage.ARABIC, TranslateLanguage.PERSIAN, TranslateLanguage.HEBREW, "iw", TranslateLanguage.RUSSIAN, TranslateLanguage.UKRAINIAN, TranslateLanguage.BULGARIAN, "sr", TranslateLanguage.GREEK, TranslateLanguage.HINDI, TranslateLanguage.BENGALI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, "ml", TranslateLanguage.MARATHI, TranslateLanguage.GUJARATI, "pa", "or", TranslateLanguage.URDU, TranslateLanguage.THAI, "am").contains(c24.j0((String) obj3, '-'))) {
                                    rw1VarS3 = null;
                                    objB = arrayList2;
                                } else {
                                    arrayList3 = new ArrayList();
                                    size3 = arrayList2.size();
                                    i3 = 0;
                                    while (i3 < size3) {
                                        obj4 = arrayList2.get(i3);
                                        i3++;
                                        castMember = (CastMember) obj4;
                                        if (!c24.J(castMember.getName())) {
                                            me4 me4Var18 = me4.a;
                                            if (!me4.T(castMember.getName())) {
                                                arrayList3.add(obj4);
                                            }
                                        }
                                    }
                                    if (arrayList3.isEmpty()) {
                                        rw1VarS3 = null;
                                        objB = arrayList2;
                                    } else {
                                        if (!me4.w) {
                                            me4.w = z;
                                            ClipBoxApplication clipBoxApplication6 = ClipBoxApplication.Z;
                                            string = r66.c().getSharedPreferences("tmdb_latin_names", 0).getString("data", null);
                                            if (string == null) {
                                                tw1Var6 = new tw1(string);
                                                itN = tw1Var6.n();
                                                xv1.e(itN, "keys(...)");
                                                while (itN.hasNext()) {
                                                    str8 = (String) itN.next();
                                                    xv1.c(str8);
                                                    numK = j24.k(str8);
                                                    if (numK != null) {
                                                        int iIntValue6 = numK.intValue();
                                                        ConcurrentHashMap concurrentHashMap6 = me4.v;
                                                        Integer numValueOf6 = Integer.valueOf(iIntValue6);
                                                        String strW112 = tw1Var6.w(str8, str4);
                                                        xv1.e(strW112, "optString(...)");
                                                        concurrentHashMap6.put(numValueOf6, strW112);
                                                    }
                                                }
                                            }
                                        }
                                        rw1VarS3 = null;
                                        objB = e86.b(new le4(arrayList3, arrayList2, false ? 1 : 0, 2), this);
                                    }
                                }
                            } else {
                                rw1VarS3 = null;
                                objB = arrayList2;
                            }
                            if (objB != tk0Var) {
                                tmdbMovie3 = tmdbMovieCopy;
                                list = arrayList;
                            }
                        }
                    }
                    return tk0Var;
                }
                tw1Var2 = tw1Var;
                str6 = str7;
                rw1VarS = tw1Var2.s("genres");
                if (rw1VarS != null) {
                    size = rw1VarS.R.size();
                } else {
                    size = 0;
                }
                mv1 mv1VarH13 = q46.h(0, size);
                arrayList = new ArrayList(kc0.B(mv1VarH13, 10));
                it = mv1VarH13.iterator();
                while (true) {
                    lv1Var = (lv1) it;
                    if (lv1Var.T) {
                        break;
                        break;
                    }
                    int iNextInt13 = lv1Var.nextInt();
                    xv1.c(rw1VarS);
                    arrayList.add(rw1VarS.f(iNextInt13).k("name"));
                }
                tw1VarT = tw1Var2.t("credits");
                if (tw1VarT != null) {
                    rw1VarS2 = tw1VarT.s("cast");
                } else {
                    rw1VarS2 = null;
                }
                me4 me4Var19 = me4.a;
                if (rw1VarS2 != null) {
                    size2 = rw1VarS2.R.size();
                } else {
                    size2 = 0;
                }
                mv1 mv1VarH14 = q46.h(0, Math.min(size2, 10));
                arrayList2 = new ArrayList(kc0.B(mv1VarH14, 10));
                it2 = mv1VarH14.iterator();
                while (true) {
                    lv1Var2 = (lv1) it2;
                    if (lv1Var2.T) {
                        break;
                        break;
                    }
                    int iNextInt14 = lv1Var2.nextInt();
                    xv1.c(rw1VarS2);
                    tw1 tw1VarF7 = rw1VarS2.f(iNextInt14);
                    rw1 rw1Var7 = rw1VarS2;
                    Iterator it9 = it2;
                    int iR7 = tw1VarF7.r(0, TranslateLanguage.INDONESIAN);
                    String strW113 = tw1VarF7.w(str14, str4);
                    xv1.e(strW113, "optString(...)");
                    String str28 = str14;
                    String strW114 = tw1VarF7.w("character", str4);
                    xv1.e(strW114, "optString(...)");
                    arrayList2.add(new CastMember(iR7, strW113, strW114, tw1VarF7.w("profile_path", str4)));
                    rw1VarS2 = rw1Var7;
                    it2 = it9;
                    str14 = str28;
                }
                this.X = str6;
                this.R = tw1Var2;
                this.S = tmdbMovieCopy;
                this.T = str5;
                this.U = arrayList;
                this.W = 5;
                if (arrayList2.isEmpty()) {
                    objA3 = me4.y();
                    obj3 = str15;
                    if (!(objA3 instanceof dm3)) {
                        obj3 = objA3;
                    }
                    if (cu3.i(TranslateLanguage.CHINESE, TranslateLanguage.JAPANESE, TranslateLanguage.KOREAN, TranslateLanguage.ARABIC, TranslateLanguage.PERSIAN, TranslateLanguage.HEBREW, "iw", TranslateLanguage.RUSSIAN, TranslateLanguage.UKRAINIAN, TranslateLanguage.BULGARIAN, "sr", TranslateLanguage.GREEK, TranslateLanguage.HINDI, TranslateLanguage.BENGALI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, "ml", TranslateLanguage.MARATHI, TranslateLanguage.GUJARATI, "pa", "or", TranslateLanguage.URDU, TranslateLanguage.THAI, "am").contains(c24.j0((String) obj3, '-'))) {
                        rw1VarS3 = null;
                        objB = arrayList2;
                    } else {
                        arrayList3 = new ArrayList();
                        size3 = arrayList2.size();
                        i3 = 0;
                        while (i3 < size3) {
                            obj4 = arrayList2.get(i3);
                            i3++;
                            castMember = (CastMember) obj4;
                            if (!c24.J(castMember.getName())) {
                                me4 me4Var110 = me4.a;
                                if (!me4.T(castMember.getName())) {
                                    arrayList3.add(obj4);
                                }
                            }
                        }
                        if (arrayList3.isEmpty()) {
                            rw1VarS3 = null;
                            objB = arrayList2;
                        } else {
                            if (!me4.w) {
                                me4.w = z;
                                ClipBoxApplication clipBoxApplication7 = ClipBoxApplication.Z;
                                string = r66.c().getSharedPreferences("tmdb_latin_names", 0).getString("data", null);
                                if (string == null) {
                                    tw1Var6 = new tw1(string);
                                    itN = tw1Var6.n();
                                    xv1.e(itN, "keys(...)");
                                    while (itN.hasNext()) {
                                        str8 = (String) itN.next();
                                        xv1.c(str8);
                                        numK = j24.k(str8);
                                        if (numK != null) {
                                            int iIntValue7 = numK.intValue();
                                            ConcurrentHashMap concurrentHashMap7 = me4.v;
                                            Integer numValueOf7 = Integer.valueOf(iIntValue7);
                                            String strW115 = tw1Var6.w(str8, str4);
                                            xv1.e(strW115, "optString(...)");
                                            concurrentHashMap7.put(numValueOf7, strW115);
                                        }
                                    }
                                }
                            }
                            rw1VarS3 = null;
                            objB = e86.b(new le4(arrayList3, arrayList2, false ? 1 : 0, 2), this);
                        }
                    }
                } else {
                    rw1VarS3 = null;
                    objB = arrayList2;
                }
                if (objB != tk0Var) {
                    tmdbMovie3 = tmdbMovieCopy;
                    list = arrayList;
                }
                return tk0Var;
            }
            if (i7 == 4) {
                TmdbMovie tmdbMovie6 = (TmdbMovie) this.S;
                tw1Var5 = (tw1) this.R;
                str7 = (String) this.X;
                o56.d(obj);
                obj2 = "tv";
                str4 = "";
                tmdbMovieCopy = tmdbMovie6;
                objG2 = obj;
                z = true;
                str5 = (String) objG2;
                tw1Var2 = tw1Var5;
                str6 = str7;
                rw1VarS = tw1Var2.s("genres");
                if (rw1VarS != null) {
                    size = rw1VarS.R.size();
                } else {
                    size = 0;
                }
                mv1 mv1VarH15 = q46.h(0, size);
                arrayList = new ArrayList(kc0.B(mv1VarH15, 10));
                it = mv1VarH15.iterator();
                while (true) {
                    lv1Var = (lv1) it;
                    if (lv1Var.T) {
                        break;
                    }
                    int iNextInt15 = lv1Var.nextInt();
                    xv1.c(rw1VarS);
                    arrayList.add(rw1VarS.f(iNextInt15).k("name"));
                }
                tw1VarT = tw1Var2.t("credits");
                if (tw1VarT != null) {
                    rw1VarS2 = tw1VarT.s("cast");
                } else {
                    rw1VarS2 = null;
                }
                me4 me4Var111 = me4.a;
                if (rw1VarS2 != null) {
                    size2 = rw1VarS2.R.size();
                } else {
                    size2 = 0;
                }
                mv1 mv1VarH16 = q46.h(0, Math.min(size2, 10));
                arrayList2 = new ArrayList(kc0.B(mv1VarH16, 10));
                it2 = mv1VarH16.iterator();
                while (true) {
                    lv1Var2 = (lv1) it2;
                    if (lv1Var2.T) {
                        break;
                    }
                    int iNextInt16 = lv1Var2.nextInt();
                    xv1.c(rw1VarS2);
                    tw1 tw1VarF8 = rw1VarS2.f(iNextInt16);
                    rw1 rw1Var8 = rw1VarS2;
                    Iterator it10 = it2;
                    int iR8 = tw1VarF8.r(0, TranslateLanguage.INDONESIAN);
                    String strW116 = tw1VarF8.w(str14, str4);
                    xv1.e(strW116, "optString(...)");
                    String str29 = str14;
                    String strW117 = tw1VarF8.w("character", str4);
                    xv1.e(strW117, "optString(...)");
                    arrayList2.add(new CastMember(iR8, strW116, strW117, tw1VarF8.w("profile_path", str4)));
                    rw1VarS2 = rw1Var8;
                    it2 = it10;
                    str14 = str29;
                }
                this.X = str6;
                this.R = tw1Var2;
                this.S = tmdbMovieCopy;
                this.T = str5;
                this.U = arrayList;
                this.W = 5;
                if (arrayList2.isEmpty()) {
                    try {
                        objA3 = me4.y();
                    } catch (Throwable th2) {
                        objA3 = o56.a(th2);
                    }
                    obj3 = str15;
                    if (!(objA3 instanceof dm3)) {
                        obj3 = objA3;
                    }
                    if (cu3.i(TranslateLanguage.CHINESE, TranslateLanguage.JAPANESE, TranslateLanguage.KOREAN, TranslateLanguage.ARABIC, TranslateLanguage.PERSIAN, TranslateLanguage.HEBREW, "iw", TranslateLanguage.RUSSIAN, TranslateLanguage.UKRAINIAN, TranslateLanguage.BULGARIAN, "sr", TranslateLanguage.GREEK, TranslateLanguage.HINDI, TranslateLanguage.BENGALI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, "ml", TranslateLanguage.MARATHI, TranslateLanguage.GUJARATI, "pa", "or", TranslateLanguage.URDU, TranslateLanguage.THAI, "am").contains(c24.j0((String) obj3, '-'))) {
                        rw1VarS3 = null;
                        objB = arrayList2;
                    } else {
                        arrayList3 = new ArrayList();
                        size3 = arrayList2.size();
                        i3 = 0;
                        while (i3 < size3) {
                            obj4 = arrayList2.get(i3);
                            i3++;
                            castMember = (CastMember) obj4;
                            if (!c24.J(castMember.getName())) {
                                me4 me4Var112 = me4.a;
                                if (!me4.T(castMember.getName())) {
                                    arrayList3.add(obj4);
                                }
                            }
                        }
                        if (arrayList3.isEmpty()) {
                            rw1VarS3 = null;
                            objB = arrayList2;
                        } else {
                            if (!me4.w) {
                                me4.w = z;
                                try {
                                    ClipBoxApplication clipBoxApplication8 = ClipBoxApplication.Z;
                                    string = r66.c().getSharedPreferences("tmdb_latin_names", 0).getString("data", null);
                                    if (string == null) {
                                        tw1Var6 = new tw1(string);
                                        itN = tw1Var6.n();
                                        xv1.e(itN, "keys(...)");
                                        while (itN.hasNext()) {
                                            str8 = (String) itN.next();
                                            xv1.c(str8);
                                            numK = j24.k(str8);
                                            if (numK != null) {
                                                int iIntValue8 = numK.intValue();
                                                ConcurrentHashMap concurrentHashMap8 = me4.v;
                                                Integer numValueOf8 = Integer.valueOf(iIntValue8);
                                                String strW118 = tw1Var6.w(str8, str4);
                                                xv1.e(strW118, "optString(...)");
                                                concurrentHashMap8.put(numValueOf8, strW118);
                                            }
                                        }
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                            rw1VarS3 = null;
                            objB = e86.b(new le4(arrayList3, arrayList2, false ? 1 : 0, 2), this);
                        }
                    }
                } else {
                    rw1VarS3 = null;
                    objB = arrayList2;
                }
                if (objB != tk0Var) {
                    tmdbMovie3 = tmdbMovieCopy;
                    list = arrayList;
                }
                return tk0Var;
            }
            if (i7 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list2 = (List) this.U;
            str5 = (String) this.T;
            TmdbMovie tmdbMovie7 = (TmdbMovie) this.S;
            tw1Var2 = (tw1) this.R;
            str6 = (String) this.X;
            o56.d(obj);
            list = list2;
            obj2 = "tv";
            str4 = "";
            tmdbMovie3 = tmdbMovie7;
            rw1VarS3 = null;
            objB = obj;
            z = true;
        }
        String str30 = str5;
        List list3 = (List) objB;
        me4 me4Var20 = me4.a;
        String strJ0 = me4.j0(tw1Var2, this.Z);
        xv1.c(str30);
        int iR9 = tw1Var2.r(0, "runtime");
        obj5 = obj2;
        if (xv1.a(this.Z, obj5)) {
            tw1VarT3 = tw1Var2.t("external_ids");
            if (tw1VarT3 != null) {
                strW4 = tw1VarT3.w("imdb_id", str4);
            } else {
                strW4 = rw1VarS3;
            }
        } else {
            strW4 = tw1Var2.w("imdb_id", str4);
        }
        try {
            if (strW4 == null && !c24.J(strW4) && !strW4.equals("null")) {
                i4 = 0;
                if (k24.u(strW4, "tt", false)) {
                    str9 = strW4;
                }
                Integer num = new Integer(tw1Var2.r(i4, "number_of_seasons"));
                str10 = this.Z;
                int iIntValue9 = num.intValue();
                if (xv1.a(str10, obj5) || iIntValue9 <= 0) {
                    r28 = rw1VarS3;
                } else {
                    r28 = num;
                }
                str11 = this.Z;
                str12 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
                zContains = cu3.i("Rumored", "Planned", "In Production", "Post Production").contains(tw1Var2.w("status", str4));
                if (xv1.a(str11, obj5)) {
                    if (tw1Var2.t("last_episode_to_air") != null) {
                        r0 = z;
                    } else {
                        r0 = i4;
                    }
                    strY3 = me4.Y(tw1Var2.w("first_air_date", str4));
                    r7 = zContains;
                    if (r0 == 0) {
                        if (strY3 != null) {
                            xv1.c(str12);
                            if (strY3.compareTo(str12) > 0) {
                                r1 = z;
                            } else {
                                r1 = i4;
                            }
                            r7 = r1;
                        }
                        if (r7 != 0) {
                            r31 = z;
                        }
                    }
                    r31 = i4;
                } else {
                    arrayList4 = new ArrayList();
                    strY = me4.Y(tw1Var2.w("release_date", str4));
                    if (strY != null) {
                        arrayList4.add(strY);
                    }
                    tw1VarT2 = tw1Var2.t("release_dates");
                    if (tw1VarT2 != null) {
                        rw1VarS3 = tw1VarT2.s("results");
                    }
                    if (rw1VarS3 != null) {
                        size4 = rw1VarS3.R.size();
                    } else {
                        size4 = i4;
                    }
                    for (i5 = i4; i5 < size4; i5++) {
                        xv1.c(rw1VarS3);
                        rw1VarS4 = rw1VarS3.f(i5).s("release_dates");
                        if (rw1VarS4 == null) {
                            size5 = rw1VarS4.R.size();
                            for (i6 = i4; i6 < size5; i6++) {
                                strY2 = me4.Y(rw1VarS4.f(i6).w("release_date", str4));
                                if (strY2 != null) {
                                    arrayList4.add(strY2);
                                }
                            }
                        }
                    }
                    str13 = (String) ic0.f0(arrayList4);
                    if (str13 != null) {
                        xv1.c(str12);
                        if (str13.compareTo(str12) > 0) {
                            r31 = z;
                        } else {
                            r31 = i4;
                        }
                    } else {
                        r31 = zContains ? 1 : 0;
                    }
                }
                TmdbDetail tmdbDetail2 = new TmdbDetail(tmdbMovie3, str30, iR9, list, str9, r28, list3, strJ0, r31);
                me4.f.put(str6, tmdbDetail2);
                return tmdbDetail2;
            }
            i4 = 0;
            str12 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
            zContains = cu3.i("Rumored", "Planned", "In Production", "Post Production").contains(tw1Var2.w("status", str4));
            if (xv1.a(str11, obj5)) {
                if (tw1Var2.t("last_episode_to_air") != null) {
                    r0 = z;
                } else {
                    r0 = i4;
                }
                strY3 = me4.Y(tw1Var2.w("first_air_date", str4));
                r7 = zContains;
                if (r0 == 0) {
                    if (strY3 != null) {
                        xv1.c(str12);
                        if (strY3.compareTo(str12) > 0) {
                            r1 = z;
                        } else {
                            r1 = i4;
                        }
                        r7 = r1;
                    }
                    if (r7 != 0) {
                        r31 = z;
                    }
                }
                r31 = i4;
            } else {
                arrayList4 = new ArrayList();
                strY = me4.Y(tw1Var2.w("release_date", str4));
                if (strY != null) {
                    arrayList4.add(strY);
                }
                tw1VarT2 = tw1Var2.t("release_dates");
                if (tw1VarT2 != null) {
                    rw1VarS3 = tw1VarT2.s("results");
                }
                if (rw1VarS3 != null) {
                    size4 = rw1VarS3.R.size();
                } else {
                    size4 = i4;
                }
                while (i5 < size4) {
                    xv1.c(rw1VarS3);
                    rw1VarS4 = rw1VarS3.f(i5).s("release_dates");
                    if (rw1VarS4 == null) {
                        size5 = rw1VarS4.R.size();
                        while (i6 < size5) {
                            strY2 = me4.Y(rw1VarS4.f(i6).w("release_date", str4));
                            if (strY2 != null) {
                                arrayList4.add(strY2);
                            }
                        }
                    }
                }
                str13 = (String) ic0.f0(arrayList4);
                if (str13 != null) {
                    xv1.c(str12);
                    if (str13.compareTo(str12) > 0) {
                        r31 = z;
                    } else {
                        r31 = i4;
                    }
                } else {
                    r31 = zContains ? 1 : 0;
                }
            }
        } catch (Throwable unused2) {
        }
        str9 = rw1VarS3;
        Integer num2 = new Integer(tw1Var2.r(i4, "number_of_seasons"));
        str10 = this.Z;
        int iIntValue10 = num2.intValue();
        if (xv1.a(str10, obj5)) {
            r28 = rw1VarS3;
        } else {
            r28 = rw1VarS3;
        }
        str11 = this.Z;
        TmdbDetail tmdbDetail3 = new TmdbDetail(tmdbMovie3, str30, iR9, list, str9, r28, list3, strJ0, r31);
        me4.f.put(str6, tmdbDetail3);
        return tmdbDetail3;
        tw1 tw1Var8 = (tw1) objH;
        if (tw1Var8 != null) {
            me4 me4Var21 = me4.a;
            TmdbMovie tmdbMovieK0 = me4.k0(tw1Var8, this.Z);
            if (tmdbMovieK0 != null) {
                String strW20 = tw1Var8.w("tagline", str4);
                try {
                    objA2 = me4.y();
                } catch (Throwable th3) {
                    objA2 = o56.a(th3);
                }
                boolean z4 = objA2 instanceof dm3;
                Object obj6 = objA2;
                if (z4) {
                    obj6 = "en-US";
                }
                String strJ1 = c24.j0((String) obj6, '-');
                me4 me4Var22 = me4.a;
                boolean zX0 = me4.x0(tmdbMovieK0, strJ1);
                if (c24.J(tmdbMovieK0.getOverview()) || zX0) {
                    this.X = str;
                    this.R = tw1Var8;
                    this.S = tmdbMovieK0;
                    this.T = strW20;
                    this.V = zX0;
                    this.W = i2;
                    z2 = zX0;
                    objH2 = me4.H(me4Var22, str3, null, "en-US", 0, this, 10);
                    if (objH2 != tk0Var) {
                        tw1Var = tw1Var8;
                        tmdbMovie = tmdbMovieK0;
                        str5 = strW20;
                        tw1Var3 = (tw1) objH2;
                        if (tw1Var3 != null) {
                            if (z2) {
                                strW2 = tw1Var3.w("title", str4);
                                if (c24.J(strW2)) {
                                    strW2 = tw1Var3.w("name", str4);
                                }
                                xv1.c(strW2);
                                if (c24.J(strW2)) {
                                    tmdbMovieCopy2 = tmdbMovie;
                                } else {
                                    tmdbMovieCopy2 = tmdbMovie;
                                }
                            } else {
                                tmdbMovieCopy2 = tmdbMovie;
                            }
                            if (c24.J(tmdbMovieCopy2.getOverview())) {
                                strW = tw1Var3.w("overview", str4);
                                xv1.c(strW);
                                if (!c24.J(strW)) {
                                    me4 me4Var23 = me4.a;
                                    String strY8 = me4.y();
                                    this.X = str;
                                    this.R = tw1Var;
                                    this.S = str5;
                                    this.T = tw1Var3;
                                    this.U = tmdbMovieCopy2;
                                    this.W = 3;
                                    tmdbMovie2 = tmdbMovieCopy2;
                                    objG = l46.g(jw0.b, new so(14, strY8, strW, qj0Var), this);
                                    if (objG != tk0Var) {
                                        tw1Var4 = tw1Var3;
                                        tmdbMovieCopy = tmdbMovie2.copy((8189 & 1) != 0 ? tmdbMovie2.id : 0, (8189 & 2) != 0 ? tmdbMovie2.title : null, (8189 & 4) != 0 ? tmdbMovie2.posterPath : null, (8189 & 8) != 0 ? tmdbMovie2.backdropPath : null, (8189 & 16) != 0 ? tmdbMovie2.overview : (String) objG, (8189 & 32) != 0 ? tmdbMovie2.releaseDate : null, (8189 & 64) != 0 ? tmdbMovie2.voteAverage : 0.0d, (8189 & 128) != 0 ? tmdbMovie2.mediaType : null, (8189 & 256) != 0 ? tmdbMovie2.genreIds : null, (8189 & 512) != 0 ? tmdbMovie2.voteCount : 0, (8189 & 1024) != 0 ? tmdbMovie2.adult : false, (8189 & 2048) != 0 ? tmdbMovie2.originalLanguage : null, (8189 & 4096) != 0 ? tmdbMovie2.originalTitle : null);
                                        tw1Var3 = tw1Var4;
                                        str7 = str;
                                        xv1.c(str5);
                                        if (c24.J(str5)) {
                                            strW3 = tw1Var3.w("tagline", str4);
                                            xv1.c(strW3);
                                            if (!c24.J(strW3)) {
                                                me4 me4Var113 = me4.a;
                                                String strY9 = me4.y();
                                                this.X = str7;
                                                this.R = tw1Var;
                                                this.S = tmdbMovieCopy;
                                                this.T = null;
                                                this.U = null;
                                                this.W = 4;
                                                objG2 = l46.g(jw0.b, new so(14, strY9, strW3, null), this);
                                                if (objG2 != tk0Var) {
                                                    tw1Var5 = tw1Var;
                                                    str5 = (String) objG2;
                                                    tw1Var2 = tw1Var5;
                                                    str6 = str7;
                                                    rw1VarS = tw1Var2.s("genres");
                                                    if (rw1VarS != null) {
                                                        size = rw1VarS.R.size();
                                                    } else {
                                                        size = 0;
                                                    }
                                                    mv1 mv1VarH17 = q46.h(0, size);
                                                    arrayList = new ArrayList(kc0.B(mv1VarH17, 10));
                                                    it = mv1VarH17.iterator();
                                                    while (true) {
                                                        lv1Var = (lv1) it;
                                                        if (lv1Var.T) {
                                                            break;
                                                            break;
                                                        }
                                                        int iNextInt17 = lv1Var.nextInt();
                                                        xv1.c(rw1VarS);
                                                        arrayList.add(rw1VarS.f(iNextInt17).k("name"));
                                                    }
                                                    tw1VarT = tw1Var2.t("credits");
                                                    if (tw1VarT != null) {
                                                        rw1VarS2 = tw1VarT.s("cast");
                                                    } else {
                                                        rw1VarS2 = null;
                                                    }
                                                    me4 me4Var114 = me4.a;
                                                    if (rw1VarS2 != null) {
                                                        size2 = rw1VarS2.R.size();
                                                    } else {
                                                        size2 = 0;
                                                    }
                                                    mv1 mv1VarH18 = q46.h(0, Math.min(size2, 10));
                                                    arrayList2 = new ArrayList(kc0.B(mv1VarH18, 10));
                                                    it2 = mv1VarH18.iterator();
                                                    while (true) {
                                                        lv1Var2 = (lv1) it2;
                                                        if (lv1Var2.T) {
                                                            break;
                                                            break;
                                                        }
                                                        int iNextInt18 = lv1Var2.nextInt();
                                                        xv1.c(rw1VarS2);
                                                        tw1 tw1VarF9 = rw1VarS2.f(iNextInt18);
                                                        rw1 rw1Var9 = rw1VarS2;
                                                        Iterator it11 = it2;
                                                        int iR10 = tw1VarF9.r(0, TranslateLanguage.INDONESIAN);
                                                        String strW119 = tw1VarF9.w(str14, str4);
                                                        xv1.e(strW119, "optString(...)");
                                                        String str210 = str14;
                                                        String strW1110 = tw1VarF9.w("character", str4);
                                                        xv1.e(strW1110, "optString(...)");
                                                        arrayList2.add(new CastMember(iR10, strW119, strW1110, tw1VarF9.w("profile_path", str4)));
                                                        rw1VarS2 = rw1Var9;
                                                        it2 = it11;
                                                        str14 = str210;
                                                    }
                                                    this.X = str6;
                                                    this.R = tw1Var2;
                                                    this.S = tmdbMovieCopy;
                                                    this.T = str5;
                                                    this.U = arrayList;
                                                    this.W = 5;
                                                    if (arrayList2.isEmpty()) {
                                                        objA3 = me4.y();
                                                        obj3 = str15;
                                                        if (!(objA3 instanceof dm3)) {
                                                            obj3 = objA3;
                                                        }
                                                        if (cu3.i(TranslateLanguage.CHINESE, TranslateLanguage.JAPANESE, TranslateLanguage.KOREAN, TranslateLanguage.ARABIC, TranslateLanguage.PERSIAN, TranslateLanguage.HEBREW, "iw", TranslateLanguage.RUSSIAN, TranslateLanguage.UKRAINIAN, TranslateLanguage.BULGARIAN, "sr", TranslateLanguage.GREEK, TranslateLanguage.HINDI, TranslateLanguage.BENGALI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, "ml", TranslateLanguage.MARATHI, TranslateLanguage.GUJARATI, "pa", "or", TranslateLanguage.URDU, TranslateLanguage.THAI, "am").contains(c24.j0((String) obj3, '-'))) {
                                                            rw1VarS3 = null;
                                                            objB = arrayList2;
                                                        } else {
                                                            arrayList3 = new ArrayList();
                                                            size3 = arrayList2.size();
                                                            i3 = 0;
                                                            while (i3 < size3) {
                                                                obj4 = arrayList2.get(i3);
                                                                i3++;
                                                                castMember = (CastMember) obj4;
                                                                if (!c24.J(castMember.getName())) {
                                                                    me4 me4Var115 = me4.a;
                                                                    if (!me4.T(castMember.getName())) {
                                                                        arrayList3.add(obj4);
                                                                    }
                                                                }
                                                            }
                                                            if (arrayList3.isEmpty()) {
                                                                rw1VarS3 = null;
                                                                objB = arrayList2;
                                                            } else {
                                                                if (!me4.w) {
                                                                    me4.w = z;
                                                                    ClipBoxApplication clipBoxApplication9 = ClipBoxApplication.Z;
                                                                    string = r66.c().getSharedPreferences("tmdb_latin_names", 0).getString("data", null);
                                                                    if (string == null) {
                                                                        tw1Var6 = new tw1(string);
                                                                        itN = tw1Var6.n();
                                                                        xv1.e(itN, "keys(...)");
                                                                        while (itN.hasNext()) {
                                                                            str8 = (String) itN.next();
                                                                            xv1.c(str8);
                                                                            numK = j24.k(str8);
                                                                            if (numK != null) {
                                                                                int iIntValue11 = numK.intValue();
                                                                                ConcurrentHashMap concurrentHashMap9 = me4.v;
                                                                                Integer numValueOf9 = Integer.valueOf(iIntValue11);
                                                                                String strW1111 = tw1Var6.w(str8, str4);
                                                                                xv1.e(strW1111, "optString(...)");
                                                                                concurrentHashMap9.put(numValueOf9, strW1111);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                rw1VarS3 = null;
                                                                objB = e86.b(new le4(arrayList3, arrayList2, false ? 1 : 0, 2), this);
                                                            }
                                                        }
                                                    } else {
                                                        rw1VarS3 = null;
                                                        objB = arrayList2;
                                                    }
                                                    if (objB != tk0Var) {
                                                        tmdbMovie3 = tmdbMovieCopy;
                                                        list = arrayList;
                                                        String str31 = str5;
                                                        List list4 = (List) objB;
                                                        me4 me4Var24 = me4.a;
                                                        String strJ2 = me4.j0(tw1Var2, this.Z);
                                                        xv1.c(str31);
                                                        int iR11 = tw1Var2.r(0, "runtime");
                                                        obj5 = obj2;
                                                        if (xv1.a(this.Z, obj5)) {
                                                            tw1VarT3 = tw1Var2.t("external_ids");
                                                            if (tw1VarT3 != null) {
                                                                strW4 = tw1VarT3.w("imdb_id", str4);
                                                            } else {
                                                                strW4 = rw1VarS3;
                                                            }
                                                        } else {
                                                            strW4 = tw1Var2.w("imdb_id", str4);
                                                        }
                                                        if (strW4 == null) {
                                                            i4 = 0;
                                                            str9 = rw1VarS3;
                                                        } else {
                                                            i4 = 0;
                                                            str9 = rw1VarS3;
                                                        }
                                                        Integer num3 = new Integer(tw1Var2.r(i4, "number_of_seasons"));
                                                        str10 = this.Z;
                                                        int iIntValue12 = num3.intValue();
                                                        if (xv1.a(str10, obj5)) {
                                                            r28 = rw1VarS3;
                                                        } else {
                                                            r28 = rw1VarS3;
                                                        }
                                                        str11 = this.Z;
                                                        str12 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
                                                        zContains = cu3.i("Rumored", "Planned", "In Production", "Post Production").contains(tw1Var2.w("status", str4));
                                                        if (xv1.a(str11, obj5)) {
                                                            if (tw1Var2.t("last_episode_to_air") != null) {
                                                                r0 = z;
                                                            } else {
                                                                r0 = i4;
                                                            }
                                                            strY3 = me4.Y(tw1Var2.w("first_air_date", str4));
                                                            r7 = zContains;
                                                            if (r0 == 0) {
                                                                if (strY3 != null) {
                                                                    xv1.c(str12);
                                                                    if (strY3.compareTo(str12) > 0) {
                                                                        r1 = z;
                                                                    } else {
                                                                        r1 = i4;
                                                                    }
                                                                    r7 = r1;
                                                                }
                                                                if (r7 != 0) {
                                                                    r31 = z;
                                                                }
                                                            }
                                                            r31 = i4;
                                                        } else {
                                                            arrayList4 = new ArrayList();
                                                            strY = me4.Y(tw1Var2.w("release_date", str4));
                                                            if (strY != null) {
                                                                arrayList4.add(strY);
                                                            }
                                                            tw1VarT2 = tw1Var2.t("release_dates");
                                                            if (tw1VarT2 != null) {
                                                                rw1VarS3 = tw1VarT2.s("results");
                                                            }
                                                            if (rw1VarS3 != null) {
                                                                size4 = rw1VarS3.R.size();
                                                            } else {
                                                                size4 = i4;
                                                            }
                                                            while (i5 < size4) {
                                                                xv1.c(rw1VarS3);
                                                                rw1VarS4 = rw1VarS3.f(i5).s("release_dates");
                                                                if (rw1VarS4 == null) {
                                                                    size5 = rw1VarS4.R.size();
                                                                    while (i6 < size5) {
                                                                        strY2 = me4.Y(rw1VarS4.f(i6).w("release_date", str4));
                                                                        if (strY2 != null) {
                                                                            arrayList4.add(strY2);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            str13 = (String) ic0.f0(arrayList4);
                                                            if (str13 != null) {
                                                                xv1.c(str12);
                                                                if (str13.compareTo(str12) > 0) {
                                                                    r31 = z;
                                                                } else {
                                                                    r31 = i4;
                                                                }
                                                            } else {
                                                                r31 = zContains ? 1 : 0;
                                                            }
                                                        }
                                                        TmdbDetail tmdbDetail4 = new TmdbDetail(tmdbMovie3, str31, iR11, list, str9, r28, list4, strJ2, r31);
                                                        me4.f.put(str6, tmdbDetail4);
                                                        return tmdbDetail4;
                                                    }
                                                }
                                            }
                                        }
                                        tw1Var2 = tw1Var;
                                        str6 = str7;
                                        rw1VarS = tw1Var2.s("genres");
                                        if (rw1VarS != null) {
                                            size = rw1VarS.R.size();
                                        } else {
                                            size = 0;
                                        }
                                        mv1 mv1VarH19 = q46.h(0, size);
                                        arrayList = new ArrayList(kc0.B(mv1VarH19, 10));
                                        it = mv1VarH19.iterator();
                                        while (true) {
                                            lv1Var = (lv1) it;
                                            if (lv1Var.T) {
                                                break;
                                                break;
                                            }
                                            int iNextInt19 = lv1Var.nextInt();
                                            xv1.c(rw1VarS);
                                            arrayList.add(rw1VarS.f(iNextInt19).k("name"));
                                        }
                                        tw1VarT = tw1Var2.t("credits");
                                        if (tw1VarT != null) {
                                            rw1VarS2 = tw1VarT.s("cast");
                                        } else {
                                            rw1VarS2 = null;
                                        }
                                        me4 me4Var116 = me4.a;
                                        if (rw1VarS2 != null) {
                                            size2 = rw1VarS2.R.size();
                                        } else {
                                            size2 = 0;
                                        }
                                        mv1 mv1VarH110 = q46.h(0, Math.min(size2, 10));
                                        arrayList2 = new ArrayList(kc0.B(mv1VarH110, 10));
                                        it2 = mv1VarH110.iterator();
                                        while (true) {
                                            lv1Var2 = (lv1) it2;
                                            if (lv1Var2.T) {
                                                break;
                                                break;
                                            }
                                            int iNextInt110 = lv1Var2.nextInt();
                                            xv1.c(rw1VarS2);
                                            tw1 tw1VarF10 = rw1VarS2.f(iNextInt110);
                                            rw1 rw1Var10 = rw1VarS2;
                                            Iterator it12 = it2;
                                            int iR12 = tw1VarF10.r(0, TranslateLanguage.INDONESIAN);
                                            String strW1112 = tw1VarF10.w(str14, str4);
                                            xv1.e(strW1112, "optString(...)");
                                            String str211 = str14;
                                            String strW1113 = tw1VarF10.w("character", str4);
                                            xv1.e(strW1113, "optString(...)");
                                            arrayList2.add(new CastMember(iR12, strW1112, strW1113, tw1VarF10.w("profile_path", str4)));
                                            rw1VarS2 = rw1Var10;
                                            it2 = it12;
                                            str14 = str211;
                                        }
                                        this.X = str6;
                                        this.R = tw1Var2;
                                        this.S = tmdbMovieCopy;
                                        this.T = str5;
                                        this.U = arrayList;
                                        this.W = 5;
                                        if (arrayList2.isEmpty()) {
                                            objA3 = me4.y();
                                            obj3 = str15;
                                            if (!(objA3 instanceof dm3)) {
                                                obj3 = objA3;
                                            }
                                            if (cu3.i(TranslateLanguage.CHINESE, TranslateLanguage.JAPANESE, TranslateLanguage.KOREAN, TranslateLanguage.ARABIC, TranslateLanguage.PERSIAN, TranslateLanguage.HEBREW, "iw", TranslateLanguage.RUSSIAN, TranslateLanguage.UKRAINIAN, TranslateLanguage.BULGARIAN, "sr", TranslateLanguage.GREEK, TranslateLanguage.HINDI, TranslateLanguage.BENGALI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, "ml", TranslateLanguage.MARATHI, TranslateLanguage.GUJARATI, "pa", "or", TranslateLanguage.URDU, TranslateLanguage.THAI, "am").contains(c24.j0((String) obj3, '-'))) {
                                                rw1VarS3 = null;
                                                objB = arrayList2;
                                            } else {
                                                arrayList3 = new ArrayList();
                                                size3 = arrayList2.size();
                                                i3 = 0;
                                                while (i3 < size3) {
                                                    obj4 = arrayList2.get(i3);
                                                    i3++;
                                                    castMember = (CastMember) obj4;
                                                    if (!c24.J(castMember.getName())) {
                                                        me4 me4Var117 = me4.a;
                                                        if (!me4.T(castMember.getName())) {
                                                            arrayList3.add(obj4);
                                                        }
                                                    }
                                                }
                                                if (arrayList3.isEmpty()) {
                                                    rw1VarS3 = null;
                                                    objB = arrayList2;
                                                } else {
                                                    if (!me4.w) {
                                                        me4.w = z;
                                                        ClipBoxApplication clipBoxApplication10 = ClipBoxApplication.Z;
                                                        string = r66.c().getSharedPreferences("tmdb_latin_names", 0).getString("data", null);
                                                        if (string == null) {
                                                            tw1Var6 = new tw1(string);
                                                            itN = tw1Var6.n();
                                                            xv1.e(itN, "keys(...)");
                                                            while (itN.hasNext()) {
                                                                str8 = (String) itN.next();
                                                                xv1.c(str8);
                                                                numK = j24.k(str8);
                                                                if (numK != null) {
                                                                    int iIntValue13 = numK.intValue();
                                                                    ConcurrentHashMap concurrentHashMap10 = me4.v;
                                                                    Integer numValueOf10 = Integer.valueOf(iIntValue13);
                                                                    String strW1114 = tw1Var6.w(str8, str4);
                                                                    xv1.e(strW1114, "optString(...)");
                                                                    concurrentHashMap10.put(numValueOf10, strW1114);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    rw1VarS3 = null;
                                                    objB = e86.b(new le4(arrayList3, arrayList2, false ? 1 : 0, 2), this);
                                                }
                                            }
                                        } else {
                                            rw1VarS3 = null;
                                            objB = arrayList2;
                                        }
                                        if (objB != tk0Var) {
                                            tmdbMovie3 = tmdbMovieCopy;
                                            list = arrayList;
                                            String str32 = str5;
                                            List list5 = (List) objB;
                                            me4 me4Var25 = me4.a;
                                            String strJ3 = me4.j0(tw1Var2, this.Z);
                                            xv1.c(str32);
                                            int iR13 = tw1Var2.r(0, "runtime");
                                            obj5 = obj2;
                                            if (xv1.a(this.Z, obj5)) {
                                                tw1VarT3 = tw1Var2.t("external_ids");
                                                if (tw1VarT3 != null) {
                                                    strW4 = tw1VarT3.w("imdb_id", str4);
                                                } else {
                                                    strW4 = rw1VarS3;
                                                }
                                            } else {
                                                strW4 = tw1Var2.w("imdb_id", str4);
                                            }
                                            if (strW4 == null) {
                                                i4 = 0;
                                                str9 = rw1VarS3;
                                            } else {
                                                i4 = 0;
                                                str9 = rw1VarS3;
                                            }
                                            Integer num4 = new Integer(tw1Var2.r(i4, "number_of_seasons"));
                                            str10 = this.Z;
                                            int iIntValue14 = num4.intValue();
                                            if (xv1.a(str10, obj5)) {
                                                r28 = rw1VarS3;
                                            } else {
                                                r28 = rw1VarS3;
                                            }
                                            str11 = this.Z;
                                            str12 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
                                            zContains = cu3.i("Rumored", "Planned", "In Production", "Post Production").contains(tw1Var2.w("status", str4));
                                            if (xv1.a(str11, obj5)) {
                                                if (tw1Var2.t("last_episode_to_air") != null) {
                                                    r0 = z;
                                                } else {
                                                    r0 = i4;
                                                }
                                                strY3 = me4.Y(tw1Var2.w("first_air_date", str4));
                                                r7 = zContains;
                                                if (r0 == 0) {
                                                    if (strY3 != null) {
                                                        xv1.c(str12);
                                                        if (strY3.compareTo(str12) > 0) {
                                                            r1 = z;
                                                        } else {
                                                            r1 = i4;
                                                        }
                                                        r7 = r1;
                                                    }
                                                    if (r7 != 0) {
                                                        r31 = z;
                                                    }
                                                }
                                                r31 = i4;
                                            } else {
                                                arrayList4 = new ArrayList();
                                                strY = me4.Y(tw1Var2.w("release_date", str4));
                                                if (strY != null) {
                                                    arrayList4.add(strY);
                                                }
                                                tw1VarT2 = tw1Var2.t("release_dates");
                                                if (tw1VarT2 != null) {
                                                    rw1VarS3 = tw1VarT2.s("results");
                                                }
                                                if (rw1VarS3 != null) {
                                                    size4 = rw1VarS3.R.size();
                                                } else {
                                                    size4 = i4;
                                                }
                                                while (i5 < size4) {
                                                    xv1.c(rw1VarS3);
                                                    rw1VarS4 = rw1VarS3.f(i5).s("release_dates");
                                                    if (rw1VarS4 == null) {
                                                        size5 = rw1VarS4.R.size();
                                                        while (i6 < size5) {
                                                            strY2 = me4.Y(rw1VarS4.f(i6).w("release_date", str4));
                                                            if (strY2 != null) {
                                                                arrayList4.add(strY2);
                                                            }
                                                        }
                                                    }
                                                }
                                                str13 = (String) ic0.f0(arrayList4);
                                                if (str13 != null) {
                                                    xv1.c(str12);
                                                    if (str13.compareTo(str12) > 0) {
                                                        r31 = z;
                                                    } else {
                                                        r31 = i4;
                                                    }
                                                } else {
                                                    r31 = zContains ? 1 : 0;
                                                }
                                            }
                                            TmdbDetail tmdbDetail5 = new TmdbDetail(tmdbMovie3, str32, iR13, list, str9, r28, list5, strJ3, r31);
                                            me4.f.put(str6, tmdbDetail5);
                                            return tmdbDetail5;
                                        }
                                    }
                                }
                            }
                            tmdbMovieCopy = tmdbMovieCopy2;
                            str7 = str;
                            xv1.c(str5);
                            if (c24.J(str5)) {
                                strW3 = tw1Var3.w("tagline", str4);
                                xv1.c(strW3);
                                if (!c24.J(strW3)) {
                                    me4 me4Var118 = me4.a;
                                    String strY10 = me4.y();
                                    this.X = str7;
                                    this.R = tw1Var;
                                    this.S = tmdbMovieCopy;
                                    this.T = null;
                                    this.U = null;
                                    this.W = 4;
                                    objG2 = l46.g(jw0.b, new so(14, strY10, strW3, null), this);
                                    if (objG2 != tk0Var) {
                                        tw1Var5 = tw1Var;
                                        str5 = (String) objG2;
                                        tw1Var2 = tw1Var5;
                                        str6 = str7;
                                        rw1VarS = tw1Var2.s("genres");
                                        if (rw1VarS != null) {
                                            size = rw1VarS.R.size();
                                        } else {
                                            size = 0;
                                        }
                                        mv1 mv1VarH111 = q46.h(0, size);
                                        arrayList = new ArrayList(kc0.B(mv1VarH111, 10));
                                        it = mv1VarH111.iterator();
                                        while (true) {
                                            lv1Var = (lv1) it;
                                            if (lv1Var.T) {
                                                break;
                                                break;
                                            }
                                            int iNextInt111 = lv1Var.nextInt();
                                            xv1.c(rw1VarS);
                                            arrayList.add(rw1VarS.f(iNextInt111).k("name"));
                                        }
                                        tw1VarT = tw1Var2.t("credits");
                                        if (tw1VarT != null) {
                                            rw1VarS2 = tw1VarT.s("cast");
                                        } else {
                                            rw1VarS2 = null;
                                        }
                                        me4 me4Var119 = me4.a;
                                        if (rw1VarS2 != null) {
                                            size2 = rw1VarS2.R.size();
                                        } else {
                                            size2 = 0;
                                        }
                                        mv1 mv1VarH112 = q46.h(0, Math.min(size2, 10));
                                        arrayList2 = new ArrayList(kc0.B(mv1VarH112, 10));
                                        it2 = mv1VarH112.iterator();
                                        while (true) {
                                            lv1Var2 = (lv1) it2;
                                            if (lv1Var2.T) {
                                                break;
                                                break;
                                            }
                                            int iNextInt112 = lv1Var2.nextInt();
                                            xv1.c(rw1VarS2);
                                            tw1 tw1VarF11 = rw1VarS2.f(iNextInt112);
                                            rw1 rw1Var11 = rw1VarS2;
                                            Iterator it13 = it2;
                                            int iR14 = tw1VarF11.r(0, TranslateLanguage.INDONESIAN);
                                            String strW1115 = tw1VarF11.w(str14, str4);
                                            xv1.e(strW1115, "optString(...)");
                                            String str212 = str14;
                                            String strW1116 = tw1VarF11.w("character", str4);
                                            xv1.e(strW1116, "optString(...)");
                                            arrayList2.add(new CastMember(iR14, strW1115, strW1116, tw1VarF11.w("profile_path", str4)));
                                            rw1VarS2 = rw1Var11;
                                            it2 = it13;
                                            str14 = str212;
                                        }
                                        this.X = str6;
                                        this.R = tw1Var2;
                                        this.S = tmdbMovieCopy;
                                        this.T = str5;
                                        this.U = arrayList;
                                        this.W = 5;
                                        if (arrayList2.isEmpty()) {
                                            objA3 = me4.y();
                                            obj3 = str15;
                                            if (!(objA3 instanceof dm3)) {
                                                obj3 = objA3;
                                            }
                                            if (cu3.i(TranslateLanguage.CHINESE, TranslateLanguage.JAPANESE, TranslateLanguage.KOREAN, TranslateLanguage.ARABIC, TranslateLanguage.PERSIAN, TranslateLanguage.HEBREW, "iw", TranslateLanguage.RUSSIAN, TranslateLanguage.UKRAINIAN, TranslateLanguage.BULGARIAN, "sr", TranslateLanguage.GREEK, TranslateLanguage.HINDI, TranslateLanguage.BENGALI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, "ml", TranslateLanguage.MARATHI, TranslateLanguage.GUJARATI, "pa", "or", TranslateLanguage.URDU, TranslateLanguage.THAI, "am").contains(c24.j0((String) obj3, '-'))) {
                                                rw1VarS3 = null;
                                                objB = arrayList2;
                                            } else {
                                                arrayList3 = new ArrayList();
                                                size3 = arrayList2.size();
                                                i3 = 0;
                                                while (i3 < size3) {
                                                    obj4 = arrayList2.get(i3);
                                                    i3++;
                                                    castMember = (CastMember) obj4;
                                                    if (!c24.J(castMember.getName())) {
                                                        me4 me4Var1110 = me4.a;
                                                        if (!me4.T(castMember.getName())) {
                                                            arrayList3.add(obj4);
                                                        }
                                                    }
                                                }
                                                if (arrayList3.isEmpty()) {
                                                    rw1VarS3 = null;
                                                    objB = arrayList2;
                                                } else {
                                                    if (!me4.w) {
                                                        me4.w = z;
                                                        ClipBoxApplication clipBoxApplication11 = ClipBoxApplication.Z;
                                                        string = r66.c().getSharedPreferences("tmdb_latin_names", 0).getString("data", null);
                                                        if (string == null) {
                                                            tw1Var6 = new tw1(string);
                                                            itN = tw1Var6.n();
                                                            xv1.e(itN, "keys(...)");
                                                            while (itN.hasNext()) {
                                                                str8 = (String) itN.next();
                                                                xv1.c(str8);
                                                                numK = j24.k(str8);
                                                                if (numK != null) {
                                                                    int iIntValue15 = numK.intValue();
                                                                    ConcurrentHashMap concurrentHashMap11 = me4.v;
                                                                    Integer numValueOf11 = Integer.valueOf(iIntValue15);
                                                                    String strW1117 = tw1Var6.w(str8, str4);
                                                                    xv1.e(strW1117, "optString(...)");
                                                                    concurrentHashMap11.put(numValueOf11, strW1117);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    rw1VarS3 = null;
                                                    objB = e86.b(new le4(arrayList3, arrayList2, false ? 1 : 0, 2), this);
                                                }
                                            }
                                        } else {
                                            rw1VarS3 = null;
                                            objB = arrayList2;
                                        }
                                        if (objB != tk0Var) {
                                            tmdbMovie3 = tmdbMovieCopy;
                                            list = arrayList;
                                            String str33 = str5;
                                            List list6 = (List) objB;
                                            me4 me4Var26 = me4.a;
                                            String strJ4 = me4.j0(tw1Var2, this.Z);
                                            xv1.c(str33);
                                            int iR15 = tw1Var2.r(0, "runtime");
                                            obj5 = obj2;
                                            if (xv1.a(this.Z, obj5)) {
                                                tw1VarT3 = tw1Var2.t("external_ids");
                                                if (tw1VarT3 != null) {
                                                    strW4 = tw1VarT3.w("imdb_id", str4);
                                                } else {
                                                    strW4 = rw1VarS3;
                                                }
                                            } else {
                                                strW4 = tw1Var2.w("imdb_id", str4);
                                            }
                                            if (strW4 == null) {
                                                i4 = 0;
                                                str9 = rw1VarS3;
                                            } else {
                                                i4 = 0;
                                                str9 = rw1VarS3;
                                            }
                                            Integer num5 = new Integer(tw1Var2.r(i4, "number_of_seasons"));
                                            str10 = this.Z;
                                            int iIntValue16 = num5.intValue();
                                            if (xv1.a(str10, obj5)) {
                                                r28 = rw1VarS3;
                                            } else {
                                                r28 = rw1VarS3;
                                            }
                                            str11 = this.Z;
                                            str12 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
                                            zContains = cu3.i("Rumored", "Planned", "In Production", "Post Production").contains(tw1Var2.w("status", str4));
                                            if (xv1.a(str11, obj5)) {
                                                if (tw1Var2.t("last_episode_to_air") != null) {
                                                    r0 = z;
                                                } else {
                                                    r0 = i4;
                                                }
                                                strY3 = me4.Y(tw1Var2.w("first_air_date", str4));
                                                r7 = zContains;
                                                if (r0 == 0) {
                                                    if (strY3 != null) {
                                                        xv1.c(str12);
                                                        if (strY3.compareTo(str12) > 0) {
                                                            r1 = z;
                                                        } else {
                                                            r1 = i4;
                                                        }
                                                        r7 = r1;
                                                    }
                                                    if (r7 != 0) {
                                                        r31 = z;
                                                    }
                                                }
                                                r31 = i4;
                                            } else {
                                                arrayList4 = new ArrayList();
                                                strY = me4.Y(tw1Var2.w("release_date", str4));
                                                if (strY != null) {
                                                    arrayList4.add(strY);
                                                }
                                                tw1VarT2 = tw1Var2.t("release_dates");
                                                if (tw1VarT2 != null) {
                                                    rw1VarS3 = tw1VarT2.s("results");
                                                }
                                                if (rw1VarS3 != null) {
                                                    size4 = rw1VarS3.R.size();
                                                } else {
                                                    size4 = i4;
                                                }
                                                while (i5 < size4) {
                                                    xv1.c(rw1VarS3);
                                                    rw1VarS4 = rw1VarS3.f(i5).s("release_dates");
                                                    if (rw1VarS4 == null) {
                                                        size5 = rw1VarS4.R.size();
                                                        while (i6 < size5) {
                                                            strY2 = me4.Y(rw1VarS4.f(i6).w("release_date", str4));
                                                            if (strY2 != null) {
                                                                arrayList4.add(strY2);
                                                            }
                                                        }
                                                    }
                                                }
                                                str13 = (String) ic0.f0(arrayList4);
                                                if (str13 != null) {
                                                    xv1.c(str12);
                                                    if (str13.compareTo(str12) > 0) {
                                                        r31 = z;
                                                    } else {
                                                        r31 = i4;
                                                    }
                                                } else {
                                                    r31 = zContains ? 1 : 0;
                                                }
                                            }
                                            TmdbDetail tmdbDetail6 = new TmdbDetail(tmdbMovie3, str33, iR15, list, str9, r28, list6, strJ4, r31);
                                            me4.f.put(str6, tmdbDetail6);
                                            return tmdbDetail6;
                                        }
                                    }
                                }
                            }
                            tw1Var2 = tw1Var;
                            str6 = str7;
                            rw1VarS = tw1Var2.s("genres");
                            if (rw1VarS != null) {
                                size = rw1VarS.R.size();
                            } else {
                                size = 0;
                            }
                            mv1 mv1VarH113 = q46.h(0, size);
                            arrayList = new ArrayList(kc0.B(mv1VarH113, 10));
                            it = mv1VarH113.iterator();
                            while (true) {
                                lv1Var = (lv1) it;
                                if (lv1Var.T) {
                                    break;
                                    break;
                                }
                                int iNextInt113 = lv1Var.nextInt();
                                xv1.c(rw1VarS);
                                arrayList.add(rw1VarS.f(iNextInt113).k("name"));
                            }
                            tw1VarT = tw1Var2.t("credits");
                            if (tw1VarT != null) {
                                rw1VarS2 = tw1VarT.s("cast");
                            } else {
                                rw1VarS2 = null;
                            }
                            me4 me4Var1111 = me4.a;
                            if (rw1VarS2 != null) {
                                size2 = rw1VarS2.R.size();
                            } else {
                                size2 = 0;
                            }
                            mv1 mv1VarH114 = q46.h(0, Math.min(size2, 10));
                            arrayList2 = new ArrayList(kc0.B(mv1VarH114, 10));
                            it2 = mv1VarH114.iterator();
                            while (true) {
                                lv1Var2 = (lv1) it2;
                                if (lv1Var2.T) {
                                    break;
                                    break;
                                }
                                int iNextInt114 = lv1Var2.nextInt();
                                xv1.c(rw1VarS2);
                                tw1 tw1VarF12 = rw1VarS2.f(iNextInt114);
                                rw1 rw1Var12 = rw1VarS2;
                                Iterator it14 = it2;
                                int iR16 = tw1VarF12.r(0, TranslateLanguage.INDONESIAN);
                                String strW1118 = tw1VarF12.w(str14, str4);
                                xv1.e(strW1118, "optString(...)");
                                String str213 = str14;
                                String strW1119 = tw1VarF12.w("character", str4);
                                xv1.e(strW1119, "optString(...)");
                                arrayList2.add(new CastMember(iR16, strW1118, strW1119, tw1VarF12.w("profile_path", str4)));
                                rw1VarS2 = rw1Var12;
                                it2 = it14;
                                str14 = str213;
                            }
                            this.X = str6;
                            this.R = tw1Var2;
                            this.S = tmdbMovieCopy;
                            this.T = str5;
                            this.U = arrayList;
                            this.W = 5;
                            if (arrayList2.isEmpty()) {
                                objA3 = me4.y();
                                obj3 = str15;
                                if (!(objA3 instanceof dm3)) {
                                    obj3 = objA3;
                                }
                                if (cu3.i(TranslateLanguage.CHINESE, TranslateLanguage.JAPANESE, TranslateLanguage.KOREAN, TranslateLanguage.ARABIC, TranslateLanguage.PERSIAN, TranslateLanguage.HEBREW, "iw", TranslateLanguage.RUSSIAN, TranslateLanguage.UKRAINIAN, TranslateLanguage.BULGARIAN, "sr", TranslateLanguage.GREEK, TranslateLanguage.HINDI, TranslateLanguage.BENGALI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, "ml", TranslateLanguage.MARATHI, TranslateLanguage.GUJARATI, "pa", "or", TranslateLanguage.URDU, TranslateLanguage.THAI, "am").contains(c24.j0((String) obj3, '-'))) {
                                    rw1VarS3 = null;
                                    objB = arrayList2;
                                } else {
                                    arrayList3 = new ArrayList();
                                    size3 = arrayList2.size();
                                    i3 = 0;
                                    while (i3 < size3) {
                                        obj4 = arrayList2.get(i3);
                                        i3++;
                                        castMember = (CastMember) obj4;
                                        if (!c24.J(castMember.getName())) {
                                            me4 me4Var1112 = me4.a;
                                            if (!me4.T(castMember.getName())) {
                                                arrayList3.add(obj4);
                                            }
                                        }
                                    }
                                    if (arrayList3.isEmpty()) {
                                        rw1VarS3 = null;
                                        objB = arrayList2;
                                    } else {
                                        if (!me4.w) {
                                            me4.w = z;
                                            ClipBoxApplication clipBoxApplication12 = ClipBoxApplication.Z;
                                            string = r66.c().getSharedPreferences("tmdb_latin_names", 0).getString("data", null);
                                            if (string == null) {
                                                tw1Var6 = new tw1(string);
                                                itN = tw1Var6.n();
                                                xv1.e(itN, "keys(...)");
                                                while (itN.hasNext()) {
                                                    str8 = (String) itN.next();
                                                    xv1.c(str8);
                                                    numK = j24.k(str8);
                                                    if (numK != null) {
                                                        int iIntValue17 = numK.intValue();
                                                        ConcurrentHashMap concurrentHashMap12 = me4.v;
                                                        Integer numValueOf12 = Integer.valueOf(iIntValue17);
                                                        String strW11110 = tw1Var6.w(str8, str4);
                                                        xv1.e(strW11110, "optString(...)");
                                                        concurrentHashMap12.put(numValueOf12, strW11110);
                                                    }
                                                }
                                            }
                                        }
                                        rw1VarS3 = null;
                                        objB = e86.b(new le4(arrayList3, arrayList2, false ? 1 : 0, 2), this);
                                    }
                                }
                            } else {
                                rw1VarS3 = null;
                                objB = arrayList2;
                            }
                            if (objB != tk0Var) {
                                tmdbMovie3 = tmdbMovieCopy;
                                list = arrayList;
                                String str34 = str5;
                                List list7 = (List) objB;
                                me4 me4Var27 = me4.a;
                                String strJ5 = me4.j0(tw1Var2, this.Z);
                                xv1.c(str34);
                                int iR17 = tw1Var2.r(0, "runtime");
                                obj5 = obj2;
                                if (xv1.a(this.Z, obj5)) {
                                    tw1VarT3 = tw1Var2.t("external_ids");
                                    if (tw1VarT3 != null) {
                                        strW4 = tw1VarT3.w("imdb_id", str4);
                                    } else {
                                        strW4 = rw1VarS3;
                                    }
                                } else {
                                    strW4 = tw1Var2.w("imdb_id", str4);
                                }
                                if (strW4 == null) {
                                    i4 = 0;
                                    str9 = rw1VarS3;
                                } else {
                                    i4 = 0;
                                    str9 = rw1VarS3;
                                }
                                Integer num6 = new Integer(tw1Var2.r(i4, "number_of_seasons"));
                                str10 = this.Z;
                                int iIntValue18 = num6.intValue();
                                if (xv1.a(str10, obj5)) {
                                    r28 = rw1VarS3;
                                } else {
                                    r28 = rw1VarS3;
                                }
                                str11 = this.Z;
                                str12 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
                                zContains = cu3.i("Rumored", "Planned", "In Production", "Post Production").contains(tw1Var2.w("status", str4));
                                if (xv1.a(str11, obj5)) {
                                    if (tw1Var2.t("last_episode_to_air") != null) {
                                        r0 = z;
                                    } else {
                                        r0 = i4;
                                    }
                                    strY3 = me4.Y(tw1Var2.w("first_air_date", str4));
                                    r7 = zContains;
                                    if (r0 == 0) {
                                        if (strY3 != null) {
                                            xv1.c(str12);
                                            if (strY3.compareTo(str12) > 0) {
                                                r1 = z;
                                            } else {
                                                r1 = i4;
                                            }
                                            r7 = r1;
                                        }
                                        if (r7 != 0) {
                                            r31 = z;
                                        }
                                    }
                                    r31 = i4;
                                } else {
                                    arrayList4 = new ArrayList();
                                    strY = me4.Y(tw1Var2.w("release_date", str4));
                                    if (strY != null) {
                                        arrayList4.add(strY);
                                    }
                                    tw1VarT2 = tw1Var2.t("release_dates");
                                    if (tw1VarT2 != null) {
                                        rw1VarS3 = tw1VarT2.s("results");
                                    }
                                    if (rw1VarS3 != null) {
                                        size4 = rw1VarS3.R.size();
                                    } else {
                                        size4 = i4;
                                    }
                                    while (i5 < size4) {
                                        xv1.c(rw1VarS3);
                                        rw1VarS4 = rw1VarS3.f(i5).s("release_dates");
                                        if (rw1VarS4 == null) {
                                            size5 = rw1VarS4.R.size();
                                            while (i6 < size5) {
                                                strY2 = me4.Y(rw1VarS4.f(i6).w("release_date", str4));
                                                if (strY2 != null) {
                                                    arrayList4.add(strY2);
                                                }
                                            }
                                        }
                                    }
                                    str13 = (String) ic0.f0(arrayList4);
                                    if (str13 != null) {
                                        xv1.c(str12);
                                        if (str13.compareTo(str12) > 0) {
                                            r31 = z;
                                        } else {
                                            r31 = i4;
                                        }
                                    } else {
                                        r31 = zContains ? 1 : 0;
                                    }
                                }
                                TmdbDetail tmdbDetail7 = new TmdbDetail(tmdbMovie3, str34, iR17, list, str9, r28, list7, strJ5, r31);
                                me4.f.put(str6, tmdbDetail7);
                                return tmdbDetail7;
                            }
                        } else {
                            tw1Var2 = tw1Var;
                            str6 = str;
                            tmdbMovieCopy = tmdbMovie;
                            rw1VarS = tw1Var2.s("genres");
                            if (rw1VarS != null) {
                                size = rw1VarS.R.size();
                            } else {
                                size = 0;
                            }
                            mv1 mv1VarH115 = q46.h(0, size);
                            arrayList = new ArrayList(kc0.B(mv1VarH115, 10));
                            it = mv1VarH115.iterator();
                            while (true) {
                                lv1Var = (lv1) it;
                                if (lv1Var.T) {
                                    break;
                                    break;
                                }
                                int iNextInt115 = lv1Var.nextInt();
                                xv1.c(rw1VarS);
                                arrayList.add(rw1VarS.f(iNextInt115).k("name"));
                            }
                            tw1VarT = tw1Var2.t("credits");
                            if (tw1VarT != null) {
                                rw1VarS2 = tw1VarT.s("cast");
                            } else {
                                rw1VarS2 = null;
                            }
                            me4 me4Var1113 = me4.a;
                            if (rw1VarS2 != null) {
                                size2 = rw1VarS2.R.size();
                            } else {
                                size2 = 0;
                            }
                            mv1 mv1VarH116 = q46.h(0, Math.min(size2, 10));
                            arrayList2 = new ArrayList(kc0.B(mv1VarH116, 10));
                            it2 = mv1VarH116.iterator();
                            while (true) {
                                lv1Var2 = (lv1) it2;
                                if (lv1Var2.T) {
                                    break;
                                    break;
                                }
                                int iNextInt116 = lv1Var2.nextInt();
                                xv1.c(rw1VarS2);
                                tw1 tw1VarF13 = rw1VarS2.f(iNextInt116);
                                rw1 rw1Var13 = rw1VarS2;
                                Iterator it15 = it2;
                                int iR18 = tw1VarF13.r(0, TranslateLanguage.INDONESIAN);
                                String strW11111 = tw1VarF13.w(str14, str4);
                                xv1.e(strW11111, "optString(...)");
                                String str214 = str14;
                                String strW11112 = tw1VarF13.w("character", str4);
                                xv1.e(strW11112, "optString(...)");
                                arrayList2.add(new CastMember(iR18, strW11111, strW11112, tw1VarF13.w("profile_path", str4)));
                                rw1VarS2 = rw1Var13;
                                it2 = it15;
                                str14 = str214;
                            }
                            this.X = str6;
                            this.R = tw1Var2;
                            this.S = tmdbMovieCopy;
                            this.T = str5;
                            this.U = arrayList;
                            this.W = 5;
                            if (arrayList2.isEmpty()) {
                                objA3 = me4.y();
                                obj3 = str15;
                                if (!(objA3 instanceof dm3)) {
                                    obj3 = objA3;
                                }
                                if (cu3.i(TranslateLanguage.CHINESE, TranslateLanguage.JAPANESE, TranslateLanguage.KOREAN, TranslateLanguage.ARABIC, TranslateLanguage.PERSIAN, TranslateLanguage.HEBREW, "iw", TranslateLanguage.RUSSIAN, TranslateLanguage.UKRAINIAN, TranslateLanguage.BULGARIAN, "sr", TranslateLanguage.GREEK, TranslateLanguage.HINDI, TranslateLanguage.BENGALI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, "ml", TranslateLanguage.MARATHI, TranslateLanguage.GUJARATI, "pa", "or", TranslateLanguage.URDU, TranslateLanguage.THAI, "am").contains(c24.j0((String) obj3, '-'))) {
                                    rw1VarS3 = null;
                                    objB = arrayList2;
                                } else {
                                    arrayList3 = new ArrayList();
                                    size3 = arrayList2.size();
                                    i3 = 0;
                                    while (i3 < size3) {
                                        obj4 = arrayList2.get(i3);
                                        i3++;
                                        castMember = (CastMember) obj4;
                                        if (!c24.J(castMember.getName())) {
                                            me4 me4Var1114 = me4.a;
                                            if (!me4.T(castMember.getName())) {
                                                arrayList3.add(obj4);
                                            }
                                        }
                                    }
                                    if (arrayList3.isEmpty()) {
                                        rw1VarS3 = null;
                                        objB = arrayList2;
                                    } else {
                                        if (!me4.w) {
                                            me4.w = z;
                                            ClipBoxApplication clipBoxApplication13 = ClipBoxApplication.Z;
                                            string = r66.c().getSharedPreferences("tmdb_latin_names", 0).getString("data", null);
                                            if (string == null) {
                                                tw1Var6 = new tw1(string);
                                                itN = tw1Var6.n();
                                                xv1.e(itN, "keys(...)");
                                                while (itN.hasNext()) {
                                                    str8 = (String) itN.next();
                                                    xv1.c(str8);
                                                    numK = j24.k(str8);
                                                    if (numK != null) {
                                                        int iIntValue19 = numK.intValue();
                                                        ConcurrentHashMap concurrentHashMap13 = me4.v;
                                                        Integer numValueOf13 = Integer.valueOf(iIntValue19);
                                                        String strW11113 = tw1Var6.w(str8, str4);
                                                        xv1.e(strW11113, "optString(...)");
                                                        concurrentHashMap13.put(numValueOf13, strW11113);
                                                    }
                                                }
                                            }
                                        }
                                        rw1VarS3 = null;
                                        objB = e86.b(new le4(arrayList3, arrayList2, false ? 1 : 0, 2), this);
                                    }
                                }
                            } else {
                                rw1VarS3 = null;
                                objB = arrayList2;
                            }
                            if (objB != tk0Var) {
                                tmdbMovie3 = tmdbMovieCopy;
                                list = arrayList;
                                String str35 = str5;
                                List list8 = (List) objB;
                                me4 me4Var28 = me4.a;
                                String strJ6 = me4.j0(tw1Var2, this.Z);
                                xv1.c(str35);
                                int iR19 = tw1Var2.r(0, "runtime");
                                obj5 = obj2;
                                if (xv1.a(this.Z, obj5)) {
                                    tw1VarT3 = tw1Var2.t("external_ids");
                                    if (tw1VarT3 != null) {
                                        strW4 = tw1VarT3.w("imdb_id", str4);
                                    } else {
                                        strW4 = rw1VarS3;
                                    }
                                } else {
                                    strW4 = tw1Var2.w("imdb_id", str4);
                                }
                                if (strW4 == null) {
                                    i4 = 0;
                                    str9 = rw1VarS3;
                                } else {
                                    i4 = 0;
                                    str9 = rw1VarS3;
                                }
                                Integer num7 = new Integer(tw1Var2.r(i4, "number_of_seasons"));
                                str10 = this.Z;
                                int iIntValue110 = num7.intValue();
                                if (xv1.a(str10, obj5)) {
                                    r28 = rw1VarS3;
                                } else {
                                    r28 = rw1VarS3;
                                }
                                str11 = this.Z;
                                str12 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
                                zContains = cu3.i("Rumored", "Planned", "In Production", "Post Production").contains(tw1Var2.w("status", str4));
                                if (xv1.a(str11, obj5)) {
                                    if (tw1Var2.t("last_episode_to_air") != null) {
                                        r0 = z;
                                    } else {
                                        r0 = i4;
                                    }
                                    strY3 = me4.Y(tw1Var2.w("first_air_date", str4));
                                    r7 = zContains;
                                    if (r0 == 0) {
                                        if (strY3 != null) {
                                            xv1.c(str12);
                                            if (strY3.compareTo(str12) > 0) {
                                                r1 = z;
                                            } else {
                                                r1 = i4;
                                            }
                                            r7 = r1;
                                        }
                                        if (r7 != 0) {
                                            r31 = z;
                                        }
                                    }
                                    r31 = i4;
                                } else {
                                    arrayList4 = new ArrayList();
                                    strY = me4.Y(tw1Var2.w("release_date", str4));
                                    if (strY != null) {
                                        arrayList4.add(strY);
                                    }
                                    tw1VarT2 = tw1Var2.t("release_dates");
                                    if (tw1VarT2 != null) {
                                        rw1VarS3 = tw1VarT2.s("results");
                                    }
                                    if (rw1VarS3 != null) {
                                        size4 = rw1VarS3.R.size();
                                    } else {
                                        size4 = i4;
                                    }
                                    while (i5 < size4) {
                                        xv1.c(rw1VarS3);
                                        rw1VarS4 = rw1VarS3.f(i5).s("release_dates");
                                        if (rw1VarS4 == null) {
                                            size5 = rw1VarS4.R.size();
                                            while (i6 < size5) {
                                                strY2 = me4.Y(rw1VarS4.f(i6).w("release_date", str4));
                                                if (strY2 != null) {
                                                    arrayList4.add(strY2);
                                                }
                                            }
                                        }
                                    }
                                    str13 = (String) ic0.f0(arrayList4);
                                    if (str13 != null) {
                                        xv1.c(str12);
                                        if (str13.compareTo(str12) > 0) {
                                            r31 = z;
                                        } else {
                                            r31 = i4;
                                        }
                                    } else {
                                        r31 = zContains ? 1 : 0;
                                    }
                                }
                                TmdbDetail tmdbDetail8 = new TmdbDetail(tmdbMovie3, str35, iR19, list, str9, r28, list8, strJ6, r31);
                                me4.f.put(str6, tmdbDetail8);
                                return tmdbDetail8;
                            }
                        }
                    }
                } else {
                    tw1Var2 = tw1Var8;
                    tmdbMovieCopy = tmdbMovieK0;
                    str5 = strW20;
                    str6 = str;
                    rw1VarS = tw1Var2.s("genres");
                    if (rw1VarS != null) {
                        size = rw1VarS.R.size();
                    } else {
                        size = 0;
                    }
                    mv1 mv1VarH117 = q46.h(0, size);
                    arrayList = new ArrayList(kc0.B(mv1VarH117, 10));
                    it = mv1VarH117.iterator();
                    while (true) {
                        lv1Var = (lv1) it;
                        if (lv1Var.T) {
                            break;
                            break;
                        }
                        int iNextInt117 = lv1Var.nextInt();
                        xv1.c(rw1VarS);
                        arrayList.add(rw1VarS.f(iNextInt117).k("name"));
                    }
                    tw1VarT = tw1Var2.t("credits");
                    if (tw1VarT != null) {
                        rw1VarS2 = tw1VarT.s("cast");
                    } else {
                        rw1VarS2 = null;
                    }
                    me4 me4Var1115 = me4.a;
                    if (rw1VarS2 != null) {
                        size2 = rw1VarS2.R.size();
                    } else {
                        size2 = 0;
                    }
                    mv1 mv1VarH118 = q46.h(0, Math.min(size2, 10));
                    arrayList2 = new ArrayList(kc0.B(mv1VarH118, 10));
                    it2 = mv1VarH118.iterator();
                    while (true) {
                        lv1Var2 = (lv1) it2;
                        if (lv1Var2.T) {
                            break;
                            break;
                        }
                        int iNextInt118 = lv1Var2.nextInt();
                        xv1.c(rw1VarS2);
                        tw1 tw1VarF14 = rw1VarS2.f(iNextInt118);
                        rw1 rw1Var14 = rw1VarS2;
                        Iterator it16 = it2;
                        int iR110 = tw1VarF14.r(0, TranslateLanguage.INDONESIAN);
                        String strW11114 = tw1VarF14.w(str14, str4);
                        xv1.e(strW11114, "optString(...)");
                        String str215 = str14;
                        String strW11115 = tw1VarF14.w("character", str4);
                        xv1.e(strW11115, "optString(...)");
                        arrayList2.add(new CastMember(iR110, strW11114, strW11115, tw1VarF14.w("profile_path", str4)));
                        rw1VarS2 = rw1Var14;
                        it2 = it16;
                        str14 = str215;
                    }
                    this.X = str6;
                    this.R = tw1Var2;
                    this.S = tmdbMovieCopy;
                    this.T = str5;
                    this.U = arrayList;
                    this.W = 5;
                    if (arrayList2.isEmpty()) {
                        objA3 = me4.y();
                        obj3 = str15;
                        if (!(objA3 instanceof dm3)) {
                            obj3 = objA3;
                        }
                        if (cu3.i(TranslateLanguage.CHINESE, TranslateLanguage.JAPANESE, TranslateLanguage.KOREAN, TranslateLanguage.ARABIC, TranslateLanguage.PERSIAN, TranslateLanguage.HEBREW, "iw", TranslateLanguage.RUSSIAN, TranslateLanguage.UKRAINIAN, TranslateLanguage.BULGARIAN, "sr", TranslateLanguage.GREEK, TranslateLanguage.HINDI, TranslateLanguage.BENGALI, TranslateLanguage.TAMIL, TranslateLanguage.TELUGU, "ml", TranslateLanguage.MARATHI, TranslateLanguage.GUJARATI, "pa", "or", TranslateLanguage.URDU, TranslateLanguage.THAI, "am").contains(c24.j0((String) obj3, '-'))) {
                            rw1VarS3 = null;
                            objB = arrayList2;
                        } else {
                            arrayList3 = new ArrayList();
                            size3 = arrayList2.size();
                            i3 = 0;
                            while (i3 < size3) {
                                obj4 = arrayList2.get(i3);
                                i3++;
                                castMember = (CastMember) obj4;
                                if (!c24.J(castMember.getName())) {
                                    me4 me4Var1116 = me4.a;
                                    if (!me4.T(castMember.getName())) {
                                        arrayList3.add(obj4);
                                    }
                                }
                            }
                            if (arrayList3.isEmpty()) {
                                rw1VarS3 = null;
                                objB = arrayList2;
                            } else {
                                if (!me4.w) {
                                    me4.w = z;
                                    ClipBoxApplication clipBoxApplication14 = ClipBoxApplication.Z;
                                    string = r66.c().getSharedPreferences("tmdb_latin_names", 0).getString("data", null);
                                    if (string == null) {
                                        tw1Var6 = new tw1(string);
                                        itN = tw1Var6.n();
                                        xv1.e(itN, "keys(...)");
                                        while (itN.hasNext()) {
                                            str8 = (String) itN.next();
                                            xv1.c(str8);
                                            numK = j24.k(str8);
                                            if (numK != null) {
                                                int iIntValue111 = numK.intValue();
                                                ConcurrentHashMap concurrentHashMap14 = me4.v;
                                                Integer numValueOf14 = Integer.valueOf(iIntValue111);
                                                String strW11116 = tw1Var6.w(str8, str4);
                                                xv1.e(strW11116, "optString(...)");
                                                concurrentHashMap14.put(numValueOf14, strW11116);
                                            }
                                        }
                                    }
                                }
                                rw1VarS3 = null;
                                objB = e86.b(new le4(arrayList3, arrayList2, false ? 1 : 0, 2), this);
                            }
                        }
                    } else {
                        rw1VarS3 = null;
                        objB = arrayList2;
                    }
                    if (objB != tk0Var) {
                        tmdbMovie3 = tmdbMovieCopy;
                        list = arrayList;
                        String str36 = str5;
                        List list9 = (List) objB;
                        me4 me4Var29 = me4.a;
                        String strJ7 = me4.j0(tw1Var2, this.Z);
                        xv1.c(str36);
                        int iR111 = tw1Var2.r(0, "runtime");
                        obj5 = obj2;
                        if (xv1.a(this.Z, obj5)) {
                            tw1VarT3 = tw1Var2.t("external_ids");
                            if (tw1VarT3 != null) {
                                strW4 = tw1VarT3.w("imdb_id", str4);
                            } else {
                                strW4 = rw1VarS3;
                            }
                        } else {
                            strW4 = tw1Var2.w("imdb_id", str4);
                        }
                        if (strW4 == null) {
                            i4 = 0;
                            str9 = rw1VarS3;
                        } else {
                            i4 = 0;
                            str9 = rw1VarS3;
                        }
                        Integer num8 = new Integer(tw1Var2.r(i4, "number_of_seasons"));
                        str10 = this.Z;
                        int iIntValue112 = num8.intValue();
                        if (xv1.a(str10, obj5)) {
                            r28 = rw1VarS3;
                        } else {
                            r28 = rw1VarS3;
                        }
                        str11 = this.Z;
                        str12 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
                        zContains = cu3.i("Rumored", "Planned", "In Production", "Post Production").contains(tw1Var2.w("status", str4));
                        if (xv1.a(str11, obj5)) {
                            if (tw1Var2.t("last_episode_to_air") != null) {
                                r0 = z;
                            } else {
                                r0 = i4;
                            }
                            strY3 = me4.Y(tw1Var2.w("first_air_date", str4));
                            r7 = zContains;
                            if (r0 == 0) {
                                if (strY3 != null) {
                                    xv1.c(str12);
                                    if (strY3.compareTo(str12) > 0) {
                                        r1 = z;
                                    } else {
                                        r1 = i4;
                                    }
                                    r7 = r1;
                                }
                                if (r7 != 0) {
                                    r31 = z;
                                }
                            }
                            r31 = i4;
                        } else {
                            arrayList4 = new ArrayList();
                            strY = me4.Y(tw1Var2.w("release_date", str4));
                            if (strY != null) {
                                arrayList4.add(strY);
                            }
                            tw1VarT2 = tw1Var2.t("release_dates");
                            if (tw1VarT2 != null) {
                                rw1VarS3 = tw1VarT2.s("results");
                            }
                            if (rw1VarS3 != null) {
                                size4 = rw1VarS3.R.size();
                            } else {
                                size4 = i4;
                            }
                            while (i5 < size4) {
                                xv1.c(rw1VarS3);
                                rw1VarS4 = rw1VarS3.f(i5).s("release_dates");
                                if (rw1VarS4 == null) {
                                    size5 = rw1VarS4.R.size();
                                    while (i6 < size5) {
                                        strY2 = me4.Y(rw1VarS4.f(i6).w("release_date", str4));
                                        if (strY2 != null) {
                                            arrayList4.add(strY2);
                                        }
                                    }
                                }
                            }
                            str13 = (String) ic0.f0(arrayList4);
                            if (str13 != null) {
                                xv1.c(str12);
                                if (str13.compareTo(str12) > 0) {
                                    r31 = z;
                                } else {
                                    r31 = i4;
                                }
                            } else {
                                r31 = zContains ? 1 : 0;
                            }
                        }
                        TmdbDetail tmdbDetail9 = new TmdbDetail(tmdbMovie3, str36, iR111, list, str9, r28, list9, strJ7, r31);
                        me4.f.put(str6, tmdbDetail9);
                        return tmdbDetail9;
                    }
                }
                return tk0Var;
            }
        }
        return qj0Var;
    }
}
