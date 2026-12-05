package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zs extends o2 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zs(Object obj, int i) {
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.o2
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 2:
                super.c(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) this.e).U);
                break;
            default:
                super.c(view, accessibilityEvent);
                break;
        }
    }

    @Override // defpackage.o2
    public final void d(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        switch (this.d) {
            case 0:
                this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.unwrap());
                accessibilityNodeInfoCompat.addAction(1048576);
                accessibilityNodeInfoCompat.setDismissable(true);
                break;
            case 1:
                this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.unwrap());
                if (!((fv) this.e).a0) {
                    accessibilityNodeInfoCompat.setDismissable(false);
                } else {
                    accessibilityNodeInfoCompat.addAction(1048576);
                    accessibilityNodeInfoCompat.setDismissable(true);
                }
                break;
            case 2:
                this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.unwrap());
                CheckableImageButton checkableImageButton = (CheckableImageButton) this.e;
                accessibilityNodeInfoCompat.setCheckable(checkableImageButton.V);
                accessibilityNodeInfoCompat.setChecked(checkableImageButton.U);
                break;
            case 3:
                this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.unwrap());
                u92 u92Var = (u92) this.e;
                accessibilityNodeInfoCompat.setHintText(u92Var.W0.getVisibility() == 0 ? u92Var.F().getResources().getString(R.string.mtrl_picker_toggle_to_year_selection) : u92Var.F().getResources().getString(R.string.mtrl_picker_toggle_to_day_selection));
                break;
            default:
                this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.unwrap());
                accessibilityNodeInfoCompat.setCheckable(((NavigationMenuItemView) this.e).r0);
                break;
        }
    }

    @Override // defpackage.o2
    public boolean g(View view, int i, Bundle bundle) {
        switch (this.d) {
            case 0:
                if (i != 1048576) {
                    return super.g(view, i, bundle);
                }
                ((cx3) ((dt) this.e)).a(3);
                return true;
            case 1:
                if (i == 1048576) {
                    fv fvVar = (fv) this.e;
                    if (fvVar.a0) {
                        fvVar.cancel();
                        return true;
                    }
                }
                return super.g(view, i, bundle);
            default:
                return super.g(view, i, bundle);
        }
    }
}
