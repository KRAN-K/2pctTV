package defpackage;

import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c21 extends l11 {
    public final /* synthetic */ int a = 0;
    public final WeakReference b;

    public c21(EditText editText) {
        this.b = new WeakReference(editText);
    }

    @Override // defpackage.l11
    public void a() {
        switch (this.a) {
            case 1:
                SwitchCompat switchCompat = (SwitchCompat) this.b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                }
                break;
        }
    }

    @Override // defpackage.l11
    public final void b() {
        switch (this.a) {
            case 0:
                d21.a((EditText) this.b.get(), 1);
                break;
            default:
                SwitchCompat switchCompat = (SwitchCompat) this.b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                }
                break;
        }
    }

    public c21(SwitchCompat switchCompat) {
        this.b = new WeakReference(switchCompat);
    }
}
