package iptv.smarters.player.models;

import android.support.v4.media.session.a;
import androidx.media3.common.MediaItem;
import java.io.Serializable;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class Info implements Serializable {
    private String movie_image;
    private String plot;
    private String tmdb_id;

    public String getMovie_image() {
        return this.movie_image;
    }

    public String getPlot() {
        String str = this.plot;
        if (str == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return str;
    }

    public String getTmdb_id() {
        String str = this.tmdb_id;
        if (str == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return str;
    }

    public void setMovie_image(String str) {
        this.movie_image = str;
    }

    public void setPlot(String str) {
        this.plot = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Info{movie_image='");
        sb2.append(this.movie_image);
        sb2.append("', plot='");
        sb2.append(this.plot);
        sb2.append("', tmdb_id='");
        return a.t(sb2, this.tmdb_id, "'}");
    }
}
