package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.b;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class df2 extends zd {
    public static final /* synthetic */ int K0 = 0;
    public sp5 A0;
    public final ke2 B0;
    public MediaDescriptionCompat C0;
    public ye2 D0;
    public Bitmap E0;
    public Uri F0;
    public boolean G0;
    public Bitmap H0;
    public int I0;
    public final boolean J0;
    public final vf2 W;
    public final xd2 X;
    public jf2 Y;
    public tf2 Z;
    public final ArrayList a0;
    public final ArrayList b0;
    public final ArrayList c0;
    public final ArrayList d0;
    public final Context e0;
    public boolean f0;
    public boolean g0;
    public long h0;
    public final sh i0;
    public RecyclerView j0;
    public cf2 k0;
    public f53 l0;
    public HashMap m0;
    public tf2 n0;
    public HashMap o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public ImageButton s0;
    public Button t0;
    public ImageView u0;
    public View v0;
    public ImageView w0;
    public TextView x0;
    public TextView y0;
    public String z0;

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public df2(Context context) {
        ContextThemeWrapper contextThemeWrapperD = kk5.d(context, false);
        int iJ = kk5.j(contextThemeWrapperD, R.attr.mediaRouteTheme);
        super(contextThemeWrapperD, iJ == 0 ? kk5.h(contextThemeWrapperD) : iJ);
        this.Y = jf2.c;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.i0 = new sh(this, 6);
        Context context2 = getContext();
        this.e0 = context2;
        this.W = vf2.d(context2);
        this.J0 = vf2.h();
        this.X = new xd2(this, 4);
        this.Z = vf2.g();
        this.B0 = new ke2(this, 1);
        i(vf2.e());
    }

    public final void g(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            tf2 tf2Var = (tf2) list.get(size);
            if (tf2Var.d() || !tf2Var.g || !tf2Var.h(this.Y) || this.Z == tf2Var) {
                list.remove(size);
            }
        }
    }

    public final void h() {
        MediaDescriptionCompat mediaDescriptionCompat = this.C0;
        Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.V;
        Uri uri = mediaDescriptionCompat != null ? mediaDescriptionCompat.W : null;
        ye2 ye2Var = this.D0;
        Bitmap bitmap2 = ye2Var == null ? this.E0 : ye2Var.a;
        Uri uri2 = ye2Var == null ? this.F0 : ye2Var.b;
        if (bitmap2 != bitmap || (bitmap2 == null && !Objects.equals(uri2, uri))) {
            ye2 ye2Var2 = this.D0;
            if (ye2Var2 != null) {
                ye2Var2.cancel(true);
            }
            ye2 ye2Var3 = new ye2(this);
            this.D0 = ye2Var3;
            ye2Var3.execute(new Void[0]);
        }
    }

    public final void i(MediaSessionCompat$Token mediaSessionCompat$Token) {
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel;
        sp5 sp5Var = this.A0;
        ke2 ke2Var = this.B0;
        if (sp5Var != null) {
            sp5Var.o(ke2Var);
            this.A0 = null;
        }
        if (mediaSessionCompat$Token != null && this.g0) {
            sp5 sp5Var2 = new sp5(this.e0, mediaSessionCompat$Token);
            this.A0 = sp5Var2;
            sp5Var2.l(ke2Var);
            MediaMetadata metadata = ((b) this.A0.R).a.getMetadata();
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
            this.C0 = mediaMetadataCompatCreateFromParcel != null ? mediaMetadataCompatCreateFromParcel.d() : null;
            h();
            l();
        }
    }

    public final void j(jf2 jf2Var) {
        if (jf2Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.Y.equals(jf2Var)) {
            return;
        }
        this.Y = jf2Var;
        if (this.g0) {
            vf2 vf2Var = this.W;
            xd2 xd2Var = this.X;
            vf2Var.i(xd2Var);
            vf2Var.a(jf2Var, xd2Var, 1);
            m();
        }
    }

    public final void k() {
        Context context = this.e0;
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : ik5.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        this.E0 = null;
        this.F0 = null;
        h();
        l();
        n();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    public final void l() {
        Bitmap bitmap;
        if ((this.n0 != null || this.p0) ? true : !this.f0) {
            this.r0 = true;
            return;
        }
        this.r0 = false;
        if (!this.Z.g() || this.Z.d()) {
            dismiss();
        }
        if (this.G0) {
            Bitmap bitmap2 = this.H0;
            if ((bitmap2 != null && bitmap2.isRecycled()) || this.H0 == null) {
                bitmap = this.H0;
                if (bitmap == null && bitmap.isRecycled()) {
                    Objects.toString(this.H0);
                }
                this.w0.setVisibility(8);
                this.v0.setVisibility(8);
                this.u0.setImageBitmap(null);
            } else {
                this.w0.setVisibility(0);
                this.w0.setImageBitmap(this.H0);
                this.w0.setBackgroundColor(this.I0);
                this.v0.setVisibility(0);
                Bitmap bitmap3 = this.H0;
                RenderScript renderScriptCreate = RenderScript.create(this.e0);
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap3);
                Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
                ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                scriptIntrinsicBlurCreate.setRadius(10.0f);
                scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
                Bitmap bitmapCopy = bitmap3.copy(bitmap3.getConfig(), true);
                allocationCreateTyped.copyTo(bitmapCopy);
                allocationCreateFromBitmap.destroy();
                allocationCreateTyped.destroy();
                scriptIntrinsicBlurCreate.destroy();
                renderScriptCreate.destroy();
                this.u0.setImageBitmap(bitmapCopy);
            }
        } else {
            bitmap = this.H0;
            if (bitmap == null && bitmap.isRecycled()) {
                Objects.toString(this.H0);
            }
            this.w0.setVisibility(8);
            this.v0.setVisibility(8);
            this.u0.setImageBitmap(null);
        }
        this.G0 = false;
        this.H0 = null;
        this.I0 = 0;
        MediaDescriptionCompat mediaDescriptionCompat = this.C0;
        CharSequence charSequence = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.S;
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        MediaDescriptionCompat mediaDescriptionCompat2 = this.C0;
        CharSequence charSequence2 = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.T : null;
        boolean zIsEmpty2 = TextUtils.isEmpty(charSequence2);
        if (zIsEmpty) {
            this.x0.setText(this.z0);
        } else {
            this.x0.setText(charSequence);
        }
        if (zIsEmpty2) {
            this.y0.setVisibility(8);
        } else {
            this.y0.setText(charSequence2);
            this.y0.setVisibility(0);
        }
    }

    public final void m() {
        ArrayList arrayList = this.a0;
        arrayList.clear();
        ArrayList arrayList2 = this.b0;
        arrayList2.clear();
        ArrayList arrayList3 = this.c0;
        arrayList3.clear();
        arrayList.addAll(Collections.unmodifiableList(this.Z.u));
        sf2 sf2Var = this.Z.a;
        sf2Var.getClass();
        vf2.b();
        for (tf2 tf2Var : Collections.unmodifiableList(sf2Var.b)) {
            qd1 qd1VarB = this.Z.b(tf2Var);
            if (qd1VarB != null) {
                ef2 ef2Var = (ef2) qd1VarB.S;
                if (ef2Var != null && ef2Var.d) {
                    arrayList2.add(tf2Var);
                }
                if (ef2Var != null && ef2Var.e) {
                    arrayList3.add(tf2Var);
                }
            }
        }
        g(arrayList2);
        g(arrayList3);
        be2 be2Var = be2.U;
        Collections.sort(arrayList, be2Var);
        Collections.sort(arrayList2, be2Var);
        Collections.sort(arrayList3, be2Var);
        this.k0.d();
    }

    public final void n() {
        if (this.g0) {
            if (SystemClock.uptimeMillis() - this.h0 < 300) {
                sh shVar = this.i0;
                shVar.removeMessages(1);
                shVar.sendEmptyMessageAtTime(1, this.h0 + 300);
                return;
            }
            if ((this.n0 != null || this.p0) ? true : !this.f0) {
                this.q0 = true;
                return;
            }
            this.q0 = false;
            if (!this.Z.g() || this.Z.d()) {
                dismiss();
            }
            this.h0 = SystemClock.uptimeMillis();
            this.k0.c();
        }
    }

    public final void o() {
        if (this.q0) {
            n();
        }
        if (this.r0) {
            l();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g0 = true;
        this.W.a(this.Y, this.X, 1);
        m();
        i(vf2.e());
    }

    @Override // defpackage.zd, defpackage.af0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_cast_dialog);
        View decorView = getWindow().getDecorView();
        Context context = this.e0;
        decorView.setBackgroundColor(hj0.a(context, kk5.k(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        ImageButton imageButton = (ImageButton) findViewById(R.id.mr_cast_close_button);
        this.s0 = imageButton;
        imageButton.setColorFilter(-1);
        this.s0.setOnClickListener(new xe2(this, 0));
        Button button = (Button) findViewById(R.id.mr_cast_stop_button);
        this.t0 = button;
        button.setTextColor(-1);
        this.t0.setOnClickListener(new xe2(this, 1));
        this.k0 = new cf2(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_cast_list);
        this.j0 = recyclerView;
        recyclerView.setAdapter(this.k0);
        this.j0.setLayoutManager(new LinearLayoutManager(1));
        this.l0 = new f53(this, 2);
        this.m0 = new HashMap();
        this.o0 = new HashMap();
        this.u0 = (ImageView) findViewById(R.id.mr_cast_meta_background);
        this.v0 = findViewById(R.id.mr_cast_meta_black_scrim);
        this.w0 = (ImageView) findViewById(R.id.mr_cast_meta_art);
        TextView textView = (TextView) findViewById(R.id.mr_cast_meta_title);
        this.x0 = textView;
        textView.setTextColor(-1);
        TextView textView2 = (TextView) findViewById(R.id.mr_cast_meta_subtitle);
        this.y0 = textView2;
        textView2.setTextColor(-1);
        this.z0 = context.getResources().getString(R.string.mr_cast_dialog_title_view_placeholder);
        this.f0 = true;
        k();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g0 = false;
        this.W.i(this.X);
        this.i0.removeCallbacksAndMessages(null);
        i(null);
    }
}
