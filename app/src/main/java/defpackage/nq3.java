package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nq3 extends g {
    public final ImageView a;
    public final TextView b;
    public final ImageView c;

    public nq3(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.sugIcon);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.a = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.sugText);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.b = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.sugRemove);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.c = (ImageView) viewFindViewById3;
    }
}
