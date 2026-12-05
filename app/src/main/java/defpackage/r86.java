package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class r86 {
    public static final Object a(g94 g94Var, kk4 kk4Var) throws Exception {
        if (!g94Var.k()) {
            f40 f40Var = new f40(1, bv2.d(kk4Var));
            f40Var.u();
            g94Var.c(rv0.T, new p02(f40Var));
            Object objT = f40Var.t();
            tk0 tk0Var = tk0.R;
            return objT;
        }
        Exception excI = g94Var.i();
        if (excI != null) {
            throw excI;
        }
        if (!((pi6) g94Var).d) {
            return g94Var.j();
        }
        throw new CancellationException("Task " + g94Var + " was cancelled normally.");
    }

    public static tb1 b(Context context) {
        ProviderInfo providerInfo;
        qc0 qc0Var;
        ApplicationInfo applicationInfo;
        gl0 jq0Var = Build.VERSION.SDK_INT >= 28 ? new jq0(2) : new gl0(2);
        PackageManager packageManager = context.getPackageManager();
        n26.e(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            qc0Var = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrV = jq0Var.v(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrV) {
                    arrayList.add(signature.toByteArray());
                }
                qc0Var = new qc0(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e);
                qc0Var = null;
            }
        }
        if (qc0Var == null) {
            return null;
        }
        return new tb1(new sb1(context, qc0Var));
    }
}
