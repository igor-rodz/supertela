package iptv.smarters.player.models;

import androidx.media3.common.MediaItem;
import io.realm.internal.z;
import io.realm.q0;
import iptv.smarters.player.base.o;
import java.io.Serializable;
import org.apache.hc.client5.http.entity.mime.MimeConsts;
import q9.b;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class SeriesModel extends q0 implements Serializable, BaseModel {

    @b("age")
    private String age;

    @b("cast")
    private String cast;

    @b("category_id")
    private String category_id;
    private String category_name;

    @b("director")
    private String director;
    private int episode_pos;

    @b("genre")
    private String genre;
    private boolean is_favorite;
    private boolean is_recent;
    private boolean is_watched;

    @b("last_modified")
    private String last_modified;

    @b(MimeConsts.FIELD_PARAM_NAME)
    private String name;

    @b("num")
    private String num;

    @b("plot")
    private String plot;

    @b("rating")
    private String rating;

    @b("rating_5based")
    private String rating_5based;

    @b("releaseDate")
    private String releaseDate;
    private int season_pos;

    @b("series_id")
    private String series_id;

    @b("cover")
    private String stream_icon;

    @b(MediaItem.DEFAULT_MEDIA_ID)
    private String stream_type;

    @b("tmdb")
    String tmdb;
    private String url;

    @b("youtube_trailer")
    private String youtube;

    /* JADX WARN: Multi-variable type inference failed */
    public SeriesModel() {
        if (this instanceof z) {
            ((z) this).a();
        }
        realmSet$age(MediaItem.DEFAULT_MEDIA_ID);
        realmSet$season_pos(0);
        realmSet$episode_pos(0);
        realmSet$is_watched(false);
        realmSet$is_favorite(false);
        realmSet$is_recent(false);
    }

    public String getAge() {
        return realmGet$age();
    }

    public String getCast() {
        if (realmGet$cast() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$cast();
    }

    @Override // iptv.smarters.player.models.BaseModel
    public o getCategoryType() {
        return o.f5384s;
    }

    public String getCategory_id() {
        return realmGet$category_id();
    }

    public String getCategory_name() {
        if (realmGet$category_name() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$category_name();
    }

    @Override // iptv.smarters.player.models.BaseModel
    public String getDescription() {
        return realmGet$plot();
    }

    public String getDirector() {
        return realmGet$director();
    }

    public int getEpisode_pos() {
        return realmGet$episode_pos();
    }

    public String getGenre() {
        if (realmGet$genre() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$genre();
    }

    @Override // iptv.smarters.player.models.BaseModel
    public String getImage() {
        return realmGet$stream_icon();
    }

    public String getLast_modified() {
        if (realmGet$last_modified() != null && !realmGet$last_modified().isEmpty()) {
            return realmGet$last_modified();
        }
        return "0";
    }

    @Override // iptv.smarters.player.models.BaseModel
    public String getName() {
        return realmGet$name();
    }

    public String getNum() {
        return realmGet$num();
    }

    public String getPlot() {
        return realmGet$plot();
    }

    public float getRating() {
        try {
            if (realmGet$rating() != null && !realmGet$rating().isEmpty()) {
                return Float.parseFloat(realmGet$rating()) / 2.0f;
            }
            return 0.0f;
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    public float getRating_5based() {
        try {
            return Float.parseFloat(realmGet$rating_5based());
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    public String getReleaseDate() {
        if (realmGet$releaseDate() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$releaseDate();
    }

    public int getSeason_pos() {
        return realmGet$season_pos();
    }

    public String getSeries_id() {
        if (realmGet$series_id() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$series_id();
    }

    public String getStream_icon() {
        if (realmGet$stream_icon() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$stream_icon();
    }

    public String getStream_type() {
        return realmGet$stream_type();
    }

    @Override // iptv.smarters.player.models.BaseModel
    public String getStudio() {
        return realmGet$genre();
    }

    public String getTmdb() {
        if (realmGet$tmdb() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$tmdb();
    }

    public String getUrl() {
        return realmGet$url();
    }

    public String getYoutube() {
        if (realmGet$youtube() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$youtube();
    }

    public boolean isIs_favorite() {
        return realmGet$is_favorite();
    }

    public boolean isIs_recent() {
        return realmGet$is_recent();
    }

    public boolean isIs_watched() {
        return realmGet$is_watched();
    }

    public String realmGet$age() {
        return this.age;
    }

    public String realmGet$cast() {
        return this.cast;
    }

    public String realmGet$category_id() {
        return this.category_id;
    }

    public String realmGet$category_name() {
        return this.category_name;
    }

    public String realmGet$director() {
        return this.director;
    }

    public int realmGet$episode_pos() {
        return this.episode_pos;
    }

    public String realmGet$genre() {
        return this.genre;
    }

    public boolean realmGet$is_favorite() {
        return this.is_favorite;
    }

    public boolean realmGet$is_recent() {
        return this.is_recent;
    }

    public boolean realmGet$is_watched() {
        return this.is_watched;
    }

    public String realmGet$last_modified() {
        return this.last_modified;
    }

    public String realmGet$name() {
        return this.name;
    }

    public String realmGet$num() {
        return this.num;
    }

    public String realmGet$plot() {
        return this.plot;
    }

    public String realmGet$rating() {
        return this.rating;
    }

    public String realmGet$rating_5based() {
        return this.rating_5based;
    }

    public String realmGet$releaseDate() {
        return this.releaseDate;
    }

    public int realmGet$season_pos() {
        return this.season_pos;
    }

    public String realmGet$series_id() {
        return this.series_id;
    }

    public String realmGet$stream_icon() {
        return this.stream_icon;
    }

    public String realmGet$stream_type() {
        return this.stream_type;
    }

    public String realmGet$tmdb() {
        return this.tmdb;
    }

    public String realmGet$url() {
        return this.url;
    }

    public String realmGet$youtube() {
        return this.youtube;
    }

    public void realmSet$age(String str) {
        this.age = str;
    }

    public void realmSet$cast(String str) {
        this.cast = str;
    }

    public void realmSet$category_id(String str) {
        this.category_id = str;
    }

    public void realmSet$category_name(String str) {
        this.category_name = str;
    }

    public void realmSet$director(String str) {
        this.director = str;
    }

    public void realmSet$episode_pos(int i10) {
        this.episode_pos = i10;
    }

    public void realmSet$genre(String str) {
        this.genre = str;
    }

    public void realmSet$is_favorite(boolean z9) {
        this.is_favorite = z9;
    }

    public void realmSet$is_recent(boolean z9) {
        this.is_recent = z9;
    }

    public void realmSet$is_watched(boolean z9) {
        this.is_watched = z9;
    }

    public void realmSet$last_modified(String str) {
        this.last_modified = str;
    }

    public void realmSet$name(String str) {
        this.name = str;
    }

    public void realmSet$num(String str) {
        this.num = str;
    }

    public void realmSet$plot(String str) {
        this.plot = str;
    }

    public void realmSet$rating(String str) {
        this.rating = str;
    }

    public void realmSet$rating_5based(String str) {
        this.rating_5based = str;
    }

    public void realmSet$releaseDate(String str) {
        this.releaseDate = str;
    }

    public void realmSet$season_pos(int i10) {
        this.season_pos = i10;
    }

    public void realmSet$series_id(String str) {
        this.series_id = str;
    }

    public void realmSet$stream_icon(String str) {
        this.stream_icon = str;
    }

    public void realmSet$stream_type(String str) {
        this.stream_type = str;
    }

    public void realmSet$tmdb(String str) {
        this.tmdb = str;
    }

    public void realmSet$url(String str) {
        this.url = str;
    }

    public void realmSet$youtube(String str) {
        this.youtube = str;
    }

    public void setCast(String str) {
        realmSet$cast(str);
    }

    public void setCategory_id(String str) {
        realmSet$category_id(str);
    }

    public void setCategory_name(String str) {
        realmSet$category_name(str);
    }

    public void setDirector(String str) {
        realmSet$director(str);
    }

    public void setEpisode_pos(int i10) {
        realmSet$episode_pos(i10);
    }

    public void setGenre(String str) {
        realmSet$genre(str);
    }

    public void setIs_favorite(boolean z9) {
        realmSet$is_favorite(z9);
    }

    public void setIs_recent(boolean z9) {
        realmSet$is_recent(z9);
    }

    public void setIs_watched(boolean z9) {
        realmSet$is_watched(z9);
    }

    public void setLast_modified(String str) {
        realmSet$last_modified(str);
    }

    public void setName(String str) {
        realmSet$name(str);
    }

    public void setNum(String str) {
        realmSet$num(str);
    }

    public void setPlot(String str) {
        realmSet$plot(str);
    }

    public void setRating(String str) {
        realmSet$rating(str);
    }

    public void setReleaseDate(String str) {
        realmSet$releaseDate(str);
    }

    public void setSeason_pos(int i10) {
        realmSet$season_pos(i10);
    }

    public void setSeries_id(String str) {
        realmSet$series_id(str);
    }

    public void setStream_icon(String str) {
        realmSet$stream_icon(str);
    }

    public void setStream_type(String str) {
        realmSet$stream_type(str);
    }

    public void setUrl(String str) {
        realmSet$url(str);
    }

    public void setYoutube(String str) {
        realmSet$youtube(str);
    }
}
