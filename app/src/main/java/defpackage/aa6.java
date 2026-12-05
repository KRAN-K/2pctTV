package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class aa6 {
    public static Drawable a(Context context, int i) {
        String string;
        Object objA;
        Character chC;
        Object objA2;
        Drawable drawable;
        if (!j93.a.z(context)) {
            return null;
        }
        ic3 ic3Var = ic3.a;
        List listE = ic3.e(context);
        xb3 xb3VarA = ic3.a(context);
        if (xb3VarA != null) {
            String str = xb3VarA.c;
            if (listE.size() > 1 || !c24.J(str)) {
                Bitmap bitmapA = ob3.a(context, xb3VarA);
                if (bitmapA != null) {
                    ln3 ln3Var = new ln3(context.getResources(), bitmapA);
                    ln3Var.b();
                    return ln3Var;
                }
                List list = tb3.a;
                int iC = tb3.c(xb3VarA.a, str);
                int i2 = i < 1 ? 1 : i;
                try {
                    Drawable drawableB = gj0.b(context, iC);
                    if (drawableB == null) {
                        drawable = null;
                    } else {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
                        xv1.e(bitmapCreateBitmap, "createBitmap(...)");
                        drawableB.setBounds(0, 0, i2, i2);
                        drawableB.draw(new Canvas(bitmapCreateBitmap));
                        ln3 ln3Var2 = new ln3(context.getResources(), bitmapCreateBitmap);
                        ln3Var2.b();
                        objA2 = ln3Var2;
                        boolean z = objA2 instanceof dm3;
                        Object obj = objA2;
                        if (z) {
                            obj = null;
                        }
                        drawable = (Drawable) obj;
                    }
                } catch (Throwable th) {
                    objA2 = o56.a(th);
                }
                if (drawable != null) {
                    return drawable;
                }
            }
        }
        j93 j93Var = j93.a;
        String strI0 = j93Var.i0(context);
        if (strI0 == null || (chC = c24.C(strI0)) == null || (string = Character.valueOf(Character.toUpperCase(chC.charValue())).toString()) == null) {
            string = "?";
        }
        String strA = j93Var.a(context);
        if (strA != null && strA.length() != 0) {
            try {
                byte[] bArrDecode = Base64.decode(strA, 0);
                objA = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            } catch (Throwable th2) {
                objA = o56.a(th2);
            }
            Bitmap bitmap = (Bitmap) (objA instanceof dm3 ? null : objA);
            if (bitmap != null) {
                ln3 ln3Var3 = new ln3(context.getResources(), bitmap);
                ln3Var3.b();
                return ln3Var3;
            }
        }
        if (i < 1) {
            i = 1;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        xv1.e(bitmapCreateBitmap2, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        float f = i;
        float f2 = f / 2.0f;
        Paint paint = new Paint(1);
        paint.setColor(hj0.a(context, R.color.tv_text_primary));
        canvas.drawCircle(f2, f2, f2, paint);
        Paint paint2 = new Paint(1);
        paint2.setColor(hj0.a(context, R.color.tv_text_on_light));
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setTextSize(f * 0.52f);
        paint2.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
        canvas.drawText(string, f2, f2 - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint2);
        return new BitmapDrawable(context.getResources(), bitmapCreateBitmap2);
    }

    public static void b(Activity activity) {
        xv1.f(activity, "act");
        float f = activity.getResources().getDisplayMetrics().density;
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) (210 * f)));
        imageView.setBackgroundColor(Color.parseColor("#111114"));
        if (c96.c(activity)) {
            DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
            int iMin = (int) Math.min(displayMetrics.heightPixels * 0.5f, displayMetrics.widthPixels * 0.4f);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iMin, iMin);
            layoutParams.gravity = 1;
            imageView.setLayoutParams(layoutParams);
            imageView.setBackgroundColor(0);
        }
        View view = new View(activity);
        view.setBackgroundColor(Color.parseColor("#C8102F"));
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) (3 * f)));
        TextView textView = new TextView(activity);
        textView.setText(activity.getString(R.string.super_milan_mode));
        textView.setTextSize(17.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setLetterSpacing(0.15f);
        int i = (int) (20 * f);
        textView.setPadding(i, (int) (18 * f), i, (int) (f * 12));
        textView.setAlpha(0.0f);
        textView.setScaleX(0.75f);
        textView.setScaleY(0.75f);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(Color.parseColor("#0E0E10"));
        linearLayout.addView(imageView);
        linearLayout.addView(view);
        linearLayout.addView(textView);
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            AssetFileDescriptor assetFileDescriptorOpenFd = activity.getAssets().openFd("french-meme-song.mp3");
            xv1.e(assetFileDescriptorOpenFd, "openFd(...)");
            mediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
            assetFileDescriptorOpenFd.close();
            mediaPlayer.setLooping(true);
            mediaPlayer.prepare();
        } catch (Exception unused) {
        }
        k9 k9VarCreate = new j9(activity).setView(linearLayout).setPositiveButton(R.string.dismiss, null).create();
        xv1.e(k9VarCreate, "create(...)");
        k9VarCreate.setCancelable(false);
        k9VarCreate.setCanceledOnTouchOutside(false);
        k9VarCreate.setOnShowListener(new q01(mediaPlayer, textView, k9VarCreate));
        k9VarCreate.show();
        new Thread(new mz0(activity, imageView, 1)).start();
    }
}
