package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.SwitchCompat;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import com.streamflixreborn.streamflix.providers.Provider;
import com.streamflixreborn.streamflix.providers.ProviderConfigUrl;
import java.io.File;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvPremiumActivity;
import org.clipbox.player.tv.widget.TvPanel;
import org.clipbox.player.ui.AdPageActivity;
import org.clipbox.player.ui.DetailActivity;
import org.clipbox.player.ui.HistoryActivity;
import org.clipbox.player.ui.LinkTvActivity;
import org.clipbox.player.ui.RegisterActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class a7 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a7(Object obj, int i) {
        super(0);
        this.R = i;
        this.S = obj;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x029f  */
    /* JADX WARN: Code duplicated, block: B:144:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b0  */
    /* JADX WARN: Type inference failed for: r0v82, types: [bf1, u02] */
    @Override // defpackage.bf1
    public final Object invoke() {
        boolean z;
        View childAt;
        te1 te1Var;
        String str;
        Object objA;
        Object objA2;
        Object obj = null;
        switch (this.R) {
            case 0:
                String str2 = f8.y;
                return d26.f((AdPageActivity) this.S, e8.PAGE);
            case 1:
                return n26.g((Object[]) this.S);
            case 2:
                ViewGroup viewGroup = (ViewGroup) this.S;
                if (viewGroup != null) {
                    mv1 mv1VarH = q46.h(0, viewGroup.getChildCount());
                    ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
                    Iterator it = mv1VarH.iterator();
                    while (true) {
                        lv1 lv1Var = (lv1) it;
                        if (lv1Var.hasNext()) {
                            arrayList.add(viewGroup.getChildAt(lv1Var.nextInt()));
                        } else {
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                if (((View) obj2).isSelected()) {
                                    obj = obj2;
                                    childAt = (View) obj;
                                    if (childAt == null) {
                                        childAt = viewGroup.getChildAt(0);
                                    }
                                    z = childAt.requestFocus();
                                }
                            }
                            childAt = (View) obj;
                            if (childAt == null) {
                                childAt = viewGroup.getChildAt(0);
                            }
                            if (childAt.requestFocus()) {
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 3:
                return ((Iterable) this.S).iterator();
            case 4:
                j93 j93Var = j93.a;
                return Integer.valueOf(j93.D((DetailActivity) this.S));
            case 5:
                ue1 ue1Var = (ue1) this.S;
                Context context = ue1Var.R;
                String str3 = ue1Var.S;
                if (str3 == null || !ue1Var.U) {
                    te1Var = new te1(context, ue1Var.S, new b11(4), ue1Var.T, ue1Var.V);
                } else {
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    xv1.e(noBackupFilesDir, "context.noBackupFilesDir");
                    te1Var = new te1(context, new File(noBackupFilesDir, str3).getAbsolutePath(), new b11(4), ue1Var.T, ue1Var.V);
                }
                te1Var.setWriteAheadLoggingEnabled(ue1Var.X);
                return te1Var;
            case 6:
                HistoryActivity historyActivity = (HistoryActivity) this.S;
                historyActivity.runOnUiThread(new fl1(historyActivity, 3));
                return pu4.a;
            case 7:
                LinkTvActivity linkTvActivity = (LinkTvActivity) this.S;
                if (!linkTvActivity.isFinishing()) {
                    linkTvActivity.finish();
                }
                return pu4.a;
            case 8:
                return n66.b("kotlin.Unit", r24.e, new es3[0], new uc4((dt2) this.S, 19));
            case 9:
                ((SwitchCompat) this.S).toggle();
                return pu4.a;
            case 10:
                Activity activity = (Activity) this.S;
                activity.startActivity(tb3.i(activity, false, false));
                return pu4.a;
            case 11:
                ((kc3) this.S).invoke();
                return pu4.a;
            case 12:
                Provider provider = (Provider) this.S;
                ProviderConfigUrl providerConfigUrl = provider instanceof ProviderConfigUrl ? (ProviderConfigUrl) provider : null;
                if (providerConfigUrl != null) {
                    return (String) l46.f(new qd3(providerConfigUrl, null));
                }
                return null;
            case 13:
                ck1 ck1Var = ((ig3) this.S).e;
                xv1.c(ck1Var);
                List<Certificate> listA = ck1Var.a();
                ArrayList arrayList2 = new ArrayList(kc0.B(listA, 10));
                for (Certificate certificate : listA) {
                    xv1.d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    arrayList2.add((X509Certificate) certificate);
                }
                return arrayList2;
            case 14:
                ((a7) this.S).invoke();
                return pu4.a;
            case 15:
                RegisterActivity registerActivity = (RegisterActivity) this.S;
                List list = tb3.a;
                Intent intentPutExtra = tb3.i(registerActivity, false, true).putExtra("profiles_welcome", true);
                xv1.e(intentPutExtra, "putExtra(...)");
                registerActivity.startActivity(intentPutExtra);
                pa.d(registerActivity);
                return pu4.a;
            case 16:
                return this.S;
            case 17:
                gs3 gs3Var = (gs3) this.S;
                return Integer.valueOf(a26.b(gs3Var, gs3Var.j));
            case 18:
                return ((iv3) this.S).b();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                fc4 fc4Var = fc4.a;
                return fc4.a(((cc4) this.S).b);
            case 20:
                ((zl4) this.S).invoke();
                return pu4.a;
            case 21:
                TvPanel tvPanel = (TvPanel) this.S;
                Bitmap bitmap = tvPanel.j0;
                if (bitmap != null) {
                    Bitmap bitmap2 = bitmap.isRecycled() ? null : bitmap;
                    if (bitmap2 != null) {
                        tvPanel.k0 = bitmap2;
                        tvPanel.l0 = SystemClock.uptimeMillis();
                    }
                }
                tvPanel.invalidate();
                return pu4.a;
            case 22:
                ((ls4) this.S).invoke();
                return pu4.a;
            case 23:
                fq4 fq4Var = (fq4) this.S;
                if (!fq4Var.h) {
                    fq4Var.h = true;
                    ?? r0 = fq4Var.f;
                    if (r0 != 0) {
                        r0.invoke();
                    }
                }
                return pu4.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                pu4 pu4Var = pu4.a;
                TvPremiumActivity tvPremiumActivity = (TvPremiumActivity) this.S;
                if (tvPremiumActivity.L0) {
                    str = tvPremiumActivity.N0;
                    if (str == null || !xv1.a(tvPremiumActivity.O0, tvPremiumActivity.W0)) {
                        str = null;
                    }
                } else {
                    vn vnVar = tvPremiumActivity.K0;
                    if (vnVar != null) {
                        str = vnVar.b;
                    } else {
                        str = null;
                    }
                }
                if (str != null && !c24.J(str)) {
                    Intent intentAddCategory = new Intent("android.intent.action.VIEW", Uri.parse(str)).addCategory("android.intent.category.BROWSABLE");
                    xv1.e(intentAddCategory, "addCategory(...)");
                    try {
                        objA = tvPremiumActivity.getPackageManager().queryIntentActivities(intentAddCategory, 0);
                    } catch (Throwable th) {
                        objA = o56.a(th);
                    }
                    boolean z2 = objA instanceof dm3;
                    Object obj3 = objA;
                    if (z2) {
                        obj3 = null;
                    }
                    Collection collection = (List) obj3;
                    if (collection == null) {
                        collection = j21.R;
                    }
                    if (collection.isEmpty()) {
                        df6.m(tvPremiumActivity, R.string.error_no_browser, false);
                    } else {
                        Iterator it2 = collection.iterator();
                        while (it2.hasNext()) {
                            ActivityInfo activityInfo = ((ResolveInfo) it2.next()).activityInfo;
                            String str4 = activityInfo != null ? activityInfo.packageName : null;
                            if (str4 == null) {
                                str4 = "";
                            }
                            if (!c24.w(str4, "frameworkpackagestubs", true)) {
                                try {
                                    tvPremiumActivity.startActivity(intentAddCategory);
                                    objA2 = pu4Var;
                                } catch (Throwable th2) {
                                    objA2 = o56.a(th2);
                                }
                                if (objA2 instanceof dm3) {
                                    df6.m(tvPremiumActivity, R.string.error_no_browser, false);
                                }
                            }
                        }
                        df6.m(tvPremiumActivity, R.string.error_no_browser, false);
                    }
                    break;
                }
                return pu4Var;
            case 25:
                ((cr4) this.S).invoke();
                return pu4.a;
            default:
                return new qi0[((jb1[]) this.S).length];
        }
    }
}
