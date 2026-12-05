package defpackage;

import android.os.Build;
import android.view.View;
import androidx.media3.ui.PlayerControlView;
import androidx.media3.ui.SubtitleView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wv implements View.OnLayoutChangeListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ wv(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.R;
        int i10 = 0;
        Object obj = this.S;
        switch (i9) {
            case 0:
                int i11 = BrowseActivity.p1;
                ((yw) obj).invoke();
                return;
            case 1:
                BrowseActivity browseActivity = (BrowseActivity) obj;
                int i12 = BrowseActivity.p1;
                xv1.f(browseActivity, "this$0");
                int i13 = i4 - i2;
                if (i13 == i8 - i6) {
                    return;
                }
                x4 x4Var = browseActivity.q0;
                if (x4Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                mv1 mv1VarH = q46.h(0, x4Var.g.getChildCount());
                ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
                Iterator it = mv1VarH.iterator();
                while (true) {
                    lv1 lv1Var = (lv1) it;
                    if (!lv1Var.hasNext()) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        while (i10 < size) {
                            Object obj2 = arrayList.get(i10);
                            i10++;
                            if (obj2 instanceof RecyclerView) {
                                arrayList2.add(obj2);
                            }
                        }
                        RecyclerView recyclerView = (RecyclerView) ic0.V(arrayList2);
                        if (recyclerView != null) {
                            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), i13);
                            recyclerView.setClipToPadding(true);
                            return;
                        }
                        return;
                    }
                    int iNextInt = lv1Var.nextInt();
                    x4 x4Var2 = browseActivity.q0;
                    if (x4Var2 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    arrayList.add(x4Var2.g.getChildAt(iNextInt));
                }
                break;
            case 2:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) obj;
                if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
                    return;
                }
                view.post(new d3(carouselLayoutManager, 19));
                return;
            case 3:
                PlayerActivity playerActivity = (PlayerActivity) obj;
                mi3 mi3Var = PlayerActivity.b9;
                if (!(i3 - i == i7 - i5 && i4 - i2 == i8 - i6) && Build.VERSION.SDK_INT >= 26 && playerActivity.isInPictureInPictureMode()) {
                    c5 c5Var = playerActivity.q0;
                    if (c5Var == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    SubtitleView subtitleView = c5Var.b0.getSubtitleView();
                    if (subtitleView != null) {
                        j93 j93Var = j93.a;
                        subtitleView.setFixedTextSize(0, playerActivity.k3(j93.l0(playerActivity)));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((PlayerControlView) obj).onLayoutChange(view, i, i2, i3, i4, i5, i6, i7, i8);
                return;
            default:
                ha3 ha3Var = (ha3) obj;
                if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
                    return;
                }
                ha3Var.a();
                a96.a();
                ha3Var.getViewPort();
                return;
        }
    }
}
