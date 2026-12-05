package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.mediarouter.app.e;
import androidx.mediarouter.app.f;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cf2 extends c {
    public final ArrayList a = new ArrayList();
    public final LayoutInflater b;
    public final Drawable c;
    public final Drawable d;
    public final Drawable e;
    public final Drawable f;
    public bf2 g;
    public final int h;
    public final AccelerateDecelerateInterpolator i;
    public final /* synthetic */ df2 j;

    public cf2(df2 df2Var) {
        this.j = df2Var;
        Context context = df2Var.e0;
        this.b = LayoutInflater.from(context);
        this.c = kk5.g(context, R.attr.mediaRouteDefaultIconDrawable);
        this.d = kk5.g(context, R.attr.mediaRouteTvIconDrawable);
        this.e = kk5.g(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.f = kk5.g(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.h = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.i = new AccelerateDecelerateInterpolator();
        d();
    }

    public final void a(int i, View view) {
        he2 he2Var = new he2(i, view.getLayoutParams().height, 1, view);
        he2Var.setAnimationListener(new ee2(this, 1));
        he2Var.setDuration(this.h);
        he2Var.setInterpolator(this.i);
        view.startAnimation(he2Var);
    }

    public final Drawable b(tf2 tf2Var) {
        Uri uri = tf2Var.f;
        if (uri != null) {
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(this.j.e0.getContentResolver().openInputStream(uri), null);
                if (drawableCreateFromStream != null) {
                    return drawableCreateFromStream;
                }
            } catch (IOException unused) {
                uri.toString();
            }
        }
        int i = tf2Var.m;
        if (i == 1) {
            return this.d;
        }
        if (i != 2) {
            return tf2Var.e() ? this.f : this.c;
        }
        return this.e;
    }

    public final void c() {
        ef2 ef2Var;
        df2 df2Var = this.j;
        ArrayList arrayList = df2Var.d0;
        arrayList.clear();
        ArrayList arrayList2 = df2Var.b0;
        ArrayList arrayList3 = new ArrayList();
        sf2 sf2Var = df2Var.Z.a;
        sf2Var.getClass();
        vf2.b();
        for (tf2 tf2Var : Collections.unmodifiableList(sf2Var.b)) {
            qd1 qd1VarB = df2Var.Z.b(tf2Var);
            if (qd1VarB != null && (ef2Var = (ef2) qd1VarB.S) != null && ef2Var.d) {
                arrayList3.add(tf2Var);
            }
        }
        HashSet hashSet = new HashSet(arrayList2);
        hashSet.removeAll(arrayList3);
        arrayList.addAll(hashSet);
        notifyDataSetChanged();
    }

    public final void d() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        df2 df2Var = this.j;
        ArrayList arrayList2 = df2Var.c0;
        Context context = df2Var.e0;
        ArrayList arrayList3 = df2Var.b0;
        this.g = new bf2(df2Var.Z, 1);
        ArrayList arrayList4 = df2Var.a0;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new bf2(df2Var.Z, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new bf2((tf2) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                tf2 tf2Var = (tf2) obj2;
                if (!arrayList4.contains(tf2Var)) {
                    if (!z2) {
                        df2Var.Z.getClass();
                        ff2 ff2VarA = tf2.a();
                        String strJ = ff2VarA != null ? ff2VarA.j() : null;
                        if (TextUtils.isEmpty(strJ)) {
                            strJ = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new bf2(strJ, 2));
                        z2 = true;
                    }
                    arrayList.add(new bf2(tf2Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                tf2 tf2Var2 = (tf2) obj3;
                tf2 tf2Var3 = df2Var.Z;
                if (tf2Var3 != tf2Var2) {
                    if (!z) {
                        tf2Var3.getClass();
                        ff2 ff2VarA2 = tf2.a();
                        String strK = ff2VarA2 != null ? ff2VarA2.k() : null;
                        if (TextUtils.isEmpty(strK)) {
                            strK = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new bf2(strK, 2));
                        z = true;
                    }
                    arrayList.add(new bf2(tf2Var2, 4));
                }
            }
        }
        c();
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.a.size() + 1;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        bf2 bf2Var;
        if (i == 0) {
            bf2Var = this.g;
        } else {
            bf2Var = (bf2) this.a.get(i - 1);
        }
        return bf2Var.b;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        qd1 qd1VarB;
        ef2 ef2Var;
        ArrayList arrayList = this.a;
        int i2 = (i == 0 ? this.g : (bf2) arrayList.get(i - 1)).b;
        bf2 bf2Var = i == 0 ? this.g : (bf2) arrayList.get(i - 1);
        df2 df2Var = this.j;
        int i3 = 0;
        if (i2 == 1) {
            df2Var.m0.put(((tf2) bf2Var.a).c, (e) gVar);
            f fVar = (f) gVar;
            View view = fVar.itemView;
            df2 df2Var2 = fVar.g.j;
            if (df2Var2.J0 && Collections.unmodifiableList(df2Var2.Z.u).size() > 1) {
                i3 = fVar.f;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i3;
            view.setLayoutParams(layoutParams);
            tf2 tf2Var = (tf2) bf2Var.a;
            fVar.a(tf2Var);
            fVar.e.setText(tf2Var.d);
            return;
        }
        if (i2 == 2) {
            af2 af2Var = (af2) gVar;
            af2Var.getClass();
            af2Var.a.setText(bf2Var.a.toString());
            return;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                throw new IllegalStateException();
            }
            ze2 ze2Var = (ze2) gVar;
            View view2 = ze2Var.a;
            tf2 tf2Var2 = (tf2) bf2Var.a;
            ze2Var.f = tf2Var2;
            ImageView imageView = ze2Var.b;
            imageView.setVisibility(0);
            ze2Var.c.setVisibility(4);
            cf2 cf2Var = ze2Var.g;
            List listUnmodifiableList = Collections.unmodifiableList(cf2Var.j.Z.u);
            view2.setAlpha((listUnmodifiableList.size() == 1 && listUnmodifiableList.get(0) == tf2Var2) ? ze2Var.e : 1.0f);
            view2.setOnClickListener(new w3(ze2Var, 6));
            imageView.setImageDrawable(cf2Var.b(tf2Var2));
            ze2Var.d.setText(tf2Var2.d);
            return;
        }
        df2Var.m0.put(((tf2) bf2Var.a).c, (e) gVar);
        androidx.mediarouter.app.g gVar2 = (androidx.mediarouter.app.g) gVar;
        float f = gVar2.k;
        w3 w3Var = gVar2.m;
        ImageView imageView2 = gVar2.f;
        View view3 = gVar2.e;
        CheckBox checkBox = gVar2.j;
        tf2 tf2Var3 = (tf2) bf2Var.a;
        cf2 cf2Var2 = gVar2.n;
        df2 df2Var3 = cf2Var2.j;
        if (tf2Var3 == df2Var3.Z && Collections.unmodifiableList(tf2Var3.u).size() > 0) {
            for (tf2 tf2Var4 : Collections.unmodifiableList(tf2Var3.u)) {
                if (!df2Var3.b0.contains(tf2Var4)) {
                    tf2Var3 = tf2Var4;
                    break;
                }
            }
        }
        gVar2.a(tf2Var3);
        imageView2.setImageDrawable(cf2Var2.b(tf2Var3));
        gVar2.h.setText(tf2Var3.d);
        checkBox.setVisibility(0);
        boolean zC = gVar2.c(tf2Var3);
        boolean z = !df2Var3.d0.contains(tf2Var3) && (!gVar2.c(tf2Var3) || Collections.unmodifiableList(df2Var3.Z.u).size() >= 2) && (!gVar2.c(tf2Var3) || ((qd1VarB = df2Var3.Z.b(tf2Var3)) != null && ((ef2Var = (ef2) qd1VarB.S) == null || ef2Var.c)));
        checkBox.setChecked(zC);
        gVar2.g.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z);
        checkBox.setEnabled(z);
        gVar2.b.setEnabled(z || zC);
        gVar2.c.setEnabled(z || zC);
        view3.setOnClickListener(w3Var);
        checkBox.setOnClickListener(w3Var);
        RelativeLayout relativeLayout = gVar2.i;
        if (zC && !gVar2.a.e()) {
            i3 = gVar2.l;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i3;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z || zC) ? 1.0f : f);
        checkBox.setAlpha((z || !zC) ? 1.0f : f);
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.b;
        if (i == 1) {
            return new f(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new af2(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new androidx.mediarouter.app.g(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new ze2(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        throw new IllegalStateException();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewRecycled(g gVar) {
        super.onViewRecycled(gVar);
        this.j.m0.values().remove(gVar);
    }
}
