package iptv.smarters.player.models;

import android.support.v4.media.session.a;
import java.io.Serializable;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class MovieCreditModel implements Serializable {
    String backdrop_path;
    String character;
    String credit_id;

    /* renamed from: id, reason: collision with root package name */
    int f5424id;
    String original_language;
    String original_title;
    String overview;
    String poster_path;
    String release_date;
    String title;
    float vote_average;
    int vote_count;

    public String getBackdrop_path() {
        return this.backdrop_path;
    }

    public String getCharacter() {
        return this.character;
    }

    public String getCredit_id() {
        return this.credit_id;
    }

    public int getId() {
        return this.f5424id;
    }

    public String getOriginal_language() {
        return this.original_language;
    }

    public String getOriginal_title() {
        return this.original_title;
    }

    public String getOverview() {
        return this.overview;
    }

    public String getPoster_path() {
        return this.poster_path;
    }

    public String getRelease_date() {
        return this.release_date;
    }

    public String getTitle() {
        return this.title;
    }

    public float getVote_average() {
        return this.vote_average;
    }

    public int getVote_count() {
        return this.vote_count;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MovieCreditModels{id='");
        sb2.append(this.f5424id);
        sb2.append("'character='");
        sb2.append(this.character);
        sb2.append("', credit_id='");
        sb2.append(this.credit_id);
        sb2.append("', release_date='");
        sb2.append(this.release_date);
        sb2.append("', vote_count=");
        sb2.append(this.vote_count);
        sb2.append(", vote_average=");
        sb2.append(this.vote_average);
        sb2.append(", title='");
        sb2.append(this.title);
        sb2.append("', original_language='");
        sb2.append(this.original_language);
        sb2.append("', original_title='");
        sb2.append(this.original_title);
        sb2.append("', backdrop_path='");
        sb2.append(this.backdrop_path);
        sb2.append("', overview='");
        sb2.append(this.overview);
        sb2.append("', poster_path='");
        return a.t(sb2, this.poster_path, "'}");
    }
}
