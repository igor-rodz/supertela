package iptv.smarters.player.base;

import io.realm.RealmQuery;
import io.realm.a0;
import io.realm.z;
import iptv.smarters.player.models.MovieModel;
import iptv.smarters.player.models.ResumeModel;
import org.apache.hc.client5.http.entity.mime.MimeConsts;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements z {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5332q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ ResumeModel f5333r;

    public /* synthetic */ e(ResumeModel resumeModel, int i10) {
        this.f5332q = i10;
        this.f5333r = resumeModel;
    }

    @Override // io.realm.z
    public final void a(a0 a0Var) {
        switch (this.f5332q) {
            case 0:
                RealmQuery I = a0Var.I(MovieModel.class);
                ResumeModel resumeModel = this.f5333r;
                I.e(MimeConsts.FIELD_PARAM_NAME, resumeModel.getName());
                MovieModel movieModel = (MovieModel) I.h();
                if (movieModel != null) {
                    movieModel.setIs_recent(true);
                    movieModel.setPro(resumeModel.getPro());
                    movieModel.setTime(resumeModel.getLast_position());
                    return;
                }
                return;
            case 1:
                RealmQuery I2 = a0Var.I(MovieModel.class);
                ResumeModel resumeModel2 = this.f5333r;
                I2.e(MimeConsts.FIELD_PARAM_NAME, resumeModel2.getName());
                MovieModel movieModel2 = (MovieModel) I2.h();
                if (movieModel2 != null) {
                    movieModel2.setIs_recent(true);
                    movieModel2.setPro(resumeModel2.getPro());
                    movieModel2.setTime(resumeModel2.getLast_position());
                    movieModel2.setTmdb_id(resumeModel2.getTmdb_id());
                    return;
                }
                return;
            default:
                RealmQuery I3 = a0Var.I(MovieModel.class);
                ResumeModel resumeModel3 = this.f5333r;
                I3.e(MimeConsts.FIELD_PARAM_NAME, resumeModel3.getName());
                MovieModel movieModel3 = (MovieModel) I3.h();
                if (movieModel3 != null) {
                    movieModel3.setIs_recent(true);
                    movieModel3.setPro(resumeModel3.getPro());
                    movieModel3.setTime(resumeModel3.getLast_position());
                    movieModel3.setTmdb_id(resumeModel3.getTmdb_id());
                    return;
                }
                return;
        }
    }
}
