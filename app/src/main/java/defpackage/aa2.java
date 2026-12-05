package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class aa2<S> extends dv0 {
    public final LinkedHashSet Z0;
    public final LinkedHashSet a1;
    public int b1;
    public my2 c1;
    public kz d1;
    public u92 e1;
    public int f1;
    public CharSequence g1;
    public boolean h1;
    public int i1;
    public int j1;
    public CharSequence k1;
    public int l1;
    public CharSequence m1;
    public int n1;
    public CharSequence o1;
    public int p1;
    public CharSequence q1;
    public TextView r1;
    public CheckableImageButton s1;
    public da2 t1;
    public boolean u1;
    public CharSequence v1;
    public CharSequence w1;

    public aa2() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.Z0 = new LinkedHashSet();
        this.a1 = new LinkedHashSet();
    }

    public static int L(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar calendarB = ew4.b();
        calendarB.set(5, 1);
        Calendar calendarA = ew4.a(calendarB);
        calendarA.get(2);
        calendarA.get(1);
        int maximum = calendarA.getMaximum(7);
        calendarA.getActualMaximum(5);
        calendarA.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean M(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(qj5.d(context, R.attr.materialCalendarStyle, u92.class.getCanonicalName()).data, new int[]{i});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    @Override // defpackage.dv0, defpackage.ed1
    public final void A() {
        this.c1.L0.clear();
        super.A();
    }

    @Override // defpackage.dv0
    public final Dialog J() {
        Context contextF = F();
        F();
        int i = this.b1;
        if (i == 0) {
            K();
            throw null;
        }
        Dialog dialog = new Dialog(contextF, i);
        Context context = dialog.getContext();
        this.h1 = M(context, android.R.attr.windowFullscreen);
        this.t1 = new da2(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, af3.t, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.t1.i(context);
        this.t1.k(ColorStateList.valueOf(color));
        da2 da2Var = this.t1;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = zz4.a;
        da2Var.j(nz4.i(decorView));
        return dialog;
    }

    public final void K() {
        if (this.W.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
    }

    @Override // defpackage.dv0, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.Z0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // defpackage.dv0, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.a1.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.v0;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // defpackage.dv0, defpackage.ed1
    public final void s(Bundle bundle) {
        super.s(bundle);
        if (bundle == null) {
            bundle = this.W;
        }
        this.b1 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.d1 = (kz) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f1 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.g1 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.i1 = bundle.getInt("INPUT_MODE_KEY");
        this.j1 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.k1 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.l1 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.m1 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.n1 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.o1 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.p1 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.q1 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.g1;
        if (text == null) {
            text = F().getResources().getText(this.f1);
        }
        this.v1 = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), "\n");
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.w1 = text;
    }

    @Override // defpackage.ed1
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(this.h1 ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.h1) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(L(context), -2));
        } else {
            viewInflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(L(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        WeakHashMap weakHashMap = zz4.a;
        textView.setAccessibilityLiveRegion(1);
        this.s1 = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.r1 = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        this.s1.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.s1;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, l26.h(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], l26.h(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.s1.setChecked(this.i1 != 0);
        zz4.m(this.s1, null);
        CheckableImageButton checkableImageButton2 = this.s1;
        this.s1.setContentDescription(this.i1 == 1 ? checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
        this.s1.setOnClickListener(new i(this, 11));
        K();
        throw null;
    }

    @Override // defpackage.dv0, defpackage.ed1
    public final void y(Bundle bundle) {
        super.y(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.b1);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        kz kzVar = this.d1;
        jz jzVar = new jz();
        int i = jz.b;
        int i2 = jz.b;
        long j = kzVar.R.W;
        long j2 = kzVar.S.W;
        jzVar.a = Long.valueOf(kzVar.U.W);
        int i3 = kzVar.V;
        nn0 nn0Var = kzVar.T;
        u92 u92Var = this.e1;
        om2 om2Var = u92Var == null ? null : u92Var.O0;
        if (om2Var != null) {
            jzVar.a = Long.valueOf(om2Var.W);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", nn0Var);
        om2 om2VarE = om2.e(j);
        om2 om2VarE2 = om2.e(j2);
        nn0 nn0Var2 = (nn0) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = jzVar.a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new kz(om2VarE, om2VarE2, nn0Var2, l == null ? null : om2.e(l.longValue()), i3));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f1);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.g1);
        bundle.putInt("INPUT_MODE_KEY", this.i1);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.j1);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.k1);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.l1);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.m1);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.n1);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.o1);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.p1);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.q1);
    }

    @Override // defpackage.dv0, defpackage.ed1
    public final void z() {
        s55 t55Var;
        s55 t55Var2;
        super.z();
        Dialog dialog = this.U0;
        if (dialog == null) {
            throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
        }
        Window window = dialog.getWindow();
        if (this.h1) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.t1);
            if (!this.u1) {
                View viewFindViewById = G().findViewById(R.id.fullscreen_header);
                ColorStateList colorStateListA = n96.a(viewFindViewById.getBackground());
                Integer numValueOf = colorStateListA != null ? Integer.valueOf(colorStateListA.getDefaultColor()) : null;
                int i = Build.VERSION.SDK_INT;
                boolean z = false;
                boolean z2 = numValueOf == null || numValueOf.intValue() == 0;
                int iC = sj5.c(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z2) {
                    numValueOf = Integer.valueOf(iC);
                }
                c41.n(window, false);
                window.getContext();
                int iH = i < 27 ? ed0.h(sj5.c(window.getContext(), android.R.attr.navigationBarColor, -16777216), 128) : 0;
                window.setStatusBarColor(0);
                window.setNavigationBarColor(iH);
                boolean z3 = sj5.e(0) || sj5.e(numValueOf.intValue());
                b11 b11Var = new b11(window.getDecorView());
                if (i >= 30) {
                    t55Var = new s55(window.getInsetsController(), b11Var);
                    t55Var.b = window;
                } else {
                    t55Var = i >= 26 ? new t55(window, b11Var) : new s55(window, b11Var);
                }
                t55Var.h(z3);
                boolean zE = sj5.e(iC);
                if (sj5.e(iH) || (iH == 0 && zE)) {
                    z = true;
                }
                b11 b11Var2 = new b11(window.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 30) {
                    t55Var2 = new s55(window.getInsetsController(), b11Var2);
                    t55Var2.b = window;
                } else {
                    t55Var2 = i2 >= 26 ? new t55(window, b11Var2) : new s55(window, b11Var2);
                }
                t55Var2.f(z);
                lt2 lt2Var = new lt2(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingTop());
                WeakHashMap weakHashMap = zz4.a;
                nz4.u(viewFindViewById, lt2Var);
                this.u1 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = F().getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.t1, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            View decorView = window.getDecorView();
            Dialog dialog2 = this.U0;
            if (dialog2 == null) {
                throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
            }
            decorView.setOnTouchListener(new zu1(dialog2, rect));
        }
        F();
        int i3 = this.b1;
        if (i3 == 0) {
            K();
            throw null;
        }
        K();
        kz kzVar = this.d1;
        u92 u92Var = new u92();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i3);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", kzVar);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", kzVar.U);
        u92Var.I(bundle);
        this.e1 = u92Var;
        my2 my2Var = u92Var;
        if (this.i1 == 1) {
            K();
            kz kzVar2 = this.d1;
            ga2 ga2Var = new ga2();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i3);
            bundle2.putParcelable("DATE_SELECTOR_KEY", null);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", kzVar2);
            ga2Var.I(bundle2);
            my2Var = ga2Var;
        }
        this.c1 = my2Var;
        this.r1.setText((this.i1 == 1 && F().getResources().getConfiguration().orientation == 2) ? this.w1 : this.v1);
        K();
        throw null;
    }
}
