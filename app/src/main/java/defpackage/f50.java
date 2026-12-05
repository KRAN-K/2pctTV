package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class f50 implements fc {
    public final CastDevice b;
    public final bk6 c;
    public final Bundle d;
    public final String e = UUID.randomUUID().toString();

    public /* synthetic */ f50(l65 l65Var) {
        this.b = (CastDevice) l65Var.S;
        this.c = (bk6) l65Var.T;
        this.d = (Bundle) l65Var.U;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0064 A[RETURN] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f50)) {
            return false;
        }
        f50 f50Var = (f50) obj;
        if (ga5.a(this.b, f50Var.b)) {
            Bundle bundle = f50Var.d;
            Bundle bundle2 = this.d;
            if (bundle2 == null || bundle == null) {
                if (bundle2 == bundle) {
                    if (ga5.a(this.e, f50Var.e)) {
                        return true;
                    }
                }
            } else if (bundle2.size() == bundle.size()) {
                Set<String> setKeySet = bundle2.keySet();
                if (setKeySet.containsAll(bundle.keySet())) {
                    for (String str : setKeySet) {
                        if (!ga5.a(bundle2.get(str), bundle.get(str))) {
                        }
                    }
                    if (ga5.a(this.e, f50Var.e)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.d, 0, this.e});
    }
}
