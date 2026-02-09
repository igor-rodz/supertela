package iptv.smarters.player.base;

import io.realm.RealmQuery;
import io.realm.a0;
import io.realm.z;
import iptv.smarters.player.models.ResumeSeriesModel;
import iptv.smarters.player.models.SeriesModel;
import org.apache.hc.client5.http.entity.mime.MimeConsts;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements z {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5336q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ ResumeSeriesModel f5337r;

    public /* synthetic */ g(ResumeSeriesModel resumeSeriesModel, int i10) {
        this.f5336q = i10;
        this.f5337r = resumeSeriesModel;
    }

    @Override // io.realm.z
    public final void a(a0 a0Var) {
        switch (this.f5336q) {
            case 0:
                RealmQuery I = a0Var.I(SeriesModel.class);
                ResumeSeriesModel resumeSeriesModel = this.f5337r;
                I.e(MimeConsts.FIELD_PARAM_NAME, resumeSeriesModel.getName());
                SeriesModel seriesModel = (SeriesModel) I.h();
                if (seriesModel != null) {
                    seriesModel.setIs_recent(true);
                    seriesModel.setSeason_pos(resumeSeriesModel.getSeason_pos());
                    seriesModel.setEpisode_pos(resumeSeriesModel.getEpisode_pos());
                    return;
                }
                return;
            case 1:
                RealmQuery I2 = a0Var.I(SeriesModel.class);
                ResumeSeriesModel resumeSeriesModel2 = this.f5337r;
                I2.e(MimeConsts.FIELD_PARAM_NAME, resumeSeriesModel2.getName());
                SeriesModel seriesModel2 = (SeriesModel) I2.h();
                if (seriesModel2 != null) {
                    seriesModel2.setIs_recent(true);
                    seriesModel2.setSeason_pos(resumeSeriesModel2.getSeason_pos());
                    seriesModel2.setEpisode_pos(resumeSeriesModel2.getEpisode_pos());
                    return;
                }
                return;
            default:
                RealmQuery I3 = a0Var.I(SeriesModel.class);
                ResumeSeriesModel resumeSeriesModel3 = this.f5337r;
                I3.e(MimeConsts.FIELD_PARAM_NAME, resumeSeriesModel3.getName());
                SeriesModel seriesModel3 = (SeriesModel) I3.h();
                if (seriesModel3 != null) {
                    seriesModel3.setIs_recent(true);
                    seriesModel3.setSeason_pos(resumeSeriesModel3.getSeason_pos());
                    seriesModel3.setEpisode_pos(resumeSeriesModel3.getEpisode_pos());
                    return;
                }
                return;
        }
    }
}
