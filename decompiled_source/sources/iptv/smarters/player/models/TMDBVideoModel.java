package iptv.smarters.player.models;

import android.support.v4.media.session.a;
import java.io.Serializable;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class TMDBVideoModel implements Serializable {

    /* renamed from: id, reason: collision with root package name */
    String f5429id;
    String key;
    String name;
    String published_at;
    String site;
    String type;

    public String getId() {
        return this.f5429id;
    }

    public String getKey() {
        return this.key;
    }

    public String getName() {
        return this.name;
    }

    public String getPublished_at() {
        return this.published_at;
    }

    public String getSite() {
        return this.site;
    }

    public String getType() {
        return this.type;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("TMDBVideoModel{name='");
        sb2.append(this.name);
        sb2.append("', key='");
        sb2.append(this.key);
        sb2.append("', site='");
        sb2.append(this.site);
        sb2.append("', type='");
        sb2.append(this.type);
        sb2.append("', published_at='");
        sb2.append(this.published_at);
        sb2.append("', id='");
        return a.t(sb2, this.f5429id, "'}");
    }
}
