package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.media3.ui.DefaultTimeBar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.AttributionsActivity;
import org.clipbox.player.ui.CaptureBlockedActivity;
import org.clipbox.player.ui.CategoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d3 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ d3(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    private final void a() {
        ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.S;
        if (constraintTrackingWorker.Y.R instanceof e0) {
            return;
        }
        Object obj = constraintTrackingWorker.S.b.a.get("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        String str = obj instanceof String ? (String) obj : null;
        z62 z62VarD = z62.d();
        xv1.e(z62VarD, "get()");
        if (str == null || str.length() == 0) {
            z62VarD.a(hi0.a, "No worker to delegate to.");
            eu3 eu3Var = constraintTrackingWorker.Y;
            xv1.e(eu3Var, "future");
            eu3Var.i(new t42());
            return;
        }
        x65 x65Var = constraintTrackingWorker.S.e;
        Context context = constraintTrackingWorker.R;
        WorkerParameters workerParameters = constraintTrackingWorker.V;
        x65Var.getClass();
        x42 x42VarA = x65.a(context, str, workerParameters);
        constraintTrackingWorker.Z = x42VarA;
        if (x42VarA == null) {
            String str2 = hi0.a;
            eu3 eu3Var2 = constraintTrackingWorker.Y;
            xv1.e(eu3Var2, "future");
            eu3Var2.i(new t42());
            return;
        }
        g65 g65VarE = g65.e(constraintTrackingWorker.R);
        r65 r65VarT = g65VarE.e.t();
        String string = constraintTrackingWorker.S.a.toString();
        xv1.e(string, "id.toString()");
        q65 q65VarI = r65VarT.i(string);
        if (q65VarI == null) {
            eu3 eu3Var3 = constraintTrackingWorker.Y;
            xv1.e(eu3Var3, "future");
            String str3 = hi0.a;
            eu3Var3.i(new t42());
            return;
        }
        r74 r74Var = g65VarE.l;
        xv1.e(r74Var, "workManagerImpl.trackers");
        yb4 yb4Var = new yb4(r74Var);
        a61 a61Var = (a61) g65VarE.f.b;
        xv1.e(a61Var, "workManagerImpl.workTask…r.taskCoroutineDispatcher");
        constraintTrackingWorker.Y.a(new d3(w55.a(yb4Var, q65VarI, a61Var, constraintTrackingWorker), 27), new rv0(4));
        if (!yb4Var.c(q65VarI)) {
            String str4 = hi0.a;
            eu3 eu3Var4 = constraintTrackingWorker.Y;
            xv1.e(eu3Var4, "future");
            eu3Var4.i(new u42());
            return;
        }
        String str5 = hi0.a;
        try {
            x42 x42Var = constraintTrackingWorker.Z;
            xv1.c(x42Var);
            eu3 eu3VarD = x42Var.d();
            xv1.e(eu3VarD, "delegate!!.startWork()");
            eu3VarD.a(new g(constraintTrackingWorker, eu3VarD, 20), constraintTrackingWorker.S.c);
        } catch (Throwable unused) {
            String str6 = hi0.a;
            synchronized (constraintTrackingWorker.W) {
                try {
                    if (constraintTrackingWorker.X) {
                        eu3 eu3Var5 = constraintTrackingWorker.Y;
                        xv1.e(eu3Var5, "future");
                        eu3Var5.i(new u42());
                    } else {
                        eu3 eu3Var6 = constraintTrackingWorker.Y;
                        xv1.e(eu3Var6, "future");
                        eu3Var6.i(new t42());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:199:0x036c  */
    @Override // java.lang.Runnable
    public final void run() {
        List listW0;
        Object objA;
        Object objA2;
        Object objA3;
        String host;
        String str;
        int i = 4;
        int i2 = 0;
        Object obj = null;
        switch (this.R) {
            case 0:
                AccountActivity accountActivity = (AccountActivity) this.S;
                int i3 = AccountActivity.x0;
                boolean z = xn4.a;
                v4 v4Var = accountActivity.q0;
                if (v4Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                CoordinatorLayout coordinatorLayout = v4Var.a;
                xv1.e(coordinatorLayout, "getRoot(...)");
                xn4.h(coordinatorLayout, 0.0f, 6);
                if (!c96.c(accountActivity)) {
                    v4 v4Var2 = accountActivity.q0;
                    if (v4Var2 != null) {
                        xn4.d(v4Var2.a);
                        return;
                    } else {
                        xv1.q("binding");
                        throw null;
                    }
                }
                v4 v4Var3 = accountActivity.q0;
                if (v4Var3 == null) {
                    xv1.q("binding");
                    throw null;
                }
                xn4.d(v4Var3.b);
                int i4 = (int) (12 * accountActivity.getResources().getDisplayMetrics().density);
                v4 v4Var4 = accountActivity.q0;
                if (v4Var4 == null) {
                    xv1.q("binding");
                    throw null;
                }
                MaterialToolbar materialToolbar = v4Var4.H;
                materialToolbar.setPadding(materialToolbar.getPaddingLeft(), materialToolbar.getPaddingTop() + i4, materialToolbar.getPaddingRight(), materialToolbar.getPaddingBottom());
                ViewGroup.LayoutParams layoutParams = materialToolbar.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = materialToolbar.getHeight() + i4;
                    materialToolbar.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 1:
                xv1.f((c8) this.S, "$this_runCatching");
                c8.e = true;
                ArrayList arrayList = c8.f;
                synchronized (arrayList) {
                    listW0 = ic0.w0(arrayList);
                    arrayList.clear();
                }
                Handler handler = new Handler(Looper.getMainLooper());
                Iterator it = listW0.iterator();
                while (it.hasNext()) {
                    handler.post((Runnable) it.next());
                }
                return;
            case 2:
                ((s) this.S).invoke();
                return;
            case 3:
                ServerSocket serverSocket = (ServerSocket) this.S;
                while (!serverSocket.isClosed()) {
                    try {
                        objA = serverSocket.accept();
                    } catch (Throwable th) {
                        objA = o56.a(th);
                    }
                    boolean z2 = objA instanceof dm3;
                    Object obj2 = objA;
                    if (z2) {
                        obj2 = null;
                    }
                    Socket socket = (Socket) obj2;
                    if (socket != null) {
                        c8.h.execute(new d3(socket, i));
                    }
                    break;
                }
                return;
            case 4:
                Socket socket2 = (Socket) this.S;
                c8 c8Var = c8.a;
                String str2 = "/";
                try {
                    socket2.setSoTimeout(30000);
                    InputStream inputStream = socket2.getInputStream();
                    xv1.c(inputStream);
                    String strE = c8.e(inputStream);
                    if (strE != null) {
                        ArrayList arrayList2 = new ArrayList();
                        while (true) {
                            String strE2 = c8.e(inputStream);
                            if (strE2 != null && strE2.length() != 0) {
                                arrayList2.add(strE2);
                            }
                        }
                        List listZ = c24.Z(strE, new char[]{' '}, 6);
                        if (listZ.size() >= 3) {
                            String str3 = (String) listZ.get(0);
                            String str4 = (String) listZ.get(1);
                            if (!k24.n(str3, "CONNECT")) {
                                try {
                                    objA3 = new URI(str4);
                                } catch (Throwable th2) {
                                    objA3 = o56.a(th2);
                                }
                                if (!(objA3 instanceof dm3)) {
                                    obj = objA3;
                                }
                                URI uri = (URI) obj;
                                if (uri == null || (host = uri.getHost()) == null) {
                                    c8.f(socket2);
                                } else {
                                    Socket socketA = c8.a(uri.getPort() > 0 ? uri.getPort() : 80, host);
                                    if (socketA == null) {
                                        c8.f(socket2);
                                    } else {
                                        String rawPath = uri.getRawPath();
                                        if (rawPath != null && rawPath.length() != 0) {
                                            str2 = rawPath;
                                        }
                                        String rawQuery = uri.getRawQuery();
                                        if (rawQuery != null) {
                                            str = "?" + rawQuery;
                                            if (str == null) {
                                                str = "";
                                            }
                                        } else {
                                            str = "";
                                        }
                                        StringBuilder sb = new StringBuilder(str3 + " " + (str2 + str) + " HTTP/1.1\r\n");
                                        int size = arrayList2.size();
                                        while (i2 < size) {
                                            Object obj3 = arrayList2.get(i2);
                                            i2++;
                                            String str5 = (String) obj3;
                                            xv1.c(str5);
                                            String lowerCase = c24.p0(c24.j0(str5, ':')).toString().toLowerCase(Locale.ROOT);
                                            xv1.e(lowerCase, "toLowerCase(...)");
                                            if (!lowerCase.equals("proxy-connection") && !lowerCase.equals("connection")) {
                                                sb.append(str5);
                                                sb.append("\r\n");
                                            }
                                        }
                                        sb.append("Connection: close\r\n\r\n");
                                        OutputStream outputStream = socketA.getOutputStream();
                                        String string = sb.toString();
                                        xv1.e(string, "toString(...)");
                                        byte[] bytes = string.getBytes(u80.a);
                                        xv1.e(bytes, "getBytes(...)");
                                        outputStream.write(bytes);
                                        outputStream.flush();
                                        c8.g(socket2, socketA);
                                    }
                                }
                                break;
                            } else {
                                String strQ0 = c24.q0(c24.k0(str4, ':', str4), '[', ']');
                                Integer numK = j24.k(c24.g0(str4, ':'));
                                Socket socketA2 = c8.a(numK != null ? numK.intValue() : 443, strQ0);
                                if (socketA2 == null) {
                                    c8.f(socket2);
                                } else {
                                    OutputStream outputStream2 = socket2.getOutputStream();
                                    byte[] bytes2 = "HTTP/1.1 200 Connection established\r\n\r\n".getBytes(u80.a);
                                    xv1.e(bytes2, "getBytes(...)");
                                    outputStream2.write(bytes2);
                                    outputStream2.flush();
                                    c8.g(socket2, socketA2);
                                }
                            }
                        } else {
                            socket2.close();
                        }
                    } else {
                        socket2.close();
                    }
                    objA2 = pu4.a;
                    break;
                } catch (Throwable th3) {
                    objA2 = o56.a(th3);
                }
                Throwable thA = em3.a(objA2);
                if (thA != null) {
                    thA.getMessage();
                    try {
                        socket2.close();
                        return;
                    } catch (Throwable th4) {
                        o56.a(th4);
                        return;
                    }
                }
                return;
            case 5:
                WebView webView = (WebView) this.S;
                String str6 = f8.y;
                try {
                    webView.stopLoading();
                    webView.destroy();
                    return;
                } catch (Throwable th5) {
                    o56.a(th5);
                    return;
                }
            case 6:
                vh vhVar = (vh) this.S;
                synchronized (vhVar.a) {
                    try {
                        if (vhVar.m) {
                            return;
                        }
                        long j = vhVar.l - 1;
                        vhVar.l = j;
                        if (j > 0) {
                            return;
                        }
                        if (j >= 0) {
                            vhVar.a();
                            return;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException();
                        synchronized (vhVar.a) {
                            vhVar.n = illegalStateException;
                            break;
                        }
                        return;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 7:
                w4 w4Var = (w4) this.S;
                int i5 = AttributionsActivity.q0;
                boolean z3 = xn4.a;
                CoordinatorLayout coordinatorLayout2 = w4Var.R;
                xv1.e(coordinatorLayout2, "getRoot(...)");
                xn4.h(coordinatorLayout2, 0.0f, 6);
                return;
            case 8:
                e00 e00Var = (e00) this.S;
                wz wzVar = (wz) e00Var.g;
                if (wzVar != null) {
                    wzVar.a(null);
                    e00Var.g = null;
                    return;
                }
                return;
            case 9:
                x00 x00Var = (x00) this.S;
                x00Var.l0 = false;
                x00Var.k0 = false;
                x00Var.t("OpenCameraConfigAndClose is done, state: ".concat(t00.C(x00Var.y0)));
                int iB = t00.B(x00Var.y0);
                if (iB == 1 || iB == 4) {
                    n26.f(null, x00Var.d0.isEmpty());
                    x00Var.u();
                    return;
                } else {
                    if (iB != 6) {
                        x00Var.t("OpenCameraConfigAndClose finished while in state: ".concat(t00.C(x00Var.y0)));
                        return;
                    }
                    int i6 = x00Var.b0;
                    if (i6 == 0) {
                        x00Var.J(false);
                        return;
                    } else {
                        x00Var.t("OpenCameraConfigAndClose in error: ".concat(x00.v(i6)));
                        x00Var.Y.b();
                        return;
                    }
                }
            case 10:
                ((CameraDevice) this.S).close();
                return;
            case 11:
                v00 v00Var = (v00) this.S;
                if (v00Var.S) {
                    return;
                }
                n26.f(null, ((w00) v00Var.U).f.y0 == 7 || ((w00) v00Var.U).f.y0 == 6);
                if (((w00) v00Var.U).c()) {
                    ((w00) v00Var.U).f.I(true);
                    return;
                } else {
                    ((w00) v00Var.U).f.J(true);
                    return;
                }
            case 12:
                ((z20) this.S).b.onCameraAccessPrioritiesChanged();
                return;
            case 13:
                r00 r00Var = (r00) this.S;
                if (r00Var.c.y0 == 4) {
                    r00Var.c.J(false);
                    return;
                }
                return;
            case 14:
                m35 m35Var = (m35) this.S;
                if (((x00) m35Var.S).y0 == 9) {
                    ((x00) m35Var.S).B();
                    return;
                }
                return;
            case 15:
                CaptureBlockedActivity captureBlockedActivity = (CaptureBlockedActivity) this.S;
                int i7 = CaptureBlockedActivity.q0;
                boolean z4 = xn4.a;
                View viewFindViewById = captureBlockedActivity.findViewById(R.id.blockedRoot);
                xv1.e(viewFindViewById, "findViewById(...)");
                xn4.h(viewFindViewById, 0.0f, 6);
                if (c96.c(captureBlockedActivity)) {
                    captureBlockedActivity.findViewById(R.id.blockedExit).requestFocus();
                    return;
                }
                return;
            case 16:
                ((k65) ((u40) this.S).b).getClass();
                return;
            case 17:
                y40 y40Var = (y40) this.S;
                synchronized (y40Var.a) {
                    if (y40Var.b.isEmpty()) {
                        return;
                    }
                    try {
                        y40Var.h(y40Var.b);
                        y40Var.b.clear();
                        return;
                    } catch (Throwable th7) {
                        y40Var.b.clear();
                        throw th7;
                    }
                }
            case 18:
                for (e74 e74Var : (LinkedHashSet) this.S) {
                    e74Var.getClass();
                    e74Var.c(e74Var);
                }
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((CarouselLayoutManager) this.S).C0();
                return;
            case 20:
                CategoryActivity categoryActivity = (CategoryActivity) this.S;
                ArrayList arrayList3 = CategoryActivity.Z0;
                ImageView imageView = categoryActivity.E0;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    return;
                } else {
                    xv1.q("scrollIndicator");
                    throw null;
                }
            case 21:
                ((RecyclerView) this.S).i0(0);
                return;
            case 22:
                ((gb0) this.S).s(true);
                return;
            case 23:
                ue0 ue0Var = (ue0) this.S;
                xv1.f(ue0Var, "this$0");
                Runnable runnable = ue0Var.S;
                if (runnable != null) {
                    runnable.run();
                    ue0Var.S = null;
                    return;
                }
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                af0.a((af0) this.S);
                return;
            case 25:
                vf0 vf0Var = (vf0) this.S;
                int i8 = vf0Var.k - 1;
                vf0Var.k = i8;
                if (i8 > 0) {
                    return;
                }
                if (i8 < 0) {
                    throw new IllegalStateException(String.valueOf(vf0Var.k));
                }
                vf0Var.c.a();
                return;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                a();
                return;
            case 27:
                ((gx1) this.S).d(null);
                return;
            case 28:
                CoroutineWorker coroutineWorker = (CoroutineWorker) this.S;
                if (coroutineWorker.W.R instanceof e0) {
                    coroutineWorker.V.d(null);
                    return;
                }
                return;
            default:
                ap0 ap0Var = (ap0) this.S;
                ap0Var.q(ap0Var.b(), 1028, new wo0(10));
                ap0Var.W.d();
                return;
        }
    }
}
