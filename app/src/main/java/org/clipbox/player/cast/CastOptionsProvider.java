package org.clipbox.player.cast;

import android.content.Context;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import defpackage.jc0;
import defpackage.rs2;
import defpackage.ss2;
import defpackage.t00;
import defpackage.u12;
import defpackage.v50;
import defpackage.vd5;
import defpackage.w50;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CastOptionsProvider {
    public List<vd5> getAdditionalSessionProviders(Context context) {
        xv1.f(context, "context");
        return null;
    }

    public w50 getCastOptions(Context context) {
        xv1.f(context, "context");
        rs2 rs2Var = new rs2();
        List listV = jc0.v(MediaIntentReceiver.ACTION_REWIND, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK, MediaIntentReceiver.ACTION_FORWARD, MediaIntentReceiver.ACTION_STOP_CASTING);
        int[] iArr = {1, 3};
        int size = listV.size();
        if (2 > size) {
            Locale locale = Locale.ROOT;
            throw new IllegalArgumentException(t00.o("Invalid number of compat actions: 2 > ", size, "."));
        }
        for (int i = 0; i < 2; i++) {
            int i2 = iArr[i];
            if (i2 < 0 || i2 >= size) {
                Locale locale2 = Locale.ROOT;
                StringBuilder sb = new StringBuilder("Index ");
                sb.append(i2);
                sb.append(" in compatActionIndices out of range: [0, ");
                sb.append(size - 1);
                sb.append("]");
                throw new IllegalArgumentException(sb.toString());
            }
        }
        rs2Var.b = new ArrayList(listV);
        rs2Var.c = Arrays.copyOf(iArr, 2);
        rs2Var.a = "org.clipbox.player.ui.PlayerActivity";
        ss2 ss2VarA = rs2Var.a();
        new rs2().a();
        v50 v50Var = new v50("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, ss2VarA, false, true);
        ArrayList arrayList = new ArrayList();
        u12 u12Var = new u12();
        ArrayList arrayList2 = new ArrayList();
        if (w50.j0 != null) {
            return new w50("CC1AD845", arrayList, true, u12Var, true, v50Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, w50.h0, w50.i0);
        }
        throw new NullPointerException("use Optional.orNull() instead of Optional.or(null)");
    }
}
