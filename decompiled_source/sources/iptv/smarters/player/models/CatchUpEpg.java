package iptv.smarters.player.models;

import android.support.v4.media.session.a;
import androidx.media3.common.MediaItem;
import ja.c;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class CatchUpEpg implements Serializable {
    private String channel_id;
    private String description;
    private String end;
    private String epg_id;
    private int has_archive;

    /* renamed from: id, reason: collision with root package name */
    private String f5418id;
    private String lang;
    private int now_playing;
    private String start;
    private String start_timestamp;
    private String stop_timestamp;
    private String title;

    public String getChannel_id() {
        return this.channel_id;
    }

    public String getDescription() {
        return this.description;
    }

    public int getDuration() {
        return (int) (((c.j(getEnd()).getTime() - c.j(getStart()).getTime()) / 1000) / 60);
    }

    public String getEnd() {
        return this.end;
    }

    public long getEpg_id() {
        try {
            return Long.parseLong(this.epg_id);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public int getHas_archive() {
        return this.has_archive;
    }

    public long getId() {
        try {
            return Long.parseLong(this.f5418id);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public String getLang() {
        return this.lang;
    }

    public int getNow_playing() {
        return this.now_playing;
    }

    public int getProgress() {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        long stop_timestamp = getStop_timestamp() - getStart_timestamp();
        if (stop_timestamp != 0) {
            return (int) (((currentTimeMillis - getStart_timestamp()) * 100) / stop_timestamp);
        }
        return 1;
    }

    public String getReadableDuration() {
        return c.y((getStop_timestamp() - getStart_timestamp()) * 1000, true, true);
    }

    public String getStart() {
        return this.start;
    }

    public String getStartForUrl() {
        String start = getStart();
        h8.c[] cVarArr = c.f6084a;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        try {
            return new SimpleDateFormat("yyyy-MM-dd:HH-mm", Locale.getDefault()).format(simpleDateFormat.parse(start));
        } catch (ParseException unused) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
    }

    public long getStart_timestamp() {
        try {
            return Long.parseLong(this.start_timestamp);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public long getStop_timestamp() {
        try {
            return Long.parseLong(this.stop_timestamp);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl(String str, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("/timeshift/");
        sb2.append(str2);
        sb2.append("/");
        sb2.append(str3);
        sb2.append("/");
        sb2.append(getDuration());
        sb2.append("/");
        sb2.append(getStartForUrl());
        sb2.append("/");
        return a.t(sb2, str4, ".ts");
    }

    public void setChannel_id(String str) {
        this.channel_id = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setEnd(String str) {
        this.end = str;
    }

    public void setHas_archive(int i10) {
        this.has_archive = i10;
    }

    public void setLang(String str) {
        this.lang = str;
    }

    public void setNow_playing(int i10) {
        this.now_playing = i10;
    }

    public void setStart(String str) {
        this.start = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "Epg{id=" + this.f5418id + ", epg_id=" + this.epg_id + ", title='" + this.title + "', lang='" + this.lang + "', start='" + this.start + "', end='" + this.end + "', description='" + this.description + "', channel_id='" + this.channel_id + "', start_timestamp=" + this.start_timestamp + ", stop_timestamp=" + this.stop_timestamp + ", now_playing=" + this.now_playing + ", has_archive=" + this.has_archive + '}';
    }
}
