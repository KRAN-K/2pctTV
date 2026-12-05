package androidx.media3.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import defpackage.fl0;
import defpackage.lw4;
import defpackage.r26;
import defpackage.t00;
import defpackage.v80;
import fi.iki.elonen.NanoHTTPD;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class WebViewSubtitleOutput extends FrameLayout implements SubtitleView.Output {
    private static final float CSS_LINE_HEIGHT = 1.2f;
    private static final String DEFAULT_BACKGROUND_CSS_CLASS = "default_bg";
    private float bottomPaddingFraction;
    private final CanvasSubtitleOutput canvasSubtitleOutput;
    private float defaultTextSize;
    private int defaultTextSizeType;
    private CaptionStyleCompat style;
    private List<fl0> textCues;
    private final WebView webView;

    /* JADX INFO: renamed from: androidx.media3.ui.WebViewSubtitleOutput$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$android$text$Layout$Alignment;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            $SwitchMap$android$text$Layout$Alignment = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$text$Layout$Alignment[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$text$Layout$Alignment[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public WebViewSubtitleOutput(Context context) {
        this(context, null);
    }

    private static int anchorTypeToTranslatePercent(int i) {
        if (i != 1) {
            return i != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String convertAlignmentToCss(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i = AnonymousClass2.$SwitchMap$android$text$Layout$Alignment[alignment.ordinal()];
        if (i != 1) {
            return i != 2 ? "center" : "end";
        }
        return "start";
    }

    private static String convertCaptionStyleToCssTextShadow(CaptionStyleCompat captionStyleCompat) {
        int i = captionStyleCompat.edgeType;
        if (i == 1) {
            Object[] objArr = {HtmlUtils.toCssRgba(captionStyleCompat.edgeColor)};
            int i2 = lw4.a;
            return String.format(Locale.US, "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", objArr);
        }
        if (i == 2) {
            String cssRgba = HtmlUtils.toCssRgba(captionStyleCompat.edgeColor);
            int i3 = lw4.a;
            Locale locale = Locale.US;
            return t00.z("0.1em 0.12em 0.15em ", cssRgba);
        }
        if (i == 3) {
            String cssRgba2 = HtmlUtils.toCssRgba(captionStyleCompat.edgeColor);
            int i4 = lw4.a;
            Locale locale2 = Locale.US;
            return t00.z("0.06em 0.08em 0.15em ", cssRgba2);
        }
        if (i != 4) {
            return "unset";
        }
        String cssRgba3 = HtmlUtils.toCssRgba(captionStyleCompat.edgeColor);
        int i5 = lw4.a;
        Locale locale3 = Locale.US;
        return t00.z("-0.05em -0.05em 0.15em ", cssRgba3);
    }

    private String convertTextSizeToCss(int i, float f) {
        float fResolveTextSize = SubtitleViewUtils.resolveTextSize(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        if (fResolveTextSize == -3.4028235E38f) {
            return "unset";
        }
        Object[] objArr = {Float.valueOf(fResolveTextSize / getContext().getResources().getDisplayMetrics().density)};
        int i2 = lw4.a;
        return String.format(Locale.US, "%.2fpx", objArr);
    }

    private static String convertVerticalTypeToCss(int i) {
        if (i != 1) {
            return i != 2 ? "horizontal-tb" : "vertical-lr";
        }
        return "vertical-rl";
    }

    private static String getBlockShearTransformFunction(fl0 fl0Var) {
        float f = fl0Var.q;
        if (f == 0.0f) {
            return "";
        }
        int i = fl0Var.p;
        Object[] objArr = {(i == 2 || i == 1) ? "skewY" : "skewX", Float.valueOf(f)};
        int i2 = lw4.a;
        return String.format(Locale.US, "%s(%.2fdeg)", objArr);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x010a  */
    /* JADX WARN: Code duplicated, block: B:27:0x011c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0135  */
    /* JADX WARN: Code duplicated, block: B:31:0x0138  */
    /* JADX WARN: Code duplicated, block: B:34:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x014d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0154 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0157  */
    /* JADX WARN: Code duplicated, block: B:42:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x016a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0194  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:64:0x020b  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x01e6, please report this as an issue */
    private void updateWebView() {
        String str;
        int iAnchorTypeToTranslatePercent;
        String str2;
        boolean z;
        float f;
        String str3;
        int i;
        String str4;
        String str5;
        Object obj;
        String str6;
        SpannedToHtmlConverter.HtmlAndCss htmlAndCssConvert;
        Layout.Alignment alignment;
        String str7;
        boolean z2;
        StringBuilder sb = new StringBuilder();
        String cssRgba = HtmlUtils.toCssRgba(this.style.foregroundColor);
        String strConvertTextSizeToCss = convertTextSizeToCss(this.defaultTextSizeType, this.defaultTextSize);
        float f2 = CSS_LINE_HEIGHT;
        Object[] objArr = {cssRgba, strConvertTextSizeToCss, Float.valueOf(CSS_LINE_HEIGHT), convertCaptionStyleToCssTextShadow(this.style)};
        int i2 = lw4.a;
        sb.append(String.format(Locale.US, "<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", objArr));
        HashMap map = new HashMap();
        map.put(HtmlUtils.cssAllClassDescendantsSelector(DEFAULT_BACKGROUND_CSS_CLASS), "background-color:" + HtmlUtils.toCssRgba(this.style.backgroundColor) + ";");
        int i3 = 0;
        while (i3 < this.textCues.size()) {
            fl0 fl0Var = this.textCues.get(i3);
            float f3 = fl0Var.h;
            int i4 = fl0Var.g;
            int i5 = fl0Var.p;
            float f4 = f3 != -3.4028235E38f ? f3 * 100.0f : 50.0f;
            int iAnchorTypeToTranslatePercent2 = anchorTypeToTranslatePercent(fl0Var.i);
            float f5 = fl0Var.e;
            float f6 = f2;
            if (f5 != -3.4028235E38f) {
                if (fl0Var.f != 1) {
                    str = String.format(Locale.US, "%.2f%%", Float.valueOf(f5 * 100.0f));
                    iAnchorTypeToTranslatePercent = i5 == 1 ? -anchorTypeToTranslatePercent(i4) : anchorTypeToTranslatePercent(i4);
                } else if (f5 >= 0.0f) {
                    iAnchorTypeToTranslatePercent = 0;
                    str2 = String.format(Locale.US, "%.2fem", Float.valueOf(f5 * f6));
                    z = false;
                } else {
                    iAnchorTypeToTranslatePercent = 0;
                    str2 = String.format(Locale.US, "%.2fem", Float.valueOf(((-f5) - 1.0f) * f6));
                    z = true;
                }
                f = fl0Var.j;
                if (f != -3.4028235E38f) {
                    str3 = String.format(Locale.US, "%.2f%%", Float.valueOf(f * 100.0f));
                } else {
                    str3 = "fit-content";
                }
                String str8 = str3;
                String strConvertAlignmentToCss = convertAlignmentToCss(fl0Var.b);
                String strConvertVerticalTypeToCss = convertVerticalTypeToCss(i5);
                String strConvertTextSizeToCss2 = convertTextSizeToCss(fl0Var.n, fl0Var.o);
                if (fl0Var.l) {
                    i = fl0Var.m;
                } else {
                    i = this.style.windowColor;
                }
                String cssRgba2 = HtmlUtils.toCssRgba(i);
                str4 = "right";
                if (i5 != 1) {
                    if (z) {
                        str4 = "left";
                    }
                    str5 = str4;
                    obj = "top";
                } else if (i5 != 2) {
                    str5 = z ? "bottom" : "top";
                    obj = "left";
                } else {
                    if (!z) {
                        str4 = "left";
                    }
                    str5 = str4;
                    obj = "top";
                }
                if (i5 != 2 || i5 == 1) {
                    str6 = "height";
                    iAnchorTypeToTranslatePercent2 = iAnchorTypeToTranslatePercent;
                    iAnchorTypeToTranslatePercent = iAnchorTypeToTranslatePercent2;
                } else {
                    str6 = "width";
                }
                String str9 = str6;
                htmlAndCssConvert = SpannedToHtmlConverter.convert(fl0Var.a, getContext().getResources().getDisplayMetrics().density);
                for (String str10 : map.keySet()) {
                    str7 = (String) map.put(str10, (String) map.get(str10));
                    if (str7 != null || str7.equals(map.get(str10))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r26.g(z2);
                }
                sb.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i3), obj, Float.valueOf(f4), str5, str2, str9, str8, strConvertAlignmentToCss, strConvertVerticalTypeToCss, strConvertTextSizeToCss2, cssRgba2, Integer.valueOf(iAnchorTypeToTranslatePercent2), Integer.valueOf(iAnchorTypeToTranslatePercent), getBlockShearTransformFunction(fl0Var)));
                sb.append("<span class='default_bg'>");
                alignment = fl0Var.c;
                if (alignment != null) {
                    sb.append("<span style='display:inline-block; text-align:" + convertAlignmentToCss(alignment) + ";'>");
                    sb.append(htmlAndCssConvert.html);
                    sb.append("</span>");
                } else {
                    sb.append(htmlAndCssConvert.html);
                }
                sb.append("</span></div>");
                i3++;
                f2 = f6;
            } else {
                str = String.format(Locale.US, "%.2f%%", Float.valueOf((1.0f - this.bottomPaddingFraction) * 100.0f));
                iAnchorTypeToTranslatePercent = -100;
            }
            str2 = str;
            z = false;
            f = fl0Var.j;
            if (f != -3.4028235E38f) {
                str3 = String.format(Locale.US, "%.2f%%", Float.valueOf(f * 100.0f));
            } else {
                str3 = "fit-content";
            }
            String str11 = str3;
            String strConvertAlignmentToCss2 = convertAlignmentToCss(fl0Var.b);
            String strConvertVerticalTypeToCss2 = convertVerticalTypeToCss(i5);
            String strConvertTextSizeToCss3 = convertTextSizeToCss(fl0Var.n, fl0Var.o);
            if (fl0Var.l) {
                i = fl0Var.m;
            } else {
                i = this.style.windowColor;
            }
            String cssRgba3 = HtmlUtils.toCssRgba(i);
            str4 = "right";
            if (i5 != 1) {
                if (z) {
                    str4 = "left";
                }
                str5 = str4;
                obj = "top";
            } else if (i5 != 2) {
                str5 = z ? "bottom" : "top";
                obj = "left";
            } else {
                if (!z) {
                    str4 = "left";
                }
                str5 = str4;
                obj = "top";
            }
            if (i5 != 2) {
                str6 = "height";
                iAnchorTypeToTranslatePercent2 = iAnchorTypeToTranslatePercent;
                iAnchorTypeToTranslatePercent = iAnchorTypeToTranslatePercent2;
            } else {
                str6 = "height";
                iAnchorTypeToTranslatePercent2 = iAnchorTypeToTranslatePercent;
                iAnchorTypeToTranslatePercent = iAnchorTypeToTranslatePercent2;
            }
            String str12 = str6;
            htmlAndCssConvert = SpannedToHtmlConverter.convert(fl0Var.a, getContext().getResources().getDisplayMetrics().density);
            while (r10.hasNext()) {
                str7 = (String) map.put(str10, (String) map.get(str10));
                if (str7 != null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                r26.g(z2);
            }
            sb.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i3), obj, Float.valueOf(f4), str5, str2, str12, str11, strConvertAlignmentToCss2, strConvertVerticalTypeToCss2, strConvertTextSizeToCss3, cssRgba3, Integer.valueOf(iAnchorTypeToTranslatePercent2), Integer.valueOf(iAnchorTypeToTranslatePercent), getBlockShearTransformFunction(fl0Var)));
            sb.append("<span class='default_bg'>");
            alignment = fl0Var.c;
            if (alignment != null) {
                sb.append("<span style='display:inline-block; text-align:" + convertAlignmentToCss(alignment) + ";'>");
                sb.append(htmlAndCssConvert.html);
                sb.append("</span>");
            } else {
                sb.append(htmlAndCssConvert.html);
            }
            sb.append("</span></div>");
            i3++;
            f2 = f6;
        }
        sb.append("</div></body></html>");
        StringBuilder sb2 = new StringBuilder("<html><head><style>");
        for (String str13 : map.keySet()) {
            sb2.append(str13);
            sb2.append("{");
            sb2.append((String) map.get(str13));
            sb2.append("}");
        }
        sb2.append("</style></head>");
        sb.insert(0, sb2.toString());
        this.webView.loadData(Base64.encodeToString(sb.toString().getBytes(v80.c), 1), NanoHTTPD.MIME_HTML, "base64");
    }

    public void destroy() {
        this.webView.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.textCues.isEmpty()) {
            return;
        }
        updateWebView();
    }

    @Override // androidx.media3.ui.SubtitleView.Output
    public void update(List<fl0> list, CaptionStyleCompat captionStyleCompat, float f, int i, float f2) {
        this.style = captionStyleCompat;
        this.defaultTextSize = f;
        this.defaultTextSizeType = i;
        this.bottomPaddingFraction = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            fl0 fl0Var = list.get(i2);
            if (fl0Var.d != null) {
                arrayList.add(fl0Var);
            } else {
                arrayList2.add(fl0Var);
            }
        }
        if (!this.textCues.isEmpty() || !arrayList2.isEmpty()) {
            this.textCues = arrayList2;
            updateWebView();
        }
        this.canvasSubtitleOutput.update(arrayList, captionStyleCompat, f, i, f2);
        invalidate();
    }

    public WebViewSubtitleOutput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.textCues = Collections.EMPTY_LIST;
        this.style = CaptionStyleCompat.DEFAULT;
        this.defaultTextSize = 0.0533f;
        this.defaultTextSizeType = 0;
        this.bottomPaddingFraction = 0.08f;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context, attributeSet);
        this.canvasSubtitleOutput = canvasSubtitleOutput;
        WebView webView = new WebView(context, attributeSet) { // from class: androidx.media3.ui.WebViewSubtitleOutput.1
            @Override // android.webkit.WebView, android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                super.onTouchEvent(motionEvent);
                return false;
            }

            @Override // android.view.View
            public boolean performClick() {
                super.performClick();
                return false;
            }
        };
        this.webView = webView;
        webView.setBackgroundColor(0);
        addView(canvasSubtitleOutput);
        addView(webView);
    }
}
