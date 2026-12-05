package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ml4 extends g {
    public final LinearLayout a;

    public ml4(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.tvAboutSocials);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.a = (LinearLayout) viewFindViewById;
    }
}
