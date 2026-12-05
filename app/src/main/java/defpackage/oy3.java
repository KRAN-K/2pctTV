package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oy3 extends GLSurfaceView {
    public static final /* synthetic */ int f0 = 0;
    public final CopyOnWriteArrayList R;
    public final SensorManager S;
    public final Sensor T;
    public final rv2 U;
    public final Handler V;
    public final hp3 W;
    public SurfaceTexture a0;
    public Surface b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;

    public oy3(Context context) {
        super(context, null);
        this.R = new CopyOnWriteArrayList();
        this.V = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.S = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.T = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        hp3 hp3Var = new hp3();
        this.W = hp3Var;
        ny3 ny3Var = new ny3(this, hp3Var);
        View.OnTouchListener ui4Var = new ui4(context, ny3Var);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.U = new rv2(windowManager.getDefaultDisplay(), ui4Var, ny3Var);
        this.c0 = true;
        setEGLContextClientVersion(2);
        setRenderer(ny3Var);
        setOnTouchListener(ui4Var);
    }

    public final void a() {
        boolean z = this.c0 && this.d0;
        Sensor sensor = this.T;
        if (sensor == null || z == this.e0) {
            return;
        }
        rv2 rv2Var = this.U;
        SensorManager sensorManager = this.S;
        if (z) {
            sensorManager.registerListener(rv2Var, sensor, 0);
        } else {
            sensorManager.unregisterListener(rv2Var);
        }
        this.e0 = z;
    }

    public f30 getCameraMotionListener() {
        return this.W;
    }

    public ky4 getVideoFrameMetadataListener() {
        return this.W;
    }

    public Surface getVideoSurface() {
        return this.b0;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.V.post(new j73(this, 9));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.d0 = false;
        a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.d0 = true;
        a();
    }

    public void setDefaultStereoMode(int i) {
        this.W.b0 = i;
    }

    public void setUseSensorRotation(boolean z) {
        this.c0 = z;
        a();
    }
}
