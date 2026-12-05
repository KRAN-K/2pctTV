package defpackage;

import android.text.Editable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class p31 extends ra4 {
    public final /* synthetic */ r31 R;

    public p31(r31 r31Var) {
        this.R = r31Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.R.b().a();
    }

    @Override // defpackage.ra4, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.R.b().b();
    }
}
