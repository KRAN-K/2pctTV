package androidx.mediarouter.app;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.MediaMetadata;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import defpackage.cw2;
import defpackage.ed0;
import defpackage.fe2;
import defpackage.ge2;
import defpackage.he2;
import defpackage.ie2;
import defpackage.ik5;
import defpackage.je2;
import defpackage.jf2;
import defpackage.k9;
import defpackage.ke2;
import defpackage.kk5;
import defpackage.le2;
import defpackage.s4;
import defpackage.sp5;
import defpackage.tf2;
import defpackage.tg;
import defpackage.v06;
import defpackage.vf2;
import defpackage.xd2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d extends k9 {
    public static final int g1;
    public HashSet A0;
    public SeekBar B0;
    public le2 C0;
    public tf2 D0;
    public int E0;
    public int F0;
    public int G0;
    public final int H0;
    public HashMap I0;
    public sp5 J0;
    public final ke2 K0;
    public PlaybackStateCompat L0;
    public MediaDescriptionCompat M0;
    public je2 N0;
    public Bitmap O0;
    public Uri P0;
    public boolean Q0;
    public Bitmap R0;
    public int S0;
    public boolean T0;
    public boolean U0;
    public boolean V0;
    public boolean W0;
    public final vf2 X;
    public boolean X0;
    public final xd2 Y;
    public int Y0;
    public final tf2 Z;
    public int Z0;
    public final Context a0;
    public int a1;
    public boolean b0;
    public Interpolator b1;
    public boolean c0;
    public final Interpolator c1;
    public int d0;
    public final Interpolator d1;
    public Button e0;
    public final AccessibilityManager e1;
    public Button f0;
    public final s4 f1;
    public ImageButton g0;
    public MediaRouteExpandCollapseButton h0;
    public FrameLayout i0;
    public LinearLayout j0;
    public FrameLayout k0;
    public ImageView l0;
    public TextView m0;
    public TextView n0;
    public TextView o0;
    public final boolean p0;
    public final boolean q0;
    public LinearLayout r0;
    public RelativeLayout s0;
    public LinearLayout t0;
    public View u0;
    public OverlayListView v0;
    public c w0;
    public ArrayList x0;
    public HashSet y0;
    public HashSet z0;

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
        g1 = (int) TimeUnit.SECONDS.toMillis(30L);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(Context context) {
        ContextThemeWrapper contextThemeWrapperD = kk5.d(context, true);
        int iJ = kk5.j(contextThemeWrapperD, R.attr.mediaRouteTheme);
        super(contextThemeWrapperD, iJ == 0 ? kk5.h(contextThemeWrapperD) : iJ);
        this.p0 = true;
        this.f1 = new s4(this, 18);
        Context context2 = getContext();
        this.a0 = context2;
        this.K0 = new ke2(this, 0);
        this.X = vf2.d(context2);
        this.q0 = vf2.h();
        this.Y = new xd2(this, 2);
        this.Z = vf2.g();
        q(vf2.e());
        this.H0 = context2.getResources().getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_padding_top);
        this.e1 = (AccessibilityManager) context2.getSystemService("accessibility");
        this.c1 = AnimationUtils.loadInterpolator(contextThemeWrapperD, R.interpolator.mr_linear_out_slow_in);
        this.d1 = AnimationUtils.loadInterpolator(contextThemeWrapperD, R.interpolator.mr_fast_out_slow_in);
        new AccelerateDecelerateInterpolator();
    }

    public static void p(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    public final void i(int i, View view) {
        he2 he2Var = new he2(view.getLayoutParams().height, i, 0, view);
        he2Var.setDuration(this.Y0);
        he2Var.setInterpolator(this.b1);
        view.startAnimation(he2Var);
    }

    public final boolean j() {
        return (this.M0 == null && this.L0 == null) ? false : true;
    }

    public final void k(boolean z) {
        HashSet hashSet;
        int firstVisiblePosition = this.v0.getFirstVisiblePosition();
        for (int i = 0; i < this.v0.getChildCount(); i++) {
            View childAt = this.v0.getChildAt(i);
            tf2 tf2Var = (tf2) this.w0.getItem(firstVisiblePosition + i);
            if (!z || (hashSet = this.y0) == null || !hashSet.contains(tf2Var)) {
                ((LinearLayout) childAt.findViewById(R.id.volume_item_container)).setVisibility(0);
                AnimationSet animationSet = new AnimationSet(true);
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
                alphaAnimation.setDuration(0L);
                animationSet.addAnimation(alphaAnimation);
                new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f).setDuration(0L);
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
            }
        }
        ArrayList arrayList = this.v0.R;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            cw2 cw2Var = (cw2) obj;
            cw2Var.j = true;
            cw2Var.k = true;
            v06 v06Var = cw2Var.l;
            if (v06Var != null) {
                d dVar = (d) v06Var.T;
                dVar.A0.remove((tf2) v06Var.S);
                dVar.w0.notifyDataSetChanged();
            }
        }
        if (z) {
            return;
        }
        l(false);
    }

    public final void l(boolean z) {
        this.y0 = null;
        this.z0 = null;
        this.W0 = false;
        if (this.X0) {
            this.X0 = false;
            u(z);
        }
        this.v0.setEnabled(true);
    }

    public final int m(int i, int i2) {
        return i >= i2 ? (int) (((this.d0 * i2) / i) + 0.5f) : (int) (((this.d0 * 9.0f) / 16.0f) + 0.5f);
    }

    public final int n(boolean z) {
        if (!z && this.t0.getVisibility() != 0) {
            return 0;
        }
        int paddingBottom = this.r0.getPaddingBottom() + this.r0.getPaddingTop();
        if (z) {
            paddingBottom += this.s0.getMeasuredHeight();
        }
        if (this.t0.getVisibility() == 0) {
            paddingBottom += this.t0.getMeasuredHeight();
        }
        return (z && this.t0.getVisibility() == 0) ? this.u0.getMeasuredHeight() + paddingBottom : paddingBottom;
    }

    public final boolean o() {
        tf2 tf2Var = this.Z;
        return tf2Var.e() && Collections.unmodifiableList(tf2Var.u).size() > 1;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c0 = true;
        this.X.a(jf2.c, this.Y, 2);
        q(vf2.e());
    }

    @Override // defpackage.k9, defpackage.zd, defpackage.af0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        setContentView(R.layout.mr_controller_material_dialog_b);
        findViewById(android.R.id.button3).setVisibility(8);
        ie2 ie2Var = new ie2(this, 0);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mr_expandable_area);
        this.i0 = frameLayout;
        frameLayout.setOnClickListener(new ie2(this, 1));
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mr_dialog_area);
        this.j0 = linearLayout;
        linearLayout.setOnClickListener(new fe2());
        Context context = this.a0;
        int i = kk5.i(context, R.attr.colorPrimary);
        if (ed0.c(i, kk5.i(context, android.R.attr.colorBackground)) < 3.0d) {
            i = kk5.i(context, R.attr.colorAccent);
        }
        Button button = (Button) findViewById(android.R.id.button2);
        this.e0 = button;
        button.setText(R.string.mr_controller_disconnect);
        this.e0.setTextColor(i);
        this.e0.setOnClickListener(ie2Var);
        Button button2 = (Button) findViewById(android.R.id.button1);
        this.f0 = button2;
        button2.setText(R.string.mr_controller_stop_casting);
        this.f0.setTextColor(i);
        this.f0.setOnClickListener(ie2Var);
        this.o0 = (TextView) findViewById(R.id.mr_name);
        ((ImageButton) findViewById(R.id.mr_close)).setOnClickListener(ie2Var);
        this.k0 = (FrameLayout) findViewById(R.id.mr_default_control);
        ie2 ie2Var2 = new ie2(this, 2);
        ImageView imageView = (ImageView) findViewById(R.id.mr_art);
        this.l0 = imageView;
        imageView.setOnClickListener(ie2Var2);
        findViewById(R.id.mr_control_title_container).setOnClickListener(ie2Var2);
        this.r0 = (LinearLayout) findViewById(R.id.mr_media_main_control);
        this.u0 = findViewById(R.id.mr_control_divider);
        this.s0 = (RelativeLayout) findViewById(R.id.mr_playback_control);
        this.m0 = (TextView) findViewById(R.id.mr_control_title);
        this.n0 = (TextView) findViewById(R.id.mr_control_subtitle);
        ImageButton imageButton = (ImageButton) findViewById(R.id.mr_control_playback_ctrl);
        this.g0 = imageButton;
        imageButton.setOnClickListener(ie2Var);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.mr_volume_control);
        this.t0 = linearLayout2;
        linearLayout2.setVisibility(8);
        SeekBar seekBar = (SeekBar) findViewById(R.id.mr_volume_slider);
        this.B0 = seekBar;
        tf2 tf2Var = this.Z;
        seekBar.setTag(tf2Var);
        le2 le2Var = new le2(this);
        this.C0 = le2Var;
        this.B0.setOnSeekBarChangeListener(le2Var);
        this.v0 = (OverlayListView) findViewById(R.id.mr_volume_group_list);
        this.x0 = new ArrayList();
        c cVar = new c(this, this.v0.getContext(), this.x0);
        this.w0 = cVar;
        this.v0.setAdapter((ListAdapter) cVar);
        this.A0 = new HashSet();
        LinearLayout linearLayout3 = this.r0;
        OverlayListView overlayListView = this.v0;
        boolean zO = o();
        int i2 = kk5.i(context, R.attr.colorPrimary);
        int i3 = kk5.i(context, R.attr.colorPrimaryDark);
        if (zO && kk5.e(context) == -570425344) {
            i3 = i2;
            i2 = -1;
        }
        linearLayout3.setBackgroundColor(i2);
        overlayListView.setBackgroundColor(i3);
        linearLayout3.setTag(Integer.valueOf(i2));
        overlayListView.setTag(Integer.valueOf(i3));
        MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) this.B0;
        LinearLayout linearLayout4 = this.r0;
        int iE = kk5.e(context);
        if (Color.alpha(iE) != 255) {
            iE = ed0.f(iE, ((Integer) linearLayout4.getTag()).intValue());
        }
        mediaRouteVolumeSlider.a(iE, iE);
        HashMap map = new HashMap();
        this.I0 = map;
        map.put(tf2Var, this.B0);
        MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) findViewById(R.id.mr_group_expand_collapse);
        this.h0 = mediaRouteExpandCollapseButton;
        mediaRouteExpandCollapseButton.c0 = new ie2(this, 3);
        this.b1 = this.V0 ? this.c1 : this.d1;
        this.Y0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_animation_duration_ms);
        this.Z0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_fade_in_duration_ms);
        this.a1 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_fade_out_duration_ms);
        this.b0 = true;
        t();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.X.i(this.Y);
        q(null);
        this.c0 = false;
        super.onDetachedFromWindow();
    }

    @Override // defpackage.k9, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 25 && i != 24) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.q0 || !this.V0) {
            this.Z.k(i == 25 ? -1 : 1);
        }
        return true;
    }

    @Override // defpackage.k9, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 25 || i == 24) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    public final void q(MediaSessionCompat$Token mediaSessionCompat$Token) {
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel;
        PlaybackStateCompat playbackStateCompatE;
        sp5 sp5Var = this.J0;
        ke2 ke2Var = this.K0;
        if (sp5Var != null) {
            sp5Var.o(ke2Var);
            this.J0 = null;
        }
        if (mediaSessionCompat$Token != null && this.c0) {
            sp5 sp5Var2 = new sp5(this.a0, mediaSessionCompat$Token);
            this.J0 = sp5Var2;
            sp5Var2.l(ke2Var);
            MediaMetadata metadata = ((android.support.v4.media.session.b) this.J0.R).a.getMetadata();
            if (metadata != null) {
                tg tgVar = MediaMetadataCompat.U;
                Parcel parcelObtain = Parcel.obtain();
                metadata.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                mediaMetadataCompatCreateFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(parcelObtain);
                parcelObtain.recycle();
                mediaMetadataCompatCreateFromParcel.S = metadata;
            } else {
                mediaMetadataCompatCreateFromParcel = null;
            }
            this.M0 = mediaMetadataCompatCreateFromParcel == null ? null : mediaMetadataCompatCreateFromParcel.d();
            android.support.v4.media.session.b bVar = (android.support.v4.media.session.b) this.J0.R;
            MediaSessionCompat$Token mediaSessionCompat$Token2 = bVar.e;
            if (mediaSessionCompat$Token2.d() != null) {
                try {
                    playbackStateCompatE = mediaSessionCompat$Token2.d().e();
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", e);
                    PlaybackState playbackState = bVar.a.getPlaybackState();
                    playbackStateCompatE = playbackState != null ? PlaybackStateCompat.d(playbackState) : null;
                }
            } else {
                PlaybackState playbackState2 = bVar.a.getPlaybackState();
                playbackStateCompatE = playbackState2 != null ? PlaybackStateCompat.d(playbackState2) : null;
            }
            this.L0 = playbackStateCompatE;
            s();
            r(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x015e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0169  */
    /* JADX WARN: Code duplicated, block: B:109:0x0174  */
    /* JADX WARN: Code duplicated, block: B:110:0x0176  */
    /* JADX WARN: Code duplicated, block: B:112:0x0179  */
    /* JADX WARN: Code duplicated, block: B:113:0x0180  */
    /* JADX WARN: Code duplicated, block: B:114:0x0182  */
    /* JADX WARN: Code duplicated, block: B:116:0x018d  */
    /* JADX WARN: Code duplicated, block: B:117:0x018f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0192  */
    /* JADX WARN: Code duplicated, block: B:120:0x0199  */
    /* JADX WARN: Code duplicated, block: B:121:0x019b  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:90:0x013f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0141  */
    /* JADX WARN: Code duplicated, block: B:94:0x0149  */
    /* JADX WARN: Code duplicated, block: B:95:0x014b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0153  */
    public final void r(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int i2;
        PlaybackStateCompat playbackStateCompat;
        int i3;
        boolean z5;
        Context context;
        int i4;
        int i5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9 = true;
        if (this.D0 != null) {
            this.T0 = true;
            this.U0 = z | this.U0;
            return;
        }
        this.T0 = false;
        this.U0 = false;
        tf2 tf2Var = this.Z;
        if (!tf2Var.g() || tf2Var.d()) {
            dismiss();
            return;
        }
        if (this.b0) {
            this.o0.setText(tf2Var.d);
            this.e0.setVisibility(tf2Var.i ? 0 : 8);
            if (this.Q0) {
                Bitmap bitmap = this.R0;
                if (bitmap == null || !bitmap.isRecycled()) {
                    this.l0.setImageBitmap(this.R0);
                    this.l0.setBackgroundColor(this.S0);
                } else {
                    Objects.toString(this.R0);
                }
                this.Q0 = false;
                this.R0 = null;
                this.S0 = 0;
            }
            boolean z10 = this.q0;
            if (!z10 && o()) {
                this.t0.setVisibility(8);
                this.V0 = true;
                this.v0.setVisibility(0);
                this.b1 = this.V0 ? this.c1 : this.d1;
                u(false);
            } else if (!this.V0 || z10) {
                if (this.p0) {
                    if (((!tf2Var.e() || vf2.h()) ? tf2Var.n : 0) == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                if (!z2) {
                    this.t0.setVisibility(8);
                } else if (this.t0.getVisibility() == 8) {
                    this.t0.setVisibility(0);
                    this.B0.setMax(tf2Var.p);
                    this.B0.setProgress(tf2Var.o);
                    this.h0.setVisibility(o() ? 0 : 8);
                }
            } else {
                this.t0.setVisibility(8);
            }
            if (j()) {
                MediaDescriptionCompat mediaDescriptionCompat = this.M0;
                CharSequence charSequence = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.S;
                boolean zIsEmpty = TextUtils.isEmpty(charSequence);
                MediaDescriptionCompat mediaDescriptionCompat2 = this.M0;
                CharSequence charSequence2 = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.T : null;
                boolean zIsEmpty2 = TextUtils.isEmpty(charSequence2);
                if (tf2Var.q != -1) {
                    this.m0.setText(R.string.mr_controller_casting_screen);
                } else {
                    PlaybackStateCompat playbackStateCompat2 = this.L0;
                    if (playbackStateCompat2 == null || playbackStateCompat2.R == 0) {
                        this.m0.setText(R.string.mr_controller_no_media_selected);
                    } else {
                        if (zIsEmpty && zIsEmpty2) {
                            this.m0.setText(R.string.mr_controller_no_info_available);
                        } else {
                            if (zIsEmpty) {
                                z3 = false;
                            } else {
                                this.m0.setText(charSequence);
                                z3 = true;
                            }
                            if (zIsEmpty2) {
                                z4 = false;
                            } else {
                                this.n0.setText(charSequence2);
                                z4 = true;
                            }
                        }
                        TextView textView = this.m0;
                        if (z3) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        textView.setVisibility(i);
                        TextView textView2 = this.n0;
                        if (z4) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        textView2.setVisibility(i2);
                        playbackStateCompat = this.L0;
                        if (playbackStateCompat != null) {
                            i3 = playbackStateCompat.R;
                            if (i3 != 6 || i3 == 3) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            context = this.g0.getContext();
                            if (!z5) {
                                if ((this.L0.V & 514) != 0) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    i4 = R.attr.mediaRoutePauseDrawable;
                                    i5 = R.string.mr_controller_pause;
                                } else if (!z5) {
                                    if ((this.L0.V & 1) != 0) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (z7) {
                                        i4 = R.attr.mediaRouteStopDrawable;
                                        i5 = R.string.mr_controller_stop;
                                    } else if (z5) {
                                        z9 = false;
                                        i4 = 0;
                                        i5 = 0;
                                    } else {
                                        if ((this.L0.V & 516) != 0) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        if (z6) {
                                            i4 = R.attr.mediaRoutePlayDrawable;
                                            i5 = R.string.mr_controller_play;
                                        } else {
                                            z9 = false;
                                            i4 = 0;
                                            i5 = 0;
                                        }
                                    }
                                } else if (z5) {
                                    z9 = false;
                                    i4 = 0;
                                    i5 = 0;
                                } else {
                                    if ((this.L0.V & 516) != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        i4 = R.attr.mediaRoutePlayDrawable;
                                        i5 = R.string.mr_controller_play;
                                    } else {
                                        z9 = false;
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                }
                            } else if (!z5) {
                                if ((this.L0.V & 1) != 0) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (z7) {
                                    i4 = R.attr.mediaRouteStopDrawable;
                                    i5 = R.string.mr_controller_stop;
                                } else if (z5) {
                                    z9 = false;
                                    i4 = 0;
                                    i5 = 0;
                                } else {
                                    if ((this.L0.V & 516) != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        i4 = R.attr.mediaRoutePlayDrawable;
                                        i5 = R.string.mr_controller_play;
                                    } else {
                                        z9 = false;
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                }
                            } else if (z5) {
                                z9 = false;
                                i4 = 0;
                                i5 = 0;
                            } else {
                                if ((this.L0.V & 516) != 0) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (z6) {
                                    i4 = R.attr.mediaRoutePlayDrawable;
                                    i5 = R.string.mr_controller_play;
                                } else {
                                    z9 = false;
                                    i4 = 0;
                                    i5 = 0;
                                }
                            }
                            this.g0.setVisibility(z9 ? 0 : 8);
                            if (z9) {
                                this.g0.setImageResource(kk5.j(context, i4));
                                this.g0.setContentDescription(context.getResources().getText(i5));
                            }
                        }
                    }
                }
                z4 = false;
                z3 = true;
                TextView textView3 = this.m0;
                if (z3) {
                    i = 0;
                } else {
                    i = 8;
                }
                textView3.setVisibility(i);
                TextView textView4 = this.n0;
                if (z4) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                textView4.setVisibility(i2);
                playbackStateCompat = this.L0;
                if (playbackStateCompat != null) {
                    i3 = playbackStateCompat.R;
                    if (i3 != 6) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    context = this.g0.getContext();
                    if (!z5) {
                        if ((this.L0.V & 514) != 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            i4 = R.attr.mediaRoutePauseDrawable;
                            i5 = R.string.mr_controller_pause;
                        } else if (!z5) {
                            if ((this.L0.V & 1) != 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (z7) {
                                i4 = R.attr.mediaRouteStopDrawable;
                                i5 = R.string.mr_controller_stop;
                            } else if (z5) {
                                z9 = false;
                                i4 = 0;
                                i5 = 0;
                            } else {
                                if ((this.L0.V & 516) != 0) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (z6) {
                                    i4 = R.attr.mediaRoutePlayDrawable;
                                    i5 = R.string.mr_controller_play;
                                } else {
                                    z9 = false;
                                    i4 = 0;
                                    i5 = 0;
                                }
                            }
                        } else if (z5) {
                            z9 = false;
                            i4 = 0;
                            i5 = 0;
                        } else {
                            if ((this.L0.V & 516) != 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                i4 = R.attr.mediaRoutePlayDrawable;
                                i5 = R.string.mr_controller_play;
                            } else {
                                z9 = false;
                                i4 = 0;
                                i5 = 0;
                            }
                        }
                    } else if (!z5) {
                        if ((this.L0.V & 1) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z7) {
                            i4 = R.attr.mediaRouteStopDrawable;
                            i5 = R.string.mr_controller_stop;
                        } else if (z5) {
                            z9 = false;
                            i4 = 0;
                            i5 = 0;
                        } else {
                            if ((this.L0.V & 516) != 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                i4 = R.attr.mediaRoutePlayDrawable;
                                i5 = R.string.mr_controller_play;
                            } else {
                                z9 = false;
                                i4 = 0;
                                i5 = 0;
                            }
                        }
                    } else if (z5) {
                        z9 = false;
                        i4 = 0;
                        i5 = 0;
                    } else {
                        if ((this.L0.V & 516) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            i4 = R.attr.mediaRoutePlayDrawable;
                            i5 = R.string.mr_controller_play;
                        } else {
                            z9 = false;
                            i4 = 0;
                            i5 = 0;
                        }
                    }
                    this.g0.setVisibility(z9 ? 0 : 8);
                    if (z9) {
                        this.g0.setImageResource(kk5.j(context, i4));
                        this.g0.setContentDescription(context.getResources().getText(i5));
                    }
                }
            }
            u(z);
        }
    }

    public final void s() {
        MediaDescriptionCompat mediaDescriptionCompat = this.M0;
        Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.V;
        Uri uri = mediaDescriptionCompat != null ? mediaDescriptionCompat.W : null;
        je2 je2Var = this.N0;
        Bitmap bitmap2 = je2Var == null ? this.O0 : je2Var.a;
        Uri uri2 = je2Var == null ? this.P0 : je2Var.b;
        if (bitmap2 == bitmap) {
            if (bitmap2 != null) {
                return;
            }
            if (uri2 != null && uri2.equals(uri)) {
                return;
            }
            if (uri2 == null && uri == null) {
                return;
            }
        }
        if (!o() || this.q0) {
            je2 je2Var2 = this.N0;
            if (je2Var2 != null) {
                je2Var2.cancel(true);
            }
            je2 je2Var3 = new je2(this);
            this.N0 = je2Var3;
            je2Var3.execute(new Void[0]);
        }
    }

    public final void t() {
        Context context = this.a0;
        int iA = ik5.a(context);
        getWindow().setLayout(iA, -2);
        View decorView = getWindow().getDecorView();
        this.d0 = (iA - decorView.getPaddingLeft()) - decorView.getPaddingRight();
        Resources resources = context.getResources();
        this.E0 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_item_icon_size);
        this.F0 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_item_height);
        this.G0 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_max_height);
        this.O0 = null;
        this.P0 = null;
        s();
        r(false);
    }

    public final void u(boolean z) {
        this.k0.requestLayout();
        this.k0.getViewTreeObserver().addOnGlobalLayoutListener(new ge2(this, z));
    }

    public final void v(boolean z) {
        int i = 0;
        this.u0.setVisibility((this.t0.getVisibility() == 0 && z) ? 0 : 8);
        LinearLayout linearLayout = this.r0;
        if (this.t0.getVisibility() == 8 && !z) {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }
}
