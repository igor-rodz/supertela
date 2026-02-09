package iptv.smarters.player.pages.series;

import iptv.smarters.player.models.EpisodeModel;
import iptv.smarters.player.models.Season;
import iptv.smarters.player.pages.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements jb.q {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5634q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ h f5635r;

    public /* synthetic */ b(h hVar, int i10) {
        this.f5634q = i10;
        this.f5635r = hVar;
    }

    @Override // jb.q
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f5634q) {
            case 0:
                EpisodeModel episodeModel = (EpisodeModel) obj;
                Integer num = (Integer) obj2;
                h hVar = this.f5635r;
                hVar.getClass();
                if (((Boolean) obj3).booleanValue()) {
                    hVar.Y(num.intValue(), episodeModel);
                    return null;
                }
                ((MainActivity) hVar.f5650t0).A0 = false;
                hVar.f5645o0 = num.intValue();
                return null;
            default:
                Season season = (Season) obj;
                Integer num2 = (Integer) obj2;
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                h hVar2 = this.f5635r;
                if (booleanValue) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<EpisodeModel> it = season.getEpisodeModels().iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(hVar2.W(hVar2.f5649s0.getName() + season.getName() + it.next().getTitle())));
                    }
                    ga.n nVar = hVar2.f5647q0;
                    List<EpisodeModel> episodeModels = season.getEpisodeModels();
                    season.getName();
                    int intValue = num2.intValue();
                    nVar.f4494e = episodeModels;
                    nVar.g = intValue;
                    nVar.f4496i = arrayList;
                    nVar.d();
                    hVar2.Z(season, num2.intValue());
                    return null;
                }
                hVar2.f5646p0 = num2.intValue();
                ((MainActivity) hVar2.f5650t0).A0 = false;
                return null;
        }
    }
}
