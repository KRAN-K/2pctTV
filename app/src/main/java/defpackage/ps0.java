package defpackage;

import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ps0 extends ij4 {
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public final SparseArray J;
    public final SparseBooleanArray K;

    /* JADX WARN: Code duplicated, block: B:51:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff  */
    public ps0(PlayerActivity playerActivity) {
        CaptioningManager captioningManager;
        Point point;
        Point point2;
        int i = lw4.a;
        if ((i >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) playerActivity.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
            this.u = 1088;
            Locale locale = captioningManager.getLocale();
            if (locale != null) {
                this.t = st1.q(i >= 21 ? locale.toLanguageTag() : locale.toString());
            }
        }
        DisplayManager displayManager = (DisplayManager) playerActivity.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            WindowManager windowManager = (WindowManager) playerActivity.getSystemService("window");
            windowManager.getClass();
            display = windowManager.getDefaultDisplay();
        }
        if (display.getDisplayId() == 0 && lw4.O(playerActivity)) {
            String strE = i < 28 ? lw4.E("sys.display-size") : lw4.E("vendor.display-size");
            if (!TextUtils.isEmpty(strE)) {
                try {
                    String[] strArrSplit = strE.trim().split("x", -1);
                    if (strArrSplit.length == 2) {
                        int i2 = Integer.parseInt(strArrSplit[0]);
                        int i3 = Integer.parseInt(strArrSplit[1]);
                        if (i2 > 0 && i3 > 0) {
                            point2 = new Point(i2, i3);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                qi5.d("Util", "Invalid display size: " + strE);
            }
            if ("Sony".equals(lw4.c) && lw4.d.startsWith("BRAVIA") && playerActivity.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                point = new Point(3840, 2160);
            } else {
                point = new Point();
                if (i >= 23) {
                    Display.Mode mode = display.getMode();
                    point.x = mode.getPhysicalWidth();
                    point.y = mode.getPhysicalHeight();
                } else {
                    display.getRealSize(point);
                }
            }
            point2 = point;
        } else {
            point = new Point();
            if (i >= 23) {
                Display.Mode mode2 = display.getMode();
                point.x = mode2.getPhysicalWidth();
                point.y = mode2.getPhysicalHeight();
            } else {
                display.getRealSize(point);
            }
            point2 = point;
        }
        n(point2.x, point2.y, true);
        this.J = new SparseArray();
        this.K = new SparseBooleanArray();
        o();
    }

    @Override // defpackage.ij4
    public final jj4 b() {
        return new qs0(this);
    }

    @Override // defpackage.ij4
    public final ij4 c() {
        super.c();
        return this;
    }

    @Override // defpackage.ij4
    public final ij4 d(int i) {
        super.d(i);
        return this;
    }

    @Override // defpackage.ij4
    public final ij4 h() {
        this.v = -3;
        return this;
    }

    @Override // defpackage.ij4
    public final ij4 i(int i) {
        this.a = Integer.MAX_VALUE;
        this.b = i;
        return this;
    }

    @Override // defpackage.ij4
    public final ij4 j(fj4 fj4Var) {
        super.j(fj4Var);
        return this;
    }

    @Override // defpackage.ij4
    public final ij4 l(String[] strArr) {
        super.l(strArr);
        return this;
    }

    @Override // defpackage.ij4
    public final ij4 m(int i, boolean z) {
        super.m(i, z);
        return this;
    }

    @Override // defpackage.ij4
    public final ij4 n(int i, int i2, boolean z) {
        super.n(i, i2, true);
        return this;
    }

    public final void o() {
        this.C = true;
        this.D = true;
        this.E = true;
        this.F = true;
        this.G = true;
        this.H = true;
        this.I = true;
    }

    public final void p() {
        super.n(Integer.MAX_VALUE, Integer.MAX_VALUE, false);
    }

    public ps0(qs0 qs0Var) {
        f(qs0Var);
        this.C = qs0Var.i0;
        this.D = qs0Var.j0;
        this.E = qs0Var.k0;
        this.F = qs0Var.l0;
        this.G = qs0Var.m0;
        this.H = qs0Var.n0;
        this.I = qs0Var.o0;
        SparseArray sparseArray = qs0Var.p0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.J = sparseArray2;
        this.K = qs0Var.q0.clone();
    }

    public ps0() {
        this.J = new SparseArray();
        this.K = new SparseBooleanArray();
        o();
    }
}
