package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nk2 extends dz0 {
    public final int g0;
    public final int h0;
    public ck2 i0;
    public dk2 j0;

    public nk2(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.g0 = 21;
            this.h0 = 22;
        } else {
            this.g0 = 22;
            this.h0 = 21;
        }
    }

    @Override // defpackage.dz0, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        wj2 wj2Var;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.i0 != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                wj2Var = (wj2) headerViewListAdapter.getWrappedAdapter();
            } else {
                wj2Var = (wj2) adapter;
                headersCount = 0;
            }
            dk2 dk2VarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= wj2Var.getCount()) ? null : wj2Var.getItem(i);
            dk2 dk2Var = this.j0;
            if (dk2Var != dk2VarB) {
                zj2 zj2Var = wj2Var.R;
                if (dk2Var != null) {
                    this.i0.c(zj2Var, dk2Var);
                }
                this.j0 = dk2VarB;
                if (dk2VarB != null) {
                    this.i0.j(zj2Var, dk2VarB);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.g0) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.h0) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (wj2) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (wj2) adapter).R.c(false);
        return true;
    }

    public void setHoverListener(ck2 ck2Var) {
        this.i0 = ck2Var;
    }

    @Override // defpackage.dz0, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
