package iptv.smarters.player.models;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class CatchupModel implements Serializable {
    private String dayofweek;
    private List<CatchUpEpg> epgEvents;
    private String name;

    public String getDayofweek() {
        return this.dayofweek;
    }

    public List<CatchUpEpg> getEpgEvents() {
        return this.epgEvents;
    }

    public String getName() {
        return this.name;
    }

    public void setDayofweek(String str) {
        this.dayofweek = str;
    }

    public void setEpgEvents(List<CatchUpEpg> list) {
        this.epgEvents = list;
    }

    public void setName(String str) {
        this.name = str;
    }
}
