package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rp3 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rp3(Context context, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.S = context;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new rp3(this.S, qj0Var, 0);
            default:
                return new rp3(this.S, qj0Var, 1);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                return ((rp3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            default:
                rp3 rp3Var = (rp3) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                rp3Var.invokeSuspend(pu4Var);
                return pu4Var;
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        boolean z = false;
        switch (this.R) {
            case 0:
                Context context = this.S;
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                try {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("scraper_update", 0);
                    cr crVar = cr.a;
                    String strC = kn1.a.c();
                    if (strC == null) {
                        strC = cr.e;
                    }
                    ck3 ck3Var = new ck3();
                    ck3Var.h(strC + "/api/scrapers");
                    String str = null;
                    String string = sharedPreferences.getString("etag", null);
                    if (string != null) {
                        ck3Var.d("If-None-Match", string);
                    }
                    ul3 ul3VarG = ((ut2) sp3.a.getValue()).b(ck3Var.b()).g();
                    try {
                        if (ul3VarG.U == 304) {
                            Boolean bool = Boolean.FALSE;
                            ul3VarG.close();
                            return bool;
                        }
                        if (!ul3VarG.f()) {
                            Boolean bool2 = Boolean.FALSE;
                            ul3VarG.close();
                            return bool2;
                        }
                        wl3 wl3Var = ul3VarG.X;
                        String strQ = wl3Var != null ? wl3Var.q() : null;
                        if (strQ == null) {
                            strQ = "";
                        }
                        if (c24.J(strQ)) {
                            Boolean bool3 = Boolean.FALSE;
                            ul3VarG.close();
                            return bool3;
                        }
                        tw1 tw1Var = new tw1(strQ);
                        if (tw1Var.p("reset", false)) {
                            ka1.e(new File(context.getFilesDir(), "hula"));
                            String strD = ul3VarG.W.d("ETag");
                            if (strD != null) {
                                str = strD;
                            }
                            if (str != null) {
                                sharedPreferences.edit().putString("etag", str).apply();
                            }
                            Boolean bool4 = Boolean.TRUE;
                            ul3VarG.close();
                            return bool4;
                        }
                        tw1 tw1VarT = tw1Var.t("files");
                        if (tw1VarT == null) {
                            Boolean bool5 = Boolean.FALSE;
                            ul3VarG.close();
                            return bool5;
                        }
                        HashMap map = new HashMap();
                        Iterator itN = tw1VarT.n();
                        while (itN.hasNext()) {
                            String str2 = (String) itN.next();
                            xv1.c(str2);
                            if (!c24.w(str2, "..", false) && !k24.u(str2, "/", false)) {
                                String strW = tw1VarT.w(str2, "");
                                xv1.c(strW);
                                if (c24.J(strW)) {
                                    strW = null;
                                }
                                if (strW == null) {
                                    Boolean bool6 = Boolean.FALSE;
                                    ul3VarG.close();
                                    return bool6;
                                }
                                byte[] bArrDecode = Base64.decode(strW, 0);
                                xv1.e(bArrDecode, "decode(...)");
                                map.put(str2, bArrDecode);
                            }
                            Boolean bool7 = Boolean.FALSE;
                            ul3VarG.close();
                            return bool7;
                        }
                        if (map.isEmpty()) {
                            Boolean bool8 = Boolean.FALSE;
                            ul3VarG.close();
                            return bool8;
                        }
                        f74 f74Var = sp3.a;
                        File file = new File(context.getFilesDir(), "hula");
                        File file2 = new File(context.getFilesDir(), "hula.new");
                        ka1.e(file2);
                        file2.mkdirs();
                        for (Map.Entry entry : map.entrySet()) {
                            String str3 = (String) entry.getKey();
                            byte[] bArr = (byte[]) entry.getValue();
                            File file3 = new File(file2, str3);
                            File parentFile = file3.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            ka1.g(file3, bArr);
                        }
                        File file4 = new File(context.getFilesDir(), "hula.old");
                        ka1.e(file4);
                        if (file.exists() && !file.renameTo(file4)) {
                            ka1.e(file);
                        }
                        boolean zRenameTo = file2.renameTo(file);
                        ka1.e(file4);
                        if (!zRenameTo) {
                            ka1.e(file2);
                            Boolean bool9 = Boolean.FALSE;
                            ul3VarG.close();
                            return bool9;
                        }
                        String strD2 = ul3VarG.W.d("ETag");
                        if (strD2 != null) {
                            str = strD2;
                        }
                        if (str != null) {
                            sharedPreferences.edit().putString("etag", str).apply();
                        }
                        map.size();
                        ul3VarG.close();
                        z = true;
                        return Boolean.valueOf(z);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s66.a(ul3VarG, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th3.getMessage();
                }
                break;
            default:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                df6.o(this.S, R.string.subtitle_speechsync_ready, false);
                return pu4.a;
        }
    }
}
