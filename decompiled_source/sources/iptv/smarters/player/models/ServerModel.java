package iptv.smarters.player.models;

import android.support.v4.media.session.a;
import java.io.Serializable;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class ServerModel implements Serializable {
    private String time_now;
    private long timestamp_now = 0;

    public String getTime_now() {
        return this.time_now;
    }

    public long getTimestamp_now() {
        return this.timestamp_now;
    }

    public void setTime_now(String str) {
        this.time_now = str;
    }

    public void setTimestamp_now(long j8) {
        this.timestamp_now = j8;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ServerModel{timestamp_now='");
        sb2.append(this.timestamp_now);
        sb2.append("', time_now='");
        return a.t(sb2, this.time_now, "'}");
    }
}
