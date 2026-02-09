package iptv.smarters.player.base;

import io.realm.u0;
import iptv.smarters.player.models.ResumeModel;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements ha.g {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5320q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ m f5321r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ u0 f5322s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ List f5323t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ List f5324u;

    public /* synthetic */ a(m mVar, u0 u0Var, List list, List list2, int i10) {
        this.f5320q = i10;
        this.f5321r = mVar;
        this.f5322s = u0Var;
        this.f5323t = list;
        this.f5324u = list2;
    }

    @Override // ha.g
    public final void j(Object obj) {
        List list = (List) obj;
        switch (this.f5320q) {
            case 0:
                int size = this.f5322s.size();
                int size2 = list.size();
                m mVar = this.f5321r;
                if (size != size2) {
                    mVar.S.C(new d(0, list));
                    List list2 = this.f5323t;
                    if (!list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            mVar.S.C(new com.google.gson.internal.a((String) it.next(), 3));
                        }
                    }
                    List list3 = this.f5324u;
                    if (!list3.isEmpty()) {
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            mVar.S.C(new com.google.gson.internal.a((String) it2.next(), 4));
                        }
                    }
                }
                if (!mVar.X) {
                    mVar.E(list);
                    return;
                }
                return;
            default:
                int size3 = this.f5322s.size();
                int size4 = list.size();
                m mVar2 = this.f5321r;
                if (size3 != size4) {
                    mVar2.S.C(new d(1, list));
                    List list4 = this.f5323t;
                    if (!list4.isEmpty()) {
                        Iterator it3 = list4.iterator();
                        while (it3.hasNext()) {
                            mVar2.S.C(new com.google.gson.internal.a((String) it3.next(), 5));
                        }
                    }
                    List list5 = this.f5324u;
                    if (!list5.isEmpty()) {
                        Iterator it4 = list5.iterator();
                        while (it4.hasNext()) {
                            mVar2.S.C(new e((ResumeModel) it4.next(), 0));
                        }
                    }
                }
                if (!mVar2.X) {
                    mVar2.G(list);
                    return;
                }
                return;
        }
    }
}
