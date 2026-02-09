package iptv.smarters.player.base;

import android.content.Context;
import android.content.SharedPreferences;
import io.realm.RealmQuery;
import io.realm.a0;
import iptv.smarters.player.app.MyApp;
import iptv.smarters.player.base.helper.z;
import iptv.smarters.player.models.CategoryModel;
import iptv.smarters.player.models.EPGChannel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final String f5390a = ja.b.a(new byte[]{10, -90, 109, -55, -6, 78, 78, -44, -29, -45, -41, -3, -97, 74, -54, 43, 106, 122, 114, -82, -89, -43, 107, -65, -104, -124, 47, -113, -7, -48, 124, -113, 39, 56, -24, -115, 8, -45, -42, -44, 66, 101, -93, 82, 73, -7, -27, 61});

    /* renamed from: b, reason: collision with root package name */
    public static final String f5391b = ja.b.a(new byte[]{10, -90, 109, -55, -6, 78, 78, -44, -29, -45, -41, -3, -97, 74, -54, 43, -37, 99, 55, 56, -23, -87, -9, -47, -21, -21, 57, -44, 72, 29, -33, -90, 114, 109, 10, -2, 74, 42, -90, -101, -70, 106, 53, 54, -96, 92, -53, -43});

    /* renamed from: c, reason: collision with root package name */
    public static final String f5392c = ja.b.a(new byte[]{10, -90, 109, -55, -6, 78, 78, -44, -29, -45, -41, -3, -97, 74, -54, 43, -37, 99, 55, 56, -23, -87, -9, -47, -21, -21, 57, -44, 72, 29, -33, -90, -79, -111, 54, -117, -112, 102, 3, 97, 85, -33, -43, 100, -62, 117, 41, -96});

    /* renamed from: d, reason: collision with root package name */
    public static final String f5393d = ja.b.a(new byte[]{10, -90, 109, -55, -6, 78, 78, -44, -29, -45, -41, -3, -97, 74, -54, 43, -42, -105, 42, 78, -79, -12, 26, -96, 25, -15, 25, -37, 99, 59, 87, -68, 107, -106, 99, 104, 90, 5, 43, -57, 37, -18, -114, 36, 117, -86, -71, 38, -87, -78, -125, 107, 0, 123, 66, -41, 104, 83, 98, 120, -71, 22, 75, 102});

    /* renamed from: e, reason: collision with root package name */
    public static final String f5394e = ja.b.a(new byte[]{10, -90, 109, -55, -6, 78, 78, -44, -29, -45, -41, -3, -97, 74, -54, 43, 36, -73, 23, -118, 60, 113, 77, 101, -85, -49, 2, -78, -6, -76, 60, -69, -105, -72, 67, -81, -99, -127, -39, 74, -65, 29, -52, -54, -59, -29, -76, -49});

    /* renamed from: f, reason: collision with root package name */
    public static final String f5395f = ja.b.a(new byte[]{-52, -36, -81, 7, -89, 79, -74, -125, 48, 61, -124, -11, 19, -106, -123, 23, 11, -46, 92, -114, 119, -10, 97, 93, 31, 27, 126, 69, 107, -63, -28, -102, -57, 32, -30, -54, 75, 122, 24, -119, 19, -28, Byte.MAX_VALUE, -70, 112, 80, -54, -110});
    public static final String g = ja.b.a(new byte[]{-52, -36, -81, 7, -89, 79, -74, -125, 48, 61, -124, -11, 19, -106, -123, 23, 70, 37, 119, -110, 115, -113, -23, -31, 92, 16, -98, Byte.MIN_VALUE, 104, -31, -68, -40, 42, -30, 111, -89, 69, 121, -99, 10, 12, -4, -53, -76, 12, -35, 104, 7});
    public static final String h = ja.b.a(new byte[]{-52, -36, -81, 7, -89, 79, -74, -125, 48, 61, -124, -11, 19, -106, -123, 23, 29, 75, 34, -85, 117, -107, -101, 7, -32, -1, 60, -72, 41, -62, -32, -10, -35, 37, 43, -38, 118, -41, 113, -44, -115, 96, -14, -108, -100, -109, -115, 5});

    /* renamed from: i, reason: collision with root package name */
    public static final String f5396i = ja.b.a(new byte[]{-37, 48, 34, -43, -115, 31, -83, 100, -16, -63, 32, 8, -123, -98, -73, 91, -118, 23, -55, 61, 80, -104, -4, 45, 110, -59, 119, 99, 96, -82, 61, -83});

    /* renamed from: j, reason: collision with root package name */
    public static final String f5397j = ja.b.a(new byte[]{-24, 93, -104, 93, 26, -82, 18, 21, 11, 32, 42, 70, -68, 100, 66, -46, -93, 15, -55, -67, 126, -65, 35, 56, -79, -75, 20, 31, 121, 12, -76, 16, 70, -108, 61, 23, -84, -26, -95, -25, -86, -35, 56, 33, 21, -53, -83, -89});

    /* renamed from: k, reason: collision with root package name */
    public static final String f5398k = ja.b.a(new byte[]{57, -62, 122, -29, -64, -122, 0, -24, -44, 74, 4, 44, 44, 45, 96, -63});

    /* renamed from: l, reason: collision with root package name */
    public static final String f5399l = ja.b.a(new byte[]{-117, -43, 110, -55, -14, -109, 96, -22, 8, -61, -70, 31, -18, -98, 39, 108});

    /* renamed from: m, reason: collision with root package name */
    public static final String f5400m = ja.b.a(new byte[]{-24, 93, -104, 93, 26, -82, 18, 21, 11, 32, 42, 70, -68, 100, 66, -46, -93, 15, -55, -67, 126, -65, 35, 56, -79, -75, 20, 31, 121, 12, -76, 16, -16, -27, -70, 69, 81, 9, 38, 44, 79, -9, -9, 30, 27, 54, -58, 41, 57, -40, 101, -42, -84, -72, -22, 41, 62, 15, 65, -80, -58, -41, -52, 113});

    /* renamed from: n, reason: collision with root package name */
    public static final String f5401n = ja.b.a(new byte[]{-24, 93, -104, 93, 26, -82, 18, 21, 11, 32, 42, 70, -68, 100, 66, -46, -93, 15, -55, -67, 126, -65, 35, 56, -79, -75, 20, 31, 121, 12, -76, 16, -16, -27, -70, 69, 81, 9, 38, 44, 79, -9, -9, 30, 27, 54, -58, 41, -1, 86, -121, -84, 73, 82, 66, 47, 123, -34, -76, -13, -101, 93, -104, -114, 110, -8, 32, -31, -104, -93, 40, -40, 67, 29, -113, -123, 10, 102, -67, -122});

    /* renamed from: o, reason: collision with root package name */
    public static final String f5402o = ja.b.a(new byte[]{-24, 93, -104, 93, 26, -82, 18, 21, 11, 32, 42, 70, -68, 100, 66, -46, -93, 15, -55, -67, 126, -65, 35, 56, -79, -75, 20, 31, 121, 12, -76, 16, -92, 12, 0, -73, -22, 60, 113, -18, 124, 22, -85, 73, -117, 7, -17, 38});

    /* renamed from: p, reason: collision with root package name */
    public static final String f5403p = ja.b.a(new byte[]{99, 44, -10, 107, -112, -55, 17, 1, -82, 106, 73, -30, -68, -51, -105, -24, -60, 9, 91, 82, -32, -95, -103, 59, 81, 17, 79, -105, -44, -98, -45, -98, 119, 105, 84, -54, -88, 33, -6, -40, -46, 36, -96, 50, 26, -101, -117, 115});

    /* renamed from: q, reason: collision with root package name */
    public static final ArrayList f5404q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public static final ArrayList f5405r = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public static final SimpleDateFormat f5406s = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static void a(List list, Context context, z zVar) {
        MyApp.f5309v = new ArrayList();
        List v4 = zVar.v();
        ArrayList arrayList = MyApp.f5309v;
        int i10 = MyApp.f5313z;
        arrayList.addAll(v4.subList(0, i10));
        int i11 = ((SharedPreferences) zVar.f5361b).getInt("live_category_order", 0);
        List M = zVar.M();
        List subList = v4.subList(i10, v4.size());
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    Collections.sort(subList, new p(1, M));
                }
            } else {
                Collections.sort(subList, new g2.c(14));
            }
        } else {
            Collections.sort(subList, new g2.c(13));
        }
        MyApp.f5309v.addAll(subList);
        if (list != null && !list.isEmpty()) {
            for (int i12 = 0; i12 < v4.size(); i12++) {
                CategoryModel categoryModel = (CategoryModel) v4.get(i12);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).equalsIgnoreCase(categoryModel.getId())) {
                        MyApp.f5309v.remove(categoryModel);
                    }
                }
            }
        }
        RealmQuery I = ((a0) z.E0(context).f5361b).I(EPGChannel.class);
        I.e("tv_archive", "1");
        I.g().b(new q(0, v4));
    }

    public static void b(List list, z zVar) {
        MyApp.f5311x = new ArrayList();
        List X = zVar.X();
        ArrayList arrayList = MyApp.f5311x;
        int i10 = MyApp.B;
        arrayList.addAll(X.subList(0, i10));
        int i11 = ((SharedPreferences) zVar.f5361b).getInt("series_category_order", 0);
        List Y = zVar.Y();
        List subList = X.subList(i10, X.size());
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    Collections.sort(subList, new p(2, Y));
                }
            } else {
                Collections.sort(subList, new g2.c(16));
            }
        } else {
            Collections.sort(subList, new g2.c(15));
        }
        MyApp.f5311x.addAll(subList);
        if (list != null && !list.isEmpty()) {
            for (int i12 = 0; i12 < X.size(); i12++) {
                CategoryModel categoryModel = (CategoryModel) X.get(i12);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).equalsIgnoreCase(categoryModel.getId())) {
                        MyApp.f5311x.remove(categoryModel);
                    }
                }
            }
        }
    }

    public static void c(List list, z zVar) {
        MyApp.f5308u = new ArrayList();
        List k02 = zVar.k0();
        ArrayList arrayList = MyApp.f5308u;
        int i10 = MyApp.A;
        arrayList.addAll(k02.subList(0, i10));
        int i11 = ((SharedPreferences) zVar.f5361b).getInt("vod_category_order", 0);
        List l02 = zVar.l0();
        List subList = k02.subList(i10, k02.size());
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    Collections.sort(subList, new p(0, l02));
                }
            } else {
                Collections.sort(subList, new g2.c(12));
            }
        } else {
            Collections.sort(subList, new g2.c(11));
        }
        MyApp.f5308u.addAll(subList);
        if (list != null && !list.isEmpty()) {
            for (int i12 = 0; i12 < k02.size(); i12++) {
                CategoryModel categoryModel = (CategoryModel) k02.get(i12);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).equalsIgnoreCase(categoryModel.getId())) {
                        MyApp.f5308u.remove(categoryModel);
                    }
                }
            }
        }
    }

    public static boolean d(z zVar, String str, String str2) {
        if (zVar.E()) {
            if (!str2.contains("adult") && !str2.contains("xxx") && !str2.contains("porn")) {
                return false;
            }
            return true;
        }
        return f5404q.contains(str);
    }
}
