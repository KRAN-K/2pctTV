package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qj {
    public final AudioManager a;
    public final pj b;
    public d71 c;
    public ui d;
    public int e;
    public int f;
    public float g = 1.0f;
    public AudioFocusRequest h;

    public qj(PlayerActivity playerActivity, Handler handler, d71 d71Var) {
        AudioManager audioManager = (AudioManager) playerActivity.getApplicationContext().getSystemService("audio");
        audioManager.getClass();
        this.a = audioManager;
        this.c = d71Var;
        this.b = new pj(this, handler);
        this.e = 0;
    }

    public final void a() {
        int i = this.e;
        if (i == 1 || i == 0) {
            return;
        }
        int i2 = lw4.a;
        AudioManager audioManager = this.a;
        if (i2 < 26) {
            audioManager.abandonAudioFocus(this.b);
            return;
        }
        AudioFocusRequest audioFocusRequest = this.h;
        if (audioFocusRequest != null) {
            audioManager.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public final void b(ui uiVar) {
        int i;
        if (lw4.a(this.d, uiVar)) {
            return;
        }
        this.d = uiVar;
        if (uiVar != null) {
            int i2 = uiVar.c;
            i = 3;
            switch (i2) {
                case 0:
                    qi5.g("Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                    i = 1;
                    break;
                case 1:
                case 14:
                    i = 1;
                    break;
                case 2:
                case 4:
                    i = 2;
                    break;
                case 3:
                    i = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 12:
                case 13:
                    break;
                case 11:
                    if (uiVar.a == 1) {
                        i = 2;
                    }
                    break;
                case 15:
                default:
                    cd2.w(i2, "Unidentified audio usage: ");
                    i = 0;
                    break;
                case 16:
                    i = 4;
                    break;
            }
        } else {
            i = 0;
        }
        this.f = i;
        r26.b("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i == 1 || i == 0);
    }

    public final void c(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        float f = i == 4 ? 0.2f : 1.0f;
        if (this.g == f) {
            return;
        }
        this.g = f;
        d71 d71Var = this.c;
        if (d71Var != null) {
            g71 g71Var = d71Var.R;
            g71Var.w1(1, 2, Float.valueOf(g71Var.U0 * g71Var.t0.g));
        }
    }

    public final int d(int i, boolean z) {
        int iRequestAudioFocus;
        AudioFocusRequest.Builder builderJ;
        int i2 = 0;
        z = false;
        boolean z2 = false;
        if (i == 1 || this.f != 1) {
            a();
            c(0);
            return 1;
        }
        if (!z) {
            int i3 = this.e;
            if (i3 == 1) {
                return -1;
            }
            if (i3 == 3) {
                return 0;
            }
        } else if (this.e != 2) {
            int i4 = lw4.a;
            AudioManager audioManager = this.a;
            pj pjVar = this.b;
            if (i4 >= 26) {
                AudioFocusRequest audioFocusRequest = this.h;
                if (audioFocusRequest == null) {
                    if (audioFocusRequest == null) {
                        r2.s();
                        builderJ = r2.f(this.f);
                    } else {
                        r2.s();
                        builderJ = r2.j(this.h);
                    }
                    ui uiVar = this.d;
                    if (uiVar != null && uiVar.a == 1) {
                        z2 = true;
                    }
                    uiVar.getClass();
                    this.h = builderJ.setAudioAttributes((AudioAttributes) uiVar.b().S).setWillPauseWhenDucked(z2).setOnAudioFocusChangeListener(pjVar).build();
                }
                iRequestAudioFocus = audioManager.requestAudioFocus(this.h);
            } else {
                ui uiVar2 = this.d;
                uiVar2.getClass();
                int i5 = uiVar2.c;
                if (i5 != 13) {
                    switch (i5) {
                        case 2:
                            break;
                        case 3:
                            i2 = 8;
                            break;
                        case 4:
                            i2 = 4;
                            break;
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            i2 = 5;
                            break;
                        case 6:
                            i2 = 2;
                            break;
                        default:
                            i2 = 3;
                            break;
                    }
                } else {
                    i2 = 1;
                }
                iRequestAudioFocus = audioManager.requestAudioFocus(pjVar, i2, this.f);
            }
            if (iRequestAudioFocus == 1) {
                c(2);
                return 1;
            }
            c(1);
            return -1;
        }
        return 1;
    }
}
