package defpackage;

import android.view.View;
import android.view.ViewParent;
import androidx.leanback.widget.VerticalGridView;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.tv.TvSettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ns4 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvSettingsActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ns4(TvSettingsActivity tvSettingsActivity, int i) {
        super(1);
        this.R = i;
        this.S = tvSettingsActivity;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:51:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:56:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:58:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:78:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x01ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x01f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x01f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x01d1 A[SYNTHETIC] */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        VerticalGridView verticalGridView;
        boolean z;
        int i;
        ArrayList<View> arrayList;
        int size;
        int i2;
        View view;
        int i3;
        boolean z2 = false;
        switch (this.R) {
            case 0:
                View view2 = (View) obj;
                xv1.f(view2, "v");
                boolean z3 = xn4.a;
                TvSettingsActivity tvSettingsActivity = this.S;
                VerticalGridView verticalGridView2 = tvSettingsActivity.q0;
                if (verticalGridView2 == null) {
                    xv1.q("list");
                    throw null;
                }
                if (xn4.o(view2, verticalGridView2)) {
                    View view3 = view2;
                    while (view3.getParent() instanceof View) {
                        ViewParent parent = view3.getParent();
                        VerticalGridView verticalGridView3 = tvSettingsActivity.q0;
                        if (verticalGridView3 == null) {
                            xv1.q("list");
                            throw null;
                        }
                        if (parent != verticalGridView3) {
                            Object parent2 = view3.getParent();
                            xv1.d(parent2, "null cannot be cast to non-null type android.view.View");
                            view3 = (View) parent2;
                        } else {
                            verticalGridView = tvSettingsActivity.q0;
                            if (verticalGridView != null) {
                                xv1.q("list");
                                throw null;
                            }
                            if (verticalGridView.getLayoutDirection() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int[] iArr = new int[2];
                            view2.getLocationOnScreen(iArr);
                            i = iArr[0];
                            arrayList = new ArrayList<>();
                            view3.addFocusables(arrayList, 2);
                            if (arrayList.isEmpty()) {
                                z2 = true;
                            } else {
                                size = arrayList.size();
                                i2 = 0;
                                while (i2 < size) {
                                    View view4 = arrayList.get(i2);
                                    i2++;
                                    view = view4;
                                    if (view == view2) {
                                        int[] iArr2 = new int[2];
                                        view.getLocationOnScreen(iArr2);
                                        i3 = iArr2[0];
                                        if (z) {
                                            if (i3 > i) {
                                            }
                                        } else if (i3 < i) {
                                        }
                                    }
                                }
                                z2 = true;
                            }
                        }
                    }
                    verticalGridView = tvSettingsActivity.q0;
                    if (verticalGridView != null) {
                        xv1.q("list");
                        throw null;
                    }
                    if (verticalGridView.getLayoutDirection() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int[] iArr3 = new int[2];
                    view2.getLocationOnScreen(iArr3);
                    i = iArr3[0];
                    arrayList = new ArrayList<>();
                    view3.addFocusables(arrayList, 2);
                    if (arrayList.isEmpty()) {
                        z2 = true;
                    } else {
                        size = arrayList.size();
                        i2 = 0;
                        while (i2 < size) {
                            View view5 = arrayList.get(i2);
                            i2++;
                            view = view5;
                            if (view == view2) {
                                int[] iArr4 = new int[2];
                                view.getLocationOnScreen(iArr4);
                                i3 = iArr4[0];
                                if (z) {
                                    if (i3 > i) {
                                    }
                                } else if (i3 < i) {
                                }
                            }
                        }
                        z2 = true;
                    }
                }
                return Boolean.valueOf(z2);
            case 1:
                String str = (String) obj;
                xv1.f(str, "selected");
                if (!str.equals("settings")) {
                    ea6.d(this.S, str);
                }
                return pu4.a;
            case 2:
                int iIntValue = ((Number) obj).intValue();
                j93 j93Var = j93.a;
                TvSettingsActivity tvSettingsActivity2 = this.S;
                j93.v(tvSettingsActivity2).edit().putFloat("tv_blur_intensity", q46.c(((Number) ((qw2) tvSettingsActivity2.B0.get(iIntValue)).R).floatValue(), 0.0f, 2.0f)).putInt("layout_generation", j93.v(tvSettingsActivity2).getInt("layout_generation", 0) + 1).apply();
                ao4.a.h();
                tvSettingsActivity2.G();
                return pu4.a;
            case 3:
                int iIntValue2 = ((Number) obj).intValue();
                TvSettingsActivity tvSettingsActivity3 = this.S;
                z2 = iIntValue2 == 1;
                j93 j93Var2 = j93.a;
                if (z2 != j93.q0(tvSettingsActivity3)) {
                    j93.c0(tvSettingsActivity3, z2);
                    TvSettingsActivity.z(tvSettingsActivity3);
                }
                return pu4.a;
            case 4:
                int iIntValue3 = ((Number) obj).intValue();
                j93 j93Var3 = j93.a;
                TvSettingsActivity tvSettingsActivity4 = this.S;
                j93.d0(tvSettingsActivity4, ((Number) ((qw2) tvSettingsActivity4.z0.get(iIntValue3)).R).floatValue());
                tvSettingsActivity4.G();
                return pu4.a;
            case 5:
                int iIntValue4 = ((Number) obj).intValue();
                j93 j93Var4 = j93.a;
                TvSettingsActivity tvSettingsActivity5 = this.S;
                j93.v(tvSettingsActivity5).edit().putInt("preferred_resolution", ((Number) tvSettingsActivity5.w0.get(iIntValue4)).intValue()).apply();
                tvSettingsActivity5.G();
                return pu4.a;
            case 6:
                int iIntValue5 = ((Number) obj).intValue();
                j93 j93Var5 = j93.a;
                TvSettingsActivity tvSettingsActivity6 = this.S;
                j93.v(tvSettingsActivity6).edit().putInt("subtitle_color", iIntValue5).apply();
                Integer num = TvSettingsActivity.H0;
                tvSettingsActivity6.G();
                return pu4.a;
            case 7:
                int iIntValue6 = ((Number) obj).intValue();
                j93 j93Var6 = j93.a;
                TvSettingsActivity tvSettingsActivity7 = this.S;
                j93.v(tvSettingsActivity7).edit().putFloat("subtitle_scale", ((Number) ((qw2) tvSettingsActivity7.x0.get(iIntValue6)).R).floatValue()).apply();
                tvSettingsActivity7.G();
                return pu4.a;
            default:
                int iIntValue7 = ((Number) obj).intValue();
                TvSettingsActivity tvSettingsActivity8 = this.S;
                List list = tvSettingsActivity8.A0;
                float fFloatValue = ((Number) ((qw2) list.get(iIntValue7)).R).floatValue();
                j93 j93Var7 = j93.a;
                if (Math.abs(fFloatValue - j93.s0(tvSettingsActivity8)) >= 0.01f) {
                    j93.e0(tvSettingsActivity8, ((Number) ((qw2) list.get(iIntValue7)).R).floatValue());
                    TvSettingsActivity.z(tvSettingsActivity8);
                }
                return pu4.a;
        }
    }
}
