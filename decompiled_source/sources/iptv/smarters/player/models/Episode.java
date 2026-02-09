package iptv.smarters.player.models;

import java.io.Serializable;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class Episode implements Serializable {
    private String container_extension;
    private String episode_num;

    /* renamed from: id, reason: collision with root package name */
    private String f5421id;
    private Object info;
    private int season;
    private String title;

    public String getContainer_extension() {
        return this.container_extension;
    }

    public String getEpisode_num() {
        return this.episode_num;
    }

    public String getId() {
        return this.f5421id;
    }

    public Object getInfo() {
        return this.info;
    }

    public int getSeason() {
        return this.season;
    }

    public String getTitle() {
        return this.title;
    }

    public void setContainer_extension(String str) {
        this.container_extension = str;
    }

    public void setEpisode_num(String str) {
        this.episode_num = str;
    }

    public void setId(String str) {
        this.f5421id = str;
    }

    public void setInfo(Object obj) {
        this.info = obj;
    }

    public void setSeason(int i10) {
        this.season = i10;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "Episode{id='" + this.f5421id + "', episode_num='" + this.episode_num + "', title='" + this.title + "', container_extension='" + this.container_extension + "', season=" + this.season + ", info=" + this.info + '}';
    }
}
