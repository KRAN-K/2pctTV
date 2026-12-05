package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k41 implements DialogInterface.OnKeyListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ long S;

    public /* synthetic */ k41(int i, long j) {
        this.R = i;
        this.S = j;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        switch (this.R) {
            case 0:
                return (i == 23 || i == 66) && keyEvent.getDownTime() < this.S;
            default:
                return (i == 23 || i == 66) && keyEvent.getDownTime() < this.S;
        }
    }
}
