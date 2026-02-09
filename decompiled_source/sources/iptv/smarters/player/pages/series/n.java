package iptv.smarters.player.pages.series;

import iptv.smarters.player.models.InfoSerie;
import iptv.smarters.player.models.MovieInfoResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class n implements Callback, v0.d {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5669q;

    /* renamed from: r, reason: collision with root package name */
    public final jb.l f5670r;

    public /* synthetic */ n(jb.l lVar, int i10) {
        this.f5669q = i10;
        this.f5670r = lVar;
    }

    @Override // v0.d
    public Object e(v0.c cVar) {
        return this.f5670r.invoke(cVar);
    }

    @Override // retrofit2.Callback
    public void onFailure(Call call, Throwable th) {
        switch (this.f5669q) {
            case 0:
                this.f5670r.invoke(null);
                return;
            default:
                this.f5670r.invoke(null);
                return;
        }
    }

    @Override // retrofit2.Callback
    public void onResponse(Call call, Response response) {
        InfoSerie infoSerie;
        MovieInfoResponse movieInfoResponse;
        switch (this.f5669q) {
            case 0:
                if (response.isSuccessful() && response.body() != null) {
                    infoSerie = (InfoSerie) response.body();
                } else {
                    infoSerie = null;
                }
                this.f5670r.invoke(infoSerie);
                return;
            default:
                if (response.isSuccessful() && response.body() != null) {
                    movieInfoResponse = (MovieInfoResponse) response.body();
                } else {
                    movieInfoResponse = null;
                }
                this.f5670r.invoke(movieInfoResponse);
                return;
        }
    }
}
