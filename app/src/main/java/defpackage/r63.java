package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class r63 extends v54 implements rf1 {
    public String R;
    public int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ PlayerActivity U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ String X;
    public final /* synthetic */ MovieInfo Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r63(int i, int i2, int i3, qj0 qj0Var, String str, MovieInfo movieInfo, PlayerActivity playerActivity) {
        super(2, qj0Var);
        this.T = i;
        this.U = playerActivity;
        this.V = i2;
        this.W = i3;
        this.X = str;
        this.Y = movieInfo;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new r63(this.T, this.V, this.W, qj0Var, this.X, this.Y, this.U);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((r63) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0147  */
    /* JADX WARN: Code duplicated, block: B:88:0x016c  */
    /* JADX WARN: Code duplicated, block: B:89:0x016e  */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objG;
        String str;
        Object objP;
        String str2;
        String strJ0;
        Object obj2;
        Object obj3;
        boolean z;
        pu4 pu4Var = pu4.a;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        if (i == 0) {
            o56.d(obj);
            zq0 zq0Var = jw0.b;
            rq rqVar = new rq(this.X, this.Y, (qj0) null, 19);
            this.S = 1;
            objG = l46.g(zq0Var, rqVar, this);
            if (objG != tk0Var) {
            }
            return tk0Var;
        }
        if (i == 1) {
            o56.d(obj);
            objG = obj;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = this.R;
            o56.d(obj);
            objP = obj;
        }
        if (((Boolean) objP).booleanValue()) {
            z = true;
        } else {
            str = str2;
            z = false;
            str2 = str;
        }
        if (str2 != null || !z) {
            PlayerActivity playerActivity = this.U;
            MovieInfo movieInfo = this.Y;
            mi3 mi3Var = PlayerActivity.b9;
            playerActivity.m5(movieInfo);
            return pu4Var;
        }
        PlayerActivity playerActivity2 = this.U;
        mi3 mi3Var2 = PlayerActivity.b9;
        playerActivity2.U3();
        int iQ1 = this.U.q1(str2);
        PlayerActivity playerActivity3 = this.U;
        playerActivity3.D1 = iQ1;
        String string = this.X != null ? playerActivity3.getString(R.string.audio_dub_continuing, PlayerActivity.s1(str2)) : playerActivity3.getString(R.string.audio_dub_row, PlayerActivity.s1(str2));
        xv1.c(string);
        df6.n(playerActivity3, string, false);
        PlayerActivity playerActivity4 = this.U;
        playerActivity4.W6 = false;
        playerActivity4.E5(iQ1, true);
        return pu4Var;
        List list = (List) objG;
        int i2 = this.T;
        PlayerActivity playerActivity5 = this.U;
        if (i2 == playerActivity5.X6 && this.V == playerActivity5.o4 && this.W == this.U.p4) {
            String str3 = this.X;
            if (str3 != null) {
                str = str3;
            } else if (list != null) {
                PlayerActivity playerActivity6 = this.U;
                MovieInfo movieInfo2 = this.Y;
                String strB = g62.b(playerActivity6);
                Locale locale = Locale.US;
                String strJ = sc0.j(locale, "US", strB, locale, "toLowerCase(...)");
                String strJ1 = c24.j0(strJ, '-');
                int iHashCode = strJ1.hashCode();
                if (iHashCode != 3365) {
                    if (iHashCode != 3374) {
                        if (iHashCode == 101385 && strJ1.equals("fil")) {
                            strJ1 = TranslateLanguage.TAGALOG;
                        }
                    } else if (strJ1.equals("iw")) {
                        strJ1 = TranslateLanguage.HEBREW;
                    }
                } else if (strJ1.equals("in")) {
                    strJ1 = TranslateLanguage.INDONESIAN;
                }
                String originalLanguage = movieInfo2.getOriginalLanguage();
                if (originalLanguage == null) {
                    originalLanguage = playerActivity6.n5;
                }
                if (originalLanguage != null) {
                    String lowerCase = originalLanguage.toLowerCase(locale);
                    xv1.e(lowerCase, "toLowerCase(...)");
                    strJ0 = c24.j0(lowerCase, '-');
                } else {
                    strJ0 = null;
                }
                if (strJ1.equals(strJ0)) {
                    str = null;
                } else {
                    boolean zQ2 = playerActivity6.q2();
                    b41 b41VarD = c41.d();
                    v90 v90VarU = b41VarD != null ? b41VarD.u() : null;
                    Iterable iterableH = v90VarU != null ? v90VarU.h(movieInfo2, zQ2) : j21.R;
                    ArrayList arrayList = new ArrayList(kc0.B(iterableH, 10));
                    Iterator it = iterableH.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((w90) it.next()).a);
                    }
                    int size = arrayList.size();
                    int i3 = 0;
                    do {
                        if (i3 >= size) {
                            obj2 = null;
                            break;
                        }
                        obj2 = arrayList.get(i3);
                        i3++;
                    } while (!k24.n((String) obj2, strJ));
                    String str4 = (String) obj2;
                    if (str4 == null) {
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                obj3 = null;
                                break;
                            }
                            Object obj4 = arrayList.get(i4);
                            i4++;
                            if (c24.j0((String) obj4, '-').equalsIgnoreCase(strJ1)) {
                                obj3 = obj4;
                                break;
                            }
                        }
                        str = (String) obj3;
                    } else {
                        str = str4;
                    }
                }
            } else {
                str = null;
            }
            if (str != null && list != null) {
                v01 v01Var = v01.V;
                MovieInfo movieInfo3 = this.Y;
                boolean zQ3 = this.U.q2();
                this.R = str;
                this.S = 2;
                objP = v01Var.p(movieInfo3, str, zQ3, this);
                if (objP != tk0Var) {
                    str2 = str;
                    if (((Boolean) objP).booleanValue()) {
                        z = true;
                    } else {
                        str = str2;
                        z = false;
                        str2 = str;
                    }
                }
                return tk0Var;
            }
            z = false;
            str2 = str;
            if (str2 != null) {
            }
            PlayerActivity playerActivity7 = this.U;
            MovieInfo movieInfo4 = this.Y;
            mi3 mi3Var3 = PlayerActivity.b9;
            playerActivity7.m5(movieInfo4);
        }
        return pu4Var;
    }
}
