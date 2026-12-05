package defpackage;

import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.ParcelImpl;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lg2 extends MediaSession.Callback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lg2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public static void c(og2 og2Var) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        MediaSession mediaSession = og2Var.a;
        String str = null;
        try {
            str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
        } catch (Exception e) {
            Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        og2Var.f(new ai2(str, -1, -1));
    }

    public static void d(pg2 pg2Var) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        MediaSession mediaSession = pg2Var.a;
        String str = null;
        try {
            str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
        } catch (Exception e) {
            Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        pg2Var.f(new bi2(str, -1, -1));
    }

    public og2 a() {
        og2 og2Var;
        synchronized (((mg2) this.b).b) {
            og2Var = (og2) ((mg2) this.b).d.get();
        }
        if (og2Var == null || ((mg2) this.b) != og2Var.b()) {
            return null;
        }
        return og2Var;
    }

    public pg2 b() {
        pg2 pg2Var;
        synchronized (((mg2) this.b).b) {
            pg2Var = (pg2) ((mg2) this.b).d.get();
        }
        if (pg2Var == null || ((mg2) this.b) != pg2Var.b()) {
            return null;
        }
        return pg2Var;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        rq1 rq1Var;
        ox4 ox4Var;
        ox4 ox4Var2;
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA == null) {
                    return;
                }
                zg2.a(bundle);
                c(og2VarA);
                try {
                    if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                        if (resultReceiver != null) {
                            Bundle bundle2 = new Bundle();
                            yg2 yg2Var = og2VarA.c;
                            synchronized (yg2Var.R) {
                                rq1Var = yg2Var.T;
                                break;
                            }
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", rq1Var == null ? null : rq1Var.asBinder());
                            synchronized (yg2Var.R) {
                                ox4Var = yg2Var.U;
                                break;
                            }
                            if (ox4Var != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(ox4Var));
                                bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                            }
                            resultReceiver.send(0, bundle2);
                        }
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        if (bundle != null) {
                            ((mg2) this.b).c((dc2) gi5.b(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), dc2.CREATOR));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                        if (bundle != null) {
                            ((mg2) this.b).d((dc2) gi5.b(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), dc2.CREATOR), bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                        if (bundle != null) {
                            ((mg2) this.b).w((dc2) gi5.b(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), dc2.CREATOR));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                        List list = og2VarA.h;
                        if (list != null && bundle != null) {
                            int i = bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                            wg2 wg2Var = (i < 0 || i >= list.size()) ? null : (wg2) list.get(i);
                            if (wg2Var != null) {
                                ((mg2) this.b).w(wg2Var.R);
                            }
                        }
                    } else {
                        ((mg2) this.b).e(str, bundle, resultReceiver);
                    }
                } catch (BadParcelableException unused) {
                    Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
                }
                og2VarA.f(null);
                return;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB == null) {
                    return;
                }
                ah2.H(bundle);
                d(pg2VarB);
                try {
                    if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                        Bundle bundle4 = new Bundle();
                        MediaSessionCompat$Token mediaSessionCompat$Token = pg2VarB.c;
                        a aVarD = mediaSessionCompat$Token.d();
                        bundle4.putBinder("android.support.v4.media.session.EXTRA_BINDER", aVarD == null ? null : aVarD.asBinder());
                        synchronized (mediaSessionCompat$Token.R) {
                            ox4Var2 = mediaSessionCompat$Token.U;
                            break;
                        }
                        if (ox4Var2 != null) {
                            Bundle bundle5 = new Bundle();
                            bundle5.putParcelable("a", new ParcelImpl(ox4Var2));
                            bundle4.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle5);
                        }
                        resultReceiver.send(0, bundle4);
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                        bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX");
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                    } else {
                        str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT");
                    }
                } catch (BadParcelableException unused2) {
                    Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
                }
                pg2VarB.f(null);
                return;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCustomAction(String str, Bundle bundle) {
        switch (this.a) {
            case 0:
                mg2 mg2Var = (mg2) this.b;
                og2 og2VarA = a();
                if (og2VarA != null) {
                    zg2.a(bundle);
                    c(og2VarA);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (bundle != null) {
                                Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                zg2.a(bundle2);
                                mg2Var.r(uri, bundle2);
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            mg2Var.s();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (bundle != null) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                zg2.a(bundle3);
                                mg2Var.t(string, bundle3);
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (bundle != null) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle4 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                zg2.a(bundle4);
                                mg2Var.u(string2, bundle4);
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (bundle != null) {
                                Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                                Bundle bundle5 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                zg2.a(bundle5);
                                mg2Var.v(uri2, bundle5);
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (bundle != null) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (bundle != null) {
                                mg2Var.E(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (bundle != null) {
                                mg2Var.F(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (bundle != null) {
                                vf3 vf3Var = (vf3) gi5.b(bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), vf3.CREATOR);
                                zg2.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                mg2Var.D(vf3Var);
                            }
                        } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            mg2Var.g(str, bundle);
                        } else if (bundle != null) {
                            mg2Var.B(bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                        }
                    } catch (BadParcelableException unused) {
                        Log.e("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                mg2 mg2Var2 = (mg2) this.b;
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    ah2.H(bundle);
                    d(pg2VarB);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            ah2.H(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                ah2.H(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                ah2.H(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                ah2.H(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE");
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE");
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                ah2.H(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                mg2Var2.f(str);
                            }
                        }
                    } catch (BadParcelableException unused2) {
                        Log.e("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onFastForward() {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    c(og2VarA);
                    ((mg2) this.b).h();
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    d(pg2VarB);
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final boolean onMediaButtonEvent(Intent intent) {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    c(og2VarA);
                    boolean zI = ((mg2) this.b).i(intent);
                    og2VarA.f(null);
                    if (zI || super.onMediaButtonEvent(intent)) {
                        return true;
                    }
                }
                return false;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    d(pg2VarB);
                    boolean zI2 = ((mg2) this.b).i(intent);
                    pg2VarB.f(null);
                    if (zI2 || super.onMediaButtonEvent(intent)) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPause() {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    c(og2VarA);
                    ((mg2) this.b).j();
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    d(pg2VarB);
                    ((mg2) this.b).j();
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlay() {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    c(og2VarA);
                    ((mg2) this.b).m();
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    d(pg2VarB);
                    ((mg2) this.b).m();
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromMediaId(String str, Bundle bundle) {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    zg2.a(bundle);
                    c(og2VarA);
                    ((mg2) this.b).p(str, bundle);
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    ah2.H(bundle);
                    d(pg2VarB);
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromSearch(String str, Bundle bundle) {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    zg2.a(bundle);
                    c(og2VarA);
                    ((mg2) this.b).q(str, bundle);
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    ah2.H(bundle);
                    d(pg2VarB);
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromUri(Uri uri, Bundle bundle) {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    zg2.a(bundle);
                    c(og2VarA);
                    ((mg2) this.b).r(uri, bundle);
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    ah2.H(bundle);
                    d(pg2VarB);
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepare() {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    c(og2VarA);
                    ((mg2) this.b).s();
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    d(pg2VarB);
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromMediaId(String str, Bundle bundle) {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    zg2.a(bundle);
                    c(og2VarA);
                    ((mg2) this.b).t(str, bundle);
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    ah2.H(bundle);
                    d(pg2VarB);
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromSearch(String str, Bundle bundle) {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    zg2.a(bundle);
                    c(og2VarA);
                    ((mg2) this.b).u(str, bundle);
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    ah2.H(bundle);
                    d(pg2VarB);
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromUri(Uri uri, Bundle bundle) {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    zg2.a(bundle);
                    c(og2VarA);
                    ((mg2) this.b).v(uri, bundle);
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    ah2.H(bundle);
                    d(pg2VarB);
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onRewind() {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    c(og2VarA);
                    ((mg2) this.b).x();
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    d(pg2VarB);
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSeekTo(long j) {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    c(og2VarA);
                    ((mg2) this.b).y(j);
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    d(pg2VarB);
                    ((mg2) this.b).y(j);
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetPlaybackSpeed(float f) {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    c(og2VarA);
                    ((mg2) this.b).B(f);
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    d(pg2VarB);
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetRating(Rating rating) {
        vf3 vf3Var;
        float f;
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    c(og2VarA);
                    mg2 mg2Var = (mg2) this.b;
                    vf3 vf3Var2 = null;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (!rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    vf3Var2 = new vf3(-1.0f, ratingStyle);
                            }
                        } else {
                            switch (ratingStyle) {
                                case 1:
                                    vf3Var = new vf3(rating.hasHeart() ? 1.0f : 0.0f, 1);
                                    break;
                                case 2:
                                    vf3Var = new vf3(rating.isThumbUp() ? 1.0f : 0.0f, 2);
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    vf3Var2 = vf3.g(rating.getStarRating(), ratingStyle);
                                    break;
                                case 6:
                                    vf3Var2 = vf3.f(rating.getPercentRating());
                                    break;
                            }
                            vf3Var2 = vf3Var;
                        }
                        vf3Var2.getClass();
                        vf3Var2.T = rating;
                    }
                    mg2Var.C(vf3Var2);
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    d(pg2VarB);
                    if (rating != null) {
                        int iB = uf3.b(rating);
                        RatingCompat ratingCompat = null;
                        if (uf3.e(rating)) {
                            switch (iB) {
                                case 1:
                                    ratingCompat = new RatingCompat(uf3.d(rating) ? 1.0f : 0.0f, 1);
                                    break;
                                case 2:
                                    ratingCompat = new RatingCompat(uf3.f(rating) ? 1.0f : 0.0f, 2);
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float fC = uf3.c(rating);
                                    if (iB == 3) {
                                        f = 3.0f;
                                    } else if (iB == 4) {
                                        f = 4.0f;
                                    } else if (iB != 5) {
                                        Log.e("Rating", "Invalid rating style (" + iB + ") for a star rating");
                                    } else {
                                        f = 5.0f;
                                    }
                                    if (fC >= 0.0f && fC <= f) {
                                        ratingCompat = new RatingCompat(fC, iB);
                                    } else {
                                        Log.e("Rating", "Trying to set out of range star-based rating");
                                    }
                                    break;
                                case 6:
                                    float fA = uf3.a(rating);
                                    if (fA >= 0.0f && fA <= 100.0f) {
                                        ratingCompat = new RatingCompat(fA, 6);
                                    } else {
                                        Log.e("Rating", "Invalid percentage-based rating value");
                                    }
                                    break;
                            }
                        } else {
                            switch (iB) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    ratingCompat = new RatingCompat(-1.0f, iB);
                                    break;
                            }
                        }
                        ratingCompat.getClass();
                    }
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToNext() {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    c(og2VarA);
                    ((mg2) this.b).G();
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    d(pg2VarB);
                    ((mg2) this.b).G();
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToPrevious() {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    c(og2VarA);
                    ((mg2) this.b).J();
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    d(pg2VarB);
                    ((mg2) this.b).J();
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToQueueItem(long j) {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    c(og2VarA);
                    ((mg2) this.b).M(j);
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    d(pg2VarB);
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onStop() {
        switch (this.a) {
            case 0:
                og2 og2VarA = a();
                if (og2VarA != null) {
                    c(og2VarA);
                    ((mg2) this.b).N();
                    og2VarA.f(null);
                    break;
                }
                break;
            default:
                pg2 pg2VarB = b();
                if (pg2VarB != null) {
                    d(pg2VarB);
                    pg2VarB.f(null);
                    break;
                }
                break;
        }
    }
}
