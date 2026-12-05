package defpackage;

import androidx.appcompat.widget.ActionBarContextView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t implements h15 {
    public boolean a = false;
    public int b;
    public final /* synthetic */ ActionBarContextView c;

    public t(ActionBarContextView actionBarContextView) {
        this.c = actionBarContextView;
    }

    @Override // defpackage.h15
    public final void a() {
        this.a = true;
    }

    @Override // defpackage.h15
    public final void b() {
        super/*android.view.View*/.setVisibility(0);
        this.a = false;
    }

    @Override // defpackage.h15
    public final void c() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = this.c;
        actionBarContextView.W = null;
        super/*android.view.View*/.setVisibility(this.b);
    }
}
