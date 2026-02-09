package iptv.smarters.player.models;

import androidx.media3.common.MediaItem;
import java.io.Serializable;
import q9.b;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class TagsEntity implements Serializable {

    @b("DURATION")
    private String duration = MediaItem.DEFAULT_MEDIA_ID;

    @b("language")
    private String language = MediaItem.DEFAULT_MEDIA_ID;

    public String getDuration() {
        return this.duration;
    }

    public String getLanguage() {
        return this.language;
    }

    public void setDuration(String str) {
        this.duration = str;
    }

    public void setLanguage(String str) {
        this.language = str;
    }
}
