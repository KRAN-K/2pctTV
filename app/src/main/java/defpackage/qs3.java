package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qs3 extends g {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;

    public qs3(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.serverIndex);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.serverName);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.b = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.serverMeta);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.c = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.serverState);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.d = (ImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.serverBadge);
        xv1.e(viewFindViewById5, "findViewById(...)");
        this.e = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.serverHdrBadge);
        xv1.e(viewFindViewById6, "findViewById(...)");
        this.f = (TextView) viewFindViewById6;
    }
}
