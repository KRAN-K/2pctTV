package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import defpackage.hl0;
import defpackage.mu1;
import defpackage.wj1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements mu1 {
    @Override // defpackage.mu1
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.mu1
    public final Object b(Context context) {
        Choreographer.getInstance().postFrameCallback(new wj1(this, context.getApplicationContext()));
        return new hl0(23);
    }
}
