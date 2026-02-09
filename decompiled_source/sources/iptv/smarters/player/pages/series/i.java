package iptv.smarters.player.pages.series;

import android.util.Log;
import iptv.smarters.player.base.view.LiveHorizontalGridView;
import iptv.smarters.player.base.view.LiveVerticalGridView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import y3.f0;
import y3.v0;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5655q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f5656r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f5657s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f5658t;

    public /* synthetic */ i(Object obj, int i10, Object obj2, int i11) {
        this.f5655q = i11;
        this.f5657s = obj;
        this.f5656r = i10;
        this.f5658t = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, x1.n] */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f5655q;
        int i11 = this.f5656r;
        ?? r52 = this.f5658t;
        Object obj = this.f5657s;
        switch (i10) {
            case 0:
                o oVar = (o) obj;
                LiveVerticalGridView liveVerticalGridView = (LiveVerticalGridView) r52;
                ArrayList arrayList = o.E0;
                f0 layoutManager = liveVerticalGridView.getLayoutManager();
                Objects.requireNonNull(layoutManager);
                layoutManager.F0(i11);
                v0 F = liveVerticalGridView.F(i11);
                if (F != null) {
                    F.f13218a.requestFocus();
                    return;
                }
                StringBuilder u10 = android.support.v4.media.session.a.u("ViewHolder for position ", i11, " not found in GridView ");
                u10.append(oVar.f5680y0);
                Log.d("FocusState", u10.toString());
                return;
            case 1:
                n1.n nVar = (n1.n) r52;
                Iterator it = ((CopyOnWriteArraySet) obj).iterator();
                while (it.hasNext()) {
                    n1.p pVar = (n1.p) it.next();
                    if (!pVar.f8075d) {
                        if (i11 != -1) {
                            pVar.f8073b.add(i11);
                        }
                        pVar.f8074c = true;
                        nVar.invoke(pVar.f8072a);
                    }
                }
                return;
            case 2:
                oa.h hVar = (oa.h) obj;
                int[] iArr = (int[]) r52;
                if (hVar.f9087v0.S.getLayoutManager() != null) {
                    hVar.f9087v0.S.getLayoutManager().F0(i11);
                }
                oa.d dVar = (oa.d) hVar.f9087v0.S.F(i11);
                if (dVar != null) {
                    LiveHorizontalGridView liveHorizontalGridView = dVar.f9070u;
                    if (liveHorizontalGridView.getAdapter() == null || liveHorizontalGridView.getAdapter().a() <= iArr[0]) {
                        iArr[0] = 0;
                    }
                    if (liveHorizontalGridView.getLayoutManager() != null) {
                        liveHorizontalGridView.getLayoutManager().F0(iArr[0]);
                    }
                    liveHorizontalGridView.postDelayed(new androidx.media3.common.n(dVar, 18, iArr), 100L);
                    return;
                }
                return;
            case 3:
                ra.r rVar = (ra.r) obj;
                LiveVerticalGridView liveVerticalGridView2 = (LiveVerticalGridView) r52;
                ArrayList arrayList2 = ra.r.E0;
                f0 layoutManager2 = liveVerticalGridView2.getLayoutManager();
                Objects.requireNonNull(layoutManager2);
                layoutManager2.F0(i11);
                v0 F2 = liveVerticalGridView2.F(i11);
                if (F2 != null) {
                    F2.f13218a.requestFocus();
                    return;
                }
                StringBuilder u11 = android.support.v4.media.session.a.u("ViewHolder for position ", i11, " not found in GridView ");
                u11.append(rVar.f10391y0);
                Log.d("FocusState", u11.toString());
                return;
            case 4:
                ta.d dVar2 = (ta.d) obj;
                LiveHorizontalGridView liveHorizontalGridView2 = (LiveHorizontalGridView) r52;
                f0 layoutManager3 = liveHorizontalGridView2.getLayoutManager();
                Objects.requireNonNull(layoutManager3);
                layoutManager3.F0(i11);
                v0 F3 = liveHorizontalGridView2.F(i11);
                if (F3 != null) {
                    F3.f13218a.requestFocus();
                    return;
                }
                StringBuilder u12 = android.support.v4.media.session.a.u("ViewHolder for position ", i11, " not found in GridView ");
                u12.append(dVar2.f11045x0);
                Log.d("FocusState", u12.toString());
                return;
            case 5:
                ((w3.b) ((jc.k) obj).f6108d).j(i11, r52);
                return;
            default:
                x1.m mVar = (x1.m) obj;
                r52.onDrmSessionAcquired(mVar.f12744a, mVar.f12745b, i11);
                return;
        }
    }

    public /* synthetic */ i(Object obj, Object obj2, int i10, int i11) {
        this.f5655q = i11;
        this.f5657s = obj;
        this.f5658t = obj2;
        this.f5656r = i10;
    }
}
