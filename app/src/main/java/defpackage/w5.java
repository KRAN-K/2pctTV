package defpackage;

import android.R;
import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.tv.TvPremiumActivity;
import org.clipbox.player.tv.TvProfileEditActivity;
import org.clipbox.player.tv.TvProfilesActivity;
import org.clipbox.player.tv.widget.TvNavBar;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w5 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ View S;

    public /* synthetic */ w5(int i, View view) {
        this.R = i;
        this.S = view;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x01b4  */
    @Override // java.lang.Runnable
    public final void run() {
        View view;
        int i = this.R;
        int i2 = 0;
        View view2 = this.S;
        switch (i) {
            case 0:
                xn4.h(view2, 8.0f, 4);
                break;
            case 1:
                xv1.f(view2, "$v");
                view2.requestRectangleOnScreen(new Rect(0, 0, view2.getWidth(), view2.getHeight()), false);
                break;
            case 2:
                xv1.f(view2, "$l");
                view2.setVisibility(8);
                break;
            case 3:
                xv1.f(view2, "$content");
                view2.setAlpha(1.0f);
                break;
            case 4:
                xv1.f(view2, "$v");
                xn4.h(view2, 8.0f, 4);
                int i3 = gv0.a;
                gv0.i(view2);
                break;
            case 5:
                xn4.h(view2, 8.0f, 4);
                int i4 = gv0.a;
                gv0.i(view2);
                List listV = jc0.v(Integer.valueOf(R.id.button2), Integer.valueOf(R.id.button3), Integer.valueOf(R.id.button1));
                ArrayList arrayList = new ArrayList();
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    View viewFindViewById = view2.findViewById(((Number) it.next()).intValue());
                    if (viewFindViewById != null) {
                        arrayList.add(viewFindViewById);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    if (((View) obj).isShown()) {
                        arrayList2.add(obj);
                    }
                }
                if (arrayList2.isEmpty()) {
                    view = (View) ic0.c0(arrayList2);
                    if (view != null) {
                        view.setFocusableInTouchMode(true);
                        view.requestFocus();
                    }
                } else {
                    int size2 = arrayList2.size();
                    while (true) {
                        if (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            if (((View) obj2).isFocused()) {
                            }
                        } else {
                            view = (View) ic0.c0(arrayList2);
                            if (view != null) {
                                view.setFocusableInTouchMode(true);
                                view.requestFocus();
                            }
                        }
                    }
                }
                View viewE = gv0.e(view2);
                if (viewE != null) {
                    viewE.addOnLayoutChangeListener(new fv0());
                    viewE.requestLayout();
                    break;
                }
                break;
            case 6:
                view2.animate().alpha(1.0f).setDuration(140L).start();
                break;
            case 7:
                mi3 mi3Var = PlayerActivity.b9;
                View viewFindViewById2 = view2.findViewById(org.clipbox.player.R.id.serverBody);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setFocusable(false);
                    viewFindViewById2.setFocusableInTouchMode(false);
                }
                break;
            case 8:
                mi3 mi3Var2 = PlayerActivity.b9;
                xv1.f(view2, "$b");
                view2.requestFocus();
                break;
            case 9:
                mi3 mi3Var3 = PlayerActivity.b9;
                xv1.f(view2, "$prev");
                view2.requestFocus();
                break;
            case 10:
                mi3 mi3Var4 = PlayerActivity.b9;
                LinearLayout linearLayout = (LinearLayout) view2.findViewById(org.clipbox.player.R.id.episodeSeasonRow);
                int childCount = linearLayout != null ? linearLayout.getChildCount() : 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    xv1.c(linearLayout);
                    View childAt = linearLayout.getChildAt(i6);
                    childAt.setTag(org.clipbox.player.R.id.tv_focus_applied, null);
                    childAt.setForeground(null);
                    xn4.b(childAt, -1.0f, false, 8);
                }
                View viewFindViewById3 = view2.findViewById(org.clipbox.player.R.id.episodeScroll);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setFocusable(false);
                    viewFindViewById3.setFocusableInTouchMode(false);
                }
                View viewFindViewById4 = view2.findViewById(org.clipbox.player.R.id.episodeSeasonScroll);
                if (viewFindViewById4 != null) {
                    viewFindViewById4.setFocusable(false);
                    viewFindViewById4.setFocusableInTouchMode(false);
                }
                break;
            case 11:
                xv1.f(view2, "$indicator");
                view2.setVisibility(8);
                break;
            case 12:
                int i7 = TvAccountActivity.T0;
                view2.requestFocus();
                break;
            case 13:
                int i8 = TvHomeActivity.V0;
                xv1.f(view2, "$play");
                view2.requestFocus();
                break;
            case 14:
                int i9 = TvNavBar.C0;
                view2.requestFocus();
                break;
            case 15:
                view2.requestFocus();
                break;
            case 16:
                int i10 = TvPremiumActivity.g1;
                xv1.f(view2, "$v");
                view2.requestFocus();
                break;
            case 17:
                int i11 = TvPremiumActivity.g1;
                xv1.f(view2, "$v");
                view2.requestFocus();
                break;
            case 18:
                int i12 = TvPremiumActivity.g1;
                view2.requestFocus();
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                int i13 = TvProfileEditActivity.F0;
                xv1.f(view2, "$v");
                view2.requestFocus();
                break;
            case 20:
                int i14 = TvProfilesActivity.y0;
                xv1.f(view2, "$v");
                view2.requestFocus();
                break;
            case 21:
                view2.setFocusableInTouchMode(true);
                view2.requestFocus();
                break;
            case 22:
                if (view2 != null) {
                    view2.requestFocus();
                }
                break;
            case 23:
                xv1.f(view2, "$target");
                if (view2.isShown() && view2.isFocusable()) {
                    view2.requestFocus();
                    break;
                }
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                xv1.f(view2, "$content");
                xn4.h(view2, 10.0f, 4);
                break;
            case 25:
                view2.requestFocus();
                break;
            default:
                ((InputMethodManager) hj0.b(view2.getContext(), InputMethodManager.class)).showSoftInput(view2, 1);
                break;
        }
    }
}
