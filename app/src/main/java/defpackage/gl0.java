package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.Base64;
import android.util.Log;
import android.webkit.CookieManager;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class gl0 implements o34, kx0, qk3, y71, w71, b81, x44, fl3, im2, hb2, mb3, zj0, x52 {
    public final /* synthetic */ int R;

    public /* synthetic */ gl0(int i) {
        this.R = i;
    }

    public static ArrayList p(List list) {
        xv1.f(list, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ed3) obj) != ed3.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((ed3) obj2).R);
        }
        return arrayList2;
    }

    public static byte[] q(List list) {
        xv1.f(list, "protocols");
        hx hxVar = new hx();
        ArrayList arrayListP = p(list);
        int size = arrayListP.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListP.get(i);
            i++;
            String str = (String) obj;
            hxVar.Y(str.length());
            hxVar.e0(str);
        }
        return hxVar.G(hxVar.S);
    }

    public static ByteArrayInputStream s(String str) {
        if (!str.startsWith("data:image")) {
            throw new IllegalArgumentException("Not a valid image data URL.");
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException("Missing comma in data URL.");
        }
        if (str.substring(0, iIndexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
        }
        throw new IllegalArgumentException("Not a base64 image data URL.");
    }

    public static boolean x() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    @Override // defpackage.w71
    public void A(vq3 vq3Var) {
        switch (this.R) {
            case 8:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return new aq1(r74Var.y(wh1.class, InputStream.class));
    }

    @Override // defpackage.x44
    public y44 a(w80 w80Var) {
        return new ue1((Context) w80Var.c, (String) w80Var.d, (ne1) w80Var.e, w80Var.a, w80Var.b);
    }

    @Override // defpackage.hb2
    public MediaCodecInfo b(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // defpackage.o34
    public boolean c(mc1 mc1Var) {
        String str = mc1Var.m;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // defpackage.hb2
    public boolean d(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // defpackage.mb3
    public void f(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        }
    }

    @Override // defpackage.o34
    public q34 g(mc1 mc1Var) {
        String str = mc1Var.m;
        List list = mc1Var.p;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    qi4 qi4Var = new qi4();
                    jx2 jx2Var = new jx2((byte[]) list.get(0));
                    int iA = jx2Var.A();
                    int iA2 = jx2Var.A();
                    Paint paint = new Paint();
                    qi4Var.R = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    qi4Var.S = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    qi4Var.T = new Canvas();
                    qi4Var.U = new vz0(719, 575, 0, 719, 0, 575);
                    qi4Var.V = new uz0(0, new int[]{0, -1, -16777216, -8421505}, qi4.b(), qi4.c());
                    qi4Var.W = new a01(iA, iA2);
                    return qi4Var;
                case "application/pgs":
                    return new r74(19);
                case "application/x-mp4-vtt":
                    return new ze1(10);
                case "text/vtt":
                    return new v06(15);
                case "application/x-quicktime-tx3g":
                    return new xs4(list);
                case "text/x-ssa":
                    return new gz3(list);
                case "application/x-subrip":
                    return new v24();
                case "application/ttml+xml":
                    return new fl4();
            }
        }
        throw new IllegalArgumentException(t00.z("Unsupported MIME type: ", str));
    }

    @Override // defpackage.fd3
    public Object get() {
        return new zk1(Executors.newSingleThreadExecutor());
    }

    @Override // defpackage.hb2
    public boolean i(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // defpackage.hb2
    public int j() {
        return MediaCodecList.getCodecCount();
    }

    @Override // defpackage.b81
    public void k(Object obj) {
        ((List) obj).clear();
    }

    @Override // defpackage.j31
    public boolean l(Object obj, File file, lv2 lv2Var) throws Throwable {
        try {
            qy.b(((kh1) ((dh1) ((al3) obj).get()).R.b).a.d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("GifEncoder", 5);
            return false;
        }
    }

    @Override // defpackage.x52
    public void load() {
        synchronized (ck5.a) {
            Object obj = ck5.b;
            synchronized (obj) {
                if (ck5.c) {
                    return;
                }
                long jA = ck5.a();
                synchronized (obj) {
                    ck5.d = jA;
                    ck5.c = true;
                }
            }
        }
    }

    @Override // defpackage.zj0
    public List loadForRequest(cq1 cq1Var) {
        xv1.f(cq1Var, "url");
        String cookie = CookieManager.getInstance().getCookie(cq1Var.i);
        if (cookie == null) {
            return j21.R;
        }
        List<String> listA0 = c24.a0(cookie, new String[]{";"}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (String str : listA0) {
            Pattern pattern = yj0.j;
            yj0 yj0VarE = t76.e(cq1Var, c24.p0(str).toString());
            if (yj0VarE != null) {
                arrayList.add(yj0VarE);
            }
        }
        return arrayList;
    }

    @Override // defpackage.o34
    public int m(mc1 mc1Var) {
        String str = mc1Var.m;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException(t00.z("Unsupported MIME type: ", str));
    }

    @Override // defpackage.fl3
    public int n(lv2 lv2Var) {
        return 1;
    }

    @Override // defpackage.hb2
    public boolean o() {
        return false;
    }

    @Override // defpackage.w71
    public void r() {
        switch (this.R) {
            case 8:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }

    @Override // defpackage.zj0
    public void saveFromResponse(cq1 cq1Var, List list) {
        xv1.f(cq1Var, "url");
        CookieManager cookieManager = CookieManager.getInstance();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cookieManager.setCookie(cq1Var.i, ((yj0) it.next()).toString());
        }
        try {
            cookieManager.flush();
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    public String t(Method method, int i) {
        return "parameter #" + (i + 1);
    }

    public Signature[] v(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public Object w(Method method, Class cls, Object obj, Object[] objArr) {
        throw new AssertionError();
    }

    public boolean y(Method method) {
        return false;
    }

    @Override // defpackage.w71
    public dj4 z(int i, int i2) {
        switch (this.R) {
            case 8:
                throw new UnsupportedOperationException();
            default:
                return new sv0();
        }
    }

    private final void u() {
    }

    @Override // defpackage.x52
    public void cancelLoad() {
    }

    @Override // defpackage.kx0
    public void e() {
    }

    private final void B(vq3 vq3Var) {
    }

    @Override // defpackage.kx0
    public void h(ju juVar, Bitmap bitmap) {
    }
}
