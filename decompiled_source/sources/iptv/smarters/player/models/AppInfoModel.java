package iptv.smarters.player.models;

import androidx.media3.common.MediaItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.apache.hc.client5.http.entity.mime.MimeConsts;
import q9.b;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class AppInfoModel implements Serializable {

    @b("apk_link")
    private String apk_link;

    @b("app_version")
    private String app_version;

    @b("device_key")
    private String device_key;

    @b("expire_date")
    private String expiredDate;
    private boolean is_google_pay;

    @b("is_trial")
    private int is_trial;

    @b("lock")
    private int lock;

    @b("mac_address")
    private String mac_address;

    @b("parent_control")
    private String parent_control;

    @b("parent_synced")
    private int parent_synced;

    @b("pay")
    private PayModel pay;

    @b("pin")
    private String pin_code;

    @b("plan_id")
    private String plan_id;

    @b("price")
    private String price;

    @b("urls")
    private List<UrlModel> result;

    @b("mac_registered")
    private boolean success;

    @b("tmdbKey")
    private String tmdbKey;

    /* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
    /* loaded from: classes.dex */
    public static class PayModel implements Serializable {
        private boolean enabled;
        private String path;

        public String getPath() {
            return this.path;
        }

        public boolean isEnabled() {
            return this.enabled;
        }
    }

    /* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
    /* loaded from: classes.dex */
    public static class UrlModel implements Serializable {

        /* renamed from: id, reason: collision with root package name */
        @b("id")
        private String f5415id;

        @b("is_protected")
        private String is_protected;

        @b(MimeConsts.FIELD_PARAM_NAME)
        private String name;

        @b("type")
        private String type;

        @b("url")
        private String url;

        public String getId() {
            return this.f5415id;
        }

        public String getIs_protected() {
            String str = this.is_protected;
            if (str == null) {
                return "0";
            }
            return str;
        }

        public String getName() {
            return this.name;
        }

        public String getType() {
            return this.type;
        }

        public String getUrl() {
            String str = this.url;
            if (str == null) {
                return MediaItem.DEFAULT_MEDIA_ID;
            }
            return str;
        }

        public void setId(String str) {
            this.f5415id = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setType(String str) {
            this.type = str;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    public String getApk_link() {
        return this.apk_link;
    }

    public String getApp_version() {
        String str = this.app_version;
        if (str == null) {
            return "1.0";
        }
        return str;
    }

    public String getDevice_key() {
        return this.device_key;
    }

    public String getExpiredDate() {
        String str = this.expiredDate;
        if (str == null) {
            return MediaItem.DEFAULT_MEDIA_ID;
        }
        return str;
    }

    public int getIs_trial() {
        return this.is_trial;
    }

    public int getLock() {
        return this.lock;
    }

    public String getMac_address() {
        return this.mac_address;
    }

    public String getParent_control() {
        String str = this.parent_control;
        if (str != null && !str.isEmpty()) {
            return this.parent_control;
        }
        return "0000";
    }

    public int getParent_synced() {
        return this.parent_synced;
    }

    public PayModel getPay() {
        return this.pay;
    }

    public String getPin_code() {
        String str = this.pin_code;
        if (str == null) {
            return "0000";
        }
        return str;
    }

    public String getPlan_id() {
        return this.plan_id;
    }

    public String getPrice() {
        String str = this.price;
        if (str != null && !str.isEmpty()) {
            return this.price;
        }
        return "7.9";
    }

    public List<UrlModel> getResult() {
        List<UrlModel> list = this.result;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public boolean getSuccess() {
        return this.success;
    }

    public String getTmdbKey() {
        return this.tmdbKey;
    }

    public boolean isIs_google_pay() {
        return this.is_google_pay;
    }

    public void setExpiredDate(String str) {
        this.expiredDate = str;
    }

    public void setIs_google_pay(boolean z9) {
        this.is_google_pay = z9;
    }

    public void setIs_trial(int i10) {
        this.is_trial = i10;
    }

    public void setLock(int i10) {
        this.lock = i10;
    }

    public void setPin_code(String str) {
        this.pin_code = str;
    }

    public void setResult(List<UrlModel> list) {
        this.result = list;
    }
}
