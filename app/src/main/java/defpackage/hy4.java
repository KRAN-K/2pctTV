package defpackage;

import android.content.Context;
import android.opengl.GLSurfaceView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hy4 extends GLSurfaceView implements jy4 {
    public static final /* synthetic */ int S = 0;
    public final gy4 R;

    public hy4(Context context) {
        super(context, null);
        gy4 gy4Var = new gy4(this);
        this.R = gy4Var;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(gy4Var);
        setRenderMode(0);
    }

    public void setOutputBuffer(iy4 iy4Var) {
        gy4 gy4Var = this.R;
        if (gy4Var.W.getAndSet(iy4Var) != null) {
            throw new ClassCastException();
        }
        gy4Var.R.requestRender();
    }

    @Deprecated
    public jy4 getVideoDecoderOutputBufferRenderer() {
        return this;
    }
}
