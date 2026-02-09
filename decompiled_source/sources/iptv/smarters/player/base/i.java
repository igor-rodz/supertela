package iptv.smarters.player.base;

import androidx.media3.common.PlaybackException;
import io.realm.a0;
import io.realm.z;
import iptv.smarters.player.models.CategoryModel;
import iptv.smarters.player.models.EPGChannel;
import iptv.smarters.player.models.MovieModel;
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
public final class i implements Callback {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5362q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f5363r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5364s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ m f5365t;

    public /* synthetic */ i(m mVar, CountDownLatch countDownLatch, int i10, int i11) {
        this.f5362q = i11;
        this.f5365t = mVar;
        this.f5363r = countDownLatch;
        this.f5364s = i10;
    }

    @Override // retrofit2.Callback
    public final void onFailure(Call call, Throwable th) {
        switch (this.f5362q) {
            case 0:
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                this.f5365t.K(call, this.f5363r, this.f5364s + 1);
                return;
            case 1:
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused2) {
                    Thread.currentThread().interrupt();
                }
                this.f5365t.J(call, this.f5363r, this.f5364s + 1);
                return;
            case 2:
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused3) {
                    Thread.currentThread().interrupt();
                }
                this.f5365t.F(call, this.f5363r, this.f5364s + 1);
                return;
            case 3:
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused4) {
                    Thread.currentThread().interrupt();
                }
                this.f5365t.P(call, this.f5363r, this.f5364s + 1);
                return;
            case 4:
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused5) {
                    Thread.currentThread().interrupt();
                }
                this.f5365t.L(call, this.f5363r, this.f5364s + 1);
                return;
            default:
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused6) {
                    Thread.currentThread().interrupt();
                }
                this.f5365t.I(call, this.f5363r, this.f5364s + 1);
                return;
        }
    }

    @Override // retrofit2.Callback
    public final void onResponse(Call call, final Response response) {
        switch (this.f5362q) {
            case 0:
                boolean isSuccessful = response.isSuccessful();
                CountDownLatch countDownLatch = this.f5363r;
                m mVar = this.f5365t;
                if (isSuccessful && response.body() != null && !((List) response.body()).isEmpty()) {
                    List m02 = mVar.Q.m0();
                    List W = mVar.Q.W();
                    try {
                        a0 E = a0.E();
                        final int i10 = 0;
                        E.C(new z() { // from class: iptv.smarters.player.base.h
                            @Override // io.realm.z
                            public final void a(a0 a0Var) {
                                switch (i10) {
                                    case 0:
                                        a0Var.I(MovieModel.class).f().d();
                                        a0Var.B((Iterable) response.body(), new io.realm.l[0]);
                                        return;
                                    default:
                                        a0Var.I(EPGChannel.class).f().d();
                                        a0Var.B((Iterable) response.body(), new io.realm.l[0]);
                                        return;
                                }
                            }
                        });
                        if (!m02.isEmpty()) {
                            Iterator it = m02.iterator();
                            while (it.hasNext()) {
                                E.C(new com.google.gson.internal.a((String) it.next(), 7));
                            }
                        }
                        if (!W.isEmpty()) {
                            Iterator it2 = W.iterator();
                            while (it2.hasNext()) {
                                E.C(new e((ResumeModel) it2.next(), 1));
                            }
                        }
                        E.close();
                    } catch (Exception unused) {
                    }
                    countDownLatch.countDown();
                    mVar.x(countDownLatch);
                    return;
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused2) {
                    Thread.currentThread().interrupt();
                }
                mVar.K(call, countDownLatch, this.f5364s + 1);
                return;
            case 1:
                boolean isSuccessful2 = response.isSuccessful();
                CountDownLatch countDownLatch2 = this.f5363r;
                m mVar2 = this.f5365t;
                if (isSuccessful2 && response.body() != null && !((List) response.body()).isEmpty()) {
                    List list = (List) response.body();
                    List Z = mVar2.Q.Z();
                    List V = mVar2.Q.V();
                    try {
                        a0 E2 = a0.E();
                        E2.C(new d(4, list));
                        if (!Z.isEmpty()) {
                            Iterator it3 = Z.iterator();
                            while (it3.hasNext()) {
                                E2.C(new com.google.gson.internal.a((String) it3.next(), 9));
                            }
                        }
                        if (!V.isEmpty()) {
                            Iterator it4 = V.iterator();
                            while (it4.hasNext()) {
                                E2.D(new g((ResumeSeriesModel) it4.next(), 2), null, null);
                            }
                        }
                        E2.close();
                    } catch (Exception unused3) {
                    }
                    countDownLatch2.countDown();
                    mVar2.x(countDownLatch2);
                    return;
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused4) {
                    Thread.currentThread().interrupt();
                }
                mVar2.J(call, countDownLatch2, this.f5364s + 1);
                return;
            case 2:
                boolean isSuccessful3 = response.isSuccessful();
                CountDownLatch countDownLatch3 = this.f5363r;
                m mVar3 = this.f5365t;
                if (isSuccessful3 && response.body() != null) {
                    List<CategoryModel> list2 = (List) response.body();
                    int i11 = 0;
                    while (true) {
                        int size = list2.size();
                        o oVar = o.f5382q;
                        if (i11 < size) {
                            ((CategoryModel) list2.get(i11)).setType(oVar);
                            i11++;
                        } else {
                            list2.add(0, new CategoryModel("resume_id", mVar3.P.getRecently_viewed(), oVar));
                            list2.add(1, new CategoryModel("all_id", mVar3.P.getAll(), oVar));
                            list2.add(2, new CategoryModel("fav_id", mVar3.P.getFavorite(), oVar));
                            list2.add(3, new CategoryModel("lock_id", mVar3.P.getLock(), oVar));
                            List R = mVar3.Q.R();
                            int i12 = PlaybackException.ERROR_CODE_DRM_UNSPECIFIED;
                            for (int i13 = 0; i13 < R.size(); i13++) {
                                list2.add(i13 + 5, new CategoryModel(String.valueOf(i12), (String) R.get(i13), oVar));
                                i12 += PlaybackException.ERROR_CODE_UNSPECIFIED;
                            }
                            for (CategoryModel categoryModel : list2) {
                                String lowerCase = categoryModel.getName().toLowerCase();
                                if (lowerCase.contains("adult") || lowerCase.contains("xxx") || lowerCase.contains("porn")) {
                                    r.f5404q.add(categoryModel.getId());
                                }
                            }
                            mVar3.Q.t0(list2);
                            countDownLatch3.countDown();
                            mVar3.N(countDownLatch3);
                            return;
                        }
                    }
                } else {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused5) {
                        Thread.currentThread().interrupt();
                    }
                    mVar3.F(call, countDownLatch3, this.f5364s + 1);
                    return;
                }
                break;
            case 3:
                boolean isSuccessful4 = response.isSuccessful();
                CountDownLatch countDownLatch4 = this.f5363r;
                m mVar4 = this.f5365t;
                if (isSuccessful4 && response.body() != null) {
                    List<CategoryModel> list3 = (List) response.body();
                    int i14 = 0;
                    while (true) {
                        int size2 = list3.size();
                        o oVar2 = o.f5383r;
                        if (i14 < size2) {
                            ((CategoryModel) list3.get(i14)).setType(oVar2);
                            i14++;
                        } else {
                            list3.add(0, new CategoryModel("resume_id", mVar4.P.getResume_to_watch(), oVar2));
                            list3.add(1, new CategoryModel("all_id", mVar4.P.getAll(), oVar2));
                            list3.add(2, new CategoryModel("fav_id", mVar4.P.getFavorite(), oVar2));
                            mVar4.Q.C0(list3);
                            for (CategoryModel categoryModel2 : list3) {
                                String lowerCase2 = categoryModel2.getName().toLowerCase();
                                if (lowerCase2.contains("adult") || lowerCase2.contains("xxx") || lowerCase2.contains("porn")) {
                                    r.f5405r.add(categoryModel2.getId());
                                }
                            }
                            countDownLatch4.countDown();
                            mVar4.N(countDownLatch4);
                            return;
                        }
                    }
                } else {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused6) {
                        Thread.currentThread().interrupt();
                    }
                    mVar4.P(call, countDownLatch4, this.f5364s + 1);
                    return;
                }
                break;
            case 4:
                boolean isSuccessful5 = response.isSuccessful();
                CountDownLatch countDownLatch5 = this.f5363r;
                m mVar5 = this.f5365t;
                if (isSuccessful5 && response.body() != null) {
                    List list4 = (List) response.body();
                    int i15 = 0;
                    while (true) {
                        int size3 = list4.size();
                        o oVar3 = o.f5384s;
                        if (i15 < size3) {
                            ((CategoryModel) list4.get(i15)).setType(oVar3);
                            i15++;
                        } else {
                            list4.add(0, new CategoryModel("resume_id", mVar5.P.getRecently_viewed(), oVar3));
                            list4.add(1, new CategoryModel("all_id", mVar5.P.getAll(), oVar3));
                            list4.add(2, new CategoryModel("fav_id", mVar5.P.getFavorite(), oVar3));
                            mVar5.Q.y0(list4);
                            countDownLatch5.countDown();
                            mVar5.N(countDownLatch5);
                            return;
                        }
                    }
                } else {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused7) {
                        Thread.currentThread().interrupt();
                    }
                    mVar5.L(call, countDownLatch5, this.f5364s + 1);
                    return;
                }
                break;
            default:
                boolean isSuccessful6 = response.isSuccessful();
                CountDownLatch countDownLatch6 = this.f5363r;
                m mVar6 = this.f5365t;
                if (isSuccessful6 && response.body() != null && !((List) response.body()).isEmpty()) {
                    List N = mVar6.Q.N();
                    List O = mVar6.Q.O();
                    try {
                        a0 E3 = a0.E();
                        final int i16 = 1;
                        E3.C(new z() { // from class: iptv.smarters.player.base.h
                            @Override // io.realm.z
                            public final void a(a0 a0Var) {
                                switch (i16) {
                                    case 0:
                                        a0Var.I(MovieModel.class).f().d();
                                        a0Var.B((Iterable) response.body(), new io.realm.l[0]);
                                        return;
                                    default:
                                        a0Var.I(EPGChannel.class).f().d();
                                        a0Var.B((Iterable) response.body(), new io.realm.l[0]);
                                        return;
                                }
                            }
                        });
                        if (!N.isEmpty()) {
                            Iterator it5 = N.iterator();
                            while (it5.hasNext()) {
                                E3.C(new com.google.gson.internal.a((String) it5.next(), 12));
                            }
                        }
                        if (!O.isEmpty()) {
                            Iterator it6 = O.iterator();
                            while (it6.hasNext()) {
                                E3.C(new com.google.gson.internal.a((String) it6.next(), 13));
                            }
                        }
                        E3.close();
                    } catch (Exception unused8) {
                    }
                    countDownLatch6.countDown();
                    mVar6.x(countDownLatch6);
                    return;
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused9) {
                    Thread.currentThread().interrupt();
                }
                mVar6.I(call, countDownLatch6, this.f5364s + 1);
                return;
        }
    }
}
