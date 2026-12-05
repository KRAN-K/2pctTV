package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class on4 extends g {
    public final View a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;
    public final ProgressBar e;
    public final View f;
    public tz3 g;

    public on4(View view) {
        super(view);
        this.a = view.findViewById(R.id.tvCell);
        this.b = (ImageView) view.findViewById(R.id.tvEpisodeStill);
        this.c = (TextView) view.findViewById(R.id.tvEpisodeTitle);
        this.d = (TextView) view.findViewById(R.id.tvEpisodeMeta);
        this.e = (ProgressBar) view.findViewById(R.id.tvEpisodeProgress);
        this.f = view.findViewById(R.id.tvEpisodeSeen);
    }
}
