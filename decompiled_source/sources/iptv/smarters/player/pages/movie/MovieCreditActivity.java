package iptv.smarters.player.pages.movie;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.common.MediaItem;
import androidx.recyclerview.widget.LinearLayoutManager;
import f.j;
import ia.b;
import iptv.smarters.player.R;
import iptv.smarters.player.base.helper.d;
import iptv.smarters.player.base.r;
import iptv.smarters.player.base.view.LiveHorizontalGridView;
import iptv.smarters.player.models.AppInfoModel;
import iptv.smarters.player.models.MovieCreditModel;
import iptv.smarters.player.models.WordModels;
import ja.c;
import java.util.ArrayList;
import org.apache.hc.client5.http.entity.mime.MimeConsts;
import ra.a;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public class MovieCreditActivity extends j implements View.OnClickListener {

    /* renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ int f5517e0 = 0;
    public ImageView O;
    public ImageView P;
    public ImageButton Q;
    public LiveHorizontalGridView R;
    public TextView S;
    public TextView T;
    public TextView U;
    public TextView V;
    public Button W;
    public Button X;
    public int Y;

    /* renamed from: a0, reason: collision with root package name */
    public MovieCreditModel f5518a0;

    /* renamed from: b0, reason: collision with root package name */
    public ga.j f5519b0;
    public final ArrayList Z = new ArrayList();

    /* renamed from: c0, reason: collision with root package name */
    public WordModels f5520c0 = new WordModels();

    /* renamed from: d0, reason: collision with root package name */
    public String f5521d0 = MediaItem.DEFAULT_MEDIA_ID;

    @Override // f.j, a0.j, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 19) {
                if (keyCode == 20 && this.Q.hasFocus()) {
                    this.Q.setFocusable(false);
                    this.W.requestFocus();
                    return true;
                }
            } else if (this.W.hasFocus() || this.X.hasFocus()) {
                this.Q.setFocusable(true);
                this.Q.requestFocus();
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_back) {
            finish();
            return;
        }
        if (view.getId() == R.id.btn_play) {
            if (this.f5518a0 != null) {
                Intent intent = new Intent();
                intent.putExtra("search_key", this.f5518a0.getTitle());
                setResult(-1, intent);
                finish();
                return;
            }
            return;
        }
        if (view.getId() == R.id.btn_trailer) {
            b.a(r.f5395f).m(this.f5518a0.getId() + "/videos?api_key=" + this.f5521d0).enqueue(new a(this, 1));
        }
    }

    @Override // f.j, androidx.activity.m, a0.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_movie_credit);
        c.a(this);
        this.f5520c0 = d.j(this);
        com.google.gson.j jVar = new com.google.gson.j();
        AppInfoModel appInfoModel = null;
        try {
            String string = getSharedPreferences("PREF", 0).getString("APP_INFO_MODEL", MediaItem.DEFAULT_MEDIA_ID);
            if (string != null && !string.isEmpty()) {
                appInfoModel = (AppInfoModel) jVar.c(string, new t9.a(AppInfoModel.class));
            }
        } catch (Exception unused) {
        }
        this.f5521d0 = appInfoModel.getTmdbKey();
        this.O = (ImageView) findViewById(R.id.movie_bg);
        this.P = (ImageView) findViewById(R.id.image_logo);
        this.Q = (ImageButton) findViewById(R.id.btn_back);
        this.R = (LiveHorizontalGridView) findViewById(R.id.recycler_vod);
        this.S = (TextView) findViewById(R.id.txt_name);
        this.T = (TextView) findViewById(R.id.txt_year);
        this.U = (TextView) findViewById(R.id.txt_rating);
        this.V = (TextView) findViewById(R.id.txt_description);
        this.W = (Button) findViewById(R.id.btn_play);
        this.X = (Button) findViewById(R.id.btn_trailer);
        this.Q.setOnClickListener(this);
        this.W.setOnClickListener(this);
        this.X.setOnClickListener(this);
        ArrayList arrayList = new ArrayList();
        ga.j jVar2 = new ga.j(1);
        jVar2.f4469e = -1;
        jVar2.g = this;
        jVar2.f4470f = arrayList;
        this.f5519b0 = jVar2;
        jVar2.h = new a(this, 2);
        this.R.setAdapter(jVar2);
        if (d.m(this)) {
            this.R.setLoop(false);
            this.R.setPreserveFocusAfterLayout(true);
        } else {
            this.R.setLayoutManager(new LinearLayoutManager(0));
        }
        this.W.setText(this.f5520c0.getFind_movie());
        this.X.setText(this.f5520c0.getWatch_trailer());
        this.Y = getIntent().getIntExtra("person_id", 0);
        getIntent().getStringExtra(MimeConsts.FIELD_PARAM_NAME);
        if (this.Y > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.Y);
            sb2.append("/movie_credits?api_key=");
            b.a(r.h).n(android.support.v4.media.session.a.t(sb2, this.f5521d0, "&language=en-US")).enqueue(new a(this, 0));
        }
        this.Q.setFocusable(false);
        this.W.requestFocus();
    }

    public final void w(MovieCreditModel movieCreditModel) {
        this.f5518a0 = movieCreditModel;
        this.S.setText(movieCreditModel.getTitle());
        this.V.setText(movieCreditModel.getOverview());
        this.T.setText(movieCreditModel.getRelease_date());
        this.U.setVisibility(0);
        try {
            this.U.setText(MediaItem.DEFAULT_MEDIA_ID + (movieCreditModel.getVote_average() / 2.0f));
        } catch (Exception unused) {
            this.U.setText("0.0");
        }
        if (movieCreditModel.getBackdrop_path() != null && !movieCreditModel.getBackdrop_path().isEmpty()) {
            com.bumptech.glide.b.d(getApplicationContext()).n(r.f5396i + movieCreditModel.getBackdrop_path()).z(this.O);
        } else {
            com.bumptech.glide.b.d(getApplicationContext()).m(Integer.valueOf(R.drawable.dw_gradient_bottom)).z(this.O);
        }
        if (movieCreditModel.getPoster_path() != null && !movieCreditModel.getPoster_path().isEmpty()) {
            com.bumptech.glide.b.d(getApplicationContext()).n(r.f5396i + movieCreditModel.getPoster_path()).z(this.P);
            return;
        }
        com.bumptech.glide.b.d(getApplicationContext()).m(Integer.valueOf(R.drawable.media_error_bg)).z(this.P);
    }
}
