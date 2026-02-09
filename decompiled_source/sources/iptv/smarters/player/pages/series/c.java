package iptv.smarters.player.pages.series;

import io.realm.RealmQuery;
import iptv.smarters.player.base.helper.a0;
import iptv.smarters.player.base.helper.z;
import iptv.smarters.player.models.ResumeSeriesModel;
import iptv.smarters.player.models.SeriesModel;
import java.util.ArrayList;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements a0 {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5636q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ h f5637r;

    public /* synthetic */ c(h hVar, int i10) {
        this.f5636q = i10;
        this.f5637r = hVar;
    }

    @Override // iptv.smarters.player.base.helper.a0
    public final void b() {
        switch (this.f5636q) {
            case 0:
                h hVar = this.f5637r;
                hVar.f5317k0.z0(z.E0(hVar.j()).j());
                return;
            case 1:
                h hVar2 = this.f5637r;
                hVar2.f5317k0.z0(z.E0(hVar2.j()).j());
                return;
            default:
                h hVar3 = this.f5637r;
                z zVar = hVar3.f5317k0;
                z E0 = z.E0(hVar3.j());
                E0.getClass();
                ArrayList arrayList = new ArrayList();
                RealmQuery I = ((io.realm.a0) E0.f5361b).I(SeriesModel.class);
                I.d("is_recent");
                io.realm.s sVar = new io.realm.s(I.f());
                while (sVar.hasNext()) {
                    SeriesModel seriesModel = (SeriesModel) sVar.next();
                    ResumeSeriesModel resumeSeriesModel = new ResumeSeriesModel();
                    resumeSeriesModel.setName(seriesModel.getName());
                    resumeSeriesModel.setSeason_pos(seriesModel.getSeason_pos());
                    resumeSeriesModel.setEpisode_pos(seriesModel.getEpisode_pos());
                    arrayList.add(resumeSeriesModel);
                }
                zVar.w0(arrayList);
                return;
        }
    }
}
