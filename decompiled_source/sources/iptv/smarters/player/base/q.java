package iptv.smarters.player.base;

import io.realm.j0;
import io.realm.u0;
import iptv.smarters.player.app.MyApp;
import iptv.smarters.player.models.CategoryModel;
import iptv.smarters.player.models.EPGChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class q implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5388a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5389b;

    public /* synthetic */ q(int i10, Object obj) {
        this.f5388a = i10;
        this.f5389b = obj;
    }

    @Override // io.realm.j0
    public final void a(Object obj) {
        int i10 = this.f5388a;
        Object obj2 = this.f5389b;
        switch (i10) {
            case 0:
                List<CategoryModel> list = (List) obj2;
                u0 u0Var = (u0) obj;
                MyApp.f5310w = new ArrayList();
                HashMap hashMap = new HashMap();
                u0Var.getClass();
                io.realm.s sVar = new io.realm.s(u0Var);
                while (sVar.hasNext()) {
                    EPGChannel ePGChannel = (EPGChannel) sVar.next();
                    CategoryModel categoryModel = new CategoryModel(ePGChannel.getCategory_id(), ePGChannel.getCategory_name(), o.f5382q);
                    if (!hashMap.containsKey(categoryModel.getId())) {
                        hashMap.put(categoryModel.getId(), categoryModel);
                    }
                }
                for (CategoryModel categoryModel2 : list) {
                    if (hashMap.containsKey(categoryModel2.getId())) {
                        MyApp.f5310w.add(categoryModel2);
                    }
                }
                return;
            default:
                ArrayList arrayList = pa.j.f9397w1;
                ((pa.c) obj2).a();
                ((u0) obj).e();
                return;
        }
    }
}
