package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.models.Category;
import defpackage.df1;
import defpackage.j21;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.v54;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider$getHome$2$category$1", f = "MkissaProvider.kt", l = {276}, m = "invokeSuspend")
public final class MkissaProvider$getHome$2$category$1 extends v54 implements rf1 {
    final /* synthetic */ df1 $block;
    final /* synthetic */ String $name;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MkissaProvider$getHome$2$category$1(String str, df1 df1Var, qj0<? super MkissaProvider$getHome$2$category$1> qj0Var) {
        super(2, qj0Var);
        this.$name = str;
        this.$block = df1Var;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new MkissaProvider$getHome$2$category$1(this.$name, this.$block, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super Category> qj0Var) {
        return ((MkissaProvider$getHome$2$category$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        List list;
        tk0 tk0Var = tk0.R;
        int i = this.label;
        if (i == 0) {
            o56.d(obj);
            String str3 = this.$name;
            try {
                df1 df1Var = this.$block;
                this.L$0 = str3;
                this.L$1 = str3;
                this.label = 1;
                Object objInvoke = df1Var.invoke(this);
                if (objInvoke == tk0Var) {
                    return tk0Var;
                }
                str2 = str3;
                obj = objInvoke;
                str = str2;
            } catch (Exception unused) {
                str = str3;
                list = j21.R;
                str2 = str;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) this.L$1;
            str = (String) this.L$0;
            try {
                o56.d(obj);
            } catch (Exception unused2) {
                list = j21.R;
                str2 = str;
            }
        }
        list = (List) obj;
        return new Category(str2, list);
    }
}
