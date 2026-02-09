package iptv.smarters.player.models;

import android.text.TextUtils;
import androidx.media3.common.MediaItem;
import fa.a;
import io.realm.internal.z;
import io.realm.q0;
import java.io.Serializable;
import q9.b;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class EpisodeModel extends q0 implements Serializable {
    private String category_name;

    @b("container_extension")
    private String container_extension;
    private String episode_num;

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private String f5422id;
    private EpisodeInfoModel info_model;

    @b("season")
    private int season;
    private String season_name;
    private String series_name;
    private String stream_icon;

    @b("title")
    private String title;
    private String url;

    /* JADX WARN: Multi-variable type inference failed */
    public EpisodeModel() {
        if (this instanceof z) {
            ((z) this).a();
        }
    }

    public static EpisodeModel fromM3UItem(a aVar) {
        String a5;
        try {
            EpisodeModel episodeModel = new EpisodeModel();
            if (TextUtils.isEmpty(aVar.a())) {
                a5 = "All";
            } else {
                a5 = aVar.a();
            }
            episodeModel.setCategory_name(a5);
            episodeModel.setSeries_name(aVar.f4162a);
            if (!TextUtils.isEmpty(aVar.f4163b)) {
                episodeModel.setTitle(aVar.f4163b);
                for (String str : episodeModel.getTitle().split(" ")) {
                    if (str.matches("S\\d{2}")) {
                        episodeModel.setSeason_name(episodeModel.getTitle().split(str)[0] + str);
                        episodeModel.setSeries_name(episodeModel.getTitle().split(str)[0]);
                    }
                }
            }
            if (!TextUtils.isEmpty(aVar.f4165d)) {
                episodeModel.setUrl(aVar.f4165d);
            }
            if (!TextUtils.isEmpty(aVar.f4166e)) {
                episodeModel.setStream_icon(aVar.f4166e);
            }
            return episodeModel;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getCategory_name() {
        if (realmGet$category_name() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$category_name();
    }

    public String getContainer_extension() {
        return realmGet$container_extension();
    }

    public String getEpisode_num() {
        if (realmGet$episode_num() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$episode_num();
    }

    public String getId() {
        return realmGet$id();
    }

    public EpisodeInfoModel getInfo() {
        return realmGet$info_model();
    }

    public int getSeason() {
        return realmGet$season();
    }

    public String getSeason_name() {
        if (realmGet$season_name() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$season_name();
    }

    public String getSeries_name() {
        if (realmGet$series_name() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$series_name();
    }

    public String getStream_icon() {
        if (realmGet$stream_icon() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$stream_icon();
    }

    public String getTitle() {
        return realmGet$title();
    }

    public String getUrl() {
        if (realmGet$url() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$url();
    }

    public String realmGet$category_name() {
        return this.category_name;
    }

    public String realmGet$container_extension() {
        return this.container_extension;
    }

    public String realmGet$episode_num() {
        return this.episode_num;
    }

    public String realmGet$id() {
        return this.f5422id;
    }

    public EpisodeInfoModel realmGet$info_model() {
        return this.info_model;
    }

    public int realmGet$season() {
        return this.season;
    }

    public String realmGet$season_name() {
        return this.season_name;
    }

    public String realmGet$series_name() {
        return this.series_name;
    }

    public String realmGet$stream_icon() {
        return this.stream_icon;
    }

    public String realmGet$title() {
        return this.title;
    }

    public String realmGet$url() {
        return this.url;
    }

    public void realmSet$category_name(String str) {
        this.category_name = str;
    }

    public void realmSet$container_extension(String str) {
        this.container_extension = str;
    }

    public void realmSet$episode_num(String str) {
        this.episode_num = str;
    }

    public void realmSet$id(String str) {
        this.f5422id = str;
    }

    public void realmSet$info_model(EpisodeInfoModel episodeInfoModel) {
        this.info_model = episodeInfoModel;
    }

    public void realmSet$season(int i10) {
        this.season = i10;
    }

    public void realmSet$season_name(String str) {
        this.season_name = str;
    }

    public void realmSet$series_name(String str) {
        this.series_name = str;
    }

    public void realmSet$stream_icon(String str) {
        this.stream_icon = str;
    }

    public void realmSet$title(String str) {
        this.title = str;
    }

    public void realmSet$url(String str) {
        this.url = str;
    }

    public void setCategory_name(String str) {
        realmSet$category_name(str);
    }

    public void setContainer_extension(String str) {
        realmSet$container_extension(str);
    }

    public void setEpisode_num(String str) {
        realmSet$episode_num(str);
    }

    public void setId(String str) {
        realmSet$id(str);
    }

    public void setInfo(EpisodeInfoModel episodeInfoModel) {
        realmSet$info_model(episodeInfoModel);
    }

    public void setSeason(int i10) {
        realmSet$season(i10);
    }

    public void setSeason_name(String str) {
        realmSet$season_name(str);
    }

    public void setSeries_name(String str) {
        realmSet$series_name(str);
    }

    public void setStream_icon(String str) {
        realmSet$stream_icon(str);
    }

    public void setTitle(String str) {
        realmSet$title(str);
    }

    public void setUrl(String str) {
        realmSet$url(str);
    }
}
