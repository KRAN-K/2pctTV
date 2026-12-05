package androidx.media3.ui;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ a(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.R) {
            case 0:
                ((PlayerControlView.AudioTrackSelectionAdapter) this.S).lambda$onBindViewHolderAtZeroPosition$0(view);
                break;
            case 1:
                ((PlayerControlView.SettingViewHolder) this.S).lambda$new$0(view);
                break;
            case 2:
                ((PlayerControlView.TextTrackSelectionAdapter) this.S).lambda$onBindViewHolderAtZeroPosition$0(view);
                break;
            default:
                ((PlayerControlViewLayoutManager) this.S).onOverflowButtonClick(view);
                break;
        }
    }
}
