package org.clipbox.player.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import defpackage.ic0;
import defpackage.jc0;
import defpackage.rm3;
import defpackage.sm3;
import defpackage.uj0;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ControlRow extends LinearLayout {
    public final List R;
    public final ArrayList S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlRow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        xv1.f(context, "context");
        this.R = jc0.v(Integer.valueOf(R.id.brightnessButton), Integer.valueOf(R.id.audioButton), Integer.valueOf(R.id.subtitlesButton), Integer.valueOf(R.id.qualityButton));
        this.S = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.S;
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = new sm3(arrayList).iterator();
        while (true) {
            ListIterator listIterator = ((rm3) it).S;
            if (!listIterator.hasPrevious()) {
                arrayList.clear();
                requestLayout();
                return;
            }
            uj0 uj0Var = (uj0) listIterator.previous();
            MaterialButton materialButton = uj0Var.a;
            materialButton.setIconPadding(uj0Var.d);
            CharSequence text = materialButton.getText();
            if (text == null || text.length() == 0) {
                materialButton.setText(uj0Var.b);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        xv1.f(view, "child");
        super.addView(view, i, layoutParams);
        this.S.clear();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        CharSequence text;
        if (View.MeasureSpec.getMode(i) != 0) {
            int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
            int i3 = 0;
            loop0: while (true) {
                int i4 = i3 + 1;
                if (i3 >= 8) {
                    break;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                int childCount = getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = getChildAt(i5);
                    if (childAt.getVisibility() != 8) {
                        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                        xv1.d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                        if (layoutParams2.weight > 0.0f) {
                            linkedHashMap.put(childAt, Integer.valueOf(layoutParams2.leftMargin + layoutParams2.rightMargin));
                        } else {
                            childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                            linkedHashMap.put(childAt, Integer.valueOf(childAt.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin));
                        }
                    }
                }
                Collection collectionValues = linkedHashMap.values();
                xv1.e(collectionValues, "<get-values>(...)");
                Iterator it = collectionValues.iterator();
                int iIntValue = 0;
                while (it.hasNext()) {
                    iIntValue += ((Number) it.next()).intValue();
                }
                ArrayList arrayList = this.S;
                if (iIntValue > size) {
                    Iterator it2 = this.R.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break loop0;
                        }
                        View viewFindViewById = findViewById(((Number) it2.next()).intValue());
                        MaterialButton materialButton = viewFindViewById instanceof MaterialButton ? (MaterialButton) viewFindViewById : null;
                        if (materialButton != null && materialButton.getVisibility() != 8 && (text = materialButton.getText()) != null && text.length() != 0) {
                            if (arrayList == null || !arrayList.isEmpty()) {
                                int size2 = arrayList.size();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < size2) {
                                        Object obj = arrayList.get(i6);
                                        i6++;
                                        if (((uj0) obj).a == materialButton) {
                                        }
                                    }
                                }
                            }
                            if (materialButton.getIcon() != null) {
                                CharSequence text2 = materialButton.getText();
                                xv1.e(text2, "getText(...)");
                                Integer num = (Integer) linkedHashMap.get(materialButton);
                                arrayList.add(new uj0(materialButton, text2, num != null ? num.intValue() : materialButton.getMeasuredWidth(), materialButton.getIconPadding()));
                                materialButton.setIconPadding(0);
                                materialButton.setText("");
                                break;
                            }
                        }
                    }
                    i3 = i4;
                } else {
                    int i7 = size - iIntValue;
                    uj0 uj0Var = (uj0) ic0.c0(arrayList);
                    if (uj0Var == null) {
                        break;
                    }
                    MaterialButton materialButton2 = uj0Var.a;
                    int i8 = uj0Var.c;
                    Integer num2 = (Integer) linkedHashMap.get(materialButton2);
                    if (i7 < i8 - (num2 != null ? num2.intValue() : 0)) {
                        break;
                    }
                    materialButton2.setIconPadding(uj0Var.d);
                    materialButton2.setText(uj0Var.b);
                    arrayList.remove(arrayList.size() - 1);
                    i3 = i4;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
