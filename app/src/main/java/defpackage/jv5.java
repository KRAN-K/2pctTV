package defpackage;

import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraCharacteristics;
import androidx.cardview.widget.CardView;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class jv5 implements pk2, l04, zt, hy, im2, zs2 {
    public static final jv5 S = new jv5(0);
    public static final jv5 T = new jv5(1);
    public static final jv5 U = new jv5(2);
    public static final jv5 V = new jv5(3);
    public static final jv5 W = new jv5(4);
    public static final jv5 X = new jv5(5);
    public static final jv5 Y = new jv5(6);
    public static final jv5 Z = new jv5(7);
    public static final jv5 a0 = new jv5(8);
    public static final jv5 b0 = new jv5(9);
    public static final jv5 c0 = new jv5(10);
    public static final jv5 d0 = new jv5(11);
    public static final jv5 e0 = new jv5(12);
    public static final jv5 f0 = new jv5(13);
    public static final jv5 g0 = new jv5(14);
    public static final jv5 h0 = new jv5(15);
    public final /* synthetic */ int R;

    public /* synthetic */ jv5(int i) {
        this.R = i;
    }

    public static final ul3 c(ul3 ul3Var) {
        if ((ul3Var != null ? ul3Var.X : null) == null) {
            return ul3Var;
        }
        sl3 sl3VarK = ul3Var.k();
        sl3VarK.g = null;
        return sl3VarK.a();
    }

    public static boolean h(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    @Override // defpackage.pk2
    public boolean F(zj2 zj2Var) {
        return false;
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return new qu4(1);
    }

    @Override // defpackage.hy
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.hy
    public Object e(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    public List f(Executor executor) {
        return Collections.singletonList(new rp0(executor));
    }

    public List g() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.zs2
    public Object i() {
        switch (this.R) {
            case 27:
                return new LinkedHashSet();
            case 28:
                return new ConcurrentSkipListMap();
            default:
                return new LinkedHashMap();
        }
    }

    public void j(t65 t65Var, float f) {
        jn3 jn3Var = (jn3) ((Drawable) t65Var.S);
        CardView cardView = (CardView) t65Var.T;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f != jn3Var.e || jn3Var.f != useCompatPadding || jn3Var.g != preventCornerOverlap) {
            jn3Var.e = f;
            jn3Var.f = useCompatPadding;
            jn3Var.g = preventCornerOverlap;
            jn3Var.b(null);
            jn3Var.invalidateSelf();
        }
        if (!cardView.getUseCompatPadding()) {
            t65Var.w(0, 0, 0, 0);
            return;
        }
        jn3 jn3Var2 = (jn3) ((Drawable) t65Var.S);
        float f2 = jn3Var2.e;
        float f3 = jn3Var2.a;
        int iCeil = (int) Math.ceil(kn3.a(f2, f3, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(kn3.b(f2, f3, cardView.getPreventCornerOverlap()));
        t65Var.w(iCeil, iCeil2, iCeil, iCeil2);
    }

    public jv5(k00 k00Var, e20 e20Var, rk1 rk1Var, ds3 ds3Var, zj1 zj1Var) {
        this.R = 24;
        Integer num = (Integer) e20Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num != null) {
            num.intValue();
        }
        new t14(rk1Var);
        hb6.a(new l7(e20Var, 2));
    }

    @Override // defpackage.zt
    public long b(long j) {
        return j;
    }

    @Override // defpackage.pk2
    public void d(zj2 zj2Var, boolean z) {
    }
}
