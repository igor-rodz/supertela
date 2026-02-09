package iptv.smarters.player.base;

import io.realm.a0;
import iptv.smarters.player.models.ResumeModel;
import iptv.smarters.player.models.ResumeSeriesModel;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class j implements Callback {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5366q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Call f5367r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f5368s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Call f5369t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f5370u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ m f5371v;

    public /* synthetic */ j(m mVar, Call call, CountDownLatch countDownLatch, Call call2, int i10, int i11) {
        this.f5366q = i11;
        this.f5371v = mVar;
        this.f5367r = call;
        this.f5368s = countDownLatch;
        this.f5369t = call2;
        this.f5370u = i10;
    }

    @Override // retrofit2.Callback
    public final void onFailure(Call call, Throwable th) {
        switch (this.f5366q) {
            case 0:
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                int i10 = this.f5370u + 1;
                m mVar = this.f5371v;
                Call call2 = this.f5367r;
                CountDownLatch countDownLatch = this.f5368s;
                if (i10 >= 3) {
                    mVar.J(call2, countDownLatch, 0);
                    return;
                } else {
                    Call call3 = this.f5369t;
                    call3.clone().enqueue(new j(mVar, call2, countDownLatch, call3, i10, 0));
                    return;
                }
            case 1:
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused2) {
                    Thread.currentThread().interrupt();
                }
                int i11 = this.f5370u + 1;
                m mVar2 = this.f5371v;
                Call call4 = this.f5367r;
                CountDownLatch countDownLatch2 = this.f5368s;
                if (i11 >= 3) {
                    mVar2.I(call4, countDownLatch2, 0);
                    return;
                } else {
                    Call call5 = this.f5369t;
                    call5.clone().enqueue(new j(mVar2, call4, countDownLatch2, call5, i11, 1));
                    return;
                }
            default:
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused3) {
                    Thread.currentThread().interrupt();
                }
                int i12 = this.f5370u + 1;
                m mVar3 = this.f5371v;
                Call call6 = this.f5367r;
                CountDownLatch countDownLatch3 = this.f5368s;
                if (i12 >= 3) {
                    mVar3.K(call6, countDownLatch3, 0);
                    return;
                } else {
                    Call call7 = this.f5369t;
                    call7.clone().enqueue(new j(mVar3, call6, countDownLatch3, call7, i12, 2));
                    return;
                }
        }
    }

    @Override // retrofit2.Callback
    public final void onResponse(Call call, Response response) {
        switch (this.f5366q) {
            case 0:
                boolean isSuccessful = response.isSuccessful();
                Call call2 = this.f5367r;
                CountDownLatch countDownLatch = this.f5368s;
                m mVar = this.f5371v;
                if (isSuccessful && response.body() != null && !((List) response.body()).isEmpty()) {
                    List list = (List) response.body();
                    List Z = mVar.Q.Z();
                    List V = mVar.Q.V();
                    if (list.size() == 1) {
                        mVar.J(call2, countDownLatch, 0);
                        return;
                    }
                    try {
                        a0 E = a0.E();
                        E.C(new d(3, list));
                        if (!Z.isEmpty()) {
                            Iterator it = Z.iterator();
                            while (it.hasNext()) {
                                E.C(new com.google.gson.internal.a((String) it.next(), 8));
                            }
                        }
                        if (!V.isEmpty()) {
                            Iterator it2 = V.iterator();
                            while (it2.hasNext()) {
                                E.D(new g((ResumeSeriesModel) it2.next(), 1), null, null);
                            }
                        }
                        E.close();
                    } catch (Exception unused) {
                    }
                    countDownLatch.countDown();
                    mVar.x(countDownLatch);
                    return;
                }
                mVar.J(call2, countDownLatch, 0);
                return;
            case 1:
                boolean isSuccessful2 = response.isSuccessful();
                Call call3 = this.f5367r;
                CountDownLatch countDownLatch2 = this.f5368s;
                m mVar2 = this.f5371v;
                if (isSuccessful2 && response.body() != null && !((List) response.body()).isEmpty()) {
                    List N = mVar2.Q.N();
                    List O = mVar2.Q.O();
                    List list2 = (List) response.body();
                    if (list2.size() == 1) {
                        mVar2.I(call3, countDownLatch2, 0);
                        return;
                    }
                    try {
                        a0 E2 = a0.E();
                        E2.C(new d(5, list2));
                        if (!N.isEmpty()) {
                            Iterator it3 = N.iterator();
                            while (it3.hasNext()) {
                                E2.C(new com.google.gson.internal.a((String) it3.next(), 10));
                            }
                        }
                        if (!O.isEmpty()) {
                            Iterator it4 = O.iterator();
                            while (it4.hasNext()) {
                                E2.C(new com.google.gson.internal.a((String) it4.next(), 11));
                            }
                        }
                        E2.close();
                    } catch (Exception unused2) {
                    }
                    countDownLatch2.countDown();
                    mVar2.x(countDownLatch2);
                    return;
                }
                mVar2.I(call3, countDownLatch2, 0);
                return;
            default:
                boolean isSuccessful3 = response.isSuccessful();
                Call call4 = this.f5367r;
                CountDownLatch countDownLatch3 = this.f5368s;
                m mVar3 = this.f5371v;
                if (isSuccessful3 && response.body() != null && !((List) response.body()).isEmpty()) {
                    List m02 = mVar3.Q.m0();
                    List W = mVar3.Q.W();
                    List list3 = (List) response.body();
                    if (list3.size() == 1) {
                        mVar3.K(call4, countDownLatch3, 0);
                        return;
                    }
                    try {
                        a0 E3 = a0.E();
                        E3.C(new d(6, list3));
                        if (!m02.isEmpty()) {
                            Iterator it5 = m02.iterator();
                            while (it5.hasNext()) {
                                E3.C(new com.google.gson.internal.a((String) it5.next(), 14));
                            }
                        }
                        if (!W.isEmpty()) {
                            Iterator it6 = W.iterator();
                            while (it6.hasNext()) {
                                E3.C(new e((ResumeModel) it6.next(), 2));
                            }
                        }
                        E3.close();
                    } catch (Exception unused3) {
                    }
                    countDownLatch3.countDown();
                    mVar3.x(countDownLatch3);
                    return;
                }
                mVar3.K(call4, countDownLatch3, 0);
                return;
        }
    }
}
