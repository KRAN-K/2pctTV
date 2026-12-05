package org.clipbox.player.tv;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.util.LruCache;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.ao4;
import defpackage.ar4;
import defpackage.bq4;
import defpackage.c24;
import defpackage.df6;
import defpackage.eq4;
import defpackage.g62;
import defpackage.go4;
import defpackage.ic0;
import defpackage.ic3;
import defpackage.ic4;
import defpackage.ix2;
import defpackage.j5;
import defpackage.l46;
import defpackage.lb3;
import defpackage.li2;
import defpackage.ob3;
import defpackage.oi1;
import defpackage.pi5;
import defpackage.pl4;
import defpackage.q5;
import defpackage.qw2;
import defpackage.s26;
import defpackage.tb3;
import defpackage.v5;
import defpackage.v66;
import defpackage.w5;
import defpackage.xb3;
import defpackage.xn4;
import defpackage.xv1;
import defpackage.zc;
import defpackage.zq4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvProfileEditActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvProfileEditActivity extends zc {
    public static final /* synthetic */ int F0 = 0;
    public boolean B0;
    public pl4 C0;
    public boolean D0;
    public boolean E0;
    public ImageView q0;
    public EditText r0;
    public TextView s0;
    public boolean u0;
    public Integer w0;
    public String y0;
    public Bitmap z0;
    public int t0 = -1;
    public final ArrayList v0 = new ArrayList();
    public String x0 = (String) ic0.U(tb3.b);
    public final q5 A0 = k(new li2(this, 20), new j5(1));

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new go4(1, this, TvProfileEditActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 4));
        super.attachBaseContext(g62.h(context));
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0126  */
    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        xb3 xb3Var;
        String strG;
        boolean zD;
        Object obj;
        View view;
        Object next;
        super.onCreate(bundle);
        final int i = 1;
        xn4.a = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        }
        setContentView(R.layout.tv_activity_profile_edit);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
        ImageView imageView = (ImageView) findViewById(R.id.tvBackdrop);
        ao4 ao4Var = ao4.a;
        Bitmap bitmapE = ao4.e();
        if (bitmapE != null) {
            imageView.setImageBitmap(bitmapE);
        }
        pl4 pl4Var = new pl4(imageView, 5);
        ao4.a(pl4Var);
        this.C0 = pl4Var;
        final int i2 = 0;
        this.w0 = getIntent().hasExtra("profile_id") ? Integer.valueOf(getIntent().getIntExtra("profile_id", 0)) : null;
        ic3 ic3Var = ic3.a;
        List listE = ic3.e(this);
        Integer num = this.w0;
        if (num != null) {
            int iIntValue = num.intValue();
            Iterator it = listE.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((xb3) next).a != iIntValue);
            xb3Var = (xb3) next;
        } else {
            xb3Var = null;
        }
        if (this.w0 != null && xb3Var == null) {
            finish();
            return;
        }
        View viewFindViewById = findViewById(R.id.tvProfileEditPreview);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tvProfileEditPreviewFrame);
        viewFindViewById2.setClipToOutline(true);
        viewFindViewById2.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        View viewFindViewById3 = findViewById(R.id.tvProfileEditName);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.r0 = (EditText) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tvProfileEditAgeLimitValue);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.s0 = (TextView) viewFindViewById4;
        if (getResources().getConfiguration().getLayoutDirection() == 1) {
            findViewById(R.id.tvProfileEditAgeLimitChevron).setScaleX(-1.0f);
        }
        ((TextView) findViewById(R.id.tvProfileEditTitle)).setText(getString(xb3Var == null ? R.string.profile_new_title : R.string.profile_edit_title));
        if (xb3Var != null) {
            LruCache lruCache = ob3.a;
            if (ob3.c(xb3Var.c)) {
                this.z0 = ob3.a(this, xb3Var);
            }
        }
        if (xb3Var != null) {
            strG = xb3Var.c;
            if (c24.J(strG)) {
                List list = tb3.a;
                strG = tb3.d(xb3Var.a);
            }
            if (strG == null) {
                List list2 = tb3.a;
                strG = tb3.g(listE);
            }
        } else {
            List list3 = tb3.a;
            strG = tb3.g(listE);
        }
        this.x0 = strG;
        EditText editText = this.r0;
        if (editText == null) {
            xv1.q("nameField");
            throw null;
        }
        String str = xb3Var != null ? xb3Var.b : null;
        if (str == null) {
            str = "";
        }
        editText.setText(str);
        int i3 = xb3Var != null ? xb3Var.d : -1;
        this.t0 = i3;
        TextView textView = this.s0;
        if (textView == null) {
            xv1.q("ageLimitValue");
            throw null;
        }
        textView.setText(ix2.i(this, i3));
        z();
        boolean z = xn4.a;
        EditText editText2 = this.r0;
        if (editText2 == null) {
            xv1.q("nameField");
            throw null;
        }
        xn4.f(editText2, 22.0f);
        EditText editText3 = this.r0;
        if (editText3 == null) {
            xv1.q("nameField");
            throw null;
        }
        final int i4 = 2;
        df6.x(editText3, ic4.X, new ar4(this, i4));
        View viewFindViewById5 = findViewById(R.id.tvProfileEditAgeLimit);
        boolean z2 = xb3Var != null && xb3Var.e;
        viewFindViewById5.setVisibility(z2 ? 8 : 0);
        xn4.b(viewFindViewById5, 12.0f, false, 8);
        viewFindViewById5.setOnClickListener(new View.OnClickListener(this) { // from class: yq4
            public final /* synthetic */ TvProfileEditActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i5 = i2;
                TvProfileEditActivity tvProfileEditActivity = this.S;
                switch (i5) {
                    case 0:
                        int i6 = TvProfileEditActivity.F0;
                        List list4 = ix2.a;
                        TvProfileEditActivity tvProfileEditActivity2 = this.S;
                        String string = tvProfileEditActivity2.getString(R.string.parental_age_limit);
                        xv1.e(string, "getString(...)");
                        ArrayList arrayList = new ArrayList(kc0.B(list4, 10));
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            int iIntValue2 = ((Number) it2.next()).intValue();
                            List list5 = ix2.a;
                            arrayList.add(ix2.i(tvProfileEditActivity2, iIntValue2));
                        }
                        int iIndexOf = list4.indexOf(Integer.valueOf(tvProfileEditActivity2.t0));
                        if (iIndexOf < 0) {
                            iIndexOf = 0;
                        }
                        v01.A(tvProfileEditActivity2, string, arrayList, iIndexOf, null, null, null, new z5(tvProfileEditActivity2, list4, 20), 240);
                        break;
                    case 1:
                        int i7 = TvProfileEditActivity.F0;
                        xv1.f(tvProfileEditActivity, "this$0");
                        tvProfileEditActivity.D0 = !tvProfileEditActivity.D0;
                        tvProfileEditActivity.E0 = true;
                        tvProfileEditActivity.z();
                        break;
                    default:
                        int i8 = TvProfileEditActivity.F0;
                        xv1.f(tvProfileEditActivity, "this$0");
                        tvProfileEditActivity.x();
                        break;
                }
            }
        });
        int i5 = xb3Var != null ? xb3Var.f : -1;
        if (i5 == 0) {
            zD = false;
        } else if (i5 != 1) {
            ic3 ic3Var2 = ic3.a;
            zD = ic3.d(this);
        } else {
            zD = true;
        }
        this.D0 = zD;
        View viewFindViewById6 = findViewById(R.id.tvProfileEditLock);
        xv1.c(viewFindViewById6);
        xn4.b(viewFindViewById6, 12.0f, false, 8);
        viewFindViewById6.setOnClickListener(new View.OnClickListener(this) { // from class: yq4
            public final /* synthetic */ TvProfileEditActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i6 = i;
                TvProfileEditActivity tvProfileEditActivity = this.S;
                switch (i6) {
                    case 0:
                        int i7 = TvProfileEditActivity.F0;
                        List list4 = ix2.a;
                        TvProfileEditActivity tvProfileEditActivity2 = this.S;
                        String string = tvProfileEditActivity2.getString(R.string.parental_age_limit);
                        xv1.e(string, "getString(...)");
                        ArrayList arrayList = new ArrayList(kc0.B(list4, 10));
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            int iIntValue2 = ((Number) it2.next()).intValue();
                            List list5 = ix2.a;
                            arrayList.add(ix2.i(tvProfileEditActivity2, iIntValue2));
                        }
                        int iIndexOf = list4.indexOf(Integer.valueOf(tvProfileEditActivity2.t0));
                        if (iIndexOf < 0) {
                            iIndexOf = 0;
                        }
                        v01.A(tvProfileEditActivity2, string, arrayList, iIndexOf, null, null, null, new z5(tvProfileEditActivity2, list4, 20), 240);
                        break;
                    case 1:
                        int i8 = TvProfileEditActivity.F0;
                        xv1.f(tvProfileEditActivity, "this$0");
                        tvProfileEditActivity.D0 = !tvProfileEditActivity.D0;
                        tvProfileEditActivity.E0 = true;
                        tvProfileEditActivity.z();
                        break;
                    default:
                        int i9 = TvProfileEditActivity.F0;
                        xv1.f(tvProfileEditActivity, "this$0");
                        tvProfileEditActivity.x();
                        break;
                }
            }
        });
        z();
        TextView textView2 = (TextView) findViewById(R.id.tvProfileEditSave);
        xv1.c(textView2);
        xn4.b(textView2, getResources().getDimension(R.dimen.tv_action_radius) / getResources().getDisplayMetrics().density, false, 8);
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: yq4
            public final /* synthetic */ TvProfileEditActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i6 = i4;
                TvProfileEditActivity tvProfileEditActivity = this.S;
                switch (i6) {
                    case 0:
                        int i7 = TvProfileEditActivity.F0;
                        List list4 = ix2.a;
                        TvProfileEditActivity tvProfileEditActivity2 = this.S;
                        String string = tvProfileEditActivity2.getString(R.string.parental_age_limit);
                        xv1.e(string, "getString(...)");
                        ArrayList arrayList = new ArrayList(kc0.B(list4, 10));
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            int iIntValue2 = ((Number) it2.next()).intValue();
                            List list5 = ix2.a;
                            arrayList.add(ix2.i(tvProfileEditActivity2, iIntValue2));
                        }
                        int iIndexOf = list4.indexOf(Integer.valueOf(tvProfileEditActivity2.t0));
                        if (iIndexOf < 0) {
                            iIndexOf = 0;
                        }
                        v01.A(tvProfileEditActivity2, string, arrayList, iIndexOf, null, null, null, new z5(tvProfileEditActivity2, list4, 20), 240);
                        break;
                    case 1:
                        int i8 = TvProfileEditActivity.F0;
                        xv1.f(tvProfileEditActivity, "this$0");
                        tvProfileEditActivity.D0 = !tvProfileEditActivity.D0;
                        tvProfileEditActivity.E0 = true;
                        tvProfileEditActivity.z();
                        break;
                    default:
                        int i9 = TvProfileEditActivity.F0;
                        xv1.f(tvProfileEditActivity, "this$0");
                        tvProfileEditActivity.x();
                        break;
                }
            }
        });
        TextView textView3 = (TextView) findViewById(R.id.tvProfileEditDelete);
        textView3.setVisibility((xb3Var == null || z2) ? 8 : 0);
        xn4.b(textView3, 12.0f, false, 8);
        textView3.setOnClickListener(new v5(xb3Var, this, 29));
        w();
        y();
        if (xb3Var == null) {
            view = this.r0;
            if (view == null) {
                xv1.q("nameField");
                throw null;
            }
        } else {
            ArrayList arrayList = this.v0;
            int size = arrayList.size();
            int i6 = 0;
            do {
                if (i6 >= size) {
                    obj = null;
                    break;
                } else {
                    obj = arrayList.get(i6);
                    i6++;
                }
            } while (!xv1.a(((qw2) obj).R, this.x0));
            qw2 qw2Var = (qw2) obj;
            if ((qw2Var == null || (view = (View) qw2Var.S) == null) && (view = this.r0) == null) {
                xv1.q("nameField");
                throw null;
            }
        }
        view.post(new w5(19, view));
        if (s26.c(this)) {
            oi1.o(this, new ar4(this, i2), true, new ar4(this, i));
        } else {
            this.u0 = s26.b(this);
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        pl4 pl4Var = this.C0;
        if (pl4Var != null) {
            ao4 ao4Var = ao4.a;
            ao4.i(pl4Var);
        }
        this.C0 = null;
        super.onDestroy();
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.u0 && s26.b(this)) {
            s26.a = SystemClock.elapsedRealtime() + 60000;
        }
    }

    public final void w() {
        GridLayout gridLayout = (GridLayout) findViewById(R.id.tvProfileEditAvatars);
        float f = getResources().getDisplayMetrics().density;
        int i = (int) (78 * f);
        int i2 = (int) (14 * f);
        gridLayout.removeAllViews();
        ArrayList arrayList = this.v0;
        arrayList.clear();
        ArrayList arrayListI0 = ic0.i0(tb3.b, v66.p("photo"));
        int size = arrayListI0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayListI0.get(i3);
            i3++;
            String str = (String) obj;
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setFocusable(true);
            frameLayout.setClickable(true);
            frameLayout.setClipToOutline(true);
            frameLayout.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            frameLayout.setBackgroundResource(R.drawable.tv_profile_card_bg);
            if (xv1.a(str, "photo")) {
                Bitmap bitmap = this.z0;
                frameLayout.setContentDescription(getString(R.string.profile_photo));
                if (bitmap != null) {
                    ImageView imageView = new ImageView(this);
                    imageView.setImageBitmap(bitmap);
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                } else {
                    LinearLayout linearLayout = new LinearLayout(this);
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    ImageView imageView2 = new ImageView(this);
                    imageView2.setImageResource(R.drawable.ic_add_photo);
                    imageView2.setImageTintList(ColorStateList.valueOf(getColor(R.color.tv_text_secondary)));
                    int i4 = (int) (26 * f);
                    linearLayout.addView(imageView2, new LinearLayout.LayoutParams(i4, i4));
                    TextView textView = new TextView(this);
                    textView.setText(R.string.profile_photo);
                    textView.setTextSize(11.0f);
                    textView.setGravity(17);
                    textView.setMaxLines(2);
                    textView.setTextColor(getColor(R.color.tv_text_secondary));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.topMargin = (int) (3 * f);
                    linearLayout.addView(textView, layoutParams);
                    frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
                }
            } else {
                ImageView imageView3 = new ImageView(this);
                imageView3.setImageResource(tb3.c(0, str));
                imageView3.setScaleType(ImageView.ScaleType.FIT_XY);
                frameLayout.addView(imageView3, new FrameLayout.LayoutParams(-1, -1));
            }
            View view = new View(this);
            view.setBackgroundResource(R.drawable.tv_profile_avatar_selected);
            view.setTag("sel");
            view.setVisibility(8);
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            ImageView imageView4 = new ImageView(this);
            imageView4.setImageResource(R.drawable.profile_avatar_check);
            imageView4.setTag("tick");
            imageView4.setVisibility(8);
            imageView4.setImageTintList(null);
            float f2 = 22;
            float f3 = f;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (frameLayout.getResources().getDisplayMetrics().density * f2), (int) (f2 * frameLayout.getResources().getDisplayMetrics().density), 8388661);
            int i5 = (int) (5 * frameLayout.getResources().getDisplayMetrics().density);
            layoutParams2.setMargins(i5, i5, i5, i5);
            frameLayout.addView(imageView4, layoutParams2);
            frameLayout.setOnClickListener(new zq4(str, this, 0));
            frameLayout.setId(View.generateViewId());
            if (arrayList.size() % 4 == 0) {
                if (getResources().getConfiguration().getLayoutDirection() == 1) {
                    frameLayout.setNextFocusRightId(R.id.tvProfileEditName);
                } else {
                    frameLayout.setNextFocusLeftId(R.id.tvProfileEditName);
                }
            }
            GridLayout.LayoutParams layoutParams3 = new GridLayout.LayoutParams();
            layoutParams3.width = i;
            layoutParams3.height = i;
            layoutParams3.setMargins(0, 0, i2, i2);
            gridLayout.addView(frameLayout, layoutParams3);
            xn4.b(frameLayout, 21.0f, true, 8);
            arrayList.add(new qw2(str, frameLayout));
            f = f3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x() {
        Integer num;
        String string;
        if (this.B0) {
            return;
        }
        EditText editText = this.r0;
        if (editText == null) {
            xv1.q("nameField");
            throw null;
        }
        Editable text = editText.getText();
        String string2 = (text == null || (string = text.toString()) == null) ? null : c24.p0(string).toString();
        if (string2 == null) {
            string2 = "";
        }
        String str = string2;
        if (str.length() == 0) {
            df6.m(this, R.string.profile_error_name_required, false);
            EditText editText2 = this.r0;
            if (editText2 != null) {
                editText2.requestFocus();
                return;
            } else {
                xv1.q("nameField");
                throw null;
            }
        }
        int i = this.t0;
        Object[] objArr = i < 0 && this.D0;
        int i2 = 3;
        if ((i >= 0 && ((num = this.w0) == null || num.intValue() != 0)) || objArr != false) {
            List list = ix2.a;
            if (!ix2.f(this)) {
                String string3 = getString(R.string.profile_needs_pin);
                ar4 ar4Var = new ar4(this, i2);
                HashMap map = eq4.a;
                String string4 = getString(R.string.parental_new_pin);
                xv1.e(string4, "getString(...)");
                eq4.a(this, string4, string3, null, new bq4(this, null, ar4Var, 0));
                return;
            }
        }
        this.B0 = true;
        Integer num2 = this.w0;
        int i3 = this.t0;
        Integer numValueOf = (!this.E0 || i3 >= 0) ? null : Integer.valueOf(this.D0 ? 1 : 0);
        ic3 ic3Var = ic3.a;
        boolean zD = ic3.d(this);
        LruCache lruCache = ob3.a;
        boolean zC = ob3.c(this.x0);
        l46.c(pi5.a(this), null, new lb3(num2, this, str, zC ? null : this.x0, i3, numValueOf, zC ? this.y0 : null, zD, null, 1), 3);
    }

    public final void y() {
        Object obj;
        View view;
        boolean z = getResources().getConfiguration().getLayoutDirection() == 1;
        LruCache lruCache = ob3.a;
        String str = ob3.c(this.x0) ? "photo" : this.x0;
        ArrayList arrayList = this.v0;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i);
                i++;
            }
        } while (!xv1.a(((qw2) obj).R, str));
        qw2 qw2Var = (qw2) obj;
        if (qw2Var != null && (view = (View) qw2Var.S) != null) {
            int id = view.getId();
            int[] iArr = {R.id.tvProfileEditName, R.id.tvProfileEditAgeLimit, R.id.tvProfileEditSave, R.id.tvProfileEditDelete};
            for (int i2 = 0; i2 < 4; i2++) {
                View viewFindViewById = findViewById(iArr[i2]);
                if (viewFindViewById != null) {
                    if (z) {
                        viewFindViewById.setNextFocusLeftId(id);
                    } else {
                        viewFindViewById.setNextFocusRightId(id);
                    }
                }
            }
        }
        Bitmap bitmap = this.z0;
        LruCache lruCache2 = ob3.a;
        if (!ob3.c(this.x0) || bitmap == null) {
            ImageView imageView = this.q0;
            if (imageView == null) {
                xv1.q("preview");
                throw null;
            }
            List list = tb3.a;
            imageView.setImageResource(tb3.c(0, this.x0));
            ImageView imageView2 = this.q0;
            if (imageView2 == null) {
                xv1.q("preview");
                throw null;
            }
            imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            ImageView imageView3 = this.q0;
            if (imageView3 == null) {
                xv1.q("preview");
                throw null;
            }
            imageView3.setImageBitmap(bitmap);
            ImageView imageView4 = this.q0;
            if (imageView4 == null) {
                xv1.q("preview");
                throw null;
            }
            imageView4.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            float f = 1.0f;
            if (i3 >= size2) {
                break;
            }
            Object obj2 = arrayList.get(i3);
            i3++;
            qw2 qw2Var2 = (qw2) obj2;
            String str2 = (String) qw2Var2.R;
            View view2 = (View) qw2Var2.S;
            boolean zA = xv1.a(str2, str);
            View viewFindViewWithTag = view2.findViewWithTag("sel");
            if (viewFindViewWithTag != null) {
                viewFindViewWithTag.setVisibility(zA ? 0 : 8);
            }
            View viewFindViewWithTag2 = view2.findViewWithTag("tick");
            if (viewFindViewWithTag2 != null) {
                viewFindViewWithTag2.setVisibility(zA ? 0 : 8);
            }
            if (!zA) {
                f = 0.82f;
            }
            view2.setAlpha(f);
        }
        ImageView imageView5 = this.q0;
        if (imageView5 == null) {
            xv1.q("preview");
            throw null;
        }
        imageView5.animate().cancel();
        ImageView imageView6 = this.q0;
        if (imageView6 == null) {
            xv1.q("preview");
            throw null;
        }
        imageView6.setScaleX(0.92f);
        ImageView imageView7 = this.q0;
        if (imageView7 == null) {
            xv1.q("preview");
            throw null;
        }
        imageView7.setScaleY(0.92f);
        ImageView imageView8 = this.q0;
        if (imageView8 == null) {
            xv1.q("preview");
            throw null;
        }
        imageView8.animate().scaleX(1.0f).scaleY(1.0f).setDuration(160L).start();
    }

    public final void z() {
        View viewFindViewById = findViewById(R.id.tvProfileEditLock);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setVisibility(this.t0 < 0 ? 0 : 8);
        ((TextView) findViewById(R.id.tvProfileEditLockValue)).setText(this.D0 ? R.string.tv_value_on : R.string.tv_value_off);
    }
}
