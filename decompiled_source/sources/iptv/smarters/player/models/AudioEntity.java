package iptv.smarters.player.models;

import androidx.media3.common.MediaItem;
import java.io.Serializable;
import q9.b;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class AudioEntity implements Serializable {

    @b("tags")
    private TagsEntity tags = new TagsEntity();

    @b("disposition")
    private DispositionEntity disposition = new DispositionEntity();

    @b("bit_rate")
    private String bitRate = MediaItem.DEFAULT_MEDIA_ID;

    @b("start_time")
    private String startTime = MediaItem.DEFAULT_MEDIA_ID;

    @b("start_pts")
    private int startPts = 0;

    @b("time_base")
    private String timeBase = MediaItem.DEFAULT_MEDIA_ID;

    @b("avg_frame_rate")
    private String avgFrameRate = MediaItem.DEFAULT_MEDIA_ID;

    @b("r_frame_rate")
    private String rFrameRate = MediaItem.DEFAULT_MEDIA_ID;

    @b("loro_surmixlev")
    private String loroSurmixlev = MediaItem.DEFAULT_MEDIA_ID;

    @b("loro_cmixlev")
    private String loroCmixlev = MediaItem.DEFAULT_MEDIA_ID;

    @b("ltrt_surmixlev")
    private String ltrtSurmixlev = MediaItem.DEFAULT_MEDIA_ID;

    @b("ltrt_cmixlev")
    private String ltrtCmixlev = MediaItem.DEFAULT_MEDIA_ID;

    @b("dmix_mode")
    private String dmixMode = MediaItem.DEFAULT_MEDIA_ID;

    @b("bits_per_sample")
    private int bitsPerSample = 0;

    @b("channel_layout")
    private String channelLayout = MediaItem.DEFAULT_MEDIA_ID;

    @b("channels")
    private int channels = 0;

    @b("sample_rate")
    private String sampleRate = MediaItem.DEFAULT_MEDIA_ID;

    @b("sample_fmt")
    private String sampleFmt = MediaItem.DEFAULT_MEDIA_ID;

    @b("codec_tag")
    private String codecTag = MediaItem.DEFAULT_MEDIA_ID;

    @b("codec_tag_string")
    private String codecTagString = MediaItem.DEFAULT_MEDIA_ID;

    @b("codec_time_base")
    private String codecTimeBase = MediaItem.DEFAULT_MEDIA_ID;

    @b("codec_type")
    private String codecType = MediaItem.DEFAULT_MEDIA_ID;

    @b("codec_long_name")
    private String codecLongName = MediaItem.DEFAULT_MEDIA_ID;

    @b("codec_name")
    private String codecName = MediaItem.DEFAULT_MEDIA_ID;

    @b("index")
    private int index = 0;

    public String getAvgFrameRate() {
        return this.avgFrameRate;
    }

    public String getBitRate() {
        return this.bitRate;
    }

    public int getBitsPerSample() {
        return this.bitsPerSample;
    }

    public String getChannelLayout() {
        return this.channelLayout;
    }

    public int getChannels() {
        return this.channels;
    }

    public String getCodecLongName() {
        return this.codecLongName;
    }

    public String getCodecName() {
        return this.codecName;
    }

    public String getCodecTag() {
        return this.codecTag;
    }

    public String getCodecTagString() {
        return this.codecTagString;
    }

    public String getCodecTimeBase() {
        return this.codecTimeBase;
    }

    public String getCodecType() {
        return this.codecType;
    }

    public DispositionEntity getDisposition() {
        return this.disposition;
    }

    public String getDmixMode() {
        return this.dmixMode;
    }

    public int getIndex() {
        return this.index;
    }

    public String getLoroCmixlev() {
        return this.loroCmixlev;
    }

    public String getLoroSurmixlev() {
        return this.loroSurmixlev;
    }

    public String getLtrtCmixlev() {
        return this.ltrtCmixlev;
    }

    public String getLtrtSurmixlev() {
        return this.ltrtSurmixlev;
    }

    public String getRFrameRate() {
        return this.rFrameRate;
    }

    public String getSampleFmt() {
        return this.sampleFmt;
    }

    public String getSampleRate() {
        return this.sampleRate;
    }

    public int getStartPts() {
        return this.startPts;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public TagsEntity getTags() {
        return this.tags;
    }

    public String getTimeBase() {
        return this.timeBase;
    }

    public void setAvgFrameRate(String str) {
        this.avgFrameRate = str;
    }

    public void setBitRate(String str) {
        this.bitRate = str;
    }

    public void setBitsPerSample(int i10) {
        this.bitsPerSample = i10;
    }

    public void setChannelLayout(String str) {
        this.channelLayout = str;
    }

    public void setChannels(int i10) {
        this.channels = i10;
    }

    public void setCodecLongName(String str) {
        this.codecLongName = str;
    }

    public void setCodecName(String str) {
        this.codecName = str;
    }

    public void setCodecTag(String str) {
        this.codecTag = str;
    }

    public void setCodecTagString(String str) {
        this.codecTagString = str;
    }

    public void setCodecTimeBase(String str) {
        this.codecTimeBase = str;
    }

    public void setCodecType(String str) {
        this.codecType = str;
    }

    public void setDisposition(DispositionEntity dispositionEntity) {
        this.disposition = dispositionEntity;
    }

    public void setDmixMode(String str) {
        this.dmixMode = str;
    }

    public void setIndex(int i10) {
        this.index = i10;
    }

    public void setLoroCmixlev(String str) {
        this.loroCmixlev = str;
    }

    public void setLoroSurmixlev(String str) {
        this.loroSurmixlev = str;
    }

    public void setLtrtCmixlev(String str) {
        this.ltrtCmixlev = str;
    }

    public void setLtrtSurmixlev(String str) {
        this.ltrtSurmixlev = str;
    }

    public void setRFrameRate(String str) {
        this.rFrameRate = str;
    }

    public void setSampleFmt(String str) {
        this.sampleFmt = str;
    }

    public void setSampleRate(String str) {
        this.sampleRate = str;
    }

    public void setStartPts(int i10) {
        this.startPts = i10;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public void setTags(TagsEntity tagsEntity) {
        this.tags = tagsEntity;
    }

    public void setTimeBase(String str) {
        this.timeBase = str;
    }
}
