package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvSettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class js4 extends g {
    public final View a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final /* synthetic */ TvSettingsActivity f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js4(TvSettingsActivity tvSettingsActivity, View view) {
        super(view);
        this.f = tvSettingsActivity;
        View viewFindViewById = view.findViewById(R.id.tvCell);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.a = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.tvSettingIcon);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.b = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.tvSettingTitle);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.c = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.tvSettingSummary);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.d = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.tvSettingValue);
        xv1.e(viewFindViewById5, "findViewById(...)");
        this.e = (TextView) viewFindViewById5;
    }

    public static final void a(js4 js4Var, TvSettingsActivity tvSettingsActivity, hs4 hs4Var) {
        js4Var.e.setText(tvSettingsActivity.getString(j93.v(tvSettingsActivity).getBoolean(hs4Var.a, hs4Var.d) ? R.string.tv_value_on : R.string.tv_value_off));
    }

    public final void b(int i, String str, String str2) {
        this.c.setText(str);
        TextView textView = this.d;
        textView.setText(str2);
        textView.setVisibility(c24.J(str2) ? 8 : 0);
        this.b.setImageResource(i);
    }
}
