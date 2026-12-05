package defpackage;

import android.opengl.GLES20;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yc3 {
    public static final float[] i = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] j = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};
    public static final float[] k = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public Object g;
    public Object h;

    public yc3(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.h = constraintLayout;
        this.g = constraintLayout2;
    }

    public static boolean b(int i2, int i3, int i4) {
        if (i2 == i3) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i4 == size;
        }
        return false;
    }

    public static boolean c(xc3 xc3Var) {
        wc3 wc3Var = xc3Var.a;
        wc3 wc3Var2 = xc3Var.b;
        di[] diVarArr = wc3Var.a;
        if (diVarArr.length == 1 && diVarArr[0].a == 0) {
            di[] diVarArr2 = wc3Var2.a;
            if (diVarArr2.length == 1 && diVarArr2[0].a == 0) {
                return true;
            }
        }
        return false;
    }

    public static int m(int i2) {
        return (-(i2 & 1)) ^ (i2 >>> 1);
    }

    public static long n(long j2) {
        return (-(j2 & 1)) ^ (j2 >>> 1);
    }

    public void a() {
        try {
            kj4 kj4Var = new kj4("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.h = kj4Var;
            this.b = GLES20.glGetUniformLocation(kj4Var.S, "uMvpMatrix");
            this.c = GLES20.glGetUniformLocation(((kj4) this.h).S, "uTexMatrix");
            this.d = ((kj4) this.h).v("aPosition");
            this.e = ((kj4) this.h).v("aTexCoords");
            this.f = GLES20.glGetUniformLocation(((kj4) this.h).S, "uTexture");
        } catch (ph1 e) {
            Log.e("ProjectionRenderer", "Failed to initialize the program", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x019e  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:119:0x01aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x01af  */
    /* JADX WARN: Code duplicated, block: B:124:0x01b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:130:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:133:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d1 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:141:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:143:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:153:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:155:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:158:0x0206  */
    /* JADX WARN: Code duplicated, block: B:161:0x0220  */
    /* JADX WARN: Code duplicated, block: B:162:0x0225  */
    /* JADX WARN: Code duplicated, block: B:165:0x022a  */
    /* JADX WARN: Code duplicated, block: B:168:0x0232  */
    /* JADX WARN: Code duplicated, block: B:170:0x0239  */
    /* JADX WARN: Code duplicated, block: B:173:0x023f  */
    /* JADX WARN: Code duplicated, block: B:176:0x024c  */
    /* JADX WARN: Code duplicated, block: B:178:0x0250 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x025a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x025c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:184:0x0266 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:188:0x026c  */
    /* JADX WARN: Code duplicated, block: B:190:0x0270  */
    /* JADX WARN: Code duplicated, block: B:192:0x0276  */
    /* JADX WARN: Code duplicated, block: B:193:0x027b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0299  */
    /* JADX WARN: Code duplicated, block: B:197:0x029b  */
    /* JADX WARN: Code duplicated, block: B:200:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:204:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:207:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:209:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:65:0x00da  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:78:0x0101 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x0110  */
    /* JADX WARN: Code duplicated, block: B:86:0x011b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0125  */
    /* JADX WARN: Code duplicated, block: B:90:0x0132  */
    public void d(ii0 ii0Var, ht htVar) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iB;
        int iMakeMeasureSpec3;
        int childMeasureSpec;
        ji0 ji0Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        uh0 uh0Var;
        int i2;
        int measuredWidth;
        int measuredHeight;
        int baseline;
        int i3;
        int measuredWidth2;
        int i4;
        int i5;
        int measuredHeight2;
        int i6;
        int i7;
        int iMakeMeasureSpec4;
        boolean z7;
        int i8;
        boolean z8;
        boolean z9;
        boolean z10;
        int i9;
        boolean z11;
        int i10;
        ConstraintLayout constraintLayout = (ConstraintLayout) this.h;
        if (ii0Var == null) {
            return;
        }
        oh0 oh0Var = ii0Var.K;
        oh0 oh0Var2 = ii0Var.I;
        if (ii0Var.g0 == 8) {
            htVar.e = 0;
            htVar.f = 0;
            htVar.g = 0;
            return;
        }
        if (ii0Var.T == null) {
            return;
        }
        jv3 jv3Var = ConstraintLayout.j0;
        int i11 = htVar.a;
        int i12 = htVar.b;
        int i13 = htVar.c;
        int i14 = htVar.d;
        int i15 = this.a + this.b;
        int i16 = this.c;
        View view = ii0Var.f0;
        int iB2 = t00.B(i11);
        if (iB2 == 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
        } else {
            if (iB2 != 1) {
                if (iB2 == 2) {
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.e, i16, -2);
                    boolean z12 = ii0Var.r == 1;
                    int i17 = htVar.j;
                    if (i17 == 1 || i17 == 2) {
                        boolean z13 = view.getMeasuredHeight() == ii0Var.k();
                        if (htVar.j == 2 || !z12 || ((z12 && z13) || ii0Var.A())) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ii0Var.q(), 1073741824);
                        }
                    }
                } else if (iB2 != 3) {
                    iMakeMeasureSpec2 = 0;
                } else {
                    int i18 = this.e;
                    int i19 = oh0Var2 != null ? oh0Var2.g : 0;
                    if (oh0Var != null) {
                        i19 += oh0Var.g;
                    }
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i18, i16 + i19, -1);
                }
                iB = t00.B(i12);
                if (iB != 0) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
                } else {
                    if (iB != 1) {
                        if (iB != 2) {
                            iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(this.f, i15, -2);
                            if (ii0Var.s == 1) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            i9 = htVar.j;
                            if (i9 != 1 || i9 == 2) {
                                if (view.getMeasuredWidth() == ii0Var.q()) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (htVar.j != 2 || !z10 || ((z10 && z11) || ii0Var.B())) {
                                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(ii0Var.k(), 1073741824);
                                }
                            }
                        } else if (iB != 3) {
                            childMeasureSpec = 0;
                        } else {
                            int i20 = this.f;
                            if (oh0Var2 != null) {
                                i10 = ii0Var.J.g;
                            } else {
                                i10 = 0;
                            }
                            if (oh0Var != null) {
                                i10 += ii0Var.L.g;
                            }
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i20, i15 + i10, -1);
                        }
                        ji0Var = (ji0) ii0Var.T;
                        if (ji0Var == null && lj5.b(constraintLayout.c0, 256) && view.getMeasuredWidth() == ii0Var.q() && view.getMeasuredWidth() < ji0Var.q() && view.getMeasuredHeight() == ii0Var.k() && view.getMeasuredHeight() < ji0Var.k() && view.getBaseline() == ii0Var.a0 && !ii0Var.z() && b(ii0Var.G, iMakeMeasureSpec2, ii0Var.q()) && b(ii0Var.H, childMeasureSpec, ii0Var.k())) {
                            htVar.e = ii0Var.q();
                            htVar.f = ii0Var.k();
                            htVar.g = ii0Var.a0;
                            return;
                        }
                        if (i11 == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i12 == 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i12 != 4 || i12 == 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i11 != 4 || i11 == 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z || ii0Var.W <= 0.0f) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (z2 || ii0Var.W <= 0.0f) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        if (view == null) {
                            return;
                        }
                        uh0Var = (uh0) view.getLayoutParams();
                        i2 = htVar.j;
                        if (i2 == 1 && i2 != 2 && z && ii0Var.r == 0 && z2 && ii0Var.s == 0) {
                            measuredHeight2 = 0;
                            z7 = false;
                            i8 = -1;
                            baseline = 0;
                            measuredWidth2 = 0;
                        } else {
                            if ((view instanceof y15) || !(ii0Var instanceof kb1)) {
                                view.measure(iMakeMeasureSpec2, childMeasureSpec);
                            } else {
                                ((y15) view).j((kb1) ii0Var, iMakeMeasureSpec2, childMeasureSpec);
                            }
                            ii0Var.G = iMakeMeasureSpec2;
                            ii0Var.H = childMeasureSpec;
                            ii0Var.g = false;
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            i3 = ii0Var.u;
                            if (i3 > 0) {
                                measuredWidth2 = Math.max(i3, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i4 = ii0Var.v;
                            if (i4 > 0) {
                                measuredWidth2 = Math.min(i4, measuredWidth2);
                            }
                            i5 = ii0Var.x;
                            if (i5 > 0) {
                                measuredHeight2 = Math.max(i5, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i6 = childMeasureSpec;
                            i7 = ii0Var.y;
                            if (i7 > 0) {
                                measuredHeight2 = Math.min(i7, measuredHeight2);
                            }
                            if (!lj5.b(constraintLayout.c0, 1)) {
                                if (!z5 && z3) {
                                    measuredWidth2 = (int) ((measuredHeight2 * ii0Var.W) + 0.5f);
                                } else if (z6 && z4) {
                                    measuredHeight2 = (int) ((measuredWidth2 / ii0Var.W) + 0.5f);
                                }
                            }
                            if (measuredWidth == measuredWidth2 || measuredHeight != measuredHeight2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                } else {
                                    iMakeMeasureSpec4 = i6;
                                }
                                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                                ii0Var.G = iMakeMeasureSpec2;
                                ii0Var.H = iMakeMeasureSpec4;
                                z7 = false;
                                ii0Var.g = false;
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                z7 = false;
                            }
                            i8 = -1;
                        }
                        if (baseline != i8) {
                            z8 = true;
                        } else {
                            z8 = z7;
                        }
                        if (measuredWidth2 == htVar.c || measuredHeight2 != htVar.d) {
                            z9 = true;
                        } else {
                            z9 = z7;
                        }
                        htVar.i = z9;
                        if (uh0Var.c0) {
                            z8 = true;
                        }
                        if (z8 && baseline != -1 && ii0Var.a0 != baseline) {
                            htVar.i = true;
                        }
                        htVar.e = measuredWidth2;
                        htVar.f = measuredHeight2;
                        htVar.h = z8;
                        htVar.g = baseline;
                    }
                    iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(this.f, i15, -2);
                }
                childMeasureSpec = iMakeMeasureSpec3;
                ji0Var = (ji0) ii0Var.T;
                if (ji0Var == null) {
                }
                if (i11 == 3) {
                    z = true;
                } else {
                    z = false;
                }
                if (i12 == 3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i12 != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i11 != 4) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (z) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (z2) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                if (view == null) {
                    return;
                }
                uh0Var = (uh0) view.getLayoutParams();
                i2 = htVar.j;
                if (i2 == 1) {
                    if (view instanceof y15) {
                        view.measure(iMakeMeasureSpec2, childMeasureSpec);
                    } else {
                        view.measure(iMakeMeasureSpec2, childMeasureSpec);
                    }
                    ii0Var.G = iMakeMeasureSpec2;
                    ii0Var.H = childMeasureSpec;
                    ii0Var.g = false;
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    i3 = ii0Var.u;
                    if (i3 > 0) {
                        measuredWidth2 = Math.max(i3, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i4 = ii0Var.v;
                    if (i4 > 0) {
                        measuredWidth2 = Math.min(i4, measuredWidth2);
                    }
                    i5 = ii0Var.x;
                    if (i5 > 0) {
                        measuredHeight2 = Math.max(i5, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i6 = childMeasureSpec;
                    i7 = ii0Var.y;
                    if (i7 > 0) {
                        measuredHeight2 = Math.min(i7, measuredHeight2);
                    }
                    if (!lj5.b(constraintLayout.c0, 1)) {
                        if (!z5) {
                            if (z6) {
                                measuredHeight2 = (int) ((measuredWidth2 / ii0Var.W) + 0.5f);
                            }
                        } else if (z6) {
                            measuredHeight2 = (int) ((measuredWidth2 / ii0Var.W) + 0.5f);
                        }
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        } else {
                            iMakeMeasureSpec4 = i6;
                        }
                        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                        ii0Var.G = iMakeMeasureSpec2;
                        ii0Var.H = iMakeMeasureSpec4;
                        z7 = false;
                        ii0Var.g = false;
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        } else {
                            iMakeMeasureSpec4 = i6;
                        }
                        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                        ii0Var.G = iMakeMeasureSpec2;
                        ii0Var.H = iMakeMeasureSpec4;
                        z7 = false;
                        ii0Var.g = false;
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                    i8 = -1;
                } else {
                    if (view instanceof y15) {
                        view.measure(iMakeMeasureSpec2, childMeasureSpec);
                    } else {
                        view.measure(iMakeMeasureSpec2, childMeasureSpec);
                    }
                    ii0Var.G = iMakeMeasureSpec2;
                    ii0Var.H = childMeasureSpec;
                    ii0Var.g = false;
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    i3 = ii0Var.u;
                    if (i3 > 0) {
                        measuredWidth2 = Math.max(i3, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i4 = ii0Var.v;
                    if (i4 > 0) {
                        measuredWidth2 = Math.min(i4, measuredWidth2);
                    }
                    i5 = ii0Var.x;
                    if (i5 > 0) {
                        measuredHeight2 = Math.max(i5, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i6 = childMeasureSpec;
                    i7 = ii0Var.y;
                    if (i7 > 0) {
                        measuredHeight2 = Math.min(i7, measuredHeight2);
                    }
                    if (!lj5.b(constraintLayout.c0, 1)) {
                        if (!z5) {
                            if (z6) {
                                measuredHeight2 = (int) ((measuredWidth2 / ii0Var.W) + 0.5f);
                            }
                        } else if (z6) {
                            measuredHeight2 = (int) ((measuredWidth2 / ii0Var.W) + 0.5f);
                        }
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        } else {
                            iMakeMeasureSpec4 = i6;
                        }
                        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                        ii0Var.G = iMakeMeasureSpec2;
                        ii0Var.H = iMakeMeasureSpec4;
                        z7 = false;
                        ii0Var.g = false;
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        } else {
                            iMakeMeasureSpec4 = i6;
                        }
                        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                        ii0Var.G = iMakeMeasureSpec2;
                        ii0Var.H = iMakeMeasureSpec4;
                        z7 = false;
                        ii0Var.g = false;
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                    i8 = -1;
                }
                if (baseline != i8) {
                    z8 = true;
                } else {
                    z8 = z7;
                }
                if (measuredWidth2 == htVar.c) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                htVar.i = z9;
                if (uh0Var.c0) {
                    z8 = true;
                }
                if (z8) {
                    htVar.i = true;
                }
                htVar.e = measuredWidth2;
                htVar.f = measuredHeight2;
                htVar.h = z8;
                htVar.g = baseline;
            }
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.e, i16, -2);
        }
        iMakeMeasureSpec2 = iMakeMeasureSpec;
        iB = t00.B(i12);
        if (iB != 0) {
            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
        } else {
            if (iB != 1) {
                if (iB != 2) {
                    iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(this.f, i15, -2);
                    if (ii0Var.s == 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    i9 = htVar.j;
                    if (i9 != 1) {
                        if (view.getMeasuredWidth() == ii0Var.q()) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (htVar.j != 2) {
                            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(ii0Var.k(), 1073741824);
                        } else {
                            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(ii0Var.k(), 1073741824);
                        }
                    } else {
                        if (view.getMeasuredWidth() == ii0Var.q()) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (htVar.j != 2) {
                            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(ii0Var.k(), 1073741824);
                        } else {
                            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(ii0Var.k(), 1073741824);
                        }
                    }
                } else if (iB != 3) {
                    childMeasureSpec = 0;
                } else {
                    int i21 = this.f;
                    if (oh0Var2 != null) {
                        i10 = ii0Var.J.g;
                    } else {
                        i10 = 0;
                    }
                    if (oh0Var != null) {
                        i10 += ii0Var.L.g;
                    }
                    childMeasureSpec = ViewGroup.getChildMeasureSpec(i21, i15 + i10, -1);
                }
                ji0Var = (ji0) ii0Var.T;
                if (ji0Var == null) {
                }
                if (i11 == 3) {
                    z = true;
                } else {
                    z = false;
                }
                if (i12 == 3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i12 != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i11 != 4) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (z) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (z2) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                if (view == null) {
                    return;
                }
                uh0Var = (uh0) view.getLayoutParams();
                i2 = htVar.j;
                if (i2 == 1) {
                    if (view instanceof y15) {
                        view.measure(iMakeMeasureSpec2, childMeasureSpec);
                    } else {
                        view.measure(iMakeMeasureSpec2, childMeasureSpec);
                    }
                    ii0Var.G = iMakeMeasureSpec2;
                    ii0Var.H = childMeasureSpec;
                    ii0Var.g = false;
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    i3 = ii0Var.u;
                    if (i3 > 0) {
                        measuredWidth2 = Math.max(i3, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i4 = ii0Var.v;
                    if (i4 > 0) {
                        measuredWidth2 = Math.min(i4, measuredWidth2);
                    }
                    i5 = ii0Var.x;
                    if (i5 > 0) {
                        measuredHeight2 = Math.max(i5, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i6 = childMeasureSpec;
                    i7 = ii0Var.y;
                    if (i7 > 0) {
                        measuredHeight2 = Math.min(i7, measuredHeight2);
                    }
                    if (!lj5.b(constraintLayout.c0, 1)) {
                        if (!z5) {
                            if (z6) {
                                measuredHeight2 = (int) ((measuredWidth2 / ii0Var.W) + 0.5f);
                            }
                        } else if (z6) {
                            measuredHeight2 = (int) ((measuredWidth2 / ii0Var.W) + 0.5f);
                        }
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        } else {
                            iMakeMeasureSpec4 = i6;
                        }
                        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                        ii0Var.G = iMakeMeasureSpec2;
                        ii0Var.H = iMakeMeasureSpec4;
                        z7 = false;
                        ii0Var.g = false;
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        } else {
                            iMakeMeasureSpec4 = i6;
                        }
                        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                        ii0Var.G = iMakeMeasureSpec2;
                        ii0Var.H = iMakeMeasureSpec4;
                        z7 = false;
                        ii0Var.g = false;
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                    i8 = -1;
                } else {
                    if (view instanceof y15) {
                        view.measure(iMakeMeasureSpec2, childMeasureSpec);
                    } else {
                        view.measure(iMakeMeasureSpec2, childMeasureSpec);
                    }
                    ii0Var.G = iMakeMeasureSpec2;
                    ii0Var.H = childMeasureSpec;
                    ii0Var.g = false;
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    i3 = ii0Var.u;
                    if (i3 > 0) {
                        measuredWidth2 = Math.max(i3, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i4 = ii0Var.v;
                    if (i4 > 0) {
                        measuredWidth2 = Math.min(i4, measuredWidth2);
                    }
                    i5 = ii0Var.x;
                    if (i5 > 0) {
                        measuredHeight2 = Math.max(i5, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i6 = childMeasureSpec;
                    i7 = ii0Var.y;
                    if (i7 > 0) {
                        measuredHeight2 = Math.min(i7, measuredHeight2);
                    }
                    if (!lj5.b(constraintLayout.c0, 1)) {
                        if (!z5) {
                            if (z6) {
                                measuredHeight2 = (int) ((measuredWidth2 / ii0Var.W) + 0.5f);
                            }
                        } else if (z6) {
                            measuredHeight2 = (int) ((measuredWidth2 / ii0Var.W) + 0.5f);
                        }
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        } else {
                            iMakeMeasureSpec4 = i6;
                        }
                        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                        ii0Var.G = iMakeMeasureSpec2;
                        ii0Var.H = iMakeMeasureSpec4;
                        z7 = false;
                        ii0Var.g = false;
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        } else {
                            iMakeMeasureSpec4 = i6;
                        }
                        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                        ii0Var.G = iMakeMeasureSpec2;
                        ii0Var.H = iMakeMeasureSpec4;
                        z7 = false;
                        ii0Var.g = false;
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                    i8 = -1;
                }
                if (baseline != i8) {
                    z8 = true;
                } else {
                    z8 = z7;
                }
                if (measuredWidth2 == htVar.c) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                htVar.i = z9;
                if (uh0Var.c0) {
                    z8 = true;
                }
                if (z8) {
                    htVar.i = true;
                }
                htVar.e = measuredWidth2;
                htVar.f = measuredHeight2;
                htVar.h = z8;
                htVar.g = baseline;
            }
            iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(this.f, i15, -2);
        }
        childMeasureSpec = iMakeMeasureSpec3;
        ji0Var = (ji0) ii0Var.T;
        if (ji0Var == null) {
        }
        if (i11 == 3) {
            z = true;
        } else {
            z = false;
        }
        if (i12 == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i12 != 4) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (i11 != 4) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (z) {
            z5 = false;
        } else {
            z5 = false;
        }
        if (z2) {
            z6 = false;
        } else {
            z6 = false;
        }
        if (view == null) {
            return;
        }
        uh0Var = (uh0) view.getLayoutParams();
        i2 = htVar.j;
        if (i2 == 1) {
            if (view instanceof y15) {
                view.measure(iMakeMeasureSpec2, childMeasureSpec);
            } else {
                view.measure(iMakeMeasureSpec2, childMeasureSpec);
            }
            ii0Var.G = iMakeMeasureSpec2;
            ii0Var.H = childMeasureSpec;
            ii0Var.g = false;
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            baseline = view.getBaseline();
            i3 = ii0Var.u;
            if (i3 > 0) {
                measuredWidth2 = Math.max(i3, measuredWidth);
            } else {
                measuredWidth2 = measuredWidth;
            }
            i4 = ii0Var.v;
            if (i4 > 0) {
                measuredWidth2 = Math.min(i4, measuredWidth2);
            }
            i5 = ii0Var.x;
            if (i5 > 0) {
                measuredHeight2 = Math.max(i5, measuredHeight);
            } else {
                measuredHeight2 = measuredHeight;
            }
            i6 = childMeasureSpec;
            i7 = ii0Var.y;
            if (i7 > 0) {
                measuredHeight2 = Math.min(i7, measuredHeight2);
            }
            if (!lj5.b(constraintLayout.c0, 1)) {
                if (!z5) {
                    if (z6) {
                        measuredHeight2 = (int) ((measuredWidth2 / ii0Var.W) + 0.5f);
                    }
                } else if (z6) {
                    measuredHeight2 = (int) ((measuredWidth2 / ii0Var.W) + 0.5f);
                }
            }
            if (measuredWidth == measuredWidth2) {
                if (measuredWidth != measuredWidth2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                } else {
                    iMakeMeasureSpec4 = i6;
                }
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                ii0Var.G = iMakeMeasureSpec2;
                ii0Var.H = iMakeMeasureSpec4;
                z7 = false;
                ii0Var.g = false;
                measuredWidth2 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
            } else {
                if (measuredWidth != measuredWidth2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                } else {
                    iMakeMeasureSpec4 = i6;
                }
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                ii0Var.G = iMakeMeasureSpec2;
                ii0Var.H = iMakeMeasureSpec4;
                z7 = false;
                ii0Var.g = false;
                measuredWidth2 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
            }
            i8 = -1;
        } else {
            if (view instanceof y15) {
                view.measure(iMakeMeasureSpec2, childMeasureSpec);
            } else {
                view.measure(iMakeMeasureSpec2, childMeasureSpec);
            }
            ii0Var.G = iMakeMeasureSpec2;
            ii0Var.H = childMeasureSpec;
            ii0Var.g = false;
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            baseline = view.getBaseline();
            i3 = ii0Var.u;
            if (i3 > 0) {
                measuredWidth2 = Math.max(i3, measuredWidth);
            } else {
                measuredWidth2 = measuredWidth;
            }
            i4 = ii0Var.v;
            if (i4 > 0) {
                measuredWidth2 = Math.min(i4, measuredWidth2);
            }
            i5 = ii0Var.x;
            if (i5 > 0) {
                measuredHeight2 = Math.max(i5, measuredHeight);
            } else {
                measuredHeight2 = measuredHeight;
            }
            i6 = childMeasureSpec;
            i7 = ii0Var.y;
            if (i7 > 0) {
                measuredHeight2 = Math.min(i7, measuredHeight2);
            }
            if (!lj5.b(constraintLayout.c0, 1)) {
                if (!z5) {
                    if (z6) {
                        measuredHeight2 = (int) ((measuredWidth2 / ii0Var.W) + 0.5f);
                    }
                } else if (z6) {
                    measuredHeight2 = (int) ((measuredWidth2 / ii0Var.W) + 0.5f);
                }
            }
            if (measuredWidth == measuredWidth2) {
                if (measuredWidth != measuredWidth2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                } else {
                    iMakeMeasureSpec4 = i6;
                }
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                ii0Var.G = iMakeMeasureSpec2;
                ii0Var.H = iMakeMeasureSpec4;
                z7 = false;
                ii0Var.g = false;
                measuredWidth2 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
            } else {
                if (measuredWidth != measuredWidth2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                } else {
                    iMakeMeasureSpec4 = i6;
                }
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                ii0Var.G = iMakeMeasureSpec2;
                ii0Var.H = iMakeMeasureSpec4;
                z7 = false;
                ii0Var.g = false;
                measuredWidth2 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
            }
            i8 = -1;
        }
        if (baseline != i8) {
            z8 = true;
        } else {
            z8 = z7;
        }
        if (measuredWidth2 == htVar.c) {
            z9 = true;
        } else {
            z9 = true;
        }
        htVar.i = z9;
        if (uh0Var.c0) {
            z8 = true;
        }
        if (z8) {
            htVar.i = true;
        }
        htVar.e = measuredWidth2;
        htVar.f = measuredHeight2;
        htVar.h = z8;
        htVar.g = baseline;
    }

    public int e(int i2) {
        if (i2 < 0) {
            throw tb5.c();
        }
        int i3 = i2 + this.d;
        if (i3 < 0) {
            throw tb5.d();
        }
        int i4 = this.f;
        if (i3 > i4) {
            throw tb5.e();
        }
        this.f = i3;
        int i5 = this.b + this.c;
        this.b = i5;
        if (i5 <= i3) {
            this.c = 0;
            return i4;
        }
        int i6 = i5 - i3;
        this.c = i6;
        this.b = i5 - i6;
        return i4;
    }

    public int f() throws tb5 {
        int i2 = this.d;
        if (this.b - i2 < 4) {
            throw tb5.e();
        }
        byte[] bArr = (byte[]) this.h;
        this.d = i2 + 4;
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public int g() {
        int i2;
        int i3 = this.d;
        int i4 = this.b;
        if (i4 != i3) {
            byte[] bArr = (byte[]) this.h;
            int i5 = i3 + 1;
            byte b = bArr[i3];
            if (b >= 0) {
                this.d = i5;
                return b;
            }
            if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                int i7 = (bArr[i5] << 7) ^ b;
                if (i7 < 0) {
                    i2 = i7 ^ (-128);
                } else {
                    int i8 = i3 + 3;
                    int i9 = (bArr[i6] << 14) ^ i7;
                    if (i9 >= 0) {
                        i2 = i9 ^ 16256;
                    } else {
                        int i10 = i3 + 4;
                        int i11 = i9 ^ (bArr[i8] << 21);
                        if (i11 < 0) {
                            i2 = (-2080896) ^ i11;
                        } else {
                            i8 = i3 + 5;
                            byte b2 = bArr[i10];
                            int i12 = (i11 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i10 = i3 + 6;
                                if (bArr[i8] < 0) {
                                    i8 = i3 + 7;
                                    if (bArr[i10] < 0) {
                                        i10 = i3 + 8;
                                        if (bArr[i8] < 0) {
                                            i8 = i3 + 9;
                                            if (bArr[i10] < 0) {
                                                int i13 = i3 + 10;
                                                if (bArr[i8] >= 0) {
                                                    i6 = i13;
                                                    i2 = i12;
                                                }
                                            }
                                        }
                                    }
                                }
                                i2 = i12;
                            }
                            i2 = i12;
                        }
                        i6 = i10;
                    }
                    i6 = i8;
                }
                this.d = i6;
                return i2;
            }
        }
        return (int) k();
    }

    public int h() {
        if (l()) {
            this.e = 0;
            return 0;
        }
        int iG = g();
        this.e = iG;
        if ((iG >>> 3) != 0) {
            return iG;
        }
        throw new tb5("Protocol message contained an invalid tag (zero).");
    }

    public long i() throws tb5 {
        int i2 = this.d;
        if (this.b - i2 < 8) {
            throw tb5.e();
        }
        byte[] bArr = (byte[]) this.h;
        this.d = i2 + 8;
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    public long j() {
        long j2;
        long j3;
        int i2 = this.d;
        int i3 = this.b;
        if (i3 != i2) {
            byte[] bArr = (byte[]) this.h;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.d = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    j2 = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        j2 = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            long j4 = (-2080896) ^ i10;
                            i5 = i9;
                            j2 = j4;
                        } else {
                            i7 = i2 + 5;
                            long j5 = ((long) i10) ^ (((long) bArr[i9]) << 28);
                            if (j5 >= 0) {
                                j2 = j5 ^ 266354560;
                            } else {
                                i5 = i2 + 6;
                                long j6 = (((long) bArr[i7]) << 35) ^ j5;
                                if (j6 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    int i11 = i2 + 7;
                                    long j7 = j6 ^ (((long) bArr[i5]) << 42);
                                    if (j7 >= 0) {
                                        j2 = j7 ^ 4363953127296L;
                                    } else {
                                        i5 = i2 + 8;
                                        j6 = j7 ^ (((long) bArr[i11]) << 49);
                                        if (j6 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i11 = i2 + 9;
                                            long j8 = (j6 ^ (((long) bArr[i5]) << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                i5 = i2 + 10;
                                                if (bArr[i11] >= 0) {
                                                    j2 = j8;
                                                }
                                            } else {
                                                j2 = j8;
                                            }
                                        }
                                    }
                                    i5 = i11;
                                }
                                j2 = j6 ^ j3;
                            }
                        }
                    }
                    i5 = i7;
                }
                this.d = i5;
                return j2;
            }
        }
        return k();
    }

    public long k() throws tb5 {
        long j2 = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            int i3 = this.d;
            if (i3 == this.b) {
                throw tb5.e();
            }
            byte[] bArr = (byte[]) this.h;
            this.d = i3 + 1;
            byte b = bArr[i3];
            j2 |= ((long) (b & 127)) << i2;
            if ((b & 128) == 0) {
                return j2;
            }
        }
        throw new tb5("CodedInputStream encountered a malformed varint.");
    }

    public boolean l() {
        return this.d == this.b;
    }
}
