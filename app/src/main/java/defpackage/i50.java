package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i50 extends g {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public tz3 d;

    public i50(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.castPhoto);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.a = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.castName);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.b = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.castCharacter);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.c = (TextView) viewFindViewById3;
    }
}
