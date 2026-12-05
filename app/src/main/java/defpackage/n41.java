package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n41 extends u02 implements bf1 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ TmdbApi$TmdbEpisode S;
    public final /* synthetic */ u02 T;
    public final /* synthetic */ bf1 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ df1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public n41(Context context, TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode, bf1 bf1Var, bf1 bf1Var2, boolean z, df1 df1Var) {
        super(0);
        this.R = context;
        this.S = tmdbApi$TmdbEpisode;
        this.T = (u02) bf1Var;
        this.U = bf1Var2;
        this.V = z;
        this.W = df1Var;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        String name = this.S.getName();
        xv1.f(name, "title");
        Context context = this.R;
        final fv fvVar = new fv(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dialog_episode_options, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.epOptTitle)).setText(name);
        View viewFindViewById = viewInflate.findViewById(R.id.epOptInfo);
        xv1.e(viewFindViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        linearLayout.setVisibility(0);
        linearLayout.setOnClickListener(new v5(fvVar, this.T, 7));
        View viewFindViewById2 = viewInflate.findViewById(R.id.epOptShare);
        xv1.e(viewFindViewById2, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewFindViewById2;
        bf1 bf1Var = this.U;
        if (bf1Var == null) {
            linearLayout2.setVisibility(8);
        } else {
            linearLayout2.setVisibility(0);
            linearLayout2.setOnClickListener(new v5(fvVar, bf1Var, 7));
        }
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.epOptWatched);
        final df1 df1Var = this.W;
        if (df1Var == null) {
            linearLayout3.setVisibility(8);
        } else {
            linearLayout3.setVisibility(0);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.epOptWatchedIcon);
            final boolean z = this.V;
            imageView.setImageResource(z ? R.drawable.ic_visibility_off : R.drawable.ic_visibility);
            ((TextView) viewInflate.findViewById(R.id.epOptWatchedLabel)).setText(z ? R.string.episode_mark_unwatched : R.string.episode_mark_watched);
            linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: j41
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    fv fvVar2 = fvVar;
                    xv1.f(fvVar2, "$dialog");
                    fvVar2.dismiss();
                    df1Var.invoke(Boolean.valueOf(!z));
                }
            });
        }
        ((LinearLayout) viewInflate.findViewById(R.id.epOptMyList)).setVisibility(8);
        if (c96.c(context)) {
            viewInflate.setPadding(viewInflate.getPaddingLeft(), viewInflate.getPaddingTop(), viewInflate.getPaddingRight(), viewInflate.getPaddingBottom() + ((int) (context.getResources().getDisplayMetrics().heightPixels * 0.05f)));
        }
        fvVar.setContentView(viewInflate);
        BottomSheetBehavior bottomSheetBehaviorH = fvVar.h();
        bottomSheetBehaviorH.H(true);
        bottomSheetBehaviorH.A0 = true;
        bottomSheetBehaviorH.K(3);
        fvVar.setOnKeyListener(new k41(0, SystemClock.uptimeMillis()));
        fvVar.show();
        return pu4.a;
    }
}
