package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.io.IOException;
import java.util.ArrayList;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ve2 extends c {
    public final ArrayList a = new ArrayList();
    public final LayoutInflater b;
    public final Drawable c;
    public final Drawable d;
    public final Drawable e;
    public final Drawable f;
    public final /* synthetic */ we2 g;

    public ve2(we2 we2Var) {
        this.g = we2Var;
        Context context = we2Var.Y;
        this.b = LayoutInflater.from(context);
        this.c = kk5.g(context, R.attr.mediaRouteDefaultIconDrawable);
        this.d = kk5.g(context, R.attr.mediaRouteTvIconDrawable);
        this.e = kk5.g(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.f = kk5.g(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        a();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        we2 we2Var = this.g;
        arrayList.add(new se2(we2Var.Y.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = we2Var.a0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new se2((tf2) obj));
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        return ((se2) this.a.get(i)).b;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x005c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        Drawable drawableCreateFromStream;
        int i2;
        Drawable drawable;
        int itemViewType = getItemViewType(i);
        se2 se2Var = (se2) this.a.get(i);
        if (itemViewType == 1) {
            re2 re2Var = (re2) gVar;
            re2Var.getClass();
            re2Var.a.setText(se2Var.a.toString());
            return;
        }
        if (itemViewType != 2) {
            return;
        }
        ue2 ue2Var = (ue2) gVar;
        ue2Var.getClass();
        tf2 tf2Var = (tf2) se2Var.a;
        View view = ue2Var.a;
        view.setVisibility(0);
        ue2Var.c.setVisibility(4);
        view.setOnClickListener(new te2(ue2Var, tf2Var));
        ue2Var.d.setText(tf2Var.d);
        ImageView imageView = ue2Var.b;
        ve2 ve2Var = ue2Var.e;
        Uri uri = tf2Var.f;
        if (uri != null) {
            try {
                drawableCreateFromStream = Drawable.createFromStream(ve2Var.g.Y.getContentResolver().openInputStream(uri), null);
                if (drawableCreateFromStream == null) {
                    i2 = tf2Var.m;
                    if (i2 != 1) {
                        drawable = ve2Var.d;
                    } else if (i2 != 2) {
                        drawable = ve2Var.e;
                    } else if (tf2Var.e()) {
                        drawable = ve2Var.f;
                    } else {
                        drawable = ve2Var.c;
                    }
                    drawableCreateFromStream = drawable;
                }
            } catch (IOException unused) {
                uri.toString();
            }
        } else {
            i2 = tf2Var.m;
            if (i2 != 1) {
                drawable = ve2Var.d;
            } else if (i2 != 2) {
                drawable = ve2Var.e;
            } else if (tf2Var.e()) {
                drawable = ve2Var.f;
            } else {
                drawable = ve2Var.c;
            }
            drawableCreateFromStream = drawable;
        }
        imageView.setImageDrawable(drawableCreateFromStream);
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.b;
        if (i != 1) {
            if (i == 2) {
                return new ue2(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            throw new IllegalStateException();
        }
        View viewInflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        re2 re2Var = new re2(viewInflate);
        re2Var.a = (TextView) viewInflate.findViewById(R.id.mr_picker_header_name);
        return re2Var;
    }
}
