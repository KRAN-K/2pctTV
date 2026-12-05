package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvPluginsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mq4 extends g {
    public final View a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final /* synthetic */ TvPluginsActivity f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq4(TvPluginsActivity tvPluginsActivity, View view) {
        super(view);
        this.f = tvPluginsActivity;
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

    /* JADX WARN: Type inference failed for: r4v1, types: [bf1, u02] */
    public static final void a(mq4 mq4Var, TvPluginsActivity tvPluginsActivity, kq4 kq4Var) {
        mq4Var.e.setVisibility(0);
        mq4Var.e.setText(tvPluginsActivity.getString(((Boolean) kq4Var.c.invoke()).booleanValue() ? R.string.tv_value_on : R.string.tv_value_off));
    }

    public final void b(int i, String str, String str2) {
        this.c.setText(str);
        TextView textView = this.d;
        textView.setText(str2);
        textView.setVisibility(c24.J(str2) ? 8 : 0);
        this.b.setImageResource(i);
    }
}
