package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import org.clipbox.player.tv.TvVpnActivity;
import org.clipbox.player.ui.VpnActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lq2 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lq2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.a) {
            case 1:
                xv1.f(network, "network");
                TvVpnActivity tvVpnActivity = (TvVpnActivity) this.b;
                tvVpnActivity.runOnUiThread(new j73(tvVpnActivity, 21));
                break;
            case 2:
                xv1.f(network, "network");
                VpnActivity vpnActivity = (VpnActivity) this.b;
                vpnActivity.runOnUiThread(new n25(vpnActivity, 1));
                break;
            case 3:
            default:
                super.onAvailable(network);
                break;
            case 4:
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.a) {
            case 0:
                xv1.f(network, "network");
                xv1.f(networkCapabilities, "capabilities");
                z62 z62VarD = z62.d();
                String str = nq2.a;
                networkCapabilities.toString();
                z62VarD.getClass();
                mq2 mq2Var = (mq2) this.b;
                mq2Var.b(nq2.a(mq2Var.f));
                return;
            case 1:
                xv1.f(network, "network");
                xv1.f(networkCapabilities, "caps");
                TvVpnActivity tvVpnActivity = (TvVpnActivity) this.b;
                tvVpnActivity.runOnUiThread(new j73(tvVpnActivity, 21));
                return;
            case 2:
                xv1.f(network, "network");
                xv1.f(networkCapabilities, "caps");
                VpnActivity vpnActivity = (VpnActivity) this.b;
                vpnActivity.runOnUiThread(new n25(vpnActivity, 1));
                return;
            case 3:
                synchronized (qk5.class) {
                    ((qk5) this.b).S = networkCapabilities;
                    break;
                }
                return;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        switch (this.a) {
            case 4:
                ((il5) this.b).a(network, linkProperties);
                break;
            default:
                super.onLinkPropertiesChanged(network, linkProperties);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.a) {
            case 0:
                xv1.f(network, "network");
                z62 z62VarD = z62.d();
                String str = nq2.a;
                z62VarD.getClass();
                mq2 mq2Var = (mq2) this.b;
                mq2Var.b(nq2.a(mq2Var.f));
                return;
            case 1:
                xv1.f(network, "network");
                TvVpnActivity tvVpnActivity = (TvVpnActivity) this.b;
                tvVpnActivity.runOnUiThread(new j73(tvVpnActivity, 21));
                return;
            case 2:
                xv1.f(network, "network");
                VpnActivity vpnActivity = (VpnActivity) this.b;
                vpnActivity.runOnUiThread(new n25(vpnActivity, 1));
                return;
            case 3:
                synchronized (qk5.class) {
                    ((qk5) this.b).S = null;
                    break;
                }
                return;
            default:
                il5 il5Var = (il5) this.b;
                synchronized (il5Var.h) {
                    try {
                        if (il5Var.d != null && il5Var.e != null) {
                            il5.j.a("the network is lost", new Object[0]);
                            if (il5Var.e.remove(network)) {
                                il5Var.d.remove(network);
                            }
                            il5Var.b();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        switch (this.a) {
            case 4:
                il5 il5Var = (il5) this.b;
                synchronized (il5Var.h) {
                    if (il5Var.d != null && il5Var.e != null) {
                        il5.j.a("all networks are unavailable.", new Object[0]);
                        il5Var.d.clear();
                        il5Var.e.clear();
                        il5Var.b();
                        return;
                    }
                    return;
                }
            default:
                super.onUnavailable();
                return;
        }
    }

    private final void a(Network network) {
    }
}
