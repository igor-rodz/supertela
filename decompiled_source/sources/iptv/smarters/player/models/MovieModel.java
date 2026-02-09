package iptv.smarters.player.models;

import android.text.TextUtils;
import androidx.media3.common.MediaItem;
import fa.a;
import io.realm.internal.z;
import io.realm.q0;
import iptv.smarters.player.base.o;
import java.io.Serializable;
import org.apache.hc.client5.http.entity.mime.MimeConsts;
import q9.b;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class MovieModel extends q0 implements Serializable, BaseModel {

    @b("added")
    private String added;

    @b("category_id")
    private String category_id;
    private String category_name;

    @b("custom_sid")
    private String custom_sid;

    @b("container_extension")
    private String extension;
    private boolean is_favorite;
    private boolean is_locked;
    private boolean is_recent;

    @b(MimeConsts.FIELD_PARAM_NAME)
    private String name;

    @b("num")
    private int num;
    private int pro;

    @b("rating")
    private String rating;
    private long recent_mil;

    @b("stream_icon")
    private String stream_icon;

    @b("stream_id")
    private String stream_id;

    @b("stream_type")
    private String stream_type;
    private long time;

    @b("tmdb_id")
    private String tmdb_id;
    private String type;
    private String url;

    /* JADX WARN: Multi-variable type inference failed */
    public MovieModel() {
        if (this instanceof z) {
            ((z) this).a();
        }
        realmSet$pro(0);
        realmSet$time(0L);
        realmSet$recent_mil(0L);
        realmSet$is_locked(false);
        realmSet$is_favorite(false);
        realmSet$is_recent(false);
    }

    public static MovieModel fromM3UItem(a aVar) {
        MovieModel movieModel;
        String a5;
        try {
            movieModel = new MovieModel();
            if (TextUtils.isEmpty(aVar.a())) {
                a5 = "All";
            } else {
                a5 = aVar.a();
            }
            movieModel.setCategory_name(a5);
            if (!TextUtils.isEmpty(aVar.f4163b)) {
                movieModel.setName(aVar.f4163b);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
        if (!TextUtils.isEmpty(aVar.f4165d)) {
            movieModel.setUrl(aVar.f4165d);
            if (movieModel.getUrl().contains("movie")) {
                try {
                    String str = movieModel.getUrl().split("/")[6];
                    if (str.contains(".")) {
                        movieModel.setStream_id(str.split("\\.")[0]);
                    } else {
                        movieModel.setStream_id(str);
                    }
                } catch (Exception unused) {
                    movieModel.setStream_id("0");
                }
            } else {
                try {
                    movieModel.setStream_id(movieModel.getUrl().split("/")[5]);
                } catch (Exception unused2) {
                    movieModel.setStream_id("0");
                }
            }
            e10.printStackTrace();
            return null;
        }
        if (!TextUtils.isEmpty(aVar.f4166e)) {
            movieModel.setStream_icon(aVar.f4166e);
        }
        return movieModel;
    }

    public String getAdded() {
        if (realmGet$added() != null && !realmGet$added().isEmpty()) {
            return realmGet$added();
        }
        return "0";
    }

    @Override // iptv.smarters.player.models.BaseModel
    public o getCategoryType() {
        return o.f5383r;
    }

    public String getCategory_id() {
        if (realmGet$category_id() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$category_id();
    }

    public String getCategory_name() {
        if (realmGet$category_name() == null) {
            return "!@#%";
        }
        return realmGet$category_name();
    }

    public String getCustom_sid() {
        return realmGet$custom_sid();
    }

    @Override // iptv.smarters.player.models.BaseModel
    public String getDescription() {
        return realmGet$name();
    }

    public String getExtension() {
        return realmGet$extension();
    }

    @Override // iptv.smarters.player.models.BaseModel
    public String getImage() {
        return realmGet$stream_icon();
    }

    @Override // iptv.smarters.player.models.BaseModel
    public String getName() {
        return realmGet$name();
    }

    public int getNum() {
        return realmGet$num();
    }

    public int getPro() {
        return realmGet$pro();
    }

    public String getRating() {
        return realmGet$rating();
    }

    public long getRecent_mil() {
        return realmGet$recent_mil();
    }

    public String getStreamIcon() {
        if (realmGet$stream_icon() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$stream_icon();
    }

    public String getStream_id() {
        if (realmGet$stream_id() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$stream_id();
    }

    public String getStream_type() {
        return realmGet$stream_type();
    }

    @Override // iptv.smarters.player.models.BaseModel
    public String getStudio() {
        return realmGet$stream_type();
    }

    public long getTime() {
        return realmGet$time();
    }

    public String getTmdb_id() {
        if (realmGet$tmdb_id() == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return realmGet$tmdb_id();
    }

    public String getType() {
        return realmGet$type();
    }

    public String getUrl() {
        return realmGet$url();
    }

    public boolean isIs_favorite() {
        return realmGet$is_favorite();
    }

    public boolean isIs_locked() {
        return realmGet$is_locked();
    }

    public boolean isIs_recent() {
        return realmGet$is_recent();
    }

    public String realmGet$added() {
        return this.added;
    }

    public String realmGet$category_id() {
        return this.category_id;
    }

    public String realmGet$category_name() {
        return this.category_name;
    }

    public String realmGet$custom_sid() {
        return this.custom_sid;
    }

    public String realmGet$extension() {
        return this.extension;
    }

    public boolean realmGet$is_favorite() {
        return this.is_favorite;
    }

    public boolean realmGet$is_locked() {
        return this.is_locked;
    }

    public boolean realmGet$is_recent() {
        return this.is_recent;
    }

    public String realmGet$name() {
        return this.name;
    }

    public int realmGet$num() {
        return this.num;
    }

    public int realmGet$pro() {
        return this.pro;
    }

    public String realmGet$rating() {
        return this.rating;
    }

    public long realmGet$recent_mil() {
        return this.recent_mil;
    }

    public String realmGet$stream_icon() {
        return this.stream_icon;
    }

    public String realmGet$stream_id() {
        return this.stream_id;
    }

    public String realmGet$stream_type() {
        return this.stream_type;
    }

    public long realmGet$time() {
        return this.time;
    }

    public String realmGet$tmdb_id() {
        return this.tmdb_id;
    }

    public String realmGet$type() {
        return this.type;
    }

    public String realmGet$url() {
        return this.url;
    }

    public void realmSet$added(String str) {
        this.added = str;
    }

    public void realmSet$category_id(String str) {
        this.category_id = str;
    }

    public void realmSet$category_name(String str) {
        this.category_name = str;
    }

    public void realmSet$custom_sid(String str) {
        this.custom_sid = str;
    }

    public void realmSet$extension(String str) {
        this.extension = str;
    }

    public void realmSet$is_favorite(boolean z9) {
        this.is_favorite = z9;
    }

    public void realmSet$is_locked(boolean z9) {
        this.is_locked = z9;
    }

    public void realmSet$is_recent(boolean z9) {
        this.is_recent = z9;
    }

    public void realmSet$name(String str) {
        this.name = str;
    }

    public void realmSet$num(int i10) {
        this.num = i10;
    }

    public void realmSet$pro(int i10) {
        this.pro = i10;
    }

    public void realmSet$rating(String str) {
        this.rating = str;
    }

    public void realmSet$recent_mil(long j8) {
        this.recent_mil = j8;
    }

    public void realmSet$stream_icon(String str) {
        this.stream_icon = str;
    }

    public void realmSet$stream_id(String str) {
        this.stream_id = str;
    }

    public void realmSet$stream_type(String str) {
        this.stream_type = str;
    }

    public void realmSet$time(long j8) {
        this.time = j8;
    }

    public void realmSet$tmdb_id(String str) {
        this.tmdb_id = str;
    }

    public void realmSet$type(String str) {
        this.type = str;
    }

    public void realmSet$url(String str) {
        this.url = str;
    }

    public void setAdded(String str) {
        realmSet$added(str);
    }

    public void setCategory_id(String str) {
        realmSet$category_id(str);
    }

    public void setCategory_name(String str) {
        realmSet$category_name(str);
    }

    public void setCustom_sid(String str) {
        realmSet$custom_sid(str);
    }

    public void setExtension(String str) {
        realmSet$extension(str);
    }

    public void setIs_favorite(boolean z9) {
        realmSet$is_favorite(z9);
    }

    public void setIs_locked(boolean z9) {
        realmSet$is_locked(z9);
    }

    public void setIs_recent(boolean z9) {
        realmSet$is_recent(z9);
    }

    public void setName(String str) {
        realmSet$name(str);
    }

    public void setNum(int i10) {
        realmSet$num(i10);
    }

    public void setPro(int i10) {
        realmSet$pro(i10);
    }

    public void setRating(String str) {
        realmSet$rating(str);
    }

    public void setRecent_mil(long j8) {
        realmSet$recent_mil(j8);
    }

    public void setStream_icon(String str) {
        realmSet$stream_icon(str);
    }

    public void setStream_id(String str) {
        realmSet$stream_id(str);
    }

    public void setStream_type(String str) {
        realmSet$stream_type(str);
    }

    public void setTime(long j8) {
        realmSet$time(j8);
    }

    public void setTmdb_id(String str) {
        realmSet$tmdb_id(str);
    }

    public void setType(String str) {
        realmSet$type(str);
    }

    public void setUrl(String str) {
        realmSet$url(str);
    }
}
