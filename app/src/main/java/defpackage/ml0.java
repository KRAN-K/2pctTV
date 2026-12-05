package defpackage;

import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ml0 extends s31 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ml0(r31 r31Var, int i) {
        super(r31Var);
        this.e = i;
    }

    @Override // defpackage.s31
    public void q() {
        switch (this.e) {
            case 0:
                r31 r31Var = this.b;
                r31Var.i0 = null;
                CheckableImageButton checkableImageButton = r31Var.a0;
                checkableImageButton.setOnLongClickListener(null);
                gv1.g(checkableImageButton, null);
                break;
        }
    }
}
