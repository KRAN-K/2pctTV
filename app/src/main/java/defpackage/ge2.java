package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.mediarouter.app.OverlayListView;
import androidx.mediarouter.app.a;
import androidx.mediarouter.app.c;
import androidx.mediarouter.app.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ge2 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean R;
    public final /* synthetic */ d S;

    public ge2(d dVar, boolean z) {
        this.S = dVar;
        this.R = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iM;
        HashMap map;
        HashMap map2;
        Bitmap bitmap;
        d dVar = this.S;
        dVar.k0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (dVar.W0) {
            dVar.X0 = true;
            return;
        }
        tf2 tf2Var = dVar.Z;
        int i = dVar.r0.getLayoutParams().height;
        d.p(-1, dVar.r0);
        dVar.v(dVar.j());
        View decorView = dVar.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(dVar.getWindow().getAttributes().width, 1073741824), 0);
        d.p(i, dVar.r0);
        if (!(dVar.l0.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) dVar.l0.getDrawable()).getBitmap()) == null) {
            iM = 0;
        } else {
            iM = dVar.m(bitmap.getWidth(), bitmap.getHeight());
            dVar.l0.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int iN = dVar.n(dVar.j());
        int size = dVar.x0.size();
        int size2 = dVar.o() ? Collections.unmodifiableList(tf2Var.u).size() * dVar.F0 : 0;
        if (size > 0) {
            size2 += dVar.H0;
        }
        int iMin = Math.min(size2, dVar.G0);
        if (!dVar.V0) {
            iMin = 0;
        }
        int iMax = Math.max(iM, iMin) + iN;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int iHeight = rect.height() - (dVar.j0.getMeasuredHeight() - dVar.k0.getMeasuredHeight());
        if (iM <= 0 || iMax > iHeight) {
            if (dVar.r0.getMeasuredHeight() + dVar.v0.getLayoutParams().height >= dVar.k0.getMeasuredHeight()) {
                dVar.l0.setVisibility(8);
            }
            iMax = iMin + iN;
            iM = 0;
        } else {
            dVar.l0.setVisibility(0);
            d.p(iM, dVar.l0);
        }
        if (!dVar.j() || iMax > iHeight) {
            dVar.s0.setVisibility(8);
        } else {
            dVar.s0.setVisibility(0);
        }
        dVar.v(dVar.s0.getVisibility() == 0);
        int iN2 = dVar.n(dVar.s0.getVisibility() == 0);
        int iMax2 = Math.max(iM, iMin) + iN2;
        if (iMax2 > iHeight) {
            iMin -= iMax2 - iHeight;
        } else {
            iHeight = iMax2;
        }
        dVar.r0.clearAnimation();
        dVar.v0.clearAnimation();
        dVar.k0.clearAnimation();
        boolean z = this.R;
        if (z) {
            dVar.i(iN2, dVar.r0);
            dVar.i(iMin, dVar.v0);
            dVar.i(iHeight, dVar.k0);
        } else {
            d.p(iN2, dVar.r0);
            d.p(iMin, dVar.v0);
            d.p(iHeight, dVar.k0);
        }
        d.p(rect.height(), dVar.i0);
        List listUnmodifiableList = Collections.unmodifiableList(tf2Var.u);
        if (listUnmodifiableList.isEmpty()) {
            dVar.x0.clear();
            dVar.w0.notifyDataSetChanged();
            return;
        }
        if (new HashSet(dVar.x0).equals(new HashSet(listUnmodifiableList))) {
            dVar.w0.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = dVar.v0;
            c cVar = dVar.w0;
            map = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i2 = 0; i2 < overlayListView.getChildCount(); i2++) {
                Object item = cVar.getItem(firstVisiblePosition + i2);
                View childAt = overlayListView.getChildAt(i2);
                map.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            map = null;
        }
        if (z) {
            Context context = dVar.a0;
            OverlayListView overlayListView2 = dVar.v0;
            c cVar2 = dVar.w0;
            map2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView2.getChildCount(); i3++) {
                Object item2 = cVar2.getItem(firstVisiblePosition2 + i3);
                View childAt2 = overlayListView2.getChildAt(i3);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(bitmapCreateBitmap));
                map2.put(item2, new BitmapDrawable(context.getResources(), bitmapCreateBitmap));
            }
        } else {
            map2 = null;
        }
        ArrayList arrayList = dVar.x0;
        HashSet hashSet = new HashSet(listUnmodifiableList);
        hashSet.removeAll(arrayList);
        dVar.y0 = hashSet;
        HashSet hashSet2 = new HashSet(dVar.x0);
        hashSet2.removeAll(listUnmodifiableList);
        dVar.z0 = hashSet2;
        dVar.x0.addAll(0, dVar.y0);
        dVar.x0.removeAll(dVar.z0);
        dVar.w0.notifyDataSetChanged();
        if (z && dVar.V0) {
            if (dVar.z0.size() + dVar.y0.size() > 0) {
                dVar.v0.setEnabled(false);
                dVar.v0.requestLayout();
                dVar.W0 = true;
                dVar.v0.getViewTreeObserver().addOnGlobalLayoutListener(new a(dVar, map, map2));
                return;
            }
        }
        dVar.y0 = null;
        dVar.z0 = null;
    }
}
