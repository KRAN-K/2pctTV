package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import org.clipbox.player.ui.VpnNodesView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class u4 {
    public final CoordinatorLayout a;
    public final MaterialToolbar b;
    public final TextView c;
    public final View d;
    public final View e;
    public final View f;
    public final View g;
    public final View h;

    public u4(CoordinatorLayout coordinatorLayout, MaterialToolbar materialToolbar, MaterialButton materialButton, TextView textView, TextView textView2, TextView textView3, VpnNodesView vpnNodesView, TextView textView4) {
        this.a = coordinatorLayout;
        this.b = materialToolbar;
        this.d = materialButton;
        this.c = textView;
        this.e = textView2;
        this.f = textView3;
        this.g = vpnNodesView;
        this.h = textView4;
    }

    public u4(CoordinatorLayout coordinatorLayout, MaterialToolbar materialToolbar, TextView textView, ScrollView scrollView, TextView textView2, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4) {
        this.a = coordinatorLayout;
        this.b = materialToolbar;
        this.c = textView;
        this.d = scrollView;
        this.e = linearLayout;
        this.f = linearLayout2;
        this.g = linearLayout3;
        this.h = linearLayout4;
    }
}
