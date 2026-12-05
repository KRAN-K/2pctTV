package org.clipbox.player.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.bf1;
import defpackage.c24;
import defpackage.d90;
import defpackage.fp;
import defpackage.g62;
import defpackage.ic0;
import defpackage.ic3;
import defpackage.ix2;
import defpackage.j5;
import defpackage.kb3;
import defpackage.l46;
import defpackage.lb3;
import defpackage.li2;
import defpackage.n;
import defpackage.ob3;
import defpackage.oi1;
import defpackage.pi5;
import defpackage.q5;
import defpackage.qw2;
import defpackage.s26;
import defpackage.tb3;
import defpackage.v01;
import defpackage.v5;
import defpackage.v66;
import defpackage.xb3;
import defpackage.xv1;
import defpackage.y2;
import defpackage.zc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.ui.ProfileEditActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ProfileEditActivity extends zc {
    public static final /* synthetic */ int G0 = 0;
    public String A0;
    public Bitmap B0;
    public SwitchMaterial D0;
    public boolean E0;
    public boolean F0;
    public ImageView q0;
    public TextInputEditText r0;
    public TextInputLayout s0;
    public TextView t0;
    public boolean v0;
    public Integer x0;
    public boolean z0;
    public int u0 = -1;
    public final ArrayList w0 = new ArrayList();
    public String y0 = (String) ic0.U(tb3.b);
    public final q5 C0 = k(new li2(this, 7), new j5(1));

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, ProfileEditActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 16));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        xv1.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        w();
        y();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x010e  */
    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        xb3 xb3Var;
        String strG;
        boolean zD;
        Object next;
        super.onCreate(bundle);
        setContentView(R.layout.activity_profile_edit);
        final int i = 0;
        this.x0 = getIntent().hasExtra("profile_id") ? Integer.valueOf(getIntent().getIntExtra("profile_id", 0)) : null;
        ic3 ic3Var = ic3.a;
        List listE = ic3.e(this);
        Integer num = this.x0;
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
        if (this.x0 != null && xb3Var == null) {
            finish();
            return;
        }
        final int i2 = 1;
        boolean z = xb3Var != null && xb3Var.e;
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(R.id.toolbar);
        materialToolbar.setTitle(getString(xb3Var == null ? R.string.profile_new_title : R.string.profile_edit_title));
        materialToolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: jb3
            public final /* synthetic */ ProfileEditActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i;
                ProfileEditActivity profileEditActivity = this.S;
                switch (i3) {
                    case 0:
                        int i4 = ProfileEditActivity.G0;
                        xv1.f(profileEditActivity, "this$0");
                        profileEditActivity.finish();
                        return;
                    case 1:
                        int i5 = ProfileEditActivity.G0;
                        List list = ix2.a;
                        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            int iIntValue2 = ((Number) it2.next()).intValue();
                            List list2 = ix2.a;
                            arrayList.add(ix2.i(profileEditActivity, iIntValue2));
                        }
                        String[] strArr = (String[]) arrayList.toArray(new String[0]);
                        c92 c92Var = new c92(profileEditActivity, 0);
                        c92Var.s(R.string.parental_age_limit);
                        String[] strArr2 = strArr;
                        int iIndexOf = list.indexOf(Integer.valueOf(profileEditActivity.u0));
                        c92Var.q(strArr2, iIndexOf >= 0 ? iIndexOf : 0, new j60(profileEditActivity, list, 7));
                        k9 k9VarM = c92Var.o(android.R.string.cancel, null).m();
                        int i6 = gv0.a;
                        gv0.b(k9VarM);
                        return;
                    case 2:
                        int i7 = ProfileEditActivity.G0;
                        xv1.f(profileEditActivity, "this$0");
                        SwitchMaterial switchMaterial = profileEditActivity.D0;
                        if (switchMaterial != null) {
                            switchMaterial.toggle();
                            return;
                        } else {
                            xv1.q("lockSwitch");
                            throw null;
                        }
                    default:
                        int i8 = ProfileEditActivity.G0;
                        xv1.f(profileEditActivity, "this$0");
                        profileEditActivity.x();
                        return;
                }
            }
        });
        View viewFindViewById = findViewById(R.id.profileEditPreview);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.profileEditPreviewFrame);
        viewFindViewById2.setClipToOutline(true);
        viewFindViewById2.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        View viewFindViewById3 = findViewById(R.id.profileEditName);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.r0 = (TextInputEditText) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.profileEditNameLayout);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.s0 = (TextInputLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.profileEditAgeLimitValue);
        xv1.e(viewFindViewById5, "findViewById(...)");
        this.t0 = (TextView) viewFindViewById5;
        if (getResources().getConfiguration().getLayoutDirection() == 1) {
            findViewById(R.id.profileEditAgeLimitChevron).setScaleX(-1.0f);
        }
        if (xb3Var != null) {
            LruCache lruCache = ob3.a;
            if (ob3.c(xb3Var.c)) {
                this.B0 = ob3.a(this, xb3Var);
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
        this.y0 = strG;
        TextInputEditText textInputEditText = this.r0;
        if (textInputEditText == null) {
            xv1.q("nameField");
            throw null;
        }
        String str = xb3Var != null ? xb3Var.b : null;
        if (str == null) {
            str = "";
        }
        textInputEditText.setText(str);
        int i3 = xb3Var != null ? xb3Var.d : -1;
        this.u0 = i3;
        TextView textView = this.t0;
        if (textView == null) {
            xv1.q("ageLimitValue");
            throw null;
        }
        textView.setText(ix2.i(this, i3));
        int i4 = 8;
        if (this.D0 != null) {
            findViewById(R.id.profileEditLock).setVisibility(this.u0 < 0 ? 0 : 8);
        }
        TextInputEditText textInputEditText2 = this.r0;
        if (textInputEditText2 == null) {
            xv1.q("nameField");
            throw null;
        }
        textInputEditText2.setOnEditorActionListener(new y2(this, 4));
        View viewFindViewById6 = findViewById(R.id.profileEditAgeLimit);
        viewFindViewById6.setVisibility(z ? 8 : 0);
        viewFindViewById6.setOnClickListener(new View.OnClickListener(this) { // from class: jb3
            public final /* synthetic */ ProfileEditActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i2;
                ProfileEditActivity profileEditActivity = this.S;
                switch (i5) {
                    case 0:
                        int i6 = ProfileEditActivity.G0;
                        xv1.f(profileEditActivity, "this$0");
                        profileEditActivity.finish();
                        return;
                    case 1:
                        int i7 = ProfileEditActivity.G0;
                        List list4 = ix2.a;
                        ArrayList arrayList = new ArrayList(kc0.B(list4, 10));
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            int iIntValue2 = ((Number) it2.next()).intValue();
                            List list5 = ix2.a;
                            arrayList.add(ix2.i(profileEditActivity, iIntValue2));
                        }
                        String[] strArr = (String[]) arrayList.toArray(new String[0]);
                        c92 c92Var = new c92(profileEditActivity, 0);
                        c92Var.s(R.string.parental_age_limit);
                        String[] strArr2 = strArr;
                        int iIndexOf = list4.indexOf(Integer.valueOf(profileEditActivity.u0));
                        c92Var.q(strArr2, iIndexOf >= 0 ? iIndexOf : 0, new j60(profileEditActivity, list4, 7));
                        k9 k9VarM = c92Var.o(android.R.string.cancel, null).m();
                        int i8 = gv0.a;
                        gv0.b(k9VarM);
                        return;
                    case 2:
                        int i9 = ProfileEditActivity.G0;
                        xv1.f(profileEditActivity, "this$0");
                        SwitchMaterial switchMaterial = profileEditActivity.D0;
                        if (switchMaterial != null) {
                            switchMaterial.toggle();
                            return;
                        } else {
                            xv1.q("lockSwitch");
                            throw null;
                        }
                    default:
                        int i10 = ProfileEditActivity.G0;
                        xv1.f(profileEditActivity, "this$0");
                        profileEditActivity.x();
                        return;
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
        this.E0 = zD;
        View viewFindViewById7 = findViewById(R.id.profileEditLockSwitch);
        xv1.e(viewFindViewById7, "findViewById(...)");
        SwitchMaterial switchMaterial = (SwitchMaterial) viewFindViewById7;
        this.D0 = switchMaterial;
        switchMaterial.setChecked(this.E0);
        SwitchMaterial switchMaterial2 = this.D0;
        if (switchMaterial2 == null) {
            xv1.q("lockSwitch");
            throw null;
        }
        final int i6 = 3;
        switchMaterial2.setOnCheckedChangeListener(new d90(this, i6));
        final int i7 = 2;
        findViewById(R.id.profileEditLock).setOnClickListener(new View.OnClickListener(this) { // from class: jb3
            public final /* synthetic */ ProfileEditActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = i7;
                ProfileEditActivity profileEditActivity = this.S;
                switch (i8) {
                    case 0:
                        int i9 = ProfileEditActivity.G0;
                        xv1.f(profileEditActivity, "this$0");
                        profileEditActivity.finish();
                        return;
                    case 1:
                        int i10 = ProfileEditActivity.G0;
                        List list4 = ix2.a;
                        ArrayList arrayList = new ArrayList(kc0.B(list4, 10));
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            int iIntValue2 = ((Number) it2.next()).intValue();
                            List list5 = ix2.a;
                            arrayList.add(ix2.i(profileEditActivity, iIntValue2));
                        }
                        String[] strArr = (String[]) arrayList.toArray(new String[0]);
                        c92 c92Var = new c92(profileEditActivity, 0);
                        c92Var.s(R.string.parental_age_limit);
                        String[] strArr2 = strArr;
                        int iIndexOf = list4.indexOf(Integer.valueOf(profileEditActivity.u0));
                        c92Var.q(strArr2, iIndexOf >= 0 ? iIndexOf : 0, new j60(profileEditActivity, list4, 7));
                        k9 k9VarM = c92Var.o(android.R.string.cancel, null).m();
                        int i11 = gv0.a;
                        gv0.b(k9VarM);
                        return;
                    case 2:
                        int i12 = ProfileEditActivity.G0;
                        xv1.f(profileEditActivity, "this$0");
                        SwitchMaterial switchMaterial3 = profileEditActivity.D0;
                        if (switchMaterial3 != null) {
                            switchMaterial3.toggle();
                            return;
                        } else {
                            xv1.q("lockSwitch");
                            throw null;
                        }
                    default:
                        int i13 = ProfileEditActivity.G0;
                        xv1.f(profileEditActivity, "this$0");
                        profileEditActivity.x();
                        return;
                }
            }
        });
        findViewById(R.id.profileEditLock).setVisibility(this.u0 < 0 ? 0 : 8);
        findViewById(R.id.profileEditSave).setOnClickListener(new View.OnClickListener(this) { // from class: jb3
            public final /* synthetic */ ProfileEditActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = i6;
                ProfileEditActivity profileEditActivity = this.S;
                switch (i8) {
                    case 0:
                        int i9 = ProfileEditActivity.G0;
                        xv1.f(profileEditActivity, "this$0");
                        profileEditActivity.finish();
                        return;
                    case 1:
                        int i10 = ProfileEditActivity.G0;
                        List list4 = ix2.a;
                        ArrayList arrayList = new ArrayList(kc0.B(list4, 10));
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            int iIntValue2 = ((Number) it2.next()).intValue();
                            List list5 = ix2.a;
                            arrayList.add(ix2.i(profileEditActivity, iIntValue2));
                        }
                        String[] strArr = (String[]) arrayList.toArray(new String[0]);
                        c92 c92Var = new c92(profileEditActivity, 0);
                        c92Var.s(R.string.parental_age_limit);
                        String[] strArr2 = strArr;
                        int iIndexOf = list4.indexOf(Integer.valueOf(profileEditActivity.u0));
                        c92Var.q(strArr2, iIndexOf >= 0 ? iIndexOf : 0, new j60(profileEditActivity, list4, 7));
                        k9 k9VarM = c92Var.o(android.R.string.cancel, null).m();
                        int i11 = gv0.a;
                        gv0.b(k9VarM);
                        return;
                    case 2:
                        int i12 = ProfileEditActivity.G0;
                        xv1.f(profileEditActivity, "this$0");
                        SwitchMaterial switchMaterial3 = profileEditActivity.D0;
                        if (switchMaterial3 != null) {
                            switchMaterial3.toggle();
                            return;
                        } else {
                            xv1.q("lockSwitch");
                            throw null;
                        }
                    default:
                        int i13 = ProfileEditActivity.G0;
                        xv1.f(profileEditActivity, "this$0");
                        profileEditActivity.x();
                        return;
                }
            }
        });
        View viewFindViewById8 = findViewById(R.id.profileEditDelete);
        if (xb3Var != null && !z) {
            i4 = 0;
        }
        viewFindViewById8.setVisibility(i4);
        viewFindViewById8.setOnClickListener(new v5(xb3Var, this, 15));
        w();
        y();
        if (s26.c(this)) {
            v01.n(this, new kb3(this, 0), true, new kb3(this, 1));
        } else {
            this.v0 = s26.b(this);
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.v0 && s26.b(this)) {
            s26.a = SystemClock.elapsedRealtime() + 60000;
        }
    }

    public final void w() {
        float f;
        int i;
        View viewFindViewById = findViewById(R.id.profileEditContent);
        float f2 = getResources().getDisplayMetrics().density;
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        int i2 = -1;
        layoutParams.width = getResources().getConfiguration().screenWidthDp > 600 ? (int) (560 * f2) : -1;
        viewFindViewById.setLayoutParams(layoutParams);
        GridLayout gridLayout = (GridLayout) findViewById(R.id.profileEditAvatars);
        gridLayout.removeAllViews();
        ArrayList arrayList = this.w0;
        arrayList.clear();
        float f3 = getResources().getDisplayMetrics().density;
        int i3 = getResources().getConfiguration().screenWidthDp;
        gridLayout.setColumnCount(i3 >= 520 ? 8 : 4);
        int i4 = (int) (12 * f3);
        boolean z = true;
        int iMin = (int) ((((Math.min(i3, 560) * f3) - (40 * f3)) - ((gridLayout.getColumnCount() - 1) * i4)) / gridLayout.getColumnCount());
        int i5 = (int) (88 * f3);
        if (iMin > i5) {
            iMin = i5;
        }
        int i6 = 0;
        for (String str : ic0.i0(tb3.b, v66.p("photo"))) {
            int i7 = i6 + 1;
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setClickable(z);
            frameLayout.setFocusable(z);
            frameLayout.setClipToOutline(z);
            frameLayout.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            frameLayout.setBackgroundResource(R.drawable.profile_card_bg);
            if (xv1.a(str, "photo")) {
                Bitmap bitmap = this.B0;
                frameLayout.setContentDescription(getString(R.string.profile_photo));
                if (bitmap != null) {
                    ImageView imageView = new ImageView(this);
                    imageView.setImageBitmap(bitmap);
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    frameLayout.addView(imageView, new FrameLayout.LayoutParams(i2, i2));
                    ImageView imageView2 = new ImageView(this);
                    imageView2.setImageResource(R.drawable.ic_add_photo);
                    imageView2.setBackgroundResource(R.drawable.profile_lock_badge);
                    int i8 = (int) (4 * f3);
                    imageView2.setPadding(i8, i8, i8, i8);
                    imageView2.setImageTintList(ColorStateList.valueOf(i2));
                    int i9 = (int) (22 * f3);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i9, i9, 8388691);
                    int i10 = (int) (5 * f3);
                    layoutParams2.setMargins(i10, i10, i10, i10);
                    frameLayout.addView(imageView2, layoutParams2);
                    f = f3;
                    i = -1;
                } else {
                    LinearLayout linearLayout = new LinearLayout(this);
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    ImageView imageView3 = new ImageView(this);
                    imageView3.setImageResource(R.drawable.ic_add_photo);
                    imageView3.setImageTintList(ColorStateList.valueOf(getColor(R.color.text_secondary)));
                    int i11 = (int) (28 * f3);
                    linearLayout.addView(imageView3, new LinearLayout.LayoutParams(i11, i11));
                    TextView textView = new TextView(this);
                    textView.setText(R.string.profile_photo);
                    textView.setTextSize(11.0f);
                    textView.setGravity(17);
                    textView.setMaxLines(2);
                    textView.setTextColor(getColor(R.color.text_secondary));
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                    f = f3;
                    layoutParams3.topMargin = (int) (4 * f);
                    linearLayout.addView(textView, layoutParams3);
                    i = -1;
                    frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
                }
            } else {
                f = f3;
                i = i2;
                ImageView imageView4 = new ImageView(this);
                imageView4.setImageResource(tb3.c(0, str));
                imageView4.setScaleType(ImageView.ScaleType.FIT_XY);
                frameLayout.addView(imageView4, new FrameLayout.LayoutParams(i, i));
            }
            View view = new View(this);
            view.setBackgroundResource(R.drawable.profile_avatar_selected);
            view.setTag("sel");
            view.setVisibility(8);
            frameLayout.addView(view, new FrameLayout.LayoutParams(i, i));
            ImageView imageView5 = new ImageView(this);
            imageView5.setImageResource(R.drawable.profile_avatar_check);
            imageView5.setTag("tick");
            imageView5.setVisibility(8);
            imageView5.setImageTintList(null);
            float f4 = 22;
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams((int) (frameLayout.getResources().getDisplayMetrics().density * f4), (int) (f4 * frameLayout.getResources().getDisplayMetrics().density), 8388661);
            int i12 = (int) (5 * frameLayout.getResources().getDisplayMetrics().density);
            layoutParams4.setMargins(i12, i12, i12, i12);
            frameLayout.addView(imageView5, layoutParams4);
            frameLayout.setOnClickListener(new v5(str, this, 14));
            GridLayout.LayoutParams layoutParams5 = new GridLayout.LayoutParams();
            layoutParams5.width = iMin;
            layoutParams5.height = iMin;
            layoutParams5.setMargins(0, 0, i6 % gridLayout.getColumnCount() == gridLayout.getColumnCount() + (-1) ? 0 : i4, i4);
            gridLayout.addView(frameLayout, layoutParams5);
            arrayList.add(new qw2(str, frameLayout));
            i6 = i7;
            z = true;
            f3 = f;
            i2 = -1;
        }
    }

    public final void x() {
        Integer num;
        String string;
        if (this.z0) {
            return;
        }
        TextInputEditText textInputEditText = this.r0;
        if (textInputEditText == null) {
            xv1.q("nameField");
            throw null;
        }
        Editable text = textInputEditText.getText();
        String string2 = (text == null || (string = text.toString()) == null) ? null : c24.p0(string).toString();
        if (string2 == null) {
            string2 = "";
        }
        String str = string2;
        if (str.length() == 0) {
            TextInputLayout textInputLayout = this.s0;
            if (textInputLayout != null) {
                textInputLayout.setError(getString(R.string.profile_error_name_required));
                return;
            } else {
                xv1.q("nameLayout");
                throw null;
            }
        }
        TextInputLayout textInputLayout2 = this.s0;
        if (textInputLayout2 == null) {
            xv1.q("nameLayout");
            throw null;
        }
        textInputLayout2.setError(null);
        int i = this.u0;
        boolean z = i < 0 && this.E0;
        if ((i >= 0 && ((num = this.x0) == null || num.intValue() != 0)) || z) {
            List list = ix2.a;
            if (!ix2.f(this)) {
                String string3 = getString(R.string.profile_needs_pin);
                kb3 kb3Var = new kb3(this, 2);
                String string4 = getString(R.string.parental_new_pin);
                xv1.e(string4, "getString(...)");
                oi1.y(this, string4, null, null, string3, null, new fp(this, (bf1) null, kb3Var), 12);
                return;
            }
        }
        this.z0 = true;
        Integer num2 = this.x0;
        int i2 = this.u0;
        Integer numValueOf = (!this.F0 || i2 >= 0) ? null : Integer.valueOf(this.E0 ? 1 : 0);
        ic3 ic3Var = ic3.a;
        boolean zD = ic3.d(this);
        LruCache lruCache = ob3.a;
        boolean zC = ob3.c(this.y0);
        l46.c(pi5.a(this), null, new lb3(num2, this, str, zC ? null : this.y0, i2, numValueOf, zC ? this.A0 : null, zD, null, 0), 3);
    }

    public final void y() {
        boolean zA;
        Bitmap bitmap = this.B0;
        LruCache lruCache = ob3.a;
        if (!ob3.c(this.y0) || bitmap == null) {
            ImageView imageView = this.q0;
            if (imageView == null) {
                xv1.q("preview");
                throw null;
            }
            List list = tb3.a;
            imageView.setImageResource(tb3.c(0, this.y0));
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
        ArrayList arrayList = this.w0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            float f = 1.0f;
            if (i >= size) {
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            qw2 qw2Var = (qw2) obj;
            String str = (String) qw2Var.R;
            View view = (View) qw2Var.S;
            if (xv1.a(str, "photo")) {
                LruCache lruCache2 = ob3.a;
                zA = ob3.c(this.y0);
            } else {
                zA = xv1.a(str, this.y0);
            }
            View viewFindViewWithTag = view.findViewWithTag("sel");
            if (viewFindViewWithTag != null) {
                viewFindViewWithTag.setVisibility(zA ? 0 : 8);
            }
            View viewFindViewWithTag2 = view.findViewWithTag("tick");
            if (viewFindViewWithTag2 != null) {
                viewFindViewWithTag2.setVisibility(zA ? 0 : 8);
            }
            if (!zA) {
                f = 0.78f;
            }
            view.setAlpha(f);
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
        if (imageView8 != null) {
            imageView8.animate().scaleX(1.0f).scaleY(1.0f).setDuration(160L).start();
        } else {
            xv1.q("preview");
            throw null;
        }
    }
}
