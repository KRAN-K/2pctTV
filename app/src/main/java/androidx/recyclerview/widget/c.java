package androidx.recyclerview.widget;

import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import defpackage.dh3;
import defpackage.wg3;
import defpackage.wi4;
import defpackage.xg3;
import defpackage.yg3;
import defpackage.zz4;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    private final xg3 mObservable = new xg3();
    private boolean mHasStableIds = false;
    private wg3 mStateRestorationPolicy = wg3.R;

    public final void bindViewHolder(g gVar, int i) {
        boolean z = gVar.mBindingAdapter == null;
        if (z) {
            gVar.mPosition = i;
            if (hasStableIds()) {
                gVar.mItemId = getItemId(i);
            }
            gVar.setFlags(1, 519);
            int i2 = wi4.a;
            Trace.beginSection("RV OnBindView");
        }
        gVar.mBindingAdapter = this;
        if (RecyclerView.t1) {
            if (gVar.itemView.getParent() == null) {
                View view = gVar.itemView;
                WeakHashMap weakHashMap = zz4.a;
                if (view.isAttachedToWindow() != gVar.isTmpDetached()) {
                    throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + gVar.isTmpDetached() + ", attached to window: " + gVar.itemView.isAttachedToWindow() + ", holder: " + gVar);
                }
            }
            if (gVar.itemView.getParent() == null) {
                View view2 = gVar.itemView;
                WeakHashMap weakHashMap2 = zz4.a;
                if (view2.isAttachedToWindow()) {
                    throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + gVar);
                }
            }
        }
        onBindViewHolder(gVar, i, gVar.getUnmodifiedPayloads());
        if (z) {
            gVar.clearPayload();
            ViewGroup.LayoutParams layoutParams = gVar.itemView.getLayoutParams();
            if (layoutParams instanceof dh3) {
                ((dh3) layoutParams).c = true;
            }
            int i3 = wi4.a;
            Trace.endSection();
        }
    }

    public boolean canRestoreState() {
        int iOrdinal = this.mStateRestorationPolicy.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return false;
            }
        } else if (getItemCount() <= 0) {
            return false;
        }
        return true;
    }

    public final g createViewHolder(ViewGroup viewGroup, int i) {
        try {
            int i2 = wi4.a;
            Trace.beginSection("RV CreateView");
            g gVarOnCreateViewHolder = onCreateViewHolder(viewGroup, i);
            if (gVarOnCreateViewHolder.itemView.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            gVarOnCreateViewHolder.mItemViewType = i;
            Trace.endSection();
            return gVarOnCreateViewHolder;
        } catch (Throwable th) {
            int i3 = wi4.a;
            Trace.endSection();
            throw th;
        }
    }

    public int findRelativeAdapterPositionIn(c cVar, g gVar, int i) {
        if (cVar == this) {
            return i;
        }
        return -1;
    }

    public abstract int getItemCount();

    public long getItemId(int i) {
        return -1L;
    }

    public int getItemViewType(int i) {
        return 0;
    }

    public final wg3 getStateRestorationPolicy() {
        return this.mStateRestorationPolicy;
    }

    public final boolean hasObservers() {
        return this.mObservable.a();
    }

    public final boolean hasStableIds() {
        return this.mHasStableIds;
    }

    public final void notifyDataSetChanged() {
        this.mObservable.b();
    }

    public final void notifyItemChanged(int i) {
        this.mObservable.d(i, 1, null);
    }

    public final void notifyItemInserted(int i) {
        this.mObservable.e(i, 1);
    }

    public final void notifyItemMoved(int i, int i2) {
        this.mObservable.c(i, i2);
    }

    public final void notifyItemRangeChanged(int i, int i2) {
        this.mObservable.d(i, i2, null);
    }

    public final void notifyItemRangeInserted(int i, int i2) {
        this.mObservable.e(i, i2);
    }

    public final void notifyItemRangeRemoved(int i, int i2) {
        this.mObservable.f(i, i2);
    }

    public final void notifyItemRemoved(int i) {
        this.mObservable.f(i, 1);
    }

    public abstract void onBindViewHolder(g gVar, int i);

    public void onBindViewHolder(g gVar, int i, List<Object> list) {
        onBindViewHolder(gVar, i);
    }

    public abstract g onCreateViewHolder(ViewGroup viewGroup, int i);

    public boolean onFailedToRecycleView(g gVar) {
        return false;
    }

    public void registerAdapterDataObserver(yg3 yg3Var) {
        this.mObservable.registerObserver(yg3Var);
    }

    public void setHasStableIds(boolean z) {
        if (hasObservers()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.mHasStableIds = z;
    }

    public void setStateRestorationPolicy(wg3 wg3Var) {
        this.mStateRestorationPolicy = wg3Var;
        this.mObservable.g();
    }

    public void unregisterAdapterDataObserver(yg3 yg3Var) {
        this.mObservable.unregisterObserver(yg3Var);
    }

    public final void notifyItemChanged(int i, Object obj) {
        this.mObservable.d(i, 1, obj);
    }

    public final void notifyItemRangeChanged(int i, int i2, Object obj) {
        this.mObservable.d(i, i2, obj);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public void onViewAttachedToWindow(g gVar) {
    }

    public void onViewDetachedFromWindow(g gVar) {
    }

    public void onViewRecycled(g gVar) {
    }
}
