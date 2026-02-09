package iptv.smarters.player.base.helper;

import iptv.smarters.player.models.EPGChannel;
import iptv.smarters.player.models.MovieModel;
import iptv.smarters.player.models.SeriesModel;
import org.apache.hc.client5.http.entity.mime.MimeConsts;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class c0 implements io.realm.z {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5351q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f5352r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f5353s;

    public /* synthetic */ c0(int i10, Object obj, boolean z9) {
        this.f5351q = i10;
        this.f5352r = obj;
        this.f5353s = z9;
    }

    @Override // io.realm.z
    public void a(io.realm.a0 a0Var) {
        switch (this.f5351q) {
            case 0:
                EPGChannel ePGChannel = (EPGChannel) android.support.v4.media.session.a.l(a0Var, EPGChannel.class, MimeConsts.FIELD_PARAM_NAME, (String) this.f5352r);
                if (ePGChannel != null) {
                    ePGChannel.setIs_favorite(this.f5353s);
                    return;
                }
                return;
            case 1:
                MovieModel movieModel = (MovieModel) android.support.v4.media.session.a.l(a0Var, MovieModel.class, MimeConsts.FIELD_PARAM_NAME, (String) this.f5352r);
                if (movieModel != null) {
                    movieModel.setIs_favorite(this.f5353s);
                    return;
                }
                return;
            case 2:
                EPGChannel ePGChannel2 = (EPGChannel) android.support.v4.media.session.a.l(a0Var, EPGChannel.class, MimeConsts.FIELD_PARAM_NAME, (String) this.f5352r);
                if (ePGChannel2 != null) {
                    ePGChannel2.setIs_locked(this.f5353s);
                    return;
                }
                return;
            case 3:
                SeriesModel seriesModel = (SeriesModel) android.support.v4.media.session.a.l(a0Var, SeriesModel.class, MimeConsts.FIELD_PARAM_NAME, (String) this.f5352r);
                if (seriesModel != null) {
                    seriesModel.setIs_favorite(this.f5353s);
                    return;
                }
                return;
            default:
                EPGChannel ePGChannel3 = (EPGChannel) android.support.v4.media.session.a.l(a0Var, EPGChannel.class, MimeConsts.FIELD_PARAM_NAME, (String) this.f5352r);
                if (ePGChannel3 != null) {
                    ePGChannel3.setIs_recent(this.f5353s);
                    ePGChannel3.setRecent_pos(System.currentTimeMillis() / 1000);
                    return;
                }
                return;
        }
    }
}
