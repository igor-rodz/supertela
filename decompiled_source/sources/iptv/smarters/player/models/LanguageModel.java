package iptv.smarters.player.models;

import java.io.Serializable;
import org.apache.hc.client5.http.entity.mime.MimeConsts;
import q9.b;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class LanguageModel implements Serializable {

    @b("code")
    private String code;

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private String f5423id;

    @b(MimeConsts.FIELD_PARAM_NAME)
    private String name;

    @b("words")
    private WordModels wordModels;

    public String getCode() {
        return this.code;
    }

    public String getId() {
        return this.f5423id;
    }

    public String getName() {
        return this.name;
    }

    public WordModels getWordModel() {
        return this.wordModels;
    }
}
