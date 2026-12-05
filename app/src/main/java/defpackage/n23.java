package defpackage;

import androidx.media3.ui.SubtitleView;
import java.util.ArrayList;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n23 implements qz2 {
    public final /* synthetic */ PlayerActivity R;

    public n23(PlayerActivity playerActivity) {
        this.R = playerActivity;
    }

    @Override // defpackage.qz2
    public final void onCues(il0 il0Var) {
        xv1.f(il0Var, "cueGroup");
        st1 st1Var = il0Var.a;
        PlayerActivity playerActivity = this.R;
        b34 b34Var = playerActivity.K7;
        if (b34Var == null || !b34Var.f()) {
            c5 c5Var = playerActivity.q0;
            if (c5Var == null) {
                xv1.q("binding");
                throw null;
            }
            SubtitleView subtitleView = c5Var.b0.getSubtitleView();
            if (subtitleView == null) {
                return;
            }
            xv1.e(st1Var, "cues");
            if (st1Var.isEmpty()) {
                return;
            }
            int size = st1Var.size();
            int i = 0;
            while (i < size) {
                Object obj = st1Var.get(i);
                i++;
                fl0 fl0Var = (fl0) obj;
                if (fl0Var.e != -3.4028235E38f || fl0Var.h != -3.4028235E38f) {
                    xv1.e(st1Var, "cues");
                    ArrayList arrayList = new ArrayList(kc0.B(st1Var, 10));
                    int size2 = st1Var.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = st1Var.get(i2);
                        i2++;
                        el0 el0VarA = ((fl0) obj2).a();
                        el0VarA.e = -3.4028235E38f;
                        el0VarA.f = 0;
                        el0VarA.g = Integer.MIN_VALUE;
                        el0VarA.h = -3.4028235E38f;
                        el0VarA.i = Integer.MIN_VALUE;
                        arrayList.add(el0VarA.a());
                    }
                    subtitleView.setCues(arrayList);
                    return;
                }
            }
        }
    }
}
