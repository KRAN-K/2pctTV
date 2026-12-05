package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ql3 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    public static Typeface a(Context context, int i, TypedValue typedValue, int i2, h56 h56Var, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i3 = typedValue.assetCookie;
            ei eiVar = ht4.b;
            Typeface typeface = (Typeface) eiVar.d(ht4.b(resources, i, string, i3, i2));
            if (typeface != null) {
                if (h56Var != null) {
                    new Handler(Looper.getMainLooper()).post(new mz0(h56Var, typeface, 26));
                }
                typefaceA = typeface;
            } else if (!z2) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        yb1 yb1VarB = ub6.b(resources.getXml(i), resources);
                        if (yb1VarB == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (h56Var != null) {
                                h56Var.e(-3);
                            }
                        } else {
                            typefaceA = ht4.a(context, yb1VarB, resources, i, string, typedValue.assetCookie, i2, h56Var, z);
                        }
                    } else {
                        int i4 = typedValue.assetCookie;
                        Typeface typefaceE = ht4.a.e(context, resources, i, string, i2);
                        if (typefaceE != null) {
                            eiVar.e(ht4.b(resources, i, string, i4, i2), typefaceE);
                        }
                        if (h56Var != null) {
                            if (typefaceE != null) {
                                new Handler(Looper.getMainLooper()).post(new mz0(h56Var, typefaceE, 26));
                            } else {
                                h56Var.e(-3);
                            }
                        }
                        typefaceA = typefaceE;
                    }
                } catch (IOException e) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e);
                    if (h56Var != null) {
                        h56Var.e(-3);
                    }
                } catch (XmlPullParserException e2) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e2);
                    if (h56Var != null) {
                        h56Var.e(-3);
                    }
                }
            }
        } else if (h56Var != null) {
            h56Var.e(-3);
        }
        if (typefaceA != null || h56Var != null || z2) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }
}
