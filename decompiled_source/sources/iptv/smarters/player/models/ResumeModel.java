package iptv.smarters.player.models;

import androidx.media3.common.MediaItem;
import java.io.Serializable;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class ResumeModel implements Serializable {
    long last_position;
    String name;
    int pro;
    String stream_id;
    String tmdb_id = MediaItem.DEFAULT_MEDIA_ID;

    public long getLast_position() {
        return this.last_position;
    }

    public String getName() {
        return this.name;
    }

    public int getPro() {
        return this.pro;
    }

    public String getStream_id() {
        return this.stream_id;
    }

    public String getTmdb_id() {
        return this.tmdb_id;
    }

    public void setLast_position(long j8) {
        this.last_position = j8;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPro(int i10) {
        this.pro = i10;
    }

    public void setStream_id(String str) {
        this.stream_id = str;
    }

    public void setTmdb_id(String str) {
        this.tmdb_id = str;
    }
}
