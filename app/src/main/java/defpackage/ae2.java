package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ae2 extends ArrayAdapter implements AdapterView.OnItemClickListener {
    public final LayoutInflater R;
    public final Drawable S;
    public final Drawable T;
    public final Drawable U;
    public final Drawable V;

    public ae2(Context context, ArrayList arrayList) {
        super(context, 0, arrayList);
        this.R = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.mediaRouteDefaultIconDrawable, R.attr.mediaRouteTvIconDrawable, R.attr.mediaRouteSpeakerIconDrawable, R.attr.mediaRouteSpeakerGroupIconDrawable});
        this.S = l26.h(context, typedArrayObtainStyledAttributes.getResourceId(0, 0));
        this.T = l26.h(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
        this.U = l26.h(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        this.V = l26.h(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0085  */
    /* JADX WARN: Code duplicated, block: B:25:0x008b  */
    /* JADX WARN: Code duplicated, block: B:27:0x008f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0092  */
    /* JADX WARN: Code duplicated, block: B:29:0x0095  */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        Drawable drawableCreateFromStream;
        int i2;
        Drawable drawable;
        if (view == null) {
            view = this.R.inflate(R.layout.mr_chooser_list_item, viewGroup, false);
        }
        tf2 tf2Var = (tf2) getItem(i);
        TextView textView = (TextView) view.findViewById(R.id.mr_chooser_route_name);
        TextView textView2 = (TextView) view.findViewById(R.id.mr_chooser_route_desc);
        textView.setText(tf2Var.d);
        String str = tf2Var.e;
        int i3 = tf2Var.h;
        if ((i3 == 2 || i3 == 1) && !TextUtils.isEmpty(str)) {
            textView.setGravity(80);
            textView2.setVisibility(0);
            textView2.setText(str);
        } else {
            textView.setGravity(16);
            textView2.setVisibility(8);
            textView2.setText("");
        }
        view.setEnabled(tf2Var.g);
        ImageView imageView = (ImageView) view.findViewById(R.id.mr_chooser_route_icon);
        if (imageView != null) {
            Uri uri = tf2Var.f;
            if (uri != null) {
                try {
                    drawableCreateFromStream = Drawable.createFromStream(getContext().getContentResolver().openInputStream(uri), null);
                    if (drawableCreateFromStream == null) {
                        i2 = tf2Var.m;
                        if (i2 != 1) {
                            drawable = this.T;
                        } else if (i2 != 2) {
                            drawable = this.U;
                        } else if (tf2Var.e()) {
                            drawable = this.V;
                        } else {
                            drawable = this.S;
                        }
                        drawableCreateFromStream = drawable;
                    }
                } catch (IOException unused) {
                    uri.toString();
                }
            } else {
                i2 = tf2Var.m;
                if (i2 != 1) {
                    drawable = this.T;
                } else if (i2 != 2) {
                    drawable = this.U;
                } else if (tf2Var.e()) {
                    drawable = this.V;
                } else {
                    drawable = this.S;
                }
                drawableCreateFromStream = drawable;
            }
            imageView.setImageDrawable(drawableCreateFromStream);
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        return ((tf2) getItem(i)).g;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        tf2 tf2Var = (tf2) getItem(i);
        if (tf2Var.g) {
            ImageView imageView = (ImageView) view.findViewById(R.id.mr_chooser_route_icon);
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_chooser_route_progress_bar);
            if (imageView != null && progressBar != null) {
                imageView.setVisibility(8);
                progressBar.setVisibility(0);
            }
            tf2Var.l();
        }
    }
}
