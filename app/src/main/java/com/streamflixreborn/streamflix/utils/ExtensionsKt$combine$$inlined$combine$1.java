package com.streamflixreborn.streamflix.utils;

import defpackage.bf1;
import defpackage.jb1;
import defpackage.lb1;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.tf1;
import defpackage.tk0;
import defpackage.u02;
import defpackage.v54;
import defpackage.xf1;
import defpackage.y66;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ExtensionsKt$combine$$inlined$combine$1 implements jb1 {
    final /* synthetic */ jb1[] $flows$inlined;
    final /* synthetic */ xf1 $transform$inlined$1;

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.ExtensionsKt$combine$$inlined$combine$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass2 extends u02 implements bf1 {
        final /* synthetic */ jb1[] $flows;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(jb1[] jb1VarArr) {
            super(0);
            this.$flows = jb1VarArr;
        }

        @Override // defpackage.bf1
        public final Object[] invoke() {
            return new Object[this.$flows.length];
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.ExtensionsKt$combine$$inlined$combine$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.ExtensionsKt$combine$$inlined$combine$1$3", f = "Extensions.kt", l = {329, 234}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends v54 implements tf1 {
        final /* synthetic */ xf1 $transform$inlined;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass3(qj0 qj0Var, xf1 xf1Var) {
            super(3, qj0Var);
        }

        @Override // defpackage.tf1
        public final Object invoke(lb1 lb1Var, Object[] objArr, qj0<? super pu4> qj0Var) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(qj0Var, null);
            anonymousClass3.L$0 = lb1Var;
            anonymousClass3.L$1 = objArr;
            return anonymousClass3.invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            tk0 tk0Var = tk0.R;
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    lb1 lb1Var = (lb1) this.L$0;
                    o56.d(obj);
                    this.L$0 = null;
                    this.label = 2;
                    if (lb1Var.a(obj, this) == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                return pu4.a;
            }
            o56.d(obj);
            lb1 lb1Var2 = (lb1) this.L$0;
            Object[] objArr = (Object[]) this.L$1;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            Object obj5 = objArr[3];
            Object obj6 = objArr[4];
            Object obj7 = objArr[5];
            this.L$0 = lb1Var2;
            this.label = 1;
            throw null;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            Object[] objArr = (Object[]) this.L$1;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            Object obj5 = objArr[3];
            Object obj6 = objArr[4];
            Object obj7 = objArr[5];
            throw null;
        }
    }

    public ExtensionsKt$combine$$inlined$combine$1(jb1[] jb1VarArr, xf1 xf1Var) {
        this.$flows$inlined = jb1VarArr;
    }

    @Override // defpackage.jb1
    public Object collect(lb1 lb1Var, qj0 qj0Var) {
        jb1[] jb1VarArr = this.$flows$inlined;
        Object objA = y66.a(qj0Var, lb1Var, new AnonymousClass2(jb1VarArr), new AnonymousClass3(null, null), jb1VarArr);
        return objA == tk0.R ? objA : pu4.a;
    }

    public Object collect$$forInline(lb1 lb1Var, qj0 qj0Var) {
        new sj0(qj0Var) { // from class: com.streamflixreborn.streamflix.utils.ExtensionsKt$combine$$inlined$combine$1.1
            int label;
            /* synthetic */ Object result;

            @Override // defpackage.nr
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return ExtensionsKt$combine$$inlined$combine$1.this.collect(null, this);
            }
        };
        jb1[] jb1VarArr = this.$flows$inlined;
        y66.a(qj0Var, lb1Var, new AnonymousClass2(jb1VarArr), new AnonymousClass3(null, null), jb1VarArr);
        return pu4.a;
    }
}
