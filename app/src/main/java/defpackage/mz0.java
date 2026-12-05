package defpackage;

import android.app.Activity;
import android.app.job.JobParameters;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.Trace;
import android.view.Surface;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.ui.DefaultTimeBar;
import androidx.media3.ui.PlayerView;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.common.api.Status;
import com.google.android.material.button.MaterialButton;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.clipbox.player.R;
import org.clipbox.player.ui.ForceUpdateActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.ScanQrActivity;
import org.clipbox.player.ui.SearchActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mz0 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ mz0(ih2 ih2Var, gg2 gg2Var, Runnable runnable) {
        this.R = 10;
        this.S = ih2Var;
        this.T = runnable;
    }

    /* JADX WARN: Code duplicated, block: B:349:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:63:0x0163  */
    /* JADX WARN: Code duplicated, block: B:65:0x016b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0182  */
    /* JADX WARN: Code duplicated, block: B:69:0x018c  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        boolean z;
        tt3 tt3Var;
        Object objA;
        Object objA2;
        Object objA3;
        String queryParameter;
        String upperCase;
        StringBuilder sb;
        int length;
        int i;
        String string;
        int length2;
        char cCharAt;
        long j2 = -9223372036854775807L;
        int i2 = 2;
        boolean z2 = false;
        int i3 = 0;
        z2 = false;
        int i4 = 1;
        switch (this.R) {
            case 0:
                oz0 oz0Var = (oz0) this.S;
                l54 l54Var = (l54) this.T;
                Surface surfaceD = l54Var.d(oz0Var.T, new o30(oz0Var, l54Var, i2));
                oz0Var.R.g(surfaceD);
                oz0Var.Y.put(l54Var, surfaceD);
                return;
            case 1:
                Activity activity = (Activity) this.S;
                ImageView imageView = (ImageView) this.T;
                xv1.f(activity, "$act");
                try {
                    InputStream inputStreamOpen = activity.getAssets().open("cat-meme.jpg");
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                        s66.a(inputStreamOpen, null);
                        activity.runOnUiThread(new aw(imageView, bitmapDecodeStream));
                        return;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s66.a(inputStreamOpen, th);
                            throw th2;
                        }
                    }
                } catch (Throwable unused) {
                    return;
                }
            case 2:
                g71 g71Var = (g71) this.S;
                k71 k71Var = (k71) this.T;
                int i5 = g71Var.z0 - k71Var.b;
                g71Var.z0 = i5;
                if (k71Var.e) {
                    g71Var.A0 = k71Var.c;
                    g71Var.B0 = true;
                }
                if (i5 == 0) {
                    qb4 qb4Var = ((fz2) k71Var.f).a;
                    if (!g71Var.e1.a.isEmpty() && qb4Var.isEmpty()) {
                        g71Var.f1 = -1;
                        g71Var.g1 = 0L;
                    }
                    if (!qb4Var.isEmpty()) {
                        List listAsList = Arrays.asList(((p73) qb4Var).g);
                        r26.g(listAsList.size() == g71Var.g0.size());
                        for (int i6 = 0; i6 < listAsList.size(); i6++) {
                            ((f71) g71Var.g0.get(i6)).c = (qb4) listAsList.get(i6);
                        }
                    }
                    if (g71Var.B0) {
                        if (((fz2) k71Var.f).b.equals(g71Var.e1.b) && ((fz2) k71Var.f).d == g71Var.e1.s) {
                            i4 = 0;
                        }
                        if (i4 != 0) {
                            if (qb4Var.isEmpty() || ((fz2) k71Var.f).b.b()) {
                                j2 = ((fz2) k71Var.f).d;
                            } else {
                                fz2 fz2Var = (fz2) k71Var.f;
                                aj2 aj2Var = fz2Var.b;
                                long j3 = fz2Var.d;
                                Object obj = aj2Var.a;
                                nb4 nb4Var = g71Var.f0;
                                qb4Var.getPeriodByUid(obj, nb4Var);
                                j2 = j3 + nb4Var.e;
                            }
                        }
                        j = j2;
                        z = i4;
                    } else {
                        j = -9223372036854775807L;
                        z = 0;
                    }
                    g71Var.B0 = false;
                    g71Var.D1((fz2) k71Var.f, 1, z, g71Var.A0, j, -1, false);
                    return;
                }
                return;
            case 3:
                l65 l65Var = (l65) this.S;
                ForceUpdateActivity forceUpdateActivity = (ForceUpdateActivity) this.T;
                int i7 = ForceUpdateActivity.q0;
                boolean z3 = xn4.a;
                LinearLayout linearLayout = (LinearLayout) l65Var.S;
                xv1.e(linearLayout, "getRoot(...)");
                xn4.h(linearLayout, 0.0f, 6);
                if (c96.c(forceUpdateActivity)) {
                    ((MaterialButton) l65Var.T).requestFocus();
                    return;
                }
                return;
            case 4:
                ((rq0) ((xl1) ((wm1) this.S).T.S).S.U.get(((wl1) this.T).d0)).c(true);
                return;
            case 5:
                m40 m40Var = (m40) this.S;
                m40 m40Var2 = (m40) this.T;
                m40Var.e();
                if (m40Var2 != null) {
                    m40Var2.e();
                    return;
                }
                return;
            case 6:
                ((View) this.S).post(new ev1((k9) this.T, 0));
                return;
            case 7:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.S;
                JobParameters jobParameters = (JobParameters) this.T;
                int i8 = JobInfoSchedulerService.R;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 8:
                ((bo2) ((t65) this.S).S).g((l52) this.T);
                return;
            case 9:
                l52 l52Var = (l52) this.S;
                m52 m52Var = (m52) this.T;
                if (l52Var.R.get()) {
                    m52Var.getClass();
                    l52Var.S.n(m52Var.a);
                    return;
                }
                return;
            case 10:
                ih2 ih2Var = (ih2) this.S;
                Runnable runnable = (Runnable) this.T;
                ih2Var.getClass();
                runnable.run();
                return;
            case 11:
                ((du3) this.T).l(Boolean.valueOf(((ih2) this.S).m()));
                return;
            case 12:
                ih2 ih2Var2 = (ih2) this.S;
                l73 l73Var = (l73) this.T;
                uh2 uh2Var = ih2Var2.h;
                ih2Var2.s = l73Var;
                gh2 gh2Var = new gh2(ih2Var2, l73Var);
                l73Var.z(gh2Var);
                ih2Var2.t = gh2Var;
                try {
                    uh2Var.j.p(0, l73Var);
                    break;
                } catch (RemoteException e) {
                    qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
                }
                zg2 zg2Var = uh2Var.l;
                zg2Var.a.a.setActive(true);
                Iterator it = zg2Var.c.iterator();
                if (it.hasNext()) {
                    throw cd2.k(it);
                }
                ih2Var2.r = l73Var.f1();
                ih2Var2.e(l73Var.q());
                return;
            case 13:
                ht1 ht1Var = (ht1) this.S;
                ResultReceiver resultReceiver = (ResultReceiver) this.T;
                try {
                    tt3Var = (tt3) ht1Var.R;
                    r26.e(tt3Var, "SessionResult must not be null");
                    break;
                } catch (InterruptedException e2) {
                    e = e2;
                    qi5.h("Custom command failed", e);
                    tt3Var = new tt3(-1);
                } catch (CancellationException e3) {
                    qi5.h("Custom command cancelled", e3);
                    tt3Var = new tt3(1);
                } catch (ExecutionException e4) {
                    e = e4;
                    qi5.h("Custom command failed", e);
                    tt3Var = new tt3(-1);
                }
                resultReceiver.send(tt3Var.a, tt3Var.b);
                return;
            case 14:
                yi2 yi2Var = (yi2) this.S;
                kq1 kq1Var = (kq1) this.T;
                r74 r74Var = yi2Var.g;
                gg2 gg2VarR = r74Var.R(((jq1) kq1Var).e);
                if (gg2VarR != null) {
                    r74Var.m0(gg2VarR);
                    return;
                }
                return;
            case 15:
                ((yi2) this.S).g.L((gg2) this.T);
                return;
            case 16:
                bl2 bl2Var = (bl2) this.S;
                ys1 ys1Var = (ys1) this.T;
                bl2Var.getClass();
                ys1Var.h(bl2Var);
                return;
            case 17:
                MyListActivity myListActivity = (MyListActivity) this.S;
                vo2 vo2Var = (vo2) this.T;
                xv1.f(myListActivity, "this$0");
                xv1.f(vo2Var, "$holder");
                MyListActivity.w(myListActivity, vo2Var.b, vo2Var.d);
                return;
            case 18:
                ((op0) this.T).a(((pq2) this.S).d());
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                LinearLayout linearLayout2 = (LinearLayout) this.S;
                PlayerActivity playerActivity = (PlayerActivity) this.T;
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(linearLayout2, "$g");
                xv1.f(playerActivity, "this$0");
                linearLayout2.animate().setStartDelay(0L);
                playerActivity.N3 = false;
                playerActivity.A4(false);
                return;
            case 20:
                PlayerActivity playerActivity2 = (PlayerActivity) this.S;
                String string2 = ((Status) this.T).S;
                if (string2 == null) {
                    string2 = playerActivity2.getString(R.string.cast_load_failed);
                }
                String string3 = playerActivity2.getString(R.string.cast_load_fmt, string2);
                xv1.e(string3, "getString(...)");
                df6.p(playerActivity2, string3, true);
                return;
            case 21:
                ((PlayerView) this.S).lambda$onImageAvailable$1((Bitmap) this.T);
                return;
            case 22:
                ((x93) this.S).v((r54) this.T);
                return;
            case 23:
                ((ha3) ((qd1) this.S).S).f0.v((r54) this.T);
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                eb3 eb3Var = (eb3) this.S;
                d65 d65Var = (d65) this.T;
                synchronized (eb3Var.k) {
                    try {
                        ArrayList arrayList = eb3Var.j;
                        int size = arrayList.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj2 = arrayList.get(i9);
                            i9++;
                            ((y51) obj2).b(d65Var, false);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
            case 25:
                sc3 sc3Var = (sc3) this.S;
                vq3 vq3Var = (vq3) this.T;
                sc3Var.r0 = sc3Var.j0 == null ? vq3Var : new cn(-9223372036854775807L);
                sc3Var.s0 = vq3Var.k();
                if (!sc3Var.y0 && vq3Var.k() == -9223372036854775807L) {
                    z2 = true;
                }
                sc3Var.t0 = z2;
                sc3Var.u0 = z2 ? 7 : 1;
                if (sc3Var.n0) {
                    sc3Var.X.l(sc3Var.s0, vq3Var.e(), sc3Var.t0);
                    return;
                } else {
                    sc3Var.u();
                    return;
                }
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                ((h56) this.S).g((Typeface) this.T);
                return;
            case 27:
                ScanQrActivity scanQrActivity = (ScanQrActivity) this.S;
                s70 s70Var = (s70) this.T;
                int i10 = ScanQrActivity.E0;
                try {
                    objA = (xa3) s70Var.get();
                } catch (Throwable th4) {
                    objA = o56.a(th4);
                }
                boolean z4 = objA instanceof dm3;
                Object obj3 = objA;
                if (z4) {
                    obj3 = null;
                }
                xa3 xa3Var = (xa3) obj3;
                if (xa3Var == null) {
                    scanQrActivity.x();
                    return;
                }
                if (scanQrActivity.isFinishing() || scanQrActivity.isDestroyed()) {
                    return;
                }
                z93 z93Var = new z93(mv2.d(new g10(3).S));
                us1.D(z93Var);
                y93 y93Var = new y93(z93Var);
                y93Var.p = y93.w;
                ha3 ha3Var = scanQrActivity.q0;
                if (ha3Var == null) {
                    xv1.q("preview");
                    throw null;
                }
                y93Var.C(ha3Var.getSurfaceProvider());
                ExecutorService executorServiceNewSingleThreadExecutor = scanQrActivity.x0;
                if (executorServiceNewSingleThreadExecutor == null) {
                    executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                    scanQrActivity.x0 = executorServiceNewSingleThreadExecutor;
                }
                g10 g10Var = new g10(1);
                g10Var.S.m(ds1.S, 0);
                ds1 ds1Var = new ds1(mv2.d(g10Var.S));
                us1.D(ds1Var);
                yr1 yr1Var = new yr1(ds1Var);
                ap3 ap3Var = new ap3(scanQrActivity);
                synchronized (yr1Var.p) {
                    try {
                        bs1 bs1Var = yr1Var.o;
                        l7 l7Var = new l7(ap3Var, 24);
                        synchronized (bs1Var.i0) {
                            bs1Var.R = l7Var;
                            bs1Var.X = executorServiceNewSingleThreadExecutor;
                            break;
                        }
                        if (yr1Var.q == null) {
                            yr1Var.m();
                        }
                        yr1Var.q = ap3Var;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                try {
                    Trace.beginSection(j96.d("CX:unbindAll"));
                    try {
                        a96.a();
                        xa3.b(xa3Var, 0);
                        xa3Var.c.s();
                        Trace.endSection();
                        k30 k30Var = k30.c;
                        xv1.e(k30Var, "DEFAULT_BACK_CAMERA");
                        u22 u22VarC = xa3Var.c(scanQrActivity, k30Var, y93Var, yr1Var);
                        scanQrActivity.u0 = u22VarC;
                        ImageView imageView2 = scanQrActivity.t0;
                        if (imageView2 == null) {
                            xv1.q("torch");
                            throw null;
                        }
                        yl3 yl3Var = u22VarC.T.h0;
                        if (yl3Var == null || !yl3Var.b.h()) {
                            i3 = 8;
                        }
                        imageView2.setVisibility(i3);
                        objA2 = pu4.a;
                        if (em3.a(objA2) != null) {
                            scanQrActivity.x();
                            return;
                        }
                        return;
                    } catch (Throwable th6) {
                        Trace.endSection();
                        throw th6;
                    }
                } catch (Throwable th7) {
                    objA2 = o56.a(th7);
                }
                break;
            case 28:
                ScanQrActivity scanQrActivity2 = (ScanQrActivity) this.S;
                f74 f74Var = scanQrActivity2.A0;
                String str = (String) this.T;
                int i11 = ScanQrActivity.E0;
                j73 j73Var = scanQrActivity2.D0;
                AtomicBoolean atomicBoolean = scanQrActivity2.w0;
                if (atomicBoolean.get() || scanQrActivity2.isFinishing()) {
                    return;
                }
                if (!((Boolean) f74Var.getValue()).booleanValue()) {
                    try {
                        objA3 = Uri.parse(c24.p0(str).toString());
                    } catch (Throwable th8) {
                        objA3 = o56.a(th8);
                    }
                    boolean z5 = objA3 instanceof dm3;
                    Object obj4 = objA3;
                    if (z5) {
                        obj4 = null;
                    }
                    Uri uri = (Uri) obj4;
                    if (uri == null) {
                        string = null;
                    } else if (xv1.a(uri.getScheme(), "clipbox") && xv1.a(uri.getHost(), "link")) {
                        queryParameter = uri.getQueryParameter("c");
                        if (queryParameter != null) {
                            upperCase = queryParameter.toUpperCase(Locale.ROOT);
                            xv1.e(upperCase, "toUpperCase(...)");
                            sb = new StringBuilder();
                            length = upperCase.length();
                            for (i = 0; i < length; i++) {
                                cCharAt = upperCase.charAt(i);
                                if (Character.isLetterOrDigit(cCharAt)) {
                                    sb.append(cCharAt);
                                }
                            }
                            string = sb.toString();
                            xv1.e(string, "toString(...)");
                            length2 = string.length();
                            if (6 <= length2) {
                                string = null;
                            } else {
                                string = null;
                            }
                        } else {
                            string = null;
                        }
                    } else {
                        if (ic0.N(cu3.i("https", "http"), uri.getScheme())) {
                            String host = uri.getHost();
                            if (xv1.a(host != null ? c24.S(host, "www.") : null, "clipbox.mov") && xv1.a(uri.getPath(), "/link")) {
                                queryParameter = uri.getQueryParameter("c");
                                if (queryParameter != null) {
                                    upperCase = queryParameter.toUpperCase(Locale.ROOT);
                                    xv1.e(upperCase, "toUpperCase(...)");
                                    sb = new StringBuilder();
                                    length = upperCase.length();
                                    while (i < length) {
                                        cCharAt = upperCase.charAt(i);
                                        if (Character.isLetterOrDigit(cCharAt)) {
                                            sb.append(cCharAt);
                                        }
                                    }
                                    string = sb.toString();
                                    xv1.e(string, "toString(...)");
                                    length2 = string.length();
                                    if (6 <= length2 || length2 >= 13) {
                                    }
                                }
                            }
                        }
                        string = null;
                    }
                    break;
                } else {
                    String string4 = c24.p0(str).toString();
                    ni3 ni3Var = ni3.IGNORE_CASE;
                    Pattern patternCompile = Pattern.compile("lnurl1[0-9a-z]{20,}", hl0.y(2));
                    xv1.e(patternCompile, "compile(...)");
                    xv1.f(string4, "input");
                    b92 b92VarD = t00.d(patternCompile, string4, "matcher(...)", 0, string4);
                    if (b92VarD != null) {
                        string = "ln:".concat(b92VarD.c());
                    } else {
                        b92 b92VarA = b56.a(t00.x("(?:code=|voucher/)(\\d{16})", "compile(...)", string4, "matcher(...)"), 0, string4);
                        if (b92VarA != null) {
                            string = "code:" + ((z82) b92VarA.a()).get(1);
                        } else {
                            String strR = cd2.r("[\\s-]", "compile(...)", string4, "", "replaceAll(...)");
                            Pattern patternCompile2 = Pattern.compile("^\\d{16}$");
                            xv1.e(patternCompile2, "compile(...)");
                            if (patternCompile2.matcher(strR).matches()) {
                                string = "code:".concat(strR);
                            } else {
                                string = null;
                            }
                        }
                    }
                }
                if (string != null) {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        ha3 ha3Var2 = scanQrActivity2.q0;
                        if (ha3Var2 == null) {
                            xv1.q("preview");
                            throw null;
                        }
                        ha3Var2.performHapticFeedback(16);
                        scanQrActivity2.setResult(-1, new Intent().putExtra("code", string));
                        scanQrActivity2.finish();
                        return;
                    }
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - scanQrActivity2.y0 > 2500) {
                    scanQrActivity2.y0 = jCurrentTimeMillis;
                    TextView textView = scanQrActivity2.r0;
                    if (textView == null) {
                        xv1.q("hint");
                        throw null;
                    }
                    textView.setText(((Boolean) f74Var.getValue()).booleanValue() ? R.string.voucher_scan_wrong : R.string.pair_scan_wrong);
                    TextView textView2 = scanQrActivity2.r0;
                    if (textView2 == null) {
                        xv1.q("hint");
                        throw null;
                    }
                    textView2.removeCallbacks(j73Var);
                    TextView textView3 = scanQrActivity2.r0;
                    if (textView3 != null) {
                        textView3.postDelayed(j73Var, 2500L);
                        return;
                    } else {
                        xv1.q("hint");
                        throw null;
                    }
                }
                return;
            default:
                SearchActivity searchActivity = (SearchActivity) this.S;
                InputMethodManager inputMethodManager = (InputMethodManager) this.T;
                int i12 = SearchActivity.S0;
                if (searchActivity.isFinishing() || searchActivity.isDestroyed()) {
                    return;
                }
                if (c96.c(searchActivity)) {
                    EditText editText = searchActivity.y0;
                    if (editText != null) {
                        inputMethodManager.showSoftInput(editText, 2);
                        return;
                    } else {
                        xv1.q("input");
                        throw null;
                    }
                }
                EditText editText2 = searchActivity.y0;
                if (editText2 != null) {
                    inputMethodManager.showSoftInput(editText2, 1);
                    return;
                } else {
                    xv1.q("input");
                    throw null;
                }
        }
    }

    public /* synthetic */ mz0(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }
}
