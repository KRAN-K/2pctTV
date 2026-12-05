package defpackage;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k84 {
    public String a;
    public Drawable b;
    public CharSequence c;
    public CharSequence d;
    public int e;
    public View f;
    public TabLayout g;
    public m84 h;

    public final void a(CharSequence charSequence) {
        if (TextUtils.isEmpty(this.d) && !TextUtils.isEmpty(charSequence)) {
            this.h.setContentDescription(charSequence);
        }
        this.c = charSequence;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0024  */
    public final void b() {
        boolean z;
        m84 m84Var = this.h;
        if (m84Var != null) {
            m84Var.f();
            k84 k84Var = m84Var.R;
            if (k84Var == null) {
                z = false;
            } else {
                TabLayout tabLayout = k84Var.g;
                if (tabLayout == null) {
                    throw new IllegalArgumentException("Tab not attached to a TabLayout");
                }
                int selectedTabPosition = tabLayout.getSelectedTabPosition();
                if (selectedTabPosition == -1 || selectedTabPosition != k84Var.e) {
                    z = false;
                } else {
                    z = true;
                }
            }
            m84Var.setSelected(z);
        }
    }
}
