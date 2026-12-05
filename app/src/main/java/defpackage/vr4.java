package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vr4 extends g {
    public final View a;
    public final ImageView b;
    public final TextView c;
    public final ImageView d;

    public vr4(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.tvCell);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.a = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.tvSuggestIcon);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.b = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.tvSuggestLabel);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.c = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.tvSuggestRemove);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.d = (ImageView) viewFindViewById4;
    }
}
