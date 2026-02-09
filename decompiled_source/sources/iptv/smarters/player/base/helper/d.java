package iptv.smarters.player.base.helper;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.common.MediaItem;
import iptv.smarters.player.models.AppInfoModel;
import iptv.smarters.player.models.CategoryModel;
import iptv.smarters.player.models.LanguageModel;
import iptv.smarters.player.models.SubtitleModel;
import iptv.smarters.player.models.WordModels;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public abstract class d {
    public static boolean a(String str) {
        if (str.contains("/")) {
            try {
                if (str.contains("playlist")) {
                    if (str.split("/")[3].equalsIgnoreCase("playlist")) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static String b(Context context) {
        new com.google.gson.j();
        if (context.getSharedPreferences("PREF", 0).getInt("time_format", 0) == 0) {
            return "hh:mm a";
        }
        return "HH:mm";
    }

    public static ArrayList c() {
        ArrayList arrayList = new ArrayList();
        iptv.smarters.player.base.o oVar = iptv.smarters.player.base.o.f5382q;
        arrayList.add(new CategoryModel("resume_id", "Recently Viewed", oVar));
        arrayList.add(new CategoryModel("fav_id", "Favorite", oVar));
        return arrayList;
    }

    public static ArrayList d() {
        ArrayList arrayList = new ArrayList();
        iptv.smarters.player.base.o oVar = iptv.smarters.player.base.o.f5383r;
        arrayList.add(new CategoryModel("all_id", "All", oVar));
        arrayList.add(new CategoryModel("fav_id", "Favorite", oVar));
        return arrayList;
    }

    public static String e(String str, String str2, String str3, String str4, String str5) {
        return str + "/series/" + str2 + "/" + str3 + "/" + str4 + "." + str5;
    }

    public static String f(String str, String str2, String str3, String str4, String str5) {
        return str + "/movie/" + str2 + "/" + str3 + "/" + str4 + "." + str5;
    }

    public static int g(iptv.smarters.player.base.m mVar) {
        com.google.gson.j jVar = new com.google.gson.j();
        SharedPreferences sharedPreferences = mVar.getSharedPreferences("PREF", 0);
        AppInfoModel appInfoModel = null;
        try {
            String string = sharedPreferences.getString("APP_INFO_MODEL", MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                appInfoModel = (AppInfoModel) jVar.c(string, new t9.a(AppInfoModel.class));
            }
        } catch (Exception unused) {
        }
        int i10 = sharedPreferences.getInt("playlist_position", 0);
        if (i10 > appInfoModel.getResult().size() - 1) {
            return 0;
        }
        return i10;
    }

    public static ArrayList h(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SubtitleModel.DataModel dataModel = (SubtitleModel.DataModel) it.next();
            if (linkedHashMap.get(dataModel.getAttributesModel().getLanguage()) == null) {
                linkedHashMap.put(dataModel.getAttributesModel().getLanguage(), dataModel);
            }
        }
        return new ArrayList(linkedHashMap.values());
    }

    public static ArrayList i(WordModels wordModels) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(wordModels.getOrder_by_number());
        arrayList.add(wordModels.getOrder_by_added());
        arrayList.add(wordModels.getOrder_by_rating());
        arrayList.add(wordModels.getSort_a_z());
        arrayList.add(wordModels.getSort_z_a());
        return arrayList;
    }

    public static WordModels j(Context context) {
        z zVar = new z(context, 0);
        String J = zVar.J();
        List K = zVar.K();
        for (int i10 = 0; i10 < K.size(); i10++) {
            if (J.equalsIgnoreCase(((LanguageModel) K.get(i10)).getCode())) {
                return ((LanguageModel) K.get(i10)).getWordModel();
            }
        }
        for (int i11 = 0; i11 < K.size(); i11++) {
            if ("en".equalsIgnoreCase(((LanguageModel) K.get(i11)).getCode())) {
                zVar.s0("en");
                return ((LanguageModel) K.get(i11)).getWordModel();
            }
        }
        return new WordModels();
    }

    public static String k(String str) {
        if (str == null || str.split("playlist/").length < 2) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        String str2 = str.split("playlist/")[1];
        if (!str2.contains("/")) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return str2.split("/")[1];
    }

    public static String l(String str) {
        if (str == null || str.split("playlist/").length < 2) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        String str2 = str.split("playlist/")[1];
        if (!str2.contains("/")) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return str2.split("/")[0];
    }

    public static boolean m(Context context) {
        new com.google.gson.j();
        String str = null;
        try {
            String string = context.getSharedPreferences("PREF", 0).getString("device_type", MediaItem.DEFAULT_MEDIA_ID);
            if (string != null) {
                if (!string.isEmpty()) {
                    str = string;
                }
            }
        } catch (Exception unused) {
        }
        if (!str.equalsIgnoreCase("tv") && !str.equalsIgnoreCase("amazon")) {
            return false;
        }
        return true;
    }
}
