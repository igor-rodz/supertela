package iptv.smarters.player.models;

import java.io.Serializable;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class ResumeSeriesModel implements Serializable {
    int episode_pos;
    String name;
    int season_pos;

    public int getEpisode_pos() {
        return this.episode_pos;
    }

    public String getName() {
        return this.name;
    }

    public int getSeason_pos() {
        return this.season_pos;
    }

    public void setEpisode_pos(int i10) {
        this.episode_pos = i10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSeason_pos(int i10) {
        this.season_pos = i10;
    }
}
