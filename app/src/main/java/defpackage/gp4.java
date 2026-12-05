package defpackage;

import android.graphics.Bitmap;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.HashMap;
import org.clipbox.player.api.TmdbImages;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gp4 {
    public static final gp4 a = new gp4();
    public static final HashMap b = new HashMap();

    public static Bitmap a(TmdbMovie tmdbMovie) {
        String str;
        String strUrl;
        xv1.f(tmdbMovie, "m");
        String str2 = xv1.a(tmdbMovie.getMediaType(), "tv") ? "tv" : "movie";
        HashMap map = b;
        synchronized (map) {
            str = (String) map.get(tmdbMovie.getId() + "_" + str2);
        }
        if (str == null || (strUrl = TmdbImages.INSTANCE.url(str, "w500")) == null) {
            return null;
        }
        x83 x83Var = x83.a;
        return x83.b(strUrl);
    }

    public static String c(TmdbMovie tmdbMovie) {
        String str;
        xv1.f(tmdbMovie, "m");
        HashMap map = b;
        synchronized (map) {
            try {
                str = (String) map.get(tmdbMovie.getId() + "_" + (xv1.a(tmdbMovie.getMediaType(), "tv") ? "tv" : "movie"));
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static void f(TmdbMovie tmdbMovie, String str) {
        HashMap map = b;
        synchronized (map) {
            try {
                map.put(tmdbMovie.getId() + "_" + (xv1.a(tmdbMovie.getMediaType(), "tv") ? "tv" : "movie"), str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object b(int i, sj0 sj0Var, String str) {
        dp4 dp4Var;
        String str2;
        rw1 rw1VarS;
        char c;
        if (sj0Var instanceof dp4) {
            dp4Var = (dp4) sj0Var;
            int i2 = dp4Var.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dp4Var.U = i2 - Integer.MIN_VALUE;
            } else {
                dp4Var = new dp4(this, sj0Var);
            }
        } else {
            dp4Var = new dp4(this, sj0Var);
        }
        dp4 dp4Var2 = dp4Var;
        Object obj = dp4Var2.S;
        tk0 tk0Var = tk0.R;
        int i3 = dp4Var2.U;
        if (i3 == 0) {
            o56.d(obj);
            me4 me4Var = me4.a;
            String strJ0 = c24.j0(me4.y(), '-');
            if (c24.J(strJ0)) {
                strJ0 = TranslateLanguage.ENGLISH;
            }
            String strP = cd2.p("&include_image_language=", strJ0, ",en,null");
            dp4Var2.R = strJ0;
            dp4Var2.U = 1;
            Object objH = me4.H(me4Var, "/" + str + "/" + i + "/images", strP, null, 0, dp4Var2, 12);
            if (objH == tk0Var) {
                return tk0Var;
            }
            str2 = strJ0;
            obj = objH;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = dp4Var2.R;
            o56.d(obj);
        }
        tw1 tw1Var = (tw1) obj;
        if (tw1Var == null || (rw1VarS = tw1Var.s("logos")) == null) {
            return null;
        }
        int size = rw1VarS.R.size();
        char c2 = 65535;
        String str3 = null;
        for (int i4 = 0; i4 < size; i4++) {
            tw1 tw1VarJ = rw1VarS.j(i4);
            if (tw1VarJ != null) {
                String strW = tw1VarJ.w("file_path", "");
                xv1.c(strW);
                if (c24.J(strW) || strW.equals("null")) {
                    strW = null;
                }
                if (strW != null) {
                    String strW2 = tw1VarJ.w("iso_639_1", "");
                    if (xv1.a(strW2, str2)) {
                        c = 0;
                    } else if (xv1.a(strW2, TranslateLanguage.ENGLISH)) {
                        c = 1;
                    } else {
                        xv1.c(strW2);
                        c = (c24.J(strW2) || strW2.equals("null")) ? (char) 2 : (char) 3;
                    }
                    if (c < c2) {
                        c2 = c;
                        str3 = strW;
                    }
                }
            }
        }
        return str3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(int i, sj0 sj0Var, String str) {
        ep4 ep4Var;
        gp4 gp4Var;
        if (sj0Var instanceof ep4) {
            ep4Var = (ep4) sj0Var;
            int i2 = ep4Var.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ep4Var.U = i2 - Integer.MIN_VALUE;
            } else {
                ep4Var = new ep4(this, sj0Var);
            }
        } else {
            ep4Var = new ep4(this, sj0Var);
        }
        Object objE = ep4Var.S;
        tk0 tk0Var = tk0.R;
        int i3 = ep4Var.U;
        if (i3 == 0) {
            o56.d(objE);
            ep4Var.R = this;
            ep4Var.U = 1;
            objE = e(i, ep4Var, str);
            if (objE != tk0Var) {
                gp4Var = this;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objE);
            return objE;
        }
        gp4Var = ep4Var.R;
        o56.d(objE);
        String str2 = (String) objE;
        if (str2 == null) {
            return null;
        }
        zo4 zo4Var = zo4.a;
        gp4Var.getClass();
        String strUrl = TmdbImages.INSTANCE.url(str2, "w500");
        ep4Var.R = null;
        ep4Var.U = 2;
        Object objA = zo4.a.a(strUrl, 0, (6 & 4) == 0, ep4Var);
        return objA == tk0Var ? tk0Var : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(int i, sj0 sj0Var, String str) {
        fp4 fp4Var;
        String str2;
        if (sj0Var instanceof fp4) {
            fp4Var = (fp4) sj0Var;
            int i2 = fp4Var.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fp4Var.U = i2 - Integer.MIN_VALUE;
            } else {
                fp4Var = new fp4(this, sj0Var);
            }
        } else {
            fp4Var = new fp4(this, sj0Var);
        }
        Object objB = fp4Var.S;
        Object obj = tk0.R;
        int i3 = fp4Var.U;
        if (i3 == 0) {
            o56.d(objB);
            String str3 = xv1.a(str, "tv") ? "tv" : "movie";
            String strL = t00.l(i, "_", str3);
            HashMap map = b;
            synchronized (map) {
                if (map.containsKey(strL)) {
                    return map.get(strL);
                }
                fp4Var.R = strL;
                fp4Var.U = 1;
                objB = b(i, fp4Var, str3);
                if (objB == obj) {
                    return obj;
                }
                str2 = strL;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = fp4Var.R;
            o56.d(objB);
        }
        String str4 = (String) objB;
        HashMap map2 = b;
        synchronized (map2) {
            map2.put(str2, str4);
        }
        return objB;
    }
}
