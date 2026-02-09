package iptv.smarters.player.models;

import java.util.List;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class CastResponse {
    List<CastModel> cast;

    /* renamed from: id, reason: collision with root package name */
    int f5417id;

    public List<CastModel> getCast() {
        return this.cast;
    }

    public int getId() {
        return this.f5417id;
    }

    public String toString() {
        return "CastResponse{id=" + this.f5417id + ", cast=" + this.cast + '}';
    }
}
