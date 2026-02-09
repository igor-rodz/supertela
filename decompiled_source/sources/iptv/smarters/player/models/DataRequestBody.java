package iptv.smarters.player.models;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class DataRequestBody {
    private final String data;

    /* renamed from: id, reason: collision with root package name */
    private String f5420id;
    private String name;
    private String status;
    private String url;

    public DataRequestBody(String str) {
        this.data = str;
    }

    public String getData() {
        return this.data;
    }

    public String getId() {
        return this.f5420id;
    }

    public String getName() {
        return this.name;
    }

    public String getStatus() {
        return this.status;
    }

    public String getUrl() {
        return this.url;
    }
}
