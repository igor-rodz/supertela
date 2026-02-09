package iptv.smarters.player.pages.series;

import iptv.smarters.player.models.CategoryModel;
import iptv.smarters.player.models.ResumeModel;
import java.util.ArrayList;
import java.util.function.Predicate;
import org.apache.hc.core5.http.NameValuePair;
import org.apache.hc.core5.net.URIBuilder;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class u implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5692a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f5693b;

    public /* synthetic */ u(String str, int i10) {
        this.f5692a = i10;
        this.f5693b = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i10 = this.f5692a;
        String str = this.f5693b;
        switch (i10) {
            case 0:
                int i11 = SeriesPlayerActivity.f5607b1;
                return ((ResumeModel) obj).getName().equals(str);
            case 1:
                return URIBuilder.b(str, (NameValuePair) obj);
            case 2:
                return URIBuilder.c(str, (NameValuePair) obj);
            case 3:
                return URIBuilder.a(str, (NameValuePair) obj);
            default:
                ArrayList arrayList = pa.j.f9397w1;
                return ((CategoryModel) obj).getName().toLowerCase().contains(str);
        }
    }
}
