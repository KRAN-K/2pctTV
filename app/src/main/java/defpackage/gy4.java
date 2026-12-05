package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.Log;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gy4 implements GLSurfaceView.Renderer {
    public static final String[] Y = {"y_tex", "u_tex", "v_tex"};
    public static final FloatBuffer Z = mc6.d(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});
    public final hy4 R;
    public final int[] S = new int[3];
    public final int[] T = new int[3];
    public final int[] U = new int[3];
    public final int[] V = new int[3];
    public final AtomicReference W = new AtomicReference();
    public kj4 X;

    public gy4(hy4 hy4Var) {
        this.R = hy4Var;
        for (int i = 0; i < 3; i++) {
            int[] iArr = this.U;
            this.V[i] = -1;
            iArr[i] = -1;
        }
    }

    public final void a() {
        int[] iArr = this.S;
        try {
            GLES20.glGenTextures(3, iArr, 0);
            for (int i = 0; i < 3; i++) {
                kj4 kj4Var = this.X;
                GLES20.glUniform1i(GLES20.glGetUniformLocation(kj4Var.S, Y[i]), i);
                GLES20.glActiveTexture(33984 + i);
                mc6.a(3553, iArr[i]);
            }
            mc6.b();
        } catch (ph1 e) {
            Log.e("VideoDecoderGLSV", "Failed to set up the textures", e);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        if (this.W.getAndSet(null) != null) {
            throw new ClassCastException();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int[] iArr = this.T;
        try {
            kj4 kj4Var = new kj4("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
            this.X = kj4Var;
            GLES20.glVertexAttribPointer(kj4Var.v("in_pos"), 2, 5126, false, 0, (Buffer) Z);
            iArr[0] = this.X.v("in_tc_y");
            iArr[1] = this.X.v("in_tc_u");
            iArr[2] = this.X.v("in_tc_v");
            GLES20.glGetUniformLocation(this.X.S, "mColorConversion");
            mc6.b();
            a();
            mc6.b();
        } catch (ph1 e) {
            Log.e("VideoDecoderGLSV", "Failed to set up the textures and program", e);
        }
    }
}
