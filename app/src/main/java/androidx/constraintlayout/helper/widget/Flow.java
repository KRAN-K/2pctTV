package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import defpackage.ef3;
import defpackage.fj1;
import defpackage.ht;
import defpackage.ib1;
import defpackage.ii0;
import defpackage.ji0;
import defpackage.kb1;
import defpackage.oh0;
import defpackage.y15;
import defpackage.yc3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class Flow extends y15 {
    public final kb1 d0;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.R = new int[32];
        this.a0 = new HashMap();
        this.T = context;
        super.g(attributeSet);
        kb1 kb1Var = new kb1();
        kb1Var.s0 = 0;
        kb1Var.t0 = 0;
        kb1Var.u0 = 0;
        kb1Var.v0 = 0;
        kb1Var.w0 = 0;
        kb1Var.x0 = 0;
        kb1Var.y0 = false;
        kb1Var.z0 = 0;
        kb1Var.A0 = 0;
        kb1Var.B0 = new ht();
        kb1Var.C0 = null;
        kb1Var.D0 = -1;
        kb1Var.E0 = -1;
        kb1Var.F0 = -1;
        kb1Var.G0 = -1;
        kb1Var.H0 = -1;
        kb1Var.I0 = -1;
        kb1Var.J0 = 0.5f;
        kb1Var.K0 = 0.5f;
        kb1Var.L0 = 0.5f;
        kb1Var.M0 = 0.5f;
        kb1Var.N0 = 0.5f;
        kb1Var.O0 = 0.5f;
        kb1Var.P0 = 0;
        kb1Var.Q0 = 0;
        kb1Var.R0 = 2;
        kb1Var.S0 = 2;
        kb1Var.T0 = 0;
        kb1Var.U0 = -1;
        kb1Var.V0 = 0;
        kb1Var.W0 = new ArrayList();
        kb1Var.X0 = null;
        kb1Var.Y0 = null;
        kb1Var.Z0 = null;
        kb1Var.b1 = 0;
        this.d0 = kb1Var;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, ef3.b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.d0.V0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    kb1 kb1Var2 = this.d0;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    kb1Var2.s0 = dimensionPixelSize;
                    kb1Var2.t0 = dimensionPixelSize;
                    kb1Var2.u0 = dimensionPixelSize;
                    kb1Var2.v0 = dimensionPixelSize;
                } else if (index == 18) {
                    kb1 kb1Var3 = this.d0;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    kb1Var3.u0 = dimensionPixelSize2;
                    kb1Var3.w0 = dimensionPixelSize2;
                    kb1Var3.x0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.d0.v0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.d0.w0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.d0.s0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.d0.x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.d0.t0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.d0.T0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.d0.D0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.d0.E0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.d0.F0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.d0.H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.d0.G0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.d0.I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.d0.J0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.d0.L0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.d0.N0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.d0.M0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.d0.O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.d0.K0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.d0.R0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.d0.S0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.d0.P0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.d0.Q0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.d0.U0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.U = this.d0;
        i();
    }

    @Override // defpackage.sh0
    public final void h(ii0 ii0Var, boolean z) {
        kb1 kb1Var = this.d0;
        int i = kb1Var.u0;
        if (i > 0 || kb1Var.v0 > 0) {
            if (z) {
                kb1Var.w0 = kb1Var.v0;
                kb1Var.x0 = i;
            } else {
                kb1Var.w0 = i;
                kb1Var.x0 = kb1Var.v0;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:111:0x0201  */
    /* JADX WARN: Code duplicated, block: B:113:0x0209  */
    /* JADX WARN: Code duplicated, block: B:116:0x021e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0226  */
    /* JADX WARN: Code duplicated, block: B:120:0x0237  */
    /* JADX WARN: Code duplicated, block: B:136:0x025a  */
    /* JADX WARN: Code duplicated, block: B:138:0x0273  */
    /* JADX WARN: Code duplicated, block: B:140:0x0277  */
    /* JADX WARN: Code duplicated, block: B:149:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:154:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:156:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:157:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:161:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:163:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:165:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:166:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:169:0x031b  */
    /* JADX WARN: Code duplicated, block: B:171:0x0324  */
    /* JADX WARN: Code duplicated, block: B:173:0x0328  */
    /* JADX WARN: Code duplicated, block: B:174:0x0339  */
    /* JADX WARN: Code duplicated, block: B:177:0x035b  */
    /* JADX WARN: Code duplicated, block: B:182:0x0372  */
    /* JADX WARN: Code duplicated, block: B:184:0x0386  */
    /* JADX WARN: Code duplicated, block: B:186:0x038a  */
    /* JADX WARN: Code duplicated, block: B:188:0x038f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x0391  */
    /* JADX WARN: Code duplicated, block: B:193:0x0399  */
    /* JADX WARN: Code duplicated, block: B:196:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:199:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:200:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:202:0x03af  */
    /* JADX WARN: Code duplicated, block: B:204:0x03b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:209:0x03be  */
    /* JADX WARN: Code duplicated, block: B:212:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:218:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:227:0x03e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:228:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:229:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:234:0x0402  */
    /* JADX WARN: Code duplicated, block: B:243:0x0419  */
    /* JADX WARN: Code duplicated, block: B:246:0x0420  */
    /* JADX WARN: Code duplicated, block: B:248:0x0423  */
    /* JADX WARN: Code duplicated, block: B:250:0x0429  */
    /* JADX WARN: Code duplicated, block: B:261:0x0445  */
    /* JADX WARN: Code duplicated, block: B:266:0x0459  */
    /* JADX WARN: Code duplicated, block: B:271:0x0467  */
    /* JADX WARN: Code duplicated, block: B:273:0x046d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:274:0x046f  */
    /* JADX WARN: Code duplicated, block: B:279:0x047f  */
    /* JADX WARN: Code duplicated, block: B:281:0x0485 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:282:0x0487  */
    /* JADX WARN: Code duplicated, block: B:295:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:298:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:300:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:302:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:304:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:321:0x0520  */
    /* JADX WARN: Code duplicated, block: B:323:0x0535 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:324:0x0537  */
    /* JADX WARN: Code duplicated, block: B:326:0x0545  */
    /* JADX WARN: Code duplicated, block: B:328:0x054a  */
    /* JADX WARN: Code duplicated, block: B:330:0x0558  */
    /* JADX WARN: Code duplicated, block: B:347:0x057b  */
    /* JADX WARN: Code duplicated, block: B:349:0x0592  */
    /* JADX WARN: Code duplicated, block: B:351:0x0596  */
    /* JADX WARN: Code duplicated, block: B:359:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:364:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:366:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:367:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:371:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:373:0x0602  */
    /* JADX WARN: Code duplicated, block: B:375:0x0606  */
    /* JADX WARN: Code duplicated, block: B:376:0x0617  */
    /* JADX WARN: Code duplicated, block: B:379:0x0639  */
    /* JADX WARN: Code duplicated, block: B:381:0x0642  */
    /* JADX WARN: Code duplicated, block: B:383:0x0646  */
    /* JADX WARN: Code duplicated, block: B:384:0x0657  */
    /* JADX WARN: Code duplicated, block: B:387:0x0679  */
    /* JADX WARN: Code duplicated, block: B:391:0x068f  */
    /* JADX WARN: Code duplicated, block: B:394:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:396:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:397:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:400:0x0700 A[LOOP:18: B:399:0x06fe->B:400:0x0700, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:405:0x072a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:406:0x072c  */
    /* JADX WARN: Code duplicated, block: B:407:0x0731 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:408:0x0733  */
    /* JADX WARN: Code duplicated, block: B:409:0x0735  */
    /* JADX WARN: Code duplicated, block: B:411:0x0738  */
    /* JADX WARN: Code duplicated, block: B:412:0x073b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:413:0x073d  */
    /* JADX WARN: Code duplicated, block: B:414:0x0744 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:415:0x0746  */
    /* JADX WARN: Code duplicated, block: B:416:0x0748  */
    /* JADX WARN: Code duplicated, block: B:419:0x0757  */
    /* JADX WARN: Code duplicated, block: B:420:0x0759  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:430:0x010f A[EDGE_INSN: B:430:0x010f->B:63:0x010f BREAK  A[LOOP:1: B:57:0x00f8->B:62:0x010a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:432:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:0x012c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:0x03a7 A[EDGE_INSN: B:448:0x03a7->B:198:0x03a7 BREAK  A[LOOP:7: B:187:0x038d->B:197:0x03a4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:451:0x03a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:452:0x04a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:458:0x049c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00da  */
    /* JADX WARN: Code duplicated, block: B:474:0x0478 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:477:0x0490 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:478:0x03cc A[EDGE_INSN: B:478:0x03cc->B:214:0x03cc BREAK  A[LOOP:13: B:203:0x03b2->B:213:0x03c9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:481:0x03c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:59:0x0100  */
    /* JADX WARN: Code duplicated, block: B:61:0x0108  */
    /* JADX WARN: Code duplicated, block: B:64:0x0111  */
    /* JADX WARN: Code duplicated, block: B:67:0x011a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0128  */
    /* JADX WARN: Code duplicated, block: B:72:0x0135  */
    /* JADX WARN: Code duplicated, block: B:75:0x0140  */
    /* JADX WARN: Code duplicated, block: B:77:0x0143  */
    /* JADX WARN: Code duplicated, block: B:79:0x0146  */
    /* JADX WARN: Code duplicated, block: B:81:0x0149  */
    /* JADX WARN: Code duplicated, block: B:84:0x015a  */
    /* JADX WARN: Code duplicated, block: B:86:0x015f  */
    /* JADX WARN: Code duplicated, block: B:87:0x016f  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c1  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y15
    public final void j(kb1 kb1Var, int i, int i2) {
        oh0 oh0Var;
        oh0 oh0Var2;
        oh0 oh0Var3;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        int i9;
        int i10;
        ii0[] ii0VarArr;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ii0[] ii0VarArr2;
        int i16;
        ii0[] ii0VarArr3;
        int i17;
        int i18;
        int[] iArr2;
        int i19;
        int i20;
        ib1 ib1Var;
        int i21;
        char c;
        char c2;
        int i22;
        int i23;
        int iMin;
        boolean z;
        int i24;
        ii0[] ii0VarArr4;
        int i25;
        ib1 ib1Var2;
        int i26;
        int i27;
        int i28;
        ii0 ii0Var;
        int iT;
        boolean z2;
        int i29;
        int size;
        boolean z3;
        int i30;
        int i31;
        int i32;
        int i33;
        oh0 oh0Var4;
        oh0 oh0Var5;
        oh0 oh0Var6;
        oh0 oh0Var7;
        int i34;
        int iMax;
        int i35;
        ib1 ib1Var3;
        int iD;
        int iC;
        int i36;
        ib1 ib1Var4;
        int i37;
        int i38;
        ii0 ii0Var2;
        int iU;
        boolean z4;
        int i39;
        ii0[] ii0VarArr5;
        int i40;
        int i41;
        int iCeil;
        int iCeil2;
        int i42;
        int i43;
        int i44;
        ii0 ii0Var3;
        int iT2;
        boolean z5;
        ii0[] ii0VarArr6;
        Object obj;
        ii0[] ii0VarArr7;
        int i45;
        int i46;
        int iU2;
        int i47;
        int iT3;
        ii0 ii0Var4;
        ii0 ii0Var5;
        int i48;
        int i49;
        ii0 ii0Var6;
        ii0 ii0Var7;
        ii0 ii0Var8;
        int i50;
        int i51;
        int i52;
        ii0 ii0Var9;
        int iU3;
        int i53;
        int i54;
        ii0[] ii0VarArr8;
        ib1 ib1Var5;
        char c3;
        int i55;
        int i56;
        int i57;
        int i58;
        int i59;
        ii0 ii0Var10;
        int iT4;
        int i60;
        boolean z6;
        int i61;
        int size2;
        boolean z7;
        int i62;
        int i63;
        int i64;
        int i65;
        oh0 oh0Var8;
        oh0 oh0Var9;
        oh0 oh0Var10;
        oh0 oh0Var11;
        int i66;
        int iMax2;
        int i67;
        ib1 ib1Var6;
        int iD2;
        int iC2;
        int i68;
        ib1 ib1Var7;
        int i69;
        int i70;
        int i71;
        ii0 ii0Var11;
        int iU4;
        int i72;
        int i73;
        boolean z8;
        int i74;
        int i75;
        int i76;
        int i77;
        int i78;
        ii0 ii0Var12;
        ii0[] ii0VarArr9;
        int i79;
        oh0 oh0Var12;
        oh0 oh0Var13;
        oh0 oh0Var14;
        ArrayList arrayList2;
        int i80;
        int mode = View.MeasureSpec.getMode(i);
        int size3 = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size4 = View.MeasureSpec.getSize(i2);
        if (kb1Var == null) {
            setMeasuredDimension(0, 0);
            return;
        }
        int[] iArr3 = kb1Var.p0;
        oh0 oh0Var15 = kb1Var.J;
        oh0 oh0Var16 = kb1Var.I;
        oh0 oh0Var17 = kb1Var.K;
        oh0 oh0Var18 = kb1Var.L;
        ArrayList arrayList3 = kb1Var.W0;
        if (kb1Var.r0 > 0) {
            ht htVar = kb1Var.B0;
            ii0 ii0Var13 = kb1Var.T;
            yc3 yc3Var = ii0Var13 != null ? ((ji0) ii0Var13).u0 : null;
            if (yc3Var == null) {
                kb1Var.z0 = 0;
                kb1Var.A0 = 0;
                kb1Var.y0 = false;
            } else {
                int i81 = 0;
                while (i81 < kb1Var.r0) {
                    ii0 ii0Var14 = kb1Var.q0[i81];
                    if (ii0Var14 == null) {
                        oh0Var12 = oh0Var16;
                    } else {
                        oh0Var12 = oh0Var16;
                        if (!(ii0Var14 instanceof fj1)) {
                            oh0Var13 = oh0Var17;
                            int iJ = ii0Var14.j(0);
                            oh0Var14 = oh0Var18;
                            int iJ2 = ii0Var14.j(1);
                            arrayList2 = arrayList3;
                            if (iJ == 3) {
                                i80 = i81;
                                if (ii0Var14.r == 1 || iJ2 != 3 || ii0Var14.s == 1) {
                                }
                            } else {
                                i80 = i81;
                            }
                            if (iJ == 3) {
                                iJ = 2;
                            }
                            if (iJ2 == 3) {
                                iJ2 = 2;
                            }
                            htVar.a = iJ;
                            htVar.b = iJ2;
                            htVar.c = ii0Var14.q();
                            htVar.d = ii0Var14.k();
                            yc3Var.d(ii0Var14, htVar);
                            ii0Var14.O(htVar.e);
                            ii0Var14.L(htVar.f);
                            ii0Var14.I(htVar.g);
                        }
                        i81 = i80 + 1;
                        oh0Var16 = oh0Var12;
                        oh0Var17 = oh0Var13;
                        oh0Var18 = oh0Var14;
                        arrayList3 = arrayList2;
                    }
                    oh0Var13 = oh0Var17;
                    oh0Var14 = oh0Var18;
                    arrayList2 = arrayList3;
                    i80 = i81;
                    i81 = i80 + 1;
                    oh0Var16 = oh0Var12;
                    oh0Var17 = oh0Var13;
                    oh0Var18 = oh0Var14;
                    arrayList3 = arrayList2;
                }
                oh0Var = oh0Var16;
                oh0Var2 = oh0Var17;
                oh0Var3 = oh0Var18;
                arrayList = arrayList3;
                i3 = kb1Var.w0;
                i4 = kb1Var.x0;
                i5 = kb1Var.s0;
                i6 = kb1Var.t0;
                iArr = new int[2];
                i7 = (size3 - i3) - i4;
                i8 = kb1Var.V0;
                if (i8 == 1) {
                    i7 = (size4 - i5) - i6;
                }
                i9 = i7;
                if (i8 == 0) {
                    if (kb1Var.D0 == -1) {
                        i79 = 0;
                        kb1Var.D0 = 0;
                    } else {
                        i79 = 0;
                    }
                    i10 = i4;
                    if (kb1Var.E0 == -1) {
                        kb1Var.E0 = i79;
                    }
                } else {
                    i10 = i4;
                    if (kb1Var.D0 == -1) {
                        kb1Var.D0 = 0;
                    }
                    if (kb1Var.E0 == -1) {
                        kb1Var.E0 = 0;
                    }
                }
                ii0VarArr = kb1Var.q0;
                i11 = 0;
                i12 = 0;
                while (true) {
                    i13 = kb1Var.r0;
                    i14 = i5;
                    if (i11 < i13) {
                        break;
                    }
                    if (kb1Var.q0[i11].g0 == 8) {
                        i12++;
                    }
                    i11++;
                    i5 = i14;
                }
                if (i12 > 0) {
                    ii0VarArr2 = new ii0[i13 - i12];
                    i77 = 0;
                    i78 = 0;
                    while (i77 < kb1Var.r0) {
                        ii0Var12 = kb1Var.q0[i77];
                        ii0VarArr9 = ii0VarArr2;
                        if (ii0Var12.g0 != 8) {
                            ii0VarArr9[i78] = ii0Var12;
                            i78++;
                        }
                        i77++;
                        ii0VarArr2 = ii0VarArr9;
                    }
                    i15 = i78;
                } else {
                    i15 = i13;
                    ii0VarArr2 = ii0VarArr;
                }
                kb1Var.a1 = ii0VarArr2;
                kb1Var.b1 = i15;
                i16 = kb1Var.T0;
                if (i16 != 0) {
                    ii0VarArr3 = ii0VarArr2;
                    i17 = i15;
                    i18 = i6;
                    iArr2 = iArr;
                    i19 = size4;
                    i3 = i3;
                    i10 = i10;
                    i14 = i14;
                    i20 = kb1Var.V0;
                    if (i17 == 0) {
                        if (arrayList.size() == 0) {
                            ib1Var = new ib1(kb1Var, i20, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, i9);
                            arrayList.add(ib1Var);
                        } else {
                            ib1 ib1Var8 = (ib1) arrayList.get(0);
                            ib1Var8.c = 0;
                            ib1Var8.b = null;
                            ib1Var8.l = 0;
                            ib1Var8.m = 0;
                            ib1Var8.n = 0;
                            ib1Var8.o = 0;
                            ib1Var8.p = 0;
                            ib1Var8.f(i20, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, kb1Var.w0, kb1Var.s0, kb1Var.x0, kb1Var.t0, i9);
                            ib1Var = ib1Var8;
                        }
                        for (i21 = 0; i21 < i17; i21++) {
                            ib1Var.a(ii0VarArr3[i21]);
                        }
                        c = 0;
                        iArr2[0] = ib1Var.d();
                        c2 = 1;
                        iArr2[1] = ib1Var.c();
                    }
                    i22 = iArr2[c] + i3 + i10;
                    i23 = iArr2[c2] + i14 + i18;
                    if (mode != 1073741824) {
                        if (mode == Integer.MIN_VALUE) {
                            size3 = Math.min(i22, size3);
                        } else if (mode == 0) {
                            size3 = i22;
                        } else {
                            size3 = 0;
                        }
                    }
                    if (mode2 == 1073741824) {
                        iMin = i19;
                    } else if (mode2 == Integer.MIN_VALUE) {
                        iMin = Math.min(i23, i19);
                    } else if (mode2 == 0) {
                        iMin = i23;
                    } else {
                        iMin = 0;
                    }
                    kb1Var.z0 = size3;
                    kb1Var.A0 = iMin;
                    kb1Var.O(size3);
                    kb1Var.L(iMin);
                    if (kb1Var.r0 > 0) {
                        z = c2;
                    } else {
                        z = 0;
                    }
                    kb1Var.y0 = z;
                } else if (i16 != 1) {
                    if (i16 != 2) {
                        ii0VarArr5 = ii0VarArr2;
                        i40 = i15;
                        i18 = i6;
                        iArr2 = iArr;
                        i19 = size4;
                        i3 = i3;
                        i10 = i10;
                        i14 = i14;
                        i41 = kb1Var.V0;
                        if (i41 == 0) {
                            i50 = kb1Var.U0;
                            if (i50 <= 0) {
                                i52 = 0;
                                iCeil2 = 0;
                                for (i51 = 0; i51 < i40; i51++) {
                                    if (i51 > 0) {
                                        i52 += kb1Var.P0;
                                    }
                                    ii0Var9 = ii0VarArr5[i51];
                                    if (ii0Var9 != null) {
                                        iU3 = kb1Var.U(ii0Var9, i9) + i52;
                                        if (iU3 > i9) {
                                            break;
                                        }
                                        iCeil2++;
                                        i52 = iU3;
                                    }
                                }
                            } else {
                                iCeil2 = i50;
                            }
                            iCeil = 0;
                        } else {
                            iCeil = kb1Var.U0;
                            if (iCeil <= 0) {
                                i43 = 0;
                                i44 = 0;
                                for (i42 = 0; i42 < i40; i42++) {
                                    if (i42 > 0) {
                                        i43 += kb1Var.Q0;
                                    }
                                    ii0Var3 = ii0VarArr5[i42];
                                    if (ii0Var3 != null) {
                                        iT2 = kb1Var.T(ii0Var3, i9) + i43;
                                        if (iT2 > i9) {
                                            break;
                                        }
                                        i44++;
                                        i43 = iT2;
                                    }
                                }
                                iCeil = i44;
                            }
                            iCeil2 = 0;
                        }
                        if (kb1Var.Z0 == null) {
                            kb1Var.Z0 = new int[2];
                        }
                        z5 = (iCeil != 0 && i41 == 1) || (iCeil2 == 0 && i41 == 0);
                        while (!z5) {
                            if (i41 == 0) {
                                iCeil = (int) Math.ceil(i40 / iCeil2);
                            } else {
                                iCeil2 = (int) Math.ceil(i40 / iCeil);
                            }
                            ii0VarArr6 = kb1Var.Y0;
                            if (ii0VarArr6 != null || ii0VarArr6.length < iCeil2) {
                                obj = null;
                                kb1Var.Y0 = new ii0[iCeil2];
                            } else {
                                obj = null;
                                Arrays.fill(ii0VarArr6, (Object) null);
                            }
                            ii0VarArr7 = kb1Var.X0;
                            if (ii0VarArr7 != null || ii0VarArr7.length < iCeil) {
                                kb1Var.X0 = new ii0[iCeil];
                            } else {
                                Arrays.fill(ii0VarArr7, obj);
                            }
                            for (i45 = 0; i45 < iCeil2; i45++) {
                                for (i48 = 0; i48 < iCeil; i48++) {
                                    i49 = (i48 * iCeil2) + i45;
                                    if (i41 == 1) {
                                        i49 = (i45 * iCeil) + i48;
                                    }
                                    if (i49 < ii0VarArr5.length && (ii0Var6 = ii0VarArr5[i49]) != null) {
                                        int iU5 = kb1Var.U(ii0Var6, i9);
                                        ii0Var7 = kb1Var.Y0[i45];
                                        if (ii0Var7 != null || ii0Var7.q() < iU5) {
                                            kb1Var.Y0[i45] = ii0Var6;
                                        }
                                        int iT5 = kb1Var.T(ii0Var6, i9);
                                        ii0Var8 = kb1Var.X0[i48];
                                        if (ii0Var8 != null || ii0Var8.k() < iT5) {
                                            kb1Var.X0[i48] = ii0Var6;
                                        }
                                    }
                                }
                            }
                            iU2 = 0;
                            for (i46 = 0; i46 < iCeil2; i46++) {
                                ii0Var5 = kb1Var.Y0[i46];
                                if (ii0Var5 == null) {
                                    if (i46 > 0) {
                                        iU2 += kb1Var.P0;
                                    }
                                    iU2 = kb1Var.U(ii0Var5, i9) + iU2;
                                }
                            }
                            iT3 = 0;
                            for (i47 = 0; i47 < iCeil; i47++) {
                                ii0Var4 = kb1Var.X0[i47];
                                if (ii0Var4 == null) {
                                    if (i47 > 0) {
                                        iT3 += kb1Var.Q0;
                                    }
                                    iT3 = kb1Var.T(ii0Var4, i9) + iT3;
                                }
                            }
                            iArr2[0] = iU2;
                            iArr2[1] = iT3;
                            if (i41 == 0) {
                                if (iU2 > i9 || iCeil2 <= 1) {
                                    z5 = true;
                                } else {
                                    iCeil2--;
                                }
                            } else if (iT3 > i9 || iCeil <= 1) {
                                z5 = true;
                            } else {
                                iCeil--;
                            }
                        }
                        c2 = 1;
                        int[] iArr4 = kb1Var.Z0;
                        iArr4[0] = iCeil2;
                        iArr4[1] = iCeil;
                    } else if (i16 != 3) {
                        i18 = i6;
                        iArr2 = iArr;
                        i19 = size4;
                        i3 = i3;
                        i10 = i10;
                        i14 = i14;
                    } else {
                        i53 = i15;
                        i54 = kb1Var.V0;
                        if (i53 == 0) {
                            i18 = i6;
                            iArr2 = iArr;
                            i19 = size4;
                            c3 = 1;
                        } else {
                            arrayList.clear();
                            ii0VarArr8 = ii0VarArr2;
                            i18 = i6;
                            iArr2 = iArr;
                            c3 = 1;
                            ib1Var5 = new ib1(kb1Var, i54, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, i9);
                            arrayList.add(ib1Var5);
                            if (i54 == 0) {
                                i69 = 0;
                                i70 = 0;
                                i59 = 0;
                                i71 = 0;
                                while (i69 < i53) {
                                    i70++;
                                    ii0Var11 = ii0VarArr8[i69];
                                    iU4 = kb1Var.U(ii0Var11, i9);
                                    i72 = i54;
                                    i73 = i69;
                                    if (ii0Var11.p0[0] == 3) {
                                        i59++;
                                    }
                                    int i82 = i59;
                                    z8 = (i71 != i9 || (kb1Var.P0 + i71) + iU4 > i9) && ib1Var5.b != null;
                                    if (!z8 && i73 > 0 && (i76 = kb1Var.U0) > 0 && i70 > i76) {
                                        z8 = true;
                                    }
                                    if (z8) {
                                        i74 = size4;
                                        i54 = i72;
                                        i75 = i73;
                                        ib1Var5 = new ib1(kb1Var, i54, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, i9);
                                        ib1Var5.n = i75;
                                        arrayList.add(ib1Var5);
                                        i70 = 1;
                                    } else {
                                        i74 = size4;
                                        i54 = i72;
                                        i75 = i73;
                                        if (i75 > 0) {
                                            i71 = kb1Var.P0 + iU4 + i71;
                                        }
                                        ib1Var5.a(ii0Var11);
                                        i69 = i75 + 1;
                                        i59 = i82;
                                        size4 = i74;
                                    }
                                    i71 = iU4;
                                    ib1Var5.a(ii0Var11);
                                    i69 = i75 + 1;
                                    i59 = i82;
                                    size4 = i74;
                                }
                                i19 = size4;
                            } else {
                                i19 = size4;
                                i55 = 0;
                                i56 = 0;
                                i57 = 0;
                                i58 = 0;
                                while (i55 < i53) {
                                    i56++;
                                    ii0Var10 = ii0VarArr8[i55];
                                    iT4 = kb1Var.T(ii0Var10, i9);
                                    i60 = i54;
                                    if (ii0Var10.p0[1] == 3) {
                                        i57++;
                                    }
                                    int i83 = i57;
                                    z6 = (i58 != i9 || (kb1Var.Q0 + i58) + iT4 > i9) && ib1Var5.b != null;
                                    if (!z6 && i55 > 0 && (i61 = kb1Var.U0) > 0 && i56 > i61) {
                                        z6 = true;
                                    }
                                    if (z6) {
                                        i54 = i60;
                                        ib1Var5 = new ib1(kb1Var, i54, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, i9);
                                        ib1Var5.n = i55;
                                        arrayList.add(ib1Var5);
                                        i56 = 1;
                                    } else {
                                        i54 = i60;
                                        if (i55 > 0) {
                                            i58 = kb1Var.Q0 + iT4 + i58;
                                        }
                                        ib1Var5.a(ii0Var10);
                                        i55++;
                                        i57 = i83;
                                    }
                                    i58 = iT4;
                                    ib1Var5.a(ii0Var10);
                                    i55++;
                                    i57 = i83;
                                }
                                i59 = i57;
                            }
                            size2 = arrayList.size();
                            int i84 = kb1Var.w0;
                            int i85 = kb1Var.s0;
                            int i86 = kb1Var.x0;
                            int i87 = kb1Var.t0;
                            if (iArr3[0] != 2 || iArr3[1] == 2) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (i59 > 0 && z7) {
                                for (i68 = 0; i68 < size2; i68++) {
                                    ib1Var7 = (ib1) arrayList.get(i68);
                                    if (i54 == 0) {
                                        ib1Var7.e(i9 - ib1Var7.d());
                                    } else {
                                        ib1Var7.e(i9 - ib1Var7.c());
                                    }
                                }
                            }
                            i62 = i84;
                            i63 = i85;
                            i64 = i86;
                            i65 = i87;
                            oh0Var8 = oh0Var;
                            oh0Var9 = oh0Var2;
                            oh0Var10 = oh0Var3;
                            oh0Var11 = oh0Var15;
                            iMax2 = 0;
                            i67 = 0;
                            for (i66 = 0; i66 < size2; i66++) {
                                ib1Var6 = (ib1) arrayList.get(i66);
                                if (i54 == 0) {
                                    if (i66 < size2 - 1) {
                                        oh0Var10 = ((ib1) arrayList.get(i66 + 1)).b.J;
                                        i65 = 0;
                                    } else {
                                        i65 = kb1Var.t0;
                                        oh0Var10 = oh0Var3;
                                    }
                                    oh0 oh0Var19 = ib1Var6.b.L;
                                    ib1Var6.f(i54, oh0Var8, oh0Var11, oh0Var9, oh0Var10, i62, i63, i64, i65, i9);
                                    iMax2 = Math.max(iMax2, ib1Var6.d());
                                    iC2 = ib1Var6.c() + i67;
                                    if (i66 > 0) {
                                        iC2 += kb1Var.Q0;
                                    }
                                    i67 = iC2;
                                    oh0Var11 = oh0Var19;
                                    i63 = 0;
                                } else {
                                    if (i66 < size2 - 1) {
                                        oh0Var9 = ((ib1) arrayList.get(i66 + 1)).b.I;
                                        i64 = 0;
                                    } else {
                                        i64 = kb1Var.x0;
                                        oh0Var9 = oh0Var2;
                                    }
                                    oh0 oh0Var20 = ib1Var6.b.K;
                                    ib1Var6.f(i54, oh0Var8, oh0Var11, oh0Var9, oh0Var10, i62, i63, i64, i65, i9);
                                    iD2 = ib1Var6.d() + iMax2;
                                    int iMax3 = Math.max(i67, ib1Var6.c());
                                    if (i66 > 0) {
                                        iD2 += kb1Var.P0;
                                    }
                                    i67 = iMax3;
                                    iMax2 = iD2;
                                    oh0Var8 = oh0Var20;
                                    i62 = 0;
                                }
                            }
                            iArr2[0] = iMax2;
                            iArr2[1] = i67;
                        }
                        c2 = c3;
                    }
                    c = 0;
                    i22 = iArr2[c] + i3 + i10;
                    i23 = iArr2[c2] + i14 + i18;
                    if (mode != 1073741824) {
                        if (mode == Integer.MIN_VALUE) {
                            size3 = Math.min(i22, size3);
                        } else if (mode == 0) {
                            size3 = i22;
                        } else {
                            size3 = 0;
                        }
                    }
                    if (mode2 == 1073741824) {
                        iMin = i19;
                    } else if (mode2 == Integer.MIN_VALUE) {
                        iMin = Math.min(i23, i19);
                    } else if (mode2 == 0) {
                        iMin = i23;
                    } else {
                        iMin = 0;
                    }
                    kb1Var.z0 = size3;
                    kb1Var.A0 = iMin;
                    kb1Var.O(size3);
                    kb1Var.L(iMin);
                    if (kb1Var.r0 > 0) {
                        z = c2;
                    } else {
                        z = 0;
                    }
                    kb1Var.y0 = z;
                } else {
                    i18 = i6;
                    iArr2 = iArr;
                    i19 = size4;
                    i3 = i3;
                    i10 = i10;
                    i14 = i14;
                    i24 = i15;
                    ii0VarArr4 = ii0VarArr2;
                    i25 = kb1Var.V0;
                    if (i24 != 0) {
                        arrayList.clear();
                        ib1Var2 = new ib1(kb1Var, i25, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, i9);
                        arrayList.add(ib1Var2);
                        if (i25 == 0) {
                            i37 = 0;
                            i27 = 0;
                            i38 = 0;
                            while (i37 < i24) {
                                ii0Var2 = ii0VarArr4[i37];
                                iU = kb1Var.U(ii0Var2, i9);
                                if (ii0Var2.p0[0] == 3) {
                                    i27++;
                                }
                                int i88 = i27;
                                z4 = (i38 != i9 || (kb1Var.P0 + i38) + iU > i9) && ib1Var2.b != null;
                                if (!z4 && i37 > 0 && (i39 = kb1Var.U0) > 0 && i37 % i39 == 0) {
                                    z4 = true;
                                }
                                if (z4) {
                                    ib1Var2 = new ib1(kb1Var, i25, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, i9);
                                    ib1Var2.n = i37;
                                    arrayList.add(ib1Var2);
                                } else {
                                    if (i37 > 0) {
                                        i38 = kb1Var.P0 + iU + i38;
                                    }
                                    ib1Var2.a(ii0Var2);
                                    i37++;
                                    i27 = i88;
                                }
                                i38 = iU;
                                ib1Var2.a(ii0Var2);
                                i37++;
                                i27 = i88;
                            }
                        } else {
                            i26 = 0;
                            i27 = 0;
                            i28 = 0;
                            while (i26 < i24) {
                                ii0Var = ii0VarArr4[i26];
                                iT = kb1Var.T(ii0Var, i9);
                                if (ii0Var.p0[1] == 3) {
                                    i27++;
                                }
                                int i89 = i27;
                                z2 = (i28 != i9 || (kb1Var.Q0 + i28) + iT > i9) && ib1Var2.b != null;
                                if (!z2 && i26 > 0 && (i29 = kb1Var.U0) > 0 && i26 % i29 == 0) {
                                    z2 = true;
                                }
                                if (z2) {
                                    ib1Var2 = new ib1(kb1Var, i25, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, i9);
                                    ib1Var2.n = i26;
                                    arrayList.add(ib1Var2);
                                } else {
                                    if (i26 > 0) {
                                        i28 = kb1Var.Q0 + iT + i28;
                                    }
                                    ib1Var2.a(ii0Var);
                                    i26++;
                                    i27 = i89;
                                }
                                i28 = iT;
                                ib1Var2.a(ii0Var);
                                i26++;
                                i27 = i89;
                            }
                        }
                        size = arrayList.size();
                        int i90 = kb1Var.w0;
                        int i91 = kb1Var.s0;
                        int i92 = kb1Var.x0;
                        int i93 = kb1Var.t0;
                        if (iArr3[0] != 2 || iArr3[1] == 2) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i27 > 0 && z3) {
                            for (i36 = 0; i36 < size; i36++) {
                                ib1Var4 = (ib1) arrayList.get(i36);
                                if (i25 == 0) {
                                    ib1Var4.e(i9 - ib1Var4.d());
                                } else {
                                    ib1Var4.e(i9 - ib1Var4.c());
                                }
                            }
                        }
                        i30 = i90;
                        i31 = i91;
                        i32 = i92;
                        i33 = i93;
                        oh0Var4 = oh0Var;
                        oh0Var5 = oh0Var2;
                        oh0Var6 = oh0Var3;
                        oh0Var7 = oh0Var15;
                        iMax = 0;
                        i35 = 0;
                        for (i34 = 0; i34 < size; i34++) {
                            ib1Var3 = (ib1) arrayList.get(i34);
                            if (i25 == 0) {
                                if (i34 < size - 1) {
                                    oh0Var6 = ((ib1) arrayList.get(i34 + 1)).b.J;
                                    i33 = 0;
                                } else {
                                    i33 = kb1Var.t0;
                                    oh0Var6 = oh0Var3;
                                }
                                oh0 oh0Var21 = ib1Var3.b.L;
                                ib1Var3.f(i25, oh0Var4, oh0Var7, oh0Var5, oh0Var6, i30, i31, i32, i33, i9);
                                iMax = Math.max(iMax, ib1Var3.d());
                                iC = ib1Var3.c() + i35;
                                if (i34 > 0) {
                                    iC += kb1Var.Q0;
                                }
                                i35 = iC;
                                oh0Var7 = oh0Var21;
                                i31 = 0;
                            } else {
                                if (i34 < size - 1) {
                                    oh0Var5 = ((ib1) arrayList.get(i34 + 1)).b.I;
                                    i32 = 0;
                                } else {
                                    i32 = kb1Var.x0;
                                    oh0Var5 = oh0Var2;
                                }
                                oh0 oh0Var22 = ib1Var3.b.K;
                                ib1Var3.f(i25, oh0Var4, oh0Var7, oh0Var5, oh0Var6, i30, i31, i32, i33, i9);
                                iD = ib1Var3.d() + iMax;
                                int iMax4 = Math.max(i35, ib1Var3.c());
                                if (i34 > 0) {
                                    iD += kb1Var.P0;
                                }
                                i35 = iMax4;
                                iMax = iD;
                                oh0Var4 = oh0Var22;
                                i30 = 0;
                            }
                        }
                        iArr2[0] = iMax;
                        iArr2[1] = i35;
                    }
                }
                c2 = 1;
                c = 0;
                i22 = iArr2[c] + i3 + i10;
                i23 = iArr2[c2] + i14 + i18;
                if (mode != 1073741824) {
                    if (mode == Integer.MIN_VALUE) {
                        size3 = Math.min(i22, size3);
                    } else if (mode == 0) {
                        size3 = i22;
                    } else {
                        size3 = 0;
                    }
                }
                if (mode2 == 1073741824) {
                    iMin = i19;
                } else if (mode2 == Integer.MIN_VALUE) {
                    iMin = Math.min(i23, i19);
                } else if (mode2 == 0) {
                    iMin = i23;
                } else {
                    iMin = 0;
                }
                kb1Var.z0 = size3;
                kb1Var.A0 = iMin;
                kb1Var.O(size3);
                kb1Var.L(iMin);
                if (kb1Var.r0 > 0) {
                    z = c2;
                } else {
                    z = 0;
                }
                kb1Var.y0 = z;
            }
        } else {
            oh0Var = oh0Var16;
            oh0Var2 = oh0Var17;
            oh0Var3 = oh0Var18;
            arrayList = arrayList3;
            i3 = kb1Var.w0;
            i4 = kb1Var.x0;
            i5 = kb1Var.s0;
            i6 = kb1Var.t0;
            iArr = new int[2];
            i7 = (size3 - i3) - i4;
            i8 = kb1Var.V0;
            if (i8 == 1) {
                i7 = (size4 - i5) - i6;
            }
            i9 = i7;
            if (i8 == 0) {
                if (kb1Var.D0 == -1) {
                    i79 = 0;
                    kb1Var.D0 = 0;
                } else {
                    i79 = 0;
                }
                i10 = i4;
                if (kb1Var.E0 == -1) {
                    kb1Var.E0 = i79;
                }
            } else {
                i10 = i4;
                if (kb1Var.D0 == -1) {
                    kb1Var.D0 = 0;
                }
                if (kb1Var.E0 == -1) {
                    kb1Var.E0 = 0;
                }
            }
            ii0VarArr = kb1Var.q0;
            i11 = 0;
            i12 = 0;
            while (true) {
                i13 = kb1Var.r0;
                i14 = i5;
                if (i11 < i13) {
                    break;
                    break;
                }
                if (kb1Var.q0[i11].g0 == 8) {
                    i12++;
                }
                i11++;
                i5 = i14;
            }
            if (i12 > 0) {
                ii0VarArr2 = new ii0[i13 - i12];
                i77 = 0;
                i78 = 0;
                while (i77 < kb1Var.r0) {
                    ii0Var12 = kb1Var.q0[i77];
                    ii0VarArr9 = ii0VarArr2;
                    if (ii0Var12.g0 != 8) {
                        ii0VarArr9[i78] = ii0Var12;
                        i78++;
                    }
                    i77++;
                    ii0VarArr2 = ii0VarArr9;
                }
                i15 = i78;
            } else {
                i15 = i13;
                ii0VarArr2 = ii0VarArr;
            }
            kb1Var.a1 = ii0VarArr2;
            kb1Var.b1 = i15;
            i16 = kb1Var.T0;
            if (i16 != 0) {
                ii0VarArr3 = ii0VarArr2;
                i17 = i15;
                i18 = i6;
                iArr2 = iArr;
                i19 = size4;
                i3 = i3;
                i10 = i10;
                i14 = i14;
                i20 = kb1Var.V0;
                if (i17 == 0) {
                    if (arrayList.size() == 0) {
                        ib1Var = new ib1(kb1Var, i20, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, i9);
                        arrayList.add(ib1Var);
                    } else {
                        ib1 ib1Var9 = (ib1) arrayList.get(0);
                        ib1Var9.c = 0;
                        ib1Var9.b = null;
                        ib1Var9.l = 0;
                        ib1Var9.m = 0;
                        ib1Var9.n = 0;
                        ib1Var9.o = 0;
                        ib1Var9.p = 0;
                        ib1Var9.f(i20, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, kb1Var.w0, kb1Var.s0, kb1Var.x0, kb1Var.t0, i9);
                        ib1Var = ib1Var9;
                    }
                    while (i21 < i17) {
                        ib1Var.a(ii0VarArr3[i21]);
                    }
                    c = 0;
                    iArr2[0] = ib1Var.d();
                    c2 = 1;
                    iArr2[1] = ib1Var.c();
                }
                i22 = iArr2[c] + i3 + i10;
                i23 = iArr2[c2] + i14 + i18;
                if (mode != 1073741824) {
                    if (mode == Integer.MIN_VALUE) {
                        size3 = Math.min(i22, size3);
                    } else if (mode == 0) {
                        size3 = i22;
                    } else {
                        size3 = 0;
                    }
                }
                if (mode2 == 1073741824) {
                    iMin = i19;
                } else if (mode2 == Integer.MIN_VALUE) {
                    iMin = Math.min(i23, i19);
                } else if (mode2 == 0) {
                    iMin = i23;
                } else {
                    iMin = 0;
                }
                kb1Var.z0 = size3;
                kb1Var.A0 = iMin;
                kb1Var.O(size3);
                kb1Var.L(iMin);
                if (kb1Var.r0 > 0) {
                    z = c2;
                } else {
                    z = 0;
                }
                kb1Var.y0 = z;
            } else if (i16 != 1) {
                if (i16 != 2) {
                    ii0VarArr5 = ii0VarArr2;
                    i40 = i15;
                    i18 = i6;
                    iArr2 = iArr;
                    i19 = size4;
                    i3 = i3;
                    i10 = i10;
                    i14 = i14;
                    i41 = kb1Var.V0;
                    if (i41 == 0) {
                        i50 = kb1Var.U0;
                        if (i50 <= 0) {
                            i52 = 0;
                            iCeil2 = 0;
                            while (i51 < i40) {
                                if (i51 > 0) {
                                    i52 += kb1Var.P0;
                                }
                                ii0Var9 = ii0VarArr5[i51];
                                if (ii0Var9 != null) {
                                    iU3 = kb1Var.U(ii0Var9, i9) + i52;
                                    if (iU3 > i9) {
                                        break;
                                        break;
                                    } else {
                                        iCeil2++;
                                        i52 = iU3;
                                    }
                                }
                            }
                        } else {
                            iCeil2 = i50;
                        }
                        iCeil = 0;
                    } else {
                        iCeil = kb1Var.U0;
                        if (iCeil <= 0) {
                            i43 = 0;
                            i44 = 0;
                            while (i42 < i40) {
                                if (i42 > 0) {
                                    i43 += kb1Var.Q0;
                                }
                                ii0Var3 = ii0VarArr5[i42];
                                if (ii0Var3 != null) {
                                    iT2 = kb1Var.T(ii0Var3, i9) + i43;
                                    if (iT2 > i9) {
                                        break;
                                        break;
                                    } else {
                                        i44++;
                                        i43 = iT2;
                                    }
                                }
                            }
                            iCeil = i44;
                        }
                        iCeil2 = 0;
                    }
                    if (kb1Var.Z0 == null) {
                        kb1Var.Z0 = new int[2];
                    }
                    if (iCeil != 0) {
                    }
                    while (!z5) {
                        if (i41 == 0) {
                            iCeil = (int) Math.ceil(i40 / iCeil2);
                        } else {
                            iCeil2 = (int) Math.ceil(i40 / iCeil);
                        }
                        ii0VarArr6 = kb1Var.Y0;
                        if (ii0VarArr6 != null) {
                            obj = null;
                            kb1Var.Y0 = new ii0[iCeil2];
                        } else {
                            obj = null;
                            kb1Var.Y0 = new ii0[iCeil2];
                        }
                        ii0VarArr7 = kb1Var.X0;
                        if (ii0VarArr7 != null) {
                            kb1Var.X0 = new ii0[iCeil];
                        } else {
                            kb1Var.X0 = new ii0[iCeil];
                        }
                        while (i45 < iCeil2) {
                            while (i48 < iCeil) {
                                i49 = (i48 * iCeil2) + i45;
                                if (i41 == 1) {
                                    i49 = (i45 * iCeil) + i48;
                                }
                                if (i49 < ii0VarArr5.length) {
                                    int iU6 = kb1Var.U(ii0Var6, i9);
                                    ii0Var7 = kb1Var.Y0[i45];
                                    if (ii0Var7 != null) {
                                        kb1Var.Y0[i45] = ii0Var6;
                                    } else {
                                        kb1Var.Y0[i45] = ii0Var6;
                                    }
                                    int iT6 = kb1Var.T(ii0Var6, i9);
                                    ii0Var8 = kb1Var.X0[i48];
                                    if (ii0Var8 != null) {
                                        kb1Var.X0[i48] = ii0Var6;
                                    } else {
                                        kb1Var.X0[i48] = ii0Var6;
                                    }
                                }
                            }
                        }
                        iU2 = 0;
                        while (i46 < iCeil2) {
                            ii0Var5 = kb1Var.Y0[i46];
                            if (ii0Var5 == null) {
                                if (i46 > 0) {
                                    iU2 += kb1Var.P0;
                                }
                                iU2 = kb1Var.U(ii0Var5, i9) + iU2;
                            }
                        }
                        iT3 = 0;
                        while (i47 < iCeil) {
                            ii0Var4 = kb1Var.X0[i47];
                            if (ii0Var4 == null) {
                                if (i47 > 0) {
                                    iT3 += kb1Var.Q0;
                                }
                                iT3 = kb1Var.T(ii0Var4, i9) + iT3;
                            }
                        }
                        iArr2[0] = iU2;
                        iArr2[1] = iT3;
                        if (i41 == 0) {
                            if (iU2 > i9) {
                            }
                            z5 = true;
                        } else {
                            if (iT3 > i9) {
                            }
                            z5 = true;
                        }
                    }
                    c2 = 1;
                    int[] iArr5 = kb1Var.Z0;
                    iArr5[0] = iCeil2;
                    iArr5[1] = iCeil;
                } else if (i16 != 3) {
                    i18 = i6;
                    iArr2 = iArr;
                    i19 = size4;
                    i3 = i3;
                    i10 = i10;
                    i14 = i14;
                } else {
                    i53 = i15;
                    i54 = kb1Var.V0;
                    if (i53 == 0) {
                        i18 = i6;
                        iArr2 = iArr;
                        i19 = size4;
                        c3 = 1;
                    } else {
                        arrayList.clear();
                        ii0VarArr8 = ii0VarArr2;
                        i18 = i6;
                        iArr2 = iArr;
                        c3 = 1;
                        ib1Var5 = new ib1(kb1Var, i54, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, i9);
                        arrayList.add(ib1Var5);
                        if (i54 == 0) {
                            i69 = 0;
                            i70 = 0;
                            i59 = 0;
                            i71 = 0;
                            while (i69 < i53) {
                                i70++;
                                ii0Var11 = ii0VarArr8[i69];
                                iU4 = kb1Var.U(ii0Var11, i9);
                                i72 = i54;
                                i73 = i69;
                                if (ii0Var11.p0[0] == 3) {
                                    i59++;
                                }
                                int i810 = i59;
                                if (i71 != i9) {
                                }
                                if (!z8) {
                                    z8 = true;
                                }
                                if (z8) {
                                    i74 = size4;
                                    i54 = i72;
                                    i75 = i73;
                                    ib1Var5 = new ib1(kb1Var, i54, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, i9);
                                    ib1Var5.n = i75;
                                    arrayList.add(ib1Var5);
                                    i70 = 1;
                                } else {
                                    i74 = size4;
                                    i54 = i72;
                                    i75 = i73;
                                    if (i75 > 0) {
                                        i71 = kb1Var.P0 + iU4 + i71;
                                    }
                                    ib1Var5.a(ii0Var11);
                                    i69 = i75 + 1;
                                    i59 = i810;
                                    size4 = i74;
                                }
                                i71 = iU4;
                                ib1Var5.a(ii0Var11);
                                i69 = i75 + 1;
                                i59 = i810;
                                size4 = i74;
                            }
                            i19 = size4;
                        } else {
                            i19 = size4;
                            i55 = 0;
                            i56 = 0;
                            i57 = 0;
                            i58 = 0;
                            while (i55 < i53) {
                                i56++;
                                ii0Var10 = ii0VarArr8[i55];
                                iT4 = kb1Var.T(ii0Var10, i9);
                                i60 = i54;
                                if (ii0Var10.p0[1] == 3) {
                                    i57++;
                                }
                                int i811 = i57;
                                if (i58 != i9) {
                                }
                                if (!z6) {
                                    z6 = true;
                                }
                                if (z6) {
                                    i54 = i60;
                                    ib1Var5 = new ib1(kb1Var, i54, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, i9);
                                    ib1Var5.n = i55;
                                    arrayList.add(ib1Var5);
                                    i56 = 1;
                                } else {
                                    i54 = i60;
                                    if (i55 > 0) {
                                        i58 = kb1Var.Q0 + iT4 + i58;
                                    }
                                    ib1Var5.a(ii0Var10);
                                    i55++;
                                    i57 = i811;
                                }
                                i58 = iT4;
                                ib1Var5.a(ii0Var10);
                                i55++;
                                i57 = i811;
                            }
                            i59 = i57;
                        }
                        size2 = arrayList.size();
                        int i812 = kb1Var.w0;
                        int i813 = kb1Var.s0;
                        int i814 = kb1Var.x0;
                        int i815 = kb1Var.t0;
                        if (iArr3[0] != 2) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (i59 > 0) {
                            while (i68 < size2) {
                                ib1Var7 = (ib1) arrayList.get(i68);
                                if (i54 == 0) {
                                    ib1Var7.e(i9 - ib1Var7.d());
                                } else {
                                    ib1Var7.e(i9 - ib1Var7.c());
                                }
                            }
                        }
                        i62 = i812;
                        i63 = i813;
                        i64 = i814;
                        i65 = i815;
                        oh0Var8 = oh0Var;
                        oh0Var9 = oh0Var2;
                        oh0Var10 = oh0Var3;
                        oh0Var11 = oh0Var15;
                        iMax2 = 0;
                        i67 = 0;
                        while (i66 < size2) {
                            ib1Var6 = (ib1) arrayList.get(i66);
                            if (i54 == 0) {
                                if (i66 < size2 - 1) {
                                    oh0Var10 = ((ib1) arrayList.get(i66 + 1)).b.J;
                                    i65 = 0;
                                } else {
                                    i65 = kb1Var.t0;
                                    oh0Var10 = oh0Var3;
                                }
                                oh0 oh0Var110 = ib1Var6.b.L;
                                ib1Var6.f(i54, oh0Var8, oh0Var11, oh0Var9, oh0Var10, i62, i63, i64, i65, i9);
                                iMax2 = Math.max(iMax2, ib1Var6.d());
                                iC2 = ib1Var6.c() + i67;
                                if (i66 > 0) {
                                    iC2 += kb1Var.Q0;
                                }
                                i67 = iC2;
                                oh0Var11 = oh0Var110;
                                i63 = 0;
                            } else {
                                if (i66 < size2 - 1) {
                                    oh0Var9 = ((ib1) arrayList.get(i66 + 1)).b.I;
                                    i64 = 0;
                                } else {
                                    i64 = kb1Var.x0;
                                    oh0Var9 = oh0Var2;
                                }
                                oh0 oh0Var23 = ib1Var6.b.K;
                                ib1Var6.f(i54, oh0Var8, oh0Var11, oh0Var9, oh0Var10, i62, i63, i64, i65, i9);
                                iD2 = ib1Var6.d() + iMax2;
                                int iMax5 = Math.max(i67, ib1Var6.c());
                                if (i66 > 0) {
                                    iD2 += kb1Var.P0;
                                }
                                i67 = iMax5;
                                iMax2 = iD2;
                                oh0Var8 = oh0Var23;
                                i62 = 0;
                            }
                        }
                        iArr2[0] = iMax2;
                        iArr2[1] = i67;
                    }
                    c2 = c3;
                }
                c = 0;
                i22 = iArr2[c] + i3 + i10;
                i23 = iArr2[c2] + i14 + i18;
                if (mode != 1073741824) {
                    if (mode == Integer.MIN_VALUE) {
                        size3 = Math.min(i22, size3);
                    } else if (mode == 0) {
                        size3 = i22;
                    } else {
                        size3 = 0;
                    }
                }
                if (mode2 == 1073741824) {
                    iMin = i19;
                } else if (mode2 == Integer.MIN_VALUE) {
                    iMin = Math.min(i23, i19);
                } else if (mode2 == 0) {
                    iMin = i23;
                } else {
                    iMin = 0;
                }
                kb1Var.z0 = size3;
                kb1Var.A0 = iMin;
                kb1Var.O(size3);
                kb1Var.L(iMin);
                if (kb1Var.r0 > 0) {
                    z = c2;
                } else {
                    z = 0;
                }
                kb1Var.y0 = z;
            } else {
                i18 = i6;
                iArr2 = iArr;
                i19 = size4;
                i3 = i3;
                i10 = i10;
                i14 = i14;
                i24 = i15;
                ii0VarArr4 = ii0VarArr2;
                i25 = kb1Var.V0;
                if (i24 != 0) {
                    arrayList.clear();
                    ib1Var2 = new ib1(kb1Var, i25, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, i9);
                    arrayList.add(ib1Var2);
                    if (i25 == 0) {
                        i37 = 0;
                        i27 = 0;
                        i38 = 0;
                        while (i37 < i24) {
                            ii0Var2 = ii0VarArr4[i37];
                            iU = kb1Var.U(ii0Var2, i9);
                            if (ii0Var2.p0[0] == 3) {
                                i27++;
                            }
                            int i816 = i27;
                            if (i38 != i9) {
                            }
                            if (!z4) {
                                z4 = true;
                            }
                            if (z4) {
                                ib1Var2 = new ib1(kb1Var, i25, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, i9);
                                ib1Var2.n = i37;
                                arrayList.add(ib1Var2);
                            } else {
                                if (i37 > 0) {
                                    i38 = kb1Var.P0 + iU + i38;
                                }
                                ib1Var2.a(ii0Var2);
                                i37++;
                                i27 = i816;
                            }
                            i38 = iU;
                            ib1Var2.a(ii0Var2);
                            i37++;
                            i27 = i816;
                        }
                    } else {
                        i26 = 0;
                        i27 = 0;
                        i28 = 0;
                        while (i26 < i24) {
                            ii0Var = ii0VarArr4[i26];
                            iT = kb1Var.T(ii0Var, i9);
                            if (ii0Var.p0[1] == 3) {
                                i27++;
                            }
                            int i817 = i27;
                            if (i28 != i9) {
                            }
                            if (!z2) {
                                z2 = true;
                            }
                            if (z2) {
                                ib1Var2 = new ib1(kb1Var, i25, kb1Var.I, kb1Var.J, kb1Var.K, kb1Var.L, i9);
                                ib1Var2.n = i26;
                                arrayList.add(ib1Var2);
                            } else {
                                if (i26 > 0) {
                                    i28 = kb1Var.Q0 + iT + i28;
                                }
                                ib1Var2.a(ii0Var);
                                i26++;
                                i27 = i817;
                            }
                            i28 = iT;
                            ib1Var2.a(ii0Var);
                            i26++;
                            i27 = i817;
                        }
                    }
                    size = arrayList.size();
                    int i94 = kb1Var.w0;
                    int i95 = kb1Var.s0;
                    int i96 = kb1Var.x0;
                    int i97 = kb1Var.t0;
                    if (iArr3[0] != 2) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i27 > 0) {
                        while (i36 < size) {
                            ib1Var4 = (ib1) arrayList.get(i36);
                            if (i25 == 0) {
                                ib1Var4.e(i9 - ib1Var4.d());
                            } else {
                                ib1Var4.e(i9 - ib1Var4.c());
                            }
                        }
                    }
                    i30 = i94;
                    i31 = i95;
                    i32 = i96;
                    i33 = i97;
                    oh0Var4 = oh0Var;
                    oh0Var5 = oh0Var2;
                    oh0Var6 = oh0Var3;
                    oh0Var7 = oh0Var15;
                    iMax = 0;
                    i35 = 0;
                    while (i34 < size) {
                        ib1Var3 = (ib1) arrayList.get(i34);
                        if (i25 == 0) {
                            if (i34 < size - 1) {
                                oh0Var6 = ((ib1) arrayList.get(i34 + 1)).b.J;
                                i33 = 0;
                            } else {
                                i33 = kb1Var.t0;
                                oh0Var6 = oh0Var3;
                            }
                            oh0 oh0Var24 = ib1Var3.b.L;
                            ib1Var3.f(i25, oh0Var4, oh0Var7, oh0Var5, oh0Var6, i30, i31, i32, i33, i9);
                            iMax = Math.max(iMax, ib1Var3.d());
                            iC = ib1Var3.c() + i35;
                            if (i34 > 0) {
                                iC += kb1Var.Q0;
                            }
                            i35 = iC;
                            oh0Var7 = oh0Var24;
                            i31 = 0;
                        } else {
                            if (i34 < size - 1) {
                                oh0Var5 = ((ib1) arrayList.get(i34 + 1)).b.I;
                                i32 = 0;
                            } else {
                                i32 = kb1Var.x0;
                                oh0Var5 = oh0Var2;
                            }
                            oh0 oh0Var25 = ib1Var3.b.K;
                            ib1Var3.f(i25, oh0Var4, oh0Var7, oh0Var5, oh0Var6, i30, i31, i32, i33, i9);
                            iD = ib1Var3.d() + iMax;
                            int iMax6 = Math.max(i35, ib1Var3.c());
                            if (i34 > 0) {
                                iD += kb1Var.P0;
                            }
                            i35 = iMax6;
                            iMax = iD;
                            oh0Var4 = oh0Var25;
                            i30 = 0;
                        }
                    }
                    iArr2[0] = iMax;
                    iArr2[1] = i35;
                }
            }
            c2 = 1;
            c = 0;
            i22 = iArr2[c] + i3 + i10;
            i23 = iArr2[c2] + i14 + i18;
            if (mode != 1073741824) {
                if (mode == Integer.MIN_VALUE) {
                    size3 = Math.min(i22, size3);
                } else if (mode == 0) {
                    size3 = i22;
                } else {
                    size3 = 0;
                }
            }
            if (mode2 == 1073741824) {
                iMin = i19;
            } else if (mode2 == Integer.MIN_VALUE) {
                iMin = Math.min(i23, i19);
            } else if (mode2 == 0) {
                iMin = i23;
            } else {
                iMin = 0;
            }
            kb1Var.z0 = size3;
            kb1Var.A0 = iMin;
            kb1Var.O(size3);
            kb1Var.L(iMin);
            if (kb1Var.r0 > 0) {
                z = c2;
            } else {
                z = 0;
            }
            kb1Var.y0 = z;
        }
        setMeasuredDimension(kb1Var.z0, kb1Var.A0);
    }

    @Override // defpackage.sh0, android.view.View
    public final void onMeasure(int i, int i2) {
        j(this.d0, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.d0.L0 = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.d0.F0 = i;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.d0.M0 = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.d0.G0 = i;
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.d0.R0 = i;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.d0.J0 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.d0.P0 = i;
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.d0.D0 = i;
        requestLayout();
    }

    public void setLastHorizontalBias(float f) {
        this.d0.N0 = f;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i) {
        this.d0.H0 = i;
        requestLayout();
    }

    public void setLastVerticalBias(float f) {
        this.d0.O0 = f;
        requestLayout();
    }

    public void setLastVerticalStyle(int i) {
        this.d0.I0 = i;
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.d0.U0 = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        this.d0.V0 = i;
        requestLayout();
    }

    public void setPadding(int i) {
        kb1 kb1Var = this.d0;
        kb1Var.s0 = i;
        kb1Var.t0 = i;
        kb1Var.u0 = i;
        kb1Var.v0 = i;
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.d0.t0 = i;
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.d0.w0 = i;
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.d0.x0 = i;
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.d0.s0 = i;
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.d0.S0 = i;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.d0.K0 = f;
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.d0.Q0 = i;
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.d0.E0 = i;
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.d0.T0 = i;
        requestLayout();
    }
}
