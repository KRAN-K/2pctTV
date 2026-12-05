package defpackage;

import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c04 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ zc S;

    public /* synthetic */ c04(zc zcVar, int i) {
        this.R = i;
        this.S = zcVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.R) {
            case 0:
                v01.s(this.S);
                break;
            default:
                this.S.getSharedPreferences("clipbox_prefs", 0).edit().putBoolean("lang_hint_settled", true).apply();
                break;
        }
    }
}
