package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jq3 extends g {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public final View d;
    public final TextView e;
    public final TextView f;
    public final ProgressBar g;
    public final View h;

    public jq3(View view) {
        super(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.resPoster);
        if (imageView == null) {
            View viewFindViewById = view.findViewById(R.id.gridPoster);
            xv1.e(viewFindViewById, "findViewById(...)");
            imageView = (ImageView) viewFindViewById;
        }
        this.a = imageView;
        TextView textView = (TextView) view.findViewById(R.id.resTitle);
        if (textView == null) {
            View viewFindViewById2 = view.findViewById(R.id.gridTitle);
            xv1.e(viewFindViewById2, "findViewById(...)");
            textView = (TextView) viewFindViewById2;
        }
        this.b = textView;
        this.c = (TextView) view.findViewById(R.id.resMeta);
        this.d = view.findViewById(R.id.gridMetaStrip);
        this.e = (TextView) view.findViewById(R.id.gridRating);
        this.f = (TextView) view.findViewById(R.id.gridYear);
        this.g = (ProgressBar) view.findViewById(R.id.gridProgress);
        this.h = view.findViewById(R.id.gridCheckContainer);
    }
}
