package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jl2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public /* synthetic */ jl2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
        this.f = obj6;
    }

    public static boolean c(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static jl2 d(View view) {
        int i = R.id.actionChevron;
        ImageView imageView = (ImageView) bc6.a(R.id.actionChevron, view);
        if (imageView != null) {
            i = R.id.actionIcon;
            ImageView imageView2 = (ImageView) bc6.a(R.id.actionIcon, view);
            if (imageView2 != null) {
                i = R.id.actionInfo;
                ImageView imageView3 = (ImageView) bc6.a(R.id.actionInfo, view);
                if (imageView3 != null) {
                    i = R.id.actionSub;
                    TextView textView = (TextView) bc6.a(R.id.actionSub, view);
                    if (textView != null) {
                        i = R.id.actionTitle;
                        TextView textView2 = (TextView) bc6.a(R.id.actionTitle, view);
                        if (textView2 != null) {
                            return new jl2((LinearLayout) view, imageView, imageView2, imageView3, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ColorStateList f(Context context, int i) {
        int iC = ua4.c(context, R.attr.colorControlHighlight);
        int iB = ua4.b(context, R.attr.colorButtonNormal);
        int[] iArr = ua4.b;
        int[] iArr2 = ua4.d;
        int iF = ed0.f(iC, i);
        return new ColorStateList(new int[][]{iArr, iArr2, ua4.c, ua4.f}, new int[]{iB, iF, ed0.f(iC, i), i});
    }

    public static aj2 h(sz2 sz2Var, st1 st1Var, aj2 aj2Var, nb4 nb4Var) {
        int iC;
        qb4 qb4VarB0 = sz2Var.B0();
        int iB = sz2Var.B();
        Object uidOfPeriod = qb4VarB0.isEmpty() ? null : qb4VarB0.getUidOfPeriod(iB);
        if (sz2Var.m() || qb4VarB0.isEmpty()) {
            iC = -1;
        } else {
            nb4 period = qb4VarB0.getPeriod(iB, nb4Var);
            iC = period.g.c(lw4.Q(sz2Var.P0()) - nb4Var.e, period.d);
        }
        int i = iC;
        for (int i2 = 0; i2 < st1Var.size(); i2++) {
            aj2 aj2Var2 = (aj2) st1Var.get(i2);
            if (o(aj2Var2, uidOfPeriod, sz2Var.m(), sz2Var.o0(), sz2Var.M(), i)) {
                return aj2Var2;
            }
        }
        if (st1Var.isEmpty() && aj2Var != null && o(aj2Var, uidOfPeriod, sz2Var.m(), sz2Var.o0(), sz2Var.M(), i)) {
            return aj2Var;
        }
        return null;
    }

    public static LayerDrawable k(jl3 jl3Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableC = jl3Var.c(context, R.drawable.abc_star_black_48dp);
        Drawable drawableC2 = jl3Var.c(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableC instanceof BitmapDrawable) && drawableC.getIntrinsicWidth() == dimensionPixelSize && drawableC.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableC;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableC.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableC2 instanceof BitmapDrawable) && drawableC2.getIntrinsicWidth() == dimensionPixelSize && drawableC2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableC2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableC2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static jl2 n(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_support, (ViewGroup) null, false);
        int i = R.id.supportError;
        LinearLayout linearLayout = (LinearLayout) bc6.a(R.id.supportError, viewInflate);
        if (linearLayout != null) {
            i = R.id.supportProgress;
            ProgressBar progressBar = (ProgressBar) bc6.a(R.id.supportProgress, viewInflate);
            if (progressBar != null) {
                i = R.id.supportRetry;
                MaterialButton materialButton = (MaterialButton) bc6.a(R.id.supportRetry, viewInflate);
                if (materialButton != null) {
                    i = R.id.supportToolbar;
                    MaterialToolbar materialToolbar = (MaterialToolbar) bc6.a(R.id.supportToolbar, viewInflate);
                    if (materialToolbar != null) {
                        i = R.id.supportWeb;
                        WebView webView = (WebView) bc6.a(R.id.supportWeb, viewInflate);
                        if (webView != null) {
                            return new jl2((CoordinatorLayout) viewInflate, linearLayout, progressBar, materialButton, materialToolbar, webView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    public static boolean o(aj2 aj2Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = aj2Var.a;
        int i4 = aj2Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i4 == i && aj2Var.c == i2) {
            return true;
        }
        return !z && i4 == -1 && aj2Var.e == i3;
    }

    public static void p(Drawable drawable, int i, PorterDuff.Mode mode) {
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = ae.b;
        }
        drawableMutate.setColorFilter(ae.c(i, mode));
    }

    public void a(String str, String str2) {
        HashMap map = (HashMap) this.f;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put(str, str2);
    }

    public void b(ne1 ne1Var, aj2 aj2Var, qb4 qb4Var) {
        if (aj2Var == null) {
            return;
        }
        if (qb4Var.getIndexOfPeriod(aj2Var.a) != -1) {
            ne1Var.D(aj2Var, qb4Var);
            return;
        }
        qb4 qb4Var2 = (qb4) ((ut1) this.c).get(aj2Var);
        if (qb4Var2 != null) {
            ne1Var.D(aj2Var, qb4Var2);
        }
    }

    public vl e() {
        String strP = ((String) this.a) == null ? " transportName" : "";
        if (((f31) this.c) == null) {
            strP = strP.concat(" encodedPayload");
        }
        if (((Long) this.d) == null) {
            strP = t00.p(strP, " eventMillis");
        }
        if (((Long) this.e) == null) {
            strP = t00.p(strP, " uptimeMillis");
        }
        if (((HashMap) this.f) == null) {
            strP = t00.p(strP, " autoMetadata");
        }
        if (strP.isEmpty()) {
            return new vl((String) this.a, (Integer) this.b, (f31) this.c, ((Long) this.d).longValue(), ((Long) this.e).longValue(), (HashMap) this.f);
        }
        throw new IllegalStateException("Missing required properties:".concat(strP));
    }

    public it3 g() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        Size size = (Size) this.d;
        surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
        Surface surface = new Surface(surfaceTexture);
        et3 et3VarD = et3.d((il2) this.c, size);
        et3VarD.b.R = 1;
        it1 it1Var = new it1(surface);
        this.a = it1Var;
        s42 s42VarF = di5.f(it1Var.e);
        t65 t65Var = new t65(11, surface, surfaceTexture, false);
        s42VarF.a(new lg1(s42VarF, t65Var, 0), a66.a());
        et3VarD.b((it1) this.a, e01.d, -1);
        ft3 ft3Var = (ft3) this.f;
        if (ft3Var != null) {
            ft3Var.b();
        }
        ft3 ft3Var2 = new ft3(new tr1(this, 2));
        this.f = ft3Var2;
        et3VarD.f = ft3Var2;
        return et3VarD.c();
    }

    public void i(e74 e74Var) {
        ArrayList arrayListL = l();
        int size = arrayListL.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListL.get(i);
            i++;
            e74 e74Var2 = (e74) obj;
            if (e74Var2 == e74Var) {
                return;
            }
            synchronized (e74Var2.a) {
                try {
                    List list = e74Var2.k;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((zs0) it.next()).b();
                        }
                        e74Var2.k = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            e74Var2.u.d();
        }
    }

    public ArrayList j() {
        ArrayList arrayList;
        synchronized (this.b) {
            arrayList = new ArrayList((LinkedHashSet) this.c);
        }
        return arrayList;
    }

    public ArrayList l() {
        ArrayList arrayList;
        ArrayList arrayList2;
        synchronized (this.b) {
            arrayList = new ArrayList();
            arrayList.addAll(j());
            synchronized (this.b) {
                arrayList2 = new ArrayList((LinkedHashSet) this.e);
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    public ColorStateList m(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return yf3.b(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return yf3.b(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return f(context, ua4.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return f(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return f(context, ua4.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return yf3.b(context, R.color.abc_tint_spinner);
            }
            if (c((int[]) this.b, i)) {
                return ua4.d(context, R.attr.colorControlNormal);
            }
            if (c((int[]) this.e, i)) {
                return yf3.b(context, R.color.abc_tint_default);
            }
            if (c((int[]) this.f, i)) {
                return yf3.b(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return yf3.b(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = ua4.d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = ua4.b;
            iArr2[0] = ua4.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = ua4.e;
            iArr2[1] = ua4.c(context, R.attr.colorControlActivated);
            iArr[2] = ua4.f;
            iArr2[2] = ua4.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = ua4.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = ua4.e;
            iArr2[1] = ua4.c(context, R.attr.colorControlActivated);
            iArr[2] = ua4.f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public void q(qb4 qb4Var) {
        ne1 ne1Var = new ne1(4);
        if (((st1) this.b).isEmpty()) {
            b(ne1Var, (aj2) this.e, qb4Var);
            if (!b16.a((aj2) this.f, (aj2) this.e)) {
                b(ne1Var, (aj2) this.f, qb4Var);
            }
            if (!b16.a((aj2) this.d, (aj2) this.e) && !b16.a((aj2) this.d, (aj2) this.f)) {
                b(ne1Var, (aj2) this.d, qb4Var);
            }
        } else {
            for (int i = 0; i < ((st1) this.b).size(); i++) {
                b(ne1Var, (aj2) ((st1) this.b).get(i), qb4Var);
            }
            if (!((st1) this.b).contains((aj2) this.d)) {
                b(ne1Var, (aj2) this.d, qb4Var);
            }
        }
        this.c = ne1Var.h();
    }
}
