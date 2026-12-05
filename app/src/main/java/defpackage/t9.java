package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.DisplayMetrics;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Set;
import org.clipbox.player.scraper.MovieInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class t9 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t9(Context context, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = context;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                t9 t9Var = new t9(this.U, qj0Var, 0);
                t9Var.T = obj;
                return t9Var;
            case 1:
                t9 t9Var2 = new t9(this.U, qj0Var, 1);
                t9Var2.T = obj;
                return t9Var2;
            case 2:
                t9 t9Var3 = new t9(this.U, qj0Var, 2);
                t9Var3.T = obj;
                return t9Var3;
            default:
                t9 t9Var4 = new t9(this.U, qj0Var, 3);
                t9Var4.T = obj;
                return t9Var4;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((t9) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((t9) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 2:
                return ((t9) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                return ((t9) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        SharedPreferences sharedPreferencesV;
        Object objA;
        Object objA2;
        String str;
        int i;
        Object objG;
        int i2 = this.R;
        Context context = this.U;
        switch (i2) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i3 = this.S;
                if (i3 == 0) {
                    o56.d(obj);
                    j93 j93Var = j93.a;
                    sharedPreferencesV = j93.v(context);
                    try {
                        objA = new rw1(sharedPreferencesV.getString("analytics_queue", "[]"));
                        break;
                    } catch (Throwable th) {
                        objA = o56.a(th);
                    }
                    if (objA instanceof dm3) {
                        objA = null;
                    }
                    rw1 rw1Var = (rw1) objA;
                    if (rw1Var == null) {
                        rw1Var = new rw1();
                    }
                    rw1 rw1Var2 = rw1Var;
                    try {
                        objA2 = new rw1(sharedPreferencesV.getString("analytics_attempts", "[]"));
                        break;
                    } catch (Throwable th2) {
                        objA2 = o56.a(th2);
                    }
                    if (objA2 instanceof dm3) {
                        objA2 = null;
                    }
                    rw1 rw1Var3 = (rw1) objA2;
                    if (rw1Var3 == null) {
                        rw1Var3 = new rw1();
                    }
                    int i4 = sharedPreferencesV.getInt("analytics_sessions", 0);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis >= sharedPreferencesV.getLong("analytics_backoff_until", 0L)) {
                        long j = jCurrentTimeMillis - sharedPreferencesV.getLong("analytics_last_profile", 0L);
                        if (rw1Var2.R.size() != 0 || rw1Var3.R.size() != 0 || i4 != 0 || j >= 43200000) {
                            tw1 tw1Var = new tw1();
                            j93 j93Var2 = j93.a;
                            tw1Var.y(j93.r(context), "deviceId");
                            if (c96.a(context)) {
                                str = "firetv";
                            } else if (c96.c(context)) {
                                str = "tv";
                            } else if (context.getPackageManager().hasSystemFeature("org.chromium.arc")) {
                                str = "chromebook";
                            } else {
                                str = (context.getResources().getConfiguration().screenLayout & 15) >= 3 ? "tablet" : "phone";
                            }
                            tw1Var.y(str, "platform");
                            String str2 = Build.MODEL;
                            if (str2 == null) {
                                str2 = "";
                            }
                            tw1Var.y(str2, "model");
                            String str3 = Build.MANUFACTURER;
                            if (str3 == null) {
                                str3 = "";
                            }
                            tw1Var.y(str3, "manufacturer");
                            String str4 = Build.VERSION.RELEASE;
                            tw1Var.y(str4 == null ? "" : str4, "os");
                            tw1Var.y(Integer.valueOf(Build.VERSION.SDK_INT), "sdk");
                            tw1Var.y("1.6.3.2", "appVersion");
                            tw1Var.y(1632, "versionCode");
                            tw1Var.y(g62.b(context), "locale");
                            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                            tw1Var.y(displayMetrics.widthPixels + "x" + displayMetrics.heightPixels, "screen");
                            String strD = j93Var2.d(context);
                            tw1Var.z("signedIn", !(strD == null || c24.J(strD)));
                            tw1Var.y(Integer.valueOf(i4), "sessions");
                            tw1Var.y(rw1Var2, "plays");
                            tw1Var.y(rw1Var3, "attempts");
                            cr crVar = cr.a;
                            this.T = sharedPreferencesV;
                            this.S = 1;
                            i = 0;
                            objG = l46.g(jw0.b, new xq(tw1Var, null, i), this);
                            if (objG == tk0Var) {
                                return tk0Var;
                            }
                        }
                        return pu4.a;
                    }
                    return pu4.a;
                }
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                SharedPreferences sharedPreferences = (SharedPreferences) this.T;
                o56.d(obj);
                sharedPreferencesV = sharedPreferences;
                i = 0;
                objG = obj;
                if (((Boolean) objG).booleanValue()) {
                    sharedPreferencesV.edit().putString("analytics_queue", "[]").putString("analytics_attempts", "[]").putInt("analytics_sessions", i).putLong("analytics_last_profile", System.currentTimeMillis()).remove("analytics_backoff_until").apply();
                } else {
                    sharedPreferencesV.edit().putLong("analytics_backoff_until", System.currentTimeMillis() + 1800000).apply();
                }
                return pu4.a;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i5 = this.S;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo = (MovieInfo) this.T;
                xv1.e(context, "$app");
                this.S = 1;
                b41 b41VarD = c41.d();
                e82 e82VarL = b41VarD != null ? b41VarD.l() : null;
                Object objC = e82VarL != null ? e82VarL.c(context, movieInfo, this) : null;
                return objC == tk0Var2 ? tk0Var2 : objC;
            case 2:
                tk0 tk0Var3 = tk0.R;
                int i6 = this.S;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo2 = (MovieInfo) this.T;
                z81 z81Var = z81.a;
                Set setH = cu3.h(TranslateLanguage.PORTUGUESE);
                Context applicationContext = context.getApplicationContext();
                xv1.e(applicationContext, "getApplicationContext(...)");
                g81 g81VarH = z81.h(applicationContext);
                fq fqVar = fq.m0;
                this.S = 1;
                Object objA3 = z81.a(movieInfo2, setH, g81VarH, 2160, fqVar, this);
                return objA3 == tk0Var3 ? tk0Var3 : objA3;
            default:
                tk0 tk0Var4 = tk0.R;
                int i7 = this.S;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo3 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD2 = c41.d();
                ql2 ql2VarA = b41VarD2 != null ? b41VarD2.a() : null;
                Object objB = ql2VarA != null ? ql2VarA.b(context, movieInfo3, "Miruro", this) : null;
                return objB == tk0Var4 ? tk0Var4 : objB;
        }
    }
}
