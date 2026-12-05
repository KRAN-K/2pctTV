package androidx.media3.ui;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.aj4;
import defpackage.cu3;
import defpackage.fj4;
import defpackage.ij3;
import defpackage.ij4;
import defpackage.j60;
import defpackage.j9;
import defpackage.k60;
import defpackage.lj4;
import defpackage.mc1;
import defpackage.mj4;
import defpackage.st1;
import defpackage.sz2;
import defpackage.ut1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class TrackSelectionDialogBuilder {
    private boolean allowAdaptiveSelections;
    private boolean allowMultipleOverrides;
    private final DialogCallback callback;
    private final Context context;
    private boolean isDisabled;
    private ut1 overrides;
    private boolean showDisableOption;
    private int themeResId;
    private final CharSequence title;
    private Comparator<mc1> trackFormatComparator;
    private final List<lj4> trackGroups;
    private TrackNameProvider trackNameProvider;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface DialogCallback {
        void onTracksSelected(boolean z, Map<aj4, fj4> map);
    }

    public TrackSelectionDialogBuilder(Context context, CharSequence charSequence, List<lj4> list, DialogCallback dialogCallback) {
        this.context = context;
        this.title = charSequence;
        this.trackGroups = st1.m(list);
        this.callback = dialogCallback;
        this.overrides = ij3.X;
    }

    private Dialog buildForAndroidX() {
        try {
            Class cls = Integer.TYPE;
            Object objNewInstance = j9.class.getConstructor(Context.class, cls).newInstance(this.context, Integer.valueOf(this.themeResId));
            View viewInflate = LayoutInflater.from((Context) j9.class.getMethod("getContext", null).invoke(objNewInstance, null)).inflate(R.layout.exo_track_selection_dialog, (ViewGroup) null);
            DialogInterface.OnClickListener upDialogView = setUpDialogView(viewInflate);
            j9.class.getMethod("setTitle", CharSequence.class).invoke(objNewInstance, this.title);
            j9.class.getMethod("setView", View.class).invoke(objNewInstance, viewInflate);
            j9.class.getMethod("setPositiveButton", cls, DialogInterface.OnClickListener.class).invoke(objNewInstance, Integer.valueOf(android.R.string.ok), upDialogView);
            j9.class.getMethod("setNegativeButton", cls, DialogInterface.OnClickListener.class).invoke(objNewInstance, Integer.valueOf(android.R.string.cancel), null);
            return (Dialog) j9.class.getMethod("create", null).invoke(objNewInstance, null);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private Dialog buildForPlatform() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.context, this.themeResId);
        View viewInflate = LayoutInflater.from(builder.getContext()).inflate(R.layout.exo_track_selection_dialog, (ViewGroup) null);
        return builder.setTitle(this.title).setView(viewInflate).setPositiveButton(android.R.string.ok, setUpDialogView(viewInflate)).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null).create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(sz2 sz2Var, int i, boolean z, Map map) {
        if (sz2Var.q0(29)) {
            ij4 ij4VarA = sz2Var.G0().a();
            ij4VarA.m(i, z);
            ij4VarA.d(i);
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ij4VarA.a((fj4) it.next());
            }
            sz2Var.O(ij4VarA.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpDialogView$1(TrackSelectionView trackSelectionView, DialogInterface dialogInterface, int i) {
        this.callback.onTracksSelected(trackSelectionView.getIsDisabled(), trackSelectionView.getOverrides());
    }

    private DialogInterface.OnClickListener setUpDialogView(View view) {
        TrackSelectionView trackSelectionView = (TrackSelectionView) view.findViewById(R.id.exo_track_selection_view);
        trackSelectionView.setAllowMultipleOverrides(this.allowMultipleOverrides);
        trackSelectionView.setAllowAdaptiveSelections(this.allowAdaptiveSelections);
        trackSelectionView.setShowDisableOption(this.showDisableOption);
        TrackNameProvider trackNameProvider = this.trackNameProvider;
        if (trackNameProvider != null) {
            trackSelectionView.setTrackNameProvider(trackNameProvider);
        }
        trackSelectionView.init(this.trackGroups, this.isDisabled, this.overrides, this.trackFormatComparator, null);
        return new j60(this, trackSelectionView, 14);
    }

    public Dialog build() {
        Dialog dialogBuildForAndroidX = buildForAndroidX();
        return dialogBuildForAndroidX == null ? buildForPlatform() : dialogBuildForAndroidX;
    }

    public TrackSelectionDialogBuilder setAllowAdaptiveSelections(boolean z) {
        this.allowAdaptiveSelections = z;
        return this;
    }

    public TrackSelectionDialogBuilder setAllowMultipleOverrides(boolean z) {
        this.allowMultipleOverrides = z;
        return this;
    }

    public TrackSelectionDialogBuilder setIsDisabled(boolean z) {
        this.isDisabled = z;
        return this;
    }

    public TrackSelectionDialogBuilder setOverride(fj4 fj4Var) {
        Map<aj4, fj4> mapI;
        if (fj4Var == null) {
            mapI = Collections.EMPTY_MAP;
        } else {
            aj4 aj4Var = fj4Var.a;
            cu3.b(aj4Var, fj4Var);
            mapI = ij3.i(1, new Object[]{aj4Var, fj4Var}, null);
        }
        return setOverrides(mapI);
    }

    public TrackSelectionDialogBuilder setOverrides(Map<aj4, fj4> map) {
        this.overrides = ut1.a(map);
        return this;
    }

    public TrackSelectionDialogBuilder setShowDisableOption(boolean z) {
        this.showDisableOption = z;
        return this;
    }

    public TrackSelectionDialogBuilder setTheme(int i) {
        this.themeResId = i;
        return this;
    }

    public void setTrackFormatComparator(Comparator<mc1> comparator) {
        this.trackFormatComparator = comparator;
    }

    public TrackSelectionDialogBuilder setTrackNameProvider(TrackNameProvider trackNameProvider) {
        this.trackNameProvider = trackNameProvider;
        return this;
    }

    public TrackSelectionDialogBuilder(Context context, CharSequence charSequence, sz2 sz2Var, int i) {
        this.context = context;
        this.title = charSequence;
        st1 st1Var = (sz2Var.q0(30) ? sz2Var.i0() : mj4.b).a;
        this.trackGroups = new ArrayList();
        for (int i2 = 0; i2 < st1Var.size(); i2++) {
            lj4 lj4Var = (lj4) st1Var.get(i2);
            if (lj4Var.b.c == i) {
                this.trackGroups.add(lj4Var);
            }
        }
        this.overrides = sz2Var.G0().A;
        this.callback = new k60(sz2Var, i, 5);
    }
}
