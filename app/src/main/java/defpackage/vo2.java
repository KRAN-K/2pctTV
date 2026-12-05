package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vo2 extends g {
    public final View a;
    public final RecyclerView b;
    public final TextView c;
    public final ImageView d;

    public vo2(View view) {
        super(view);
        this.a = view;
        View viewFindViewById = view.findViewById(R.id.rowsRecycler);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.b = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.emptyText);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.c = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.scrollIndicator);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.d = (ImageView) viewFindViewById3;
    }
}
