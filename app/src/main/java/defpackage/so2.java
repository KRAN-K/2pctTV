package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class so2 extends g {
    public final View a;
    public final View b;
    public final ArrayList c;
    public final ImageView d;
    public final View e;
    public final TextView f;
    public final TextView g;
    public final ArrayList h;
    public final /* synthetic */ to2 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so2(to2 to2Var, View view) {
        super(view);
        this.i = to2Var;
        View viewFindViewById = view.findViewById(R.id.listCollage);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.a = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.listColRight);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.b = viewFindViewById2;
        List listV = jc0.v(Integer.valueOf(R.id.listPoster0), Integer.valueOf(R.id.listPoster1), Integer.valueOf(R.id.listPoster2), Integer.valueOf(R.id.listPoster3));
        ArrayList arrayList = new ArrayList(kc0.B(listV, 10));
        Iterator it = listV.iterator();
        while (it.hasNext()) {
            arrayList.add((ImageView) view.findViewById(((Number) it.next()).intValue()));
        }
        this.c = arrayList;
        View viewFindViewById3 = view.findViewById(R.id.listIcon);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.d = (ImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.listOnHome);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.e = viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.listCount);
        xv1.e(viewFindViewById5, "findViewById(...)");
        this.f = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.listName);
        xv1.e(viewFindViewById6, "findViewById(...)");
        this.g = (TextView) viewFindViewById6;
        this.h = new ArrayList();
        to2 to2Var2 = this.i;
        view.setOnClickListener(new f3(this, to2Var2.c, to2Var2, 8));
        to2 to2Var3 = this.i;
        e26.d(view, new t3(this, view, to2Var3.c, to2Var3, 2));
    }
}
