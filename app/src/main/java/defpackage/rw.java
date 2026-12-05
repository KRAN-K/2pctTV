package defpackage;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import androidx.recyclerview.widget.RecyclerView;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rw extends fh3 {
    public final int a;
    public final /* synthetic */ ColorDrawable b;

    public rw(BrowseActivity browseActivity, ColorDrawable colorDrawable) {
        this.b = colorDrawable;
        this.a = (int) (browseActivity.getResources().getDisplayMetrics().density * 200);
    }

    @Override // defpackage.fh3
    public final void b(int i, RecyclerView recyclerView, int i2) {
        this.b.setColor(Color.argb((int) ((159 * q46.c(recyclerView.computeVerticalScrollOffset() / this.a, 0.0f, 1.0f)) + 96), 14, 14, 16));
    }
}
