package iptv.smarters.player.pages.series;

import android.widget.TextView;
import androidx.media3.common.MediaItem;
import iptv.smarters.player.models.InfoSerie;
import iptv.smarters.player.models.MovieInfo;
import iptv.smarters.player.models.MovieInfoResponse;
import iptv.smarters.player.models.MovieModel;
import iptv.smarters.player.models.SeriesModel;
import java.util.ArrayList;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements jb.l {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5659q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f5660r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f5661s;

    public /* synthetic */ j(Object obj, int i10, Object obj2) {
        this.f5659q = i10;
        this.f5661s = obj;
        this.f5660r = obj2;
    }

    @Override // jb.l
    public final Object invoke(Object obj) {
        MovieInfo info;
        MovieInfo info2;
        int i10 = this.f5659q;
        String str = MediaItem.DEFAULT_MEDIA_ID;
        Object obj2 = this.f5660r;
        Object obj3 = this.f5661s;
        switch (i10) {
            case 0:
                ArrayList arrayList = o.E0;
                ((o) obj3).Y((InfoSerie) obj, (SeriesModel) obj2);
                return null;
            case 1:
                oa.h hVar = (oa.h) obj3;
                SeriesModel seriesModel = (SeriesModel) obj2;
                InfoSerie infoSerie = (InfoSerie) obj;
                ArrayList arrayList2 = new ArrayList();
                if (seriesModel != null) {
                    if (infoSerie != null) {
                        arrayList2.addAll(infoSerie.getInfo().getBackdrop_path());
                    }
                    if (arrayList2.isEmpty()) {
                        if (seriesModel.getImage() != null && !seriesModel.getImage().isEmpty()) {
                            arrayList2.add(seriesModel.getImage());
                        } else if (seriesModel.getStream_icon() != null && !seriesModel.getStream_icon().isEmpty()) {
                            arrayList2.add(seriesModel.getStream_icon());
                        }
                    }
                }
                hVar.Y(arrayList2);
                if (seriesModel.isIs_favorite()) {
                    hVar.f9087v0.K.setVisibility(0);
                } else {
                    hVar.f9087v0.K.setVisibility(8);
                }
                hVar.f9087v0.J.setVisibility(8);
                hVar.f9087v0.M.setText(seriesModel.getName());
                hVar.f9087v0.E.setText(seriesModel.getPlot());
                if (seriesModel.getGenre().isEmpty()) {
                    hVar.f9087v0.L.setVisibility(8);
                } else {
                    hVar.f9087v0.L.setVisibility(0);
                    hVar.f9087v0.G.setText(seriesModel.getGenre());
                }
                TextView textView = hVar.f9087v0.R;
                if (seriesModel.getReleaseDate() != null && !seriesModel.getReleaseDate().split("-")[0].isEmpty()) {
                    str = android.support.v4.media.session.a.t(new StringBuilder(), seriesModel.getReleaseDate().split("-")[0], " •");
                }
                textView.setText(str);
                if (infoSerie != null && infoSerie.getSeasons() != null && !infoSerie.getSeasons().isEmpty()) {
                    hVar.f9087v0.P.setVisibility(0);
                    TextView textView2 = hVar.f9087v0.P;
                    int size = infoSerie.getSeasons().size();
                    textView2.setText(ja.c.q(" " + hVar.f5318l0.getSeason(), size, " " + hVar.f5318l0.getSeasons()));
                } else {
                    hVar.f9087v0.P.setVisibility(0);
                    hVar.f9087v0.P.setText("1 " + hVar.f5318l0.getSeason());
                }
                hVar.f9087v0.O.setText("HD");
                ja.c.B(hVar.f9087v0.N, seriesModel.getAge());
                ja.c.B(hVar.f9087v0.Q, String.valueOf(seriesModel.getRating()));
                ja.c.B(hVar.f9087v0.C, seriesModel.getCast());
                ja.c.B(hVar.f9087v0.F, seriesModel.getDirector());
                return null;
            case 2:
                oa.h hVar2 = (oa.h) obj3;
                MovieModel movieModel = (MovieModel) obj2;
                MovieInfoResponse movieInfoResponse = (MovieInfoResponse) obj;
                if (hVar2.f9087v0 != null) {
                    if (movieInfoResponse == null) {
                        info = null;
                    } else {
                        info = movieInfoResponse.getInfo();
                    }
                    if (movieModel != null && movieModel.isValid()) {
                        ArrayList arrayList3 = new ArrayList();
                        if (info != null) {
                            if (info.getBackdropPath() != null && !info.getBackdropPath().isEmpty()) {
                                arrayList3.addAll(info.getBackdropPath());
                            } else if (info.getCoverBig() != null && !info.getCoverBig().isEmpty()) {
                                arrayList3.add(info.getCoverBig());
                            } else if (info.getMovieImage() != null && !info.getMovieImage().isEmpty()) {
                                arrayList3.add(info.getMovieImage());
                            }
                        } else {
                            arrayList3.add(movieModel.getStreamIcon());
                        }
                        hVar2.Y(arrayList3);
                        if (movieModel.isIs_favorite()) {
                            hVar2.f9087v0.K.setVisibility(0);
                        } else {
                            hVar2.f9087v0.K.setVisibility(8);
                        }
                        hVar2.f9087v0.J.setVisibility(0);
                        hVar2.f9087v0.M.setText(movieModel.getName());
                        if (info != null) {
                            hVar2.f9087v0.E.setText(info.getPlot());
                            if (info.getGenre().isEmpty()) {
                                hVar2.f9087v0.L.setVisibility(8);
                            } else {
                                hVar2.f9087v0.L.setVisibility(0);
                                hVar2.f9087v0.G.setText(info.getGenre());
                            }
                            TextView textView3 = hVar2.f9087v0.R;
                            if (info.getReleasedate() != null && !info.getReleasedate().split("-")[0].isEmpty()) {
                                str = info.getReleasedate().split("-")[0];
                            }
                            textView3.setText(str);
                            String[] strArr = new String[0];
                            if (info.getDuration() != null) {
                                strArr = info.getDuration().split(":");
                            }
                            if (strArr.length > 2) {
                                ja.c.B(hVar2.f9087v0.P, Integer.parseInt(strArr[0]) + "h " + Integer.parseInt(strArr[1]) + "m");
                            } else {
                                ja.c.B(hVar2.f9087v0.P, info.getDuration());
                            }
                            ja.c.B(hVar2.f9087v0.N, info.getAge());
                            ja.c.B(hVar2.f9087v0.Q, String.valueOf(info.getRating()));
                            ja.c.B(hVar2.f9087v0.C, info.getActors());
                            ja.c.B(hVar2.f9087v0.F, info.getDirector());
                            if (info.getRatingMpaa() == null) {
                                hVar2.f9087v0.I.setVisibility(8);
                            } else {
                                hVar2.f9087v0.I.setImageResource(ja.c.s(info.getRatingMpaa()));
                            }
                        }
                    }
                }
                return null;
            case 3:
                ra.r rVar = (ra.r) obj3;
                MovieModel movieModel2 = (MovieModel) obj2;
                MovieInfoResponse movieInfoResponse2 = (MovieInfoResponse) obj;
                ArrayList arrayList4 = ra.r.E0;
                if (movieInfoResponse2 == null) {
                    info2 = null;
                } else {
                    rVar.getClass();
                    info2 = movieInfoResponse2.getInfo();
                }
                rVar.a0(info2, movieModel2);
                return null;
            default:
                ((ub.c) obj3).f11669s.removeCallbacks((a0.d) obj2);
                return wa.l.f12549a;
        }
    }
}
