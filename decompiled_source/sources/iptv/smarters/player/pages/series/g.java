package iptv.smarters.player.pages.series;

import androidx.media3.common.MediaItem;
import iptv.smarters.player.models.EpisodeInfoModel;
import iptv.smarters.player.models.EpisodeModel;
import iptv.smarters.player.models.InfoSerie;
import iptv.smarters.player.models.Season;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import lc.o0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class g implements Callback {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ bc.b f5642q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ h f5643r;

    public g(h hVar, bc.b bVar) {
        this.f5643r = hVar;
        this.f5642q = bVar;
    }

    @Override // retrofit2.Callback
    public final void onFailure(Call call, Throwable th) {
        this.f5642q.invoke(null);
    }

    @Override // retrofit2.Callback
    public final void onResponse(Call call, Response response) {
        Season season;
        Iterator<String> it;
        JSONArray jSONArray;
        JSONObject jSONObject;
        Season season2;
        boolean isSuccessful = response.isSuccessful();
        bc.b bVar = this.f5642q;
        if (isSuccessful && response.body() != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(((o0) response.body()).string());
                com.google.gson.j jVar = new com.google.gson.j();
                InfoSerie infoSerie = new InfoSerie();
                JSONObject optJSONObject = jSONObject2.optJSONObject("info");
                if (optJSONObject != null) {
                    InfoSerie.Info info = new InfoSerie.Info();
                    ArrayList arrayList = new ArrayList();
                    if (optJSONObject.has("backdrop_path")) {
                        try {
                            JSONArray jSONArray2 = optJSONObject.getJSONArray("backdrop_path");
                            for (int i10 = 0; i10 < jSONArray2.length(); i10++) {
                                arrayList.add(jSONArray2.getString(i10));
                            }
                        } catch (Exception unused) {
                            arrayList.add(optJSONObject.getString("backdrop_path"));
                        }
                    }
                    info.setBackdrop_path(arrayList);
                    infoSerie.setInfo(info);
                }
                JSONArray optJSONArray = jSONObject2.optJSONArray("seasons");
                ArrayList arrayList2 = new ArrayList();
                if (optJSONArray != null && optJSONArray.length() > 0) {
                    infoSerie.setSeasons(new ArrayList((Collection) jVar.b(optJSONArray.toString(), new t9.a().f11029b)));
                }
                JSONArray optJSONArray2 = jSONObject2.optJSONArray("episodes");
                h hVar = this.f5643r;
                int i11 = 1;
                if (optJSONArray2 != null) {
                    int i12 = 0;
                    while (i12 < optJSONArray2.length()) {
                        if (!infoSerie.getSeasons().isEmpty()) {
                            season2 = h.V(hVar, new ArrayList(infoSerie.getSeasons()), String.valueOf(i12 + 1));
                        } else {
                            season2 = new Season(hVar.f5318l0.getSeason() + " 1", i11, MediaItem.DEFAULT_MEDIA_ID);
                        }
                        JSONArray optJSONArray3 = optJSONArray2.optJSONArray(i12);
                        ArrayList arrayList3 = new ArrayList();
                        int i13 = 0;
                        while (i13 < optJSONArray3.length()) {
                            JSONObject optJSONObject2 = optJSONArray3.optJSONObject(i13);
                            int i14 = i12;
                            JSONArray jSONArray3 = optJSONArray2;
                            EpisodeModel episodeModel = (EpisodeModel) jVar.c(optJSONObject2.toString(), new t9.a(EpisodeModel.class));
                            if (optJSONObject2.has("info")) {
                                try {
                                    episodeModel.setInfo((EpisodeInfoModel) jVar.c(optJSONObject2.getJSONObject("info").toString(), new t9.a(EpisodeInfoModel.class)));
                                } catch (JSONException unused2) {
                                }
                            }
                            arrayList3.add(episodeModel);
                            i13++;
                            i12 = i14;
                            optJSONArray2 = jSONArray3;
                        }
                        season2.setEpisodeModels(arrayList3);
                        arrayList2.add(season2);
                        i12++;
                        optJSONArray2 = optJSONArray2;
                        i11 = 1;
                    }
                } else {
                    JSONObject optJSONObject3 = jSONObject2.optJSONObject("episodes");
                    if (optJSONObject3 != null) {
                        Iterator<String> keys = optJSONObject3.keys();
                        int i15 = 1;
                        while (keys.hasNext()) {
                            String next = keys.next();
                            if (!infoSerie.getSeasons().isEmpty()) {
                                season = h.V(hVar, new ArrayList(infoSerie.getSeasons()), next);
                            } else {
                                season = new Season(hVar.f5318l0.getSeason() + " " + next, i15, MediaItem.DEFAULT_MEDIA_ID);
                            }
                            JSONArray optJSONArray4 = optJSONObject3.optJSONArray(next);
                            ArrayList arrayList4 = new ArrayList();
                            JSONObject jSONObject3 = optJSONObject3;
                            if (optJSONArray4 != null) {
                                int i16 = 0;
                                while (i16 < optJSONArray4.length()) {
                                    try {
                                        jSONObject = optJSONArray4.getJSONObject(i16);
                                        it = keys;
                                    } catch (JSONException unused3) {
                                        it = keys;
                                    }
                                    try {
                                        jSONArray = optJSONArray4;
                                        try {
                                            EpisodeModel episodeModel2 = (EpisodeModel) jVar.c(jSONObject.toString(), new t9.a(EpisodeModel.class));
                                            if (jSONObject.has("info")) {
                                                try {
                                                    episodeModel2.setInfo((EpisodeInfoModel) jVar.c(jSONObject.getJSONObject("info").toString(), new t9.a(EpisodeInfoModel.class)));
                                                } catch (JSONException unused4) {
                                                }
                                            }
                                            arrayList4.add(episodeModel2);
                                        } catch (JSONException unused5) {
                                        }
                                    } catch (JSONException unused6) {
                                        jSONArray = optJSONArray4;
                                        i16++;
                                        keys = it;
                                        optJSONArray4 = jSONArray;
                                    }
                                    i16++;
                                    keys = it;
                                    optJSONArray4 = jSONArray;
                                }
                            }
                            Iterator<String> it2 = keys;
                            season.setEpisodeModels(arrayList4);
                            arrayList2.add(season);
                            i15++;
                            optJSONObject3 = jSONObject3;
                            keys = it2;
                        }
                    }
                }
                infoSerie.setSeasons(arrayList2);
                bVar.invoke(infoSerie);
                return;
            } catch (Exception unused7) {
                bVar.invoke(null);
                return;
            }
        }
        bVar.invoke(null);
    }
}
