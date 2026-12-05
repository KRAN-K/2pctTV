package defpackage;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.crypto.tink.subtle.Base64;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wo0 implements b52, xt2, ty0, nf1 {
    public final /* synthetic */ int R;

    @Override // defpackage.xt2
    public r55 E(View view, r55 r55Var) {
        int[] iArr = DrawerLayout.z0;
        DrawerLayout drawerLayout = (DrawerLayout) view;
        p55 p55Var = r55Var.a;
        boolean z = false;
        boolean z2 = p55Var.j().b > 0;
        drawerLayout.t0 = r55Var;
        drawerLayout.u0 = z2;
        if (!z2 && drawerLayout.getBackground() == null) {
            z = true;
        }
        drawerLayout.setWillNotDraw(z);
        drawerLayout.requestLayout();
        return p55Var.c();
    }

    public Constructor a() {
        switch (this.R) {
            case 22:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(u71.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(u71.class).getConstructor(null);
        }
    }

    @Override // defpackage.nf1
    public Object apply(Object obj) {
        return new ap0((yb0) obj);
    }

    @Override // defpackage.b52
    public void invoke(Object obj) {
        v9 v9Var = (v9) obj;
        switch (this.R) {
            case 0:
                v9Var.getClass();
                break;
            case 1:
                v9Var.getClass();
                break;
            case 2:
                v9Var.getClass();
                break;
            case 3:
                v9Var.getClass();
                break;
            case 4:
                v9Var.getClass();
                break;
            case 5:
                v9Var.getClass();
                break;
            case 6:
                v9Var.getClass();
                break;
            case 7:
                v9Var.getClass();
                break;
            case 8:
                v9Var.getClass();
                break;
            case 9:
                v9Var.getClass();
                break;
            case 10:
                v9Var.getClass();
                break;
            case 11:
                v9Var.getClass();
                break;
            case 12:
                v9Var.getClass();
                break;
            case 13:
                v9Var.getClass();
                break;
            case 14:
                v9Var.getClass();
                break;
            case 15:
                v9Var.getClass();
                break;
            case 16:
                v9Var.getClass();
                break;
            case 17:
                v9Var.getClass();
                break;
            case 18:
                v9Var.getClass();
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                v9Var.getClass();
                break;
            case 20:
                v9Var.getClass();
                break;
            default:
                v9Var.getClass();
                break;
        }
    }

    @Override // defpackage.ty0
    public void release() {
    }
}
