package iptv.smarters.player.models;

import iptv.smarters.player.base.o;
import java.io.Serializable;
import q9.b;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class CategoryModel implements Serializable {

    /* renamed from: id, reason: collision with root package name */
    @b("category_id")
    private String f5419id;

    @b("category_name")
    private String name;

    @b("category_type")
    private o type;

    public CategoryModel(String str, String str2, o oVar) {
        this.f5419id = str;
        this.name = str2;
        this.type = oVar;
    }

    public String getId() {
        return this.f5419id;
    }

    public String getName() {
        String str = this.name;
        if (str != null && !str.isEmpty()) {
            if (this.name.contains("!@#%")) {
                return this.name.split("!@#%")[1];
            }
            return this.name;
        }
        return "Unknown category";
    }

    public o getType() {
        return this.type;
    }

    public void setId(String str) {
        this.f5419id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setType(o oVar) {
        this.type = oVar;
    }

    public String toString() {
        return "CategoryModel{category_id='" + this.f5419id + "', category_name='" + this.name + "', category_type='" + this.type.toString() + "'}";
    }
}
