package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.util.Locale;
import org.clipbox.player.R;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gr {
    public final fr a;
    public final fr b = new fr();
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final int i;
    public final int j;
    public final int k;

    public gr(Context context) {
        AttributeSet attributeSet;
        int styleAttribute;
        int next;
        fr frVar = new fr();
        int i = frVar.R;
        if (i != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                attributeSet = attributeSetAsAttributeSet;
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i));
                notFoundException.initCause(e);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayL = kk5.l(context, attributeSet, af3.c, R.attr.badgeStyle, styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.c = typedArrayL.getDimensionPixelSize(4, -1);
        this.i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.d = typedArrayL.getDimensionPixelSize(14, -1);
        this.e = typedArrayL.getDimension(12, resources.getDimension(R.dimen.m3_badge_size));
        this.g = typedArrayL.getDimension(17, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f = typedArrayL.getDimension(3, resources.getDimension(R.dimen.m3_badge_size));
        this.h = typedArrayL.getDimension(13, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.k = typedArrayL.getInt(24, 1);
        fr frVar2 = this.b;
        int i2 = frVar.Z;
        frVar2.Z = i2 == -2 ? 255 : i2;
        int i3 = frVar.b0;
        if (i3 != -2) {
            frVar2.b0 = i3;
        } else if (typedArrayL.hasValue(23)) {
            this.b.b0 = typedArrayL.getInt(23, 0);
        } else {
            this.b.b0 = -1;
        }
        String str = frVar.a0;
        if (str != null) {
            this.b.a0 = str;
        } else if (typedArrayL.hasValue(7)) {
            this.b.a0 = typedArrayL.getString(7);
        }
        fr frVar3 = this.b;
        frVar3.f0 = frVar.f0;
        CharSequence charSequence = frVar.g0;
        frVar3.g0 = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        fr frVar4 = this.b;
        int i4 = frVar.h0;
        frVar4.h0 = i4 == 0 ? R.plurals.mtrl_badge_content_description : i4;
        int i5 = frVar.i0;
        frVar4.i0 = i5 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i5;
        Boolean bool = frVar.k0;
        frVar4.k0 = Boolean.valueOf(bool == null || bool.booleanValue());
        fr frVar5 = this.b;
        int i6 = frVar.c0;
        frVar5.c0 = i6 == -2 ? typedArrayL.getInt(21, -2) : i6;
        fr frVar6 = this.b;
        int i7 = frVar.d0;
        frVar6.d0 = i7 == -2 ? typedArrayL.getInt(22, -2) : i7;
        fr frVar7 = this.b;
        Integer num = frVar.V;
        frVar7.V = Integer.valueOf(num == null ? typedArrayL.getResourceId(5, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        fr frVar8 = this.b;
        Integer num2 = frVar.W;
        frVar8.W = Integer.valueOf(num2 == null ? typedArrayL.getResourceId(6, 0) : num2.intValue());
        fr frVar9 = this.b;
        Integer num3 = frVar.X;
        frVar9.X = Integer.valueOf(num3 == null ? typedArrayL.getResourceId(15, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        fr frVar10 = this.b;
        Integer num4 = frVar.Y;
        frVar10.Y = Integer.valueOf(num4 == null ? typedArrayL.getResourceId(16, 0) : num4.intValue());
        fr frVar11 = this.b;
        Integer num5 = frVar.S;
        frVar11.S = Integer.valueOf(num5 == null ? tj5.b(context, typedArrayL, 1).getDefaultColor() : num5.intValue());
        fr frVar12 = this.b;
        Integer num6 = frVar.U;
        frVar12.U = Integer.valueOf(num6 == null ? typedArrayL.getResourceId(8, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = frVar.T;
        if (num7 != null) {
            this.b.T = num7;
        } else if (typedArrayL.hasValue(9)) {
            this.b.T = Integer.valueOf(tj5.b(context, typedArrayL, 9).getDefaultColor());
        } else {
            int iIntValue = this.b.U.intValue();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iIntValue, af3.M);
            typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList colorStateListB = tj5.b(context, typedArrayObtainStyledAttributes, 3);
            tj5.b(context, typedArrayObtainStyledAttributes, 4);
            tj5.b(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i8 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes.getResourceId(i8, 0);
            typedArrayObtainStyledAttributes.getString(i8);
            typedArrayObtainStyledAttributes.getBoolean(14, false);
            tj5.b(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iIntValue, af3.y);
            typedArrayObtainStyledAttributes2.hasValue(0);
            typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes2.recycle();
            this.b.T = Integer.valueOf(colorStateListB.getDefaultColor());
        }
        fr frVar13 = this.b;
        Integer num8 = frVar.j0;
        frVar13.j0 = Integer.valueOf(num8 == null ? typedArrayL.getInt(2, 8388661) : num8.intValue());
        fr frVar14 = this.b;
        Integer num9 = frVar.l0;
        frVar14.l0 = Integer.valueOf(num9 == null ? typedArrayL.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        fr frVar15 = this.b;
        Integer num10 = frVar.m0;
        frVar15.m0 = Integer.valueOf(num10 == null ? typedArrayL.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        fr frVar16 = this.b;
        Integer num11 = frVar.n0;
        frVar16.n0 = Integer.valueOf(num11 == null ? typedArrayL.getDimensionPixelOffset(18, 0) : num11.intValue());
        fr frVar17 = this.b;
        Integer num12 = frVar.o0;
        frVar17.o0 = Integer.valueOf(num12 == null ? typedArrayL.getDimensionPixelOffset(25, 0) : num12.intValue());
        fr frVar18 = this.b;
        Integer num13 = frVar.p0;
        frVar18.p0 = Integer.valueOf(num13 == null ? typedArrayL.getDimensionPixelOffset(19, frVar18.n0.intValue()) : num13.intValue());
        fr frVar19 = this.b;
        Integer num14 = frVar.q0;
        frVar19.q0 = Integer.valueOf(num14 == null ? typedArrayL.getDimensionPixelOffset(26, frVar19.o0.intValue()) : num14.intValue());
        fr frVar20 = this.b;
        Integer num15 = frVar.t0;
        frVar20.t0 = Integer.valueOf(num15 == null ? typedArrayL.getDimensionPixelOffset(20, 0) : num15.intValue());
        fr frVar21 = this.b;
        Integer num16 = frVar.r0;
        frVar21.r0 = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        fr frVar22 = this.b;
        Integer num17 = frVar.s0;
        frVar22.s0 = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        fr frVar23 = this.b;
        Boolean bool2 = frVar.u0;
        frVar23.u0 = Boolean.valueOf(bool2 == null ? typedArrayL.getBoolean(0, false) : bool2.booleanValue());
        typedArrayL.recycle();
        Locale locale = frVar.e0;
        if (locale == null) {
            this.b.e0 = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.b.e0 = locale;
        }
        this.a = frVar;
    }
}
