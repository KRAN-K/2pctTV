package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import defpackage.dk2;
import defpackage.l65;
import defpackage.lf3;
import defpackage.rk2;
import defpackage.zj2;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements rk2, AbsListView.SelectionBoundsAdjuster {
    public dk2 R;
    public ImageView S;
    public RadioButton T;
    public TextView U;
    public CheckBox V;
    public TextView W;
    public ImageView a0;
    public ImageView b0;
    public LinearLayout c0;
    public final Drawable d0;
    public final int e0;
    public final Context f0;
    public boolean g0;
    public final Drawable h0;
    public final boolean i0;
    public LayoutInflater j0;
    public boolean k0;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        l65 l65VarE = l65.E(getContext(), attributeSet, lf3.r, R.attr.listMenuViewStyle);
        this.d0 = l65VarE.n(5);
        TypedArray typedArray = (TypedArray) l65VarE.T;
        this.e0 = typedArray.getResourceId(1, -1);
        this.g0 = typedArray.getBoolean(7, false);
        this.f0 = context;
        this.h0 = l65VarE.n(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.i0 = typedArrayObtainStyledAttributes.hasValue(0);
        l65VarE.G();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.j0 == null) {
            this.j0 = LayoutInflater.from(getContext());
        }
        return this.j0;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.a0;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.b0;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.b0.getLayoutParams();
        rect.top = this.b0.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    @Override // defpackage.rk2
    public final void c(dk2 dk2Var) {
        boolean z;
        int i;
        String string;
        boolean z2;
        this.R = dk2Var;
        boolean zIsVisible = dk2Var.isVisible();
        zj2 zj2Var = dk2Var.e0;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(dk2Var.V);
        setCheckable(dk2Var.isCheckable());
        if (zj2Var.o()) {
            if ((zj2Var.n() ? dk2Var.a0 : dk2Var.Y) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        zj2Var.n();
        if (z) {
            dk2 dk2Var2 = this.R;
            zj2 zj2Var2 = dk2Var2.e0;
            if (zj2Var2.o()) {
                if ((zj2Var2.n() ? dk2Var2.a0 : dk2Var2.Y) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            i = z2 ? 0 : 8;
        }
        if (i == 0) {
            TextView textView = this.W;
            dk2 dk2Var3 = this.R;
            zj2 zj2Var3 = dk2Var3.e0;
            Context context = zj2Var3.R;
            char c = zj2Var3.n() ? dk2Var3.a0 : dk2Var3.Y;
            if (c == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i2 = zj2Var3.n() ? dk2Var3.b0 : dk2Var3.Z;
                dk2.c(i2, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label), sb);
                dk2.c(i2, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb);
                dk2.c(i2, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb);
                dk2.c(i2, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb);
                dk2.c(i2, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb);
                dk2.c(i2, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb);
                if (c == '\b') {
                    sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c == '\n') {
                    sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c != ' ') {
                    sb.append(c);
                } else {
                    sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.W.getVisibility() != i) {
            this.W.setVisibility(i);
        }
        setIcon(dk2Var.getIcon());
        setEnabled(dk2Var.isEnabled());
        setSubMenuArrowVisible(dk2Var.hasSubMenu());
        setContentDescription(dk2Var.h0);
    }

    @Override // defpackage.rk2
    public dk2 getItemData() {
        return this.R;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.d0);
        TextView textView = (TextView) findViewById(R.id.title);
        this.U = textView;
        int i = this.e0;
        if (i != -1) {
            textView.setTextAppearance(this.f0, i);
        }
        this.W = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.a0 = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.h0);
        }
        this.b0 = (ImageView) findViewById(R.id.group_divider);
        this.c0 = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.S != null && this.g0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.S.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        View view;
        if (!z && this.T == null && this.V == null) {
            return;
        }
        if ((this.R.o0 & 4) != 0) {
            if (this.T == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.T = radioButton;
                LinearLayout linearLayout = this.c0;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.T;
            view = this.V;
        } else {
            if (this.V == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.V = checkBox;
                LinearLayout linearLayout2 = this.c0;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.V;
            view = this.T;
        }
        if (z) {
            compoundButton.setChecked(this.R.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.V;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.T;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.R.o0 & 4) != 0) {
            if (this.T == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.T = radioButton;
                LinearLayout linearLayout = this.c0;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.T;
        } else {
            if (this.V == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.V = checkBox;
                LinearLayout linearLayout2 = this.c0;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.V;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.k0 = z;
        this.g0 = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.b0;
        if (imageView != null) {
            imageView.setVisibility((this.i0 || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        zj2 zj2Var = this.R.e0;
        boolean z = this.k0;
        if (z || this.g0) {
            ImageView imageView = this.S;
            if (imageView == null && drawable == null && !this.g0) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.S = imageView2;
                LinearLayout linearLayout = this.c0;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.g0) {
                this.S.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.S;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.S.getVisibility() != 0) {
                this.S.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.U.getVisibility() != 8) {
                this.U.setVisibility(8);
            }
        } else {
            this.U.setText(charSequence);
            if (this.U.getVisibility() != 0) {
                this.U.setVisibility(0);
            }
        }
    }
}
