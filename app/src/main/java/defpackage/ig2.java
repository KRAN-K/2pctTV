package defpackage;

import android.os.Bundle;
import java.util.HashMap;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ig2 {
    public static final Object b = new Object();
    public static final HashMap c = new HashMap();
    public final ih2 a;

    public ig2(PlayerActivity playerActivity, String str, x13 x13Var, st1 st1Var, hl0 hl0Var, h93 h93Var) {
        Bundle bundle = Bundle.EMPTY;
        synchronized (b) {
            HashMap map = c;
            if (map.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            map.put(str, this);
        }
        this.a = new ih2(this, playerActivity, str, x13Var, st1Var, hl0Var, h93Var);
    }
}
