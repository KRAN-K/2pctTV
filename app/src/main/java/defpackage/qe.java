package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qe implements we, DialogInterface.OnClickListener {
    public k9 R;
    public re S;
    public CharSequence T;
    public final /* synthetic */ xe U;

    public qe(xe xeVar) {
        this.U = xeVar;
    }

    @Override // defpackage.we
    public final boolean a() {
        k9 k9Var = this.R;
        if (k9Var != null) {
            return k9Var.isShowing();
        }
        return false;
    }

    @Override // defpackage.we
    public final int b() {
        return 0;
    }

    @Override // defpackage.we
    public final void d(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.we
    public final void dismiss() {
        k9 k9Var = this.R;
        if (k9Var != null) {
            k9Var.dismiss();
            this.R = null;
        }
    }

    @Override // defpackage.we
    public final CharSequence e() {
        return this.T;
    }

    @Override // defpackage.we
    public final Drawable g() {
        return null;
    }

    @Override // defpackage.we
    public final void h(CharSequence charSequence) {
        this.T = charSequence;
    }

    @Override // defpackage.we
    public final void i(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.we
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.we
    public final void m(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.we
    public final void n(int i, int i2) {
        if (this.S == null) {
            return;
        }
        xe xeVar = this.U;
        j9 j9Var = new j9(xeVar.getPopupContext());
        CharSequence charSequence = this.T;
        if (charSequence != null) {
            j9Var.setTitle(charSequence);
        }
        re reVar = this.S;
        int selectedItemPosition = xeVar.getSelectedItemPosition();
        f9 f9Var = j9Var.a;
        f9Var.r = reVar;
        f9Var.s = this;
        f9Var.x = selectedItemPosition;
        f9Var.w = true;
        k9 k9VarCreate = j9Var.create();
        this.R = k9VarCreate;
        AlertController$RecycleListView alertController$RecycleListView = k9VarCreate.W.f;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.R.show();
    }

    @Override // defpackage.we
    public final int o() {
        return 0;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        xe xeVar = this.U;
        xeVar.setSelection(i);
        if (xeVar.getOnItemClickListener() != null) {
            xeVar.performItemClick(null, i, this.S.getItemId(i));
        }
        dismiss();
    }

    @Override // defpackage.we
    public final void p(ListAdapter listAdapter) {
        this.S = (re) listAdapter;
    }
}
