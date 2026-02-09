package iptv.smarters.player.models;

import androidx.media3.common.MediaItem;
import io.realm.internal.z;
import io.realm.q0;
import java.io.Serializable;
import org.apache.hc.client5.http.entity.mime.MimeConsts;
import q9.b;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class EpisodeInfoModel extends q0 implements Serializable {

    @b("bitrate")
    private int bitrate;

    @b("duration")
    private String duration;

    @b("duration_secs")
    private int duration_secs;

    @b("movie_image")
    private String movie_image;

    @b(MimeConsts.FIELD_PARAM_NAME)
    private String name;

    @b("plot")
    private String plot;

    @b("rating")
    private String rating;

    @b("air_date")
    private String releasedate;

    @b("tmdb_id")
    String tmdb_id;

    /* JADX WARN: Multi-variable type inference failed */
    public EpisodeInfoModel() {
        if (this instanceof z) {
            ((z) this).a();
        }
    }

    public int getBitrate() {
        return realmGet$bitrate();
    }

    public String getDuration() {
        return realmGet$duration();
    }

    public int getDuration_secs() {
        return realmGet$duration_secs();
    }

    public String getMovie_image() {
        if (realmGet$movie_image() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$movie_image();
    }

    public String getName() {
        return realmGet$name();
    }

    public String getPlot() {
        if (realmGet$plot() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$plot();
    }

    public float getRating() {
        if (realmGet$rating() != null && !realmGet$rating().isEmpty()) {
            return Float.parseFloat(realmGet$rating());
        }
        return 0.0f;
    }

    public String getReleasedate() {
        return realmGet$releasedate();
    }

    public String getTmdb_id() {
        if (realmGet$tmdb_id() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$tmdb_id();
    }

    public int realmGet$bitrate() {
        return this.bitrate;
    }

    public String realmGet$duration() {
        return this.duration;
    }

    public int realmGet$duration_secs() {
        return this.duration_secs;
    }

    public String realmGet$movie_image() {
        return this.movie_image;
    }

    public String realmGet$name() {
        return this.name;
    }

    public String realmGet$plot() {
        return this.plot;
    }

    public String realmGet$rating() {
        return this.rating;
    }

    public String realmGet$releasedate() {
        return this.releasedate;
    }

    public String realmGet$tmdb_id() {
        return this.tmdb_id;
    }

    public void realmSet$bitrate(int i10) {
        this.bitrate = i10;
    }

    public void realmSet$duration(String str) {
        this.duration = str;
    }

    public void realmSet$duration_secs(int i10) {
        this.duration_secs = i10;
    }

    public void realmSet$movie_image(String str) {
        this.movie_image = str;
    }

    public void realmSet$name(String str) {
        this.name = str;
    }

    public void realmSet$plot(String str) {
        this.plot = str;
    }

    public void realmSet$rating(String str) {
        this.rating = str;
    }

    public void realmSet$releasedate(String str) {
        this.releasedate = str;
    }

    public void realmSet$tmdb_id(String str) {
        this.tmdb_id = str;
    }

    public void setMovie_image(String str) {
        realmSet$movie_image(str);
    }

    public void setPlot(String str) {
        realmSet$plot(str);
    }

    public void setTmdb_id(String str) {
        realmSet$tmdb_id(str);
    }
}
