package iptv.smarters.player.models;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class TrackInfoObj {
    private int formatIndex;
    private String label;
    private String langCode;
    private String language;
    private int trackIndex;

    public TrackInfoObj(String str, String str2, String str3, int i10, int i11) {
        this.langCode = str;
        this.language = str2;
        this.label = str3;
        this.trackIndex = i10;
        this.formatIndex = i11;
    }

    public int getFormatIndex() {
        return this.formatIndex;
    }

    public String getLabel() {
        return this.label;
    }

    public String getLangCode() {
        return this.langCode;
    }

    public String getLanguage() {
        return this.language;
    }

    public int getTrackIndex() {
        return this.trackIndex;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setLangCode(String str) {
        this.langCode = str;
    }

    public void setLanguage(String str) {
        this.language = str;
    }
}
