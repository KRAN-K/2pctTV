package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sd extends ud {
    public final /* synthetic */ int T = 1;
    public final /* synthetic */ xd U;
    public final Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd(xd xdVar, ah2 ah2Var) {
        super(xdVar);
        this.U = xdVar;
        this.V = ah2Var;
    }

    @Override // defpackage.ud
    public final IntentFilter e() {
        switch (this.T) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    @Override // defpackage.ud
    public final int f() {
        Location lastKnownLocation;
        boolean z;
        long j;
        switch (this.T) {
            case 0:
                return nd.a((PowerManager) this.V) ? 2 : 1;
            default:
                ah2 ah2Var = (ah2) this.V;
                p34 p34Var = (p34) ah2Var.T;
                LocationManager locationManager = (LocationManager) ah2Var.S;
                if (p34Var.b > System.currentTimeMillis()) {
                    z = p34Var.a;
                } else {
                    Context context = (Context) ah2Var.R;
                    Location lastKnownLocation2 = null;
                    if (u16.d(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("network")) {
                                lastKnownLocation = locationManager.getLastKnownLocation("network");
                            } else {
                                lastKnownLocation = null;
                            }
                            break;
                        } catch (Exception unused) {
                        }
                    } else {
                        lastKnownLocation = null;
                    }
                    if (u16.d(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                            break;
                        } catch (Exception unused2) {
                        }
                    }
                    if (lastKnownLocation2 == null || lastKnownLocation == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > lastKnownLocation.getTime()) {
                        lastKnownLocation = lastKnownLocation2;
                    }
                    z = false;
                    if (lastKnownLocation != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (au.e == null) {
                            au.e = new au();
                        }
                        au auVar = au.e;
                        auVar.a(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), jCurrentTimeMillis - 86400000);
                        auVar.a(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), jCurrentTimeMillis);
                        z = auVar.c == 1;
                        long j2 = auVar.b;
                        long j3 = auVar.a;
                        auVar.a(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), jCurrentTimeMillis + 86400000);
                        long j4 = auVar.b;
                        if (j2 == -1 || j3 == -1) {
                            j = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j3) {
                                j2 = j4;
                            } else if (jCurrentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        p34Var.a = z;
                        p34Var.b = j;
                    } else {
                        int i = Calendar.getInstance().get(11);
                        if (i < 6 || i >= 22) {
                            z = true;
                        }
                    }
                }
                return z ? 2 : 1;
        }
    }

    @Override // defpackage.ud
    public final void h() {
        switch (this.T) {
            case 0:
                this.U.p(true, true);
                break;
            default:
                this.U.p(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd(xd xdVar, Context context) {
        super(xdVar);
        this.U = xdVar;
        this.V = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
