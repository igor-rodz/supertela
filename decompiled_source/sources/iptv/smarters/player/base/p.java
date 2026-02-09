package iptv.smarters.player.base;

import iptv.smarters.player.models.CategoryModel;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final /* synthetic */ class p implements Comparator {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5386q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ List f5387r;

    public /* synthetic */ p(int i10, List list) {
        this.f5386q = i10;
        this.f5387r = list;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        CategoryModel categoryModel = (CategoryModel) obj;
        CategoryModel categoryModel2 = (CategoryModel) obj2;
        switch (this.f5386q) {
            case 0:
                String id2 = categoryModel.getId();
                List list = this.f5387r;
                int indexOf = list.indexOf(id2);
                int indexOf2 = list.indexOf(categoryModel2.getId());
                if (indexOf == -1) {
                    indexOf = Integer.MAX_VALUE;
                }
                if (indexOf2 == -1) {
                    indexOf2 = Integer.MAX_VALUE;
                }
                return Integer.compare(indexOf, indexOf2);
            case 1:
                String id3 = categoryModel.getId();
                List list2 = this.f5387r;
                int indexOf3 = list2.indexOf(id3);
                int indexOf4 = list2.indexOf(categoryModel2.getId());
                if (indexOf3 == -1) {
                    indexOf3 = Integer.MAX_VALUE;
                }
                if (indexOf4 == -1) {
                    indexOf4 = Integer.MAX_VALUE;
                }
                return Integer.compare(indexOf3, indexOf4);
            default:
                String id4 = categoryModel.getId();
                List list3 = this.f5387r;
                int indexOf5 = list3.indexOf(id4);
                int indexOf6 = list3.indexOf(categoryModel2.getId());
                if (indexOf5 == -1) {
                    indexOf5 = Integer.MAX_VALUE;
                }
                if (indexOf6 == -1) {
                    indexOf6 = Integer.MAX_VALUE;
                }
                return Integer.compare(indexOf5, indexOf6);
        }
    }
}
