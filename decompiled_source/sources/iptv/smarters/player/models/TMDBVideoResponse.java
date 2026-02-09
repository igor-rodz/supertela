package iptv.smarters.player.models;

import java.util.List;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class TMDBVideoResponse {

    /* renamed from: id, reason: collision with root package name */
    int f5430id;
    List<TMDBVideoModel> results;

    public int getId() {
        return this.f5430id;
    }

    public List<TMDBVideoModel> getResults() {
        return this.results;
    }

    public String toString() {
        return "TMDBVideoResponse{id=" + this.f5430id + ", results=" + this.results + '}';
    }
}
