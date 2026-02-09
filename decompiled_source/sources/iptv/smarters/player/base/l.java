package iptv.smarters.player.base;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaCodec;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.widget.Toast;
import androidx.media3.common.FlagSet;
import androidx.media3.common.VideoSize;
import androidx.media3.exoplayer.DecoderCounters;
import iptv.smarters.player.app.MyApp;
import iptv.smarters.player.models.EPGChannel;
import iptv.smarters.player.models.InfoSerie;
import iptv.smarters.player.models.LoginModel;
import iptv.smarters.player.models.LoginResponse;
import iptv.smarters.player.models.MovieModel;
import iptv.smarters.player.pages.movie.MovieMobilePlayerActivity;
import iptv.smarters.player.pages.movie.MoviePlayerActivity;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import n1.u;
import n1.z;
import n4.c0;
import na.e0;
import na.h0;
import na.v;
import org.json.JSONObject;
import r3.f0;
import r3.g0;
import r3.i0;
import r3.k0;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class l implements Callback, o6.h, com.bumptech.glide.load.data.d, o5.b, h0, i3.m, l2.j, f0, v, o6.d {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5372q;

    /* renamed from: r, reason: collision with root package name */
    public Object f5373r;

    /* renamed from: s, reason: collision with root package name */
    public Object f5374s;

    public /* synthetic */ l(Object obj, int i10, Object obj2) {
        this.f5372q = i10;
        this.f5374s = obj;
        this.f5373r = obj2;
    }

    public n1.a A() {
        File file = (File) this.f5374s;
        File file2 = (File) this.f5373r;
        if (file2.exists()) {
            if (!file.exists()) {
                if (!file2.renameTo(file)) {
                    n1.c.z("AtomicFile", "Couldn't rename file " + file2 + " to backup file " + file);
                }
            } else {
                file2.delete();
            }
        }
        try {
            return new n1.a(file2);
        } catch (FileNotFoundException e10) {
            File parentFile = file2.getParentFile();
            if (parentFile != null && parentFile.mkdirs()) {
                try {
                    return new n1.a(file2);
                } catch (FileNotFoundException e11) {
                    throw new IOException("Couldn't create " + file2, e11);
                }
            }
            throw new IOException("Couldn't create " + file2, e10);
        }
    }

    public void B(VideoSize videoSize) {
        Handler handler = (Handler) this.f5373r;
        if (handler != null) {
            handler.post(new androidx.media3.common.n(this, 10, videoSize));
        }
    }

    @Override // na.v
    public void a() {
        switch (this.f5372q) {
            case 23:
                MovieMobilePlayerActivity movieMobilePlayerActivity = (MovieMobilePlayerActivity) this.f5374s;
                String str = (String) this.f5373r;
                int i10 = MovieMobilePlayerActivity.O0;
                movieMobilePlayerActivity.B(0L, str);
                movieMobilePlayerActivity.S.setVisibility(0);
                movieMobilePlayerActivity.A();
                return;
            default:
                MoviePlayerActivity moviePlayerActivity = (MoviePlayerActivity) this.f5374s;
                String str2 = (String) this.f5373r;
                int i11 = MoviePlayerActivity.U0;
                moviePlayerActivity.B(0L, str2);
                moviePlayerActivity.S.setVisibility(0);
                moviePlayerActivity.A();
                return;
        }
    }

    @Override // na.v
    public void c() {
        switch (this.f5372q) {
            case 23:
                MovieMobilePlayerActivity movieMobilePlayerActivity = (MovieMobilePlayerActivity) this.f5374s;
                movieMobilePlayerActivity.f5544z0.Q(false, false);
                movieMobilePlayerActivity.B(movieMobilePlayerActivity.u0, (String) this.f5373r);
                movieMobilePlayerActivity.S.setVisibility(0);
                movieMobilePlayerActivity.A();
                return;
            default:
                MoviePlayerActivity moviePlayerActivity = (MoviePlayerActivity) this.f5374s;
                moviePlayerActivity.G0.Q(false, false);
                moviePlayerActivity.B(moviePlayerActivity.A0, (String) this.f5373r);
                moviePlayerActivity.F();
                return;
        }
    }

    @Override // r3.f0
    public void d(u uVar) {
        i0 i0Var = (i0) this.f5374s;
        SparseArray sparseArray = i0Var.h;
        j3.f fVar = (j3.f) this.f5373r;
        if (uVar.u() == 0 && (uVar.u() & 128) != 0) {
            uVar.H(6);
            int a5 = uVar.a() / 4;
            for (int i10 = 0; i10 < a5; i10++) {
                uVar.e(fVar.f5994b, 0, 4);
                fVar.q(0);
                int i11 = fVar.i(16);
                fVar.t(3);
                if (i11 == 0) {
                    fVar.t(13);
                } else {
                    int i12 = fVar.i(13);
                    if (sparseArray.get(i12) == null) {
                        sparseArray.put(i12, new g0(new g3.j(i0Var, i12)));
                        i0Var.f10044n++;
                    }
                }
            }
            if (i0Var.f10033a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void e(Exception exc) {
        c0 c0Var = (c0) this.f5374s;
        r4.q qVar = (r4.q) this.f5373r;
        r4.q qVar2 = c0Var.f8182v;
        if (qVar2 != null && qVar2 == qVar) {
            c0 c0Var2 = (c0) this.f5374s;
            r4.q qVar3 = (r4.q) this.f5373r;
            n4.h hVar = c0Var2.f8178r;
            n4.d dVar = c0Var2.f8183w;
            com.bumptech.glide.load.data.e eVar = qVar3.f10280c;
            hVar.b(dVar, exc, eVar, eVar.c());
        }
    }

    @Override // na.h0
    public void g() {
        switch (this.f5372q) {
            case 12:
                e0 e0Var = (e0) this.f5374s;
                Toast.makeText(e0Var.D0, e0Var.K0.getPut_pin_code(), 0).show();
                return;
            default:
                ra.r rVar = (ra.r) this.f5374s;
                Toast.makeText(rVar.j(), rVar.f5318l0.getPut_pin_code(), 0).show();
                return;
        }
    }

    @Override // va.a
    public Object get() {
        return new n5.d((Context) ((d.a) this.f5373r).f3267r, (a6.b) ((n4.k) this.f5374s).get());
    }

    @Override // na.h0
    public void h() {
        switch (this.f5372q) {
            case 12:
                e0 e0Var = (e0) this.f5374s;
                Toast.makeText(e0Var.D0, e0Var.K0.getPin_incorrect(), 0).show();
                return;
            default:
                ra.r rVar = (ra.r) this.f5374s;
                Toast.makeText(rVar.j(), rVar.f5318l0.getPin_incorrect(), 0).show();
                return;
        }
    }

    @Override // l2.j
    public l2.i i(l2.q qVar, long j8) {
        int a5;
        long position = qVar.getPosition();
        int min = (int) Math.min(20000L, qVar.getLength() - position);
        u uVar = (u) this.f5374s;
        uVar.D(min);
        qVar.r(uVar.f8092a, 0, min);
        int i10 = -1;
        int i11 = -1;
        long j10 = -9223372036854775807L;
        while (uVar.a() >= 4) {
            if (q2.b.a(uVar.f8092a, uVar.f8093b) != 442) {
                uVar.H(1);
            } else {
                uVar.H(4);
                long c10 = r3.c0.c(uVar);
                if (c10 != -9223372036854775807L) {
                    long b4 = ((z) this.f5373r).b(c10);
                    if (b4 > j8) {
                        if (j10 == -9223372036854775807L) {
                            return new l2.i(-1, b4, position);
                        }
                        return new l2.i(0, -9223372036854775807L, position + i11);
                    }
                    if (b4 + 100000 > j8) {
                        return new l2.i(0, -9223372036854775807L, position + uVar.f8093b);
                    }
                    j10 = b4;
                    i11 = uVar.f8093b;
                }
                int i12 = uVar.f8094c;
                if (uVar.a() < 10) {
                    uVar.G(i12);
                } else {
                    uVar.H(9);
                    int u10 = uVar.u() & 7;
                    if (uVar.a() < u10) {
                        uVar.G(i12);
                    } else {
                        uVar.H(u10);
                        if (uVar.a() < 4) {
                            uVar.G(i12);
                        } else {
                            if (q2.b.a(uVar.f8092a, uVar.f8093b) == 443) {
                                uVar.H(4);
                                int A = uVar.A();
                                if (uVar.a() < A) {
                                    uVar.G(i12);
                                } else {
                                    uVar.H(A);
                                }
                            }
                            while (true) {
                                if (uVar.a() < 4 || (a5 = q2.b.a(uVar.f8092a, uVar.f8093b)) == 442 || a5 == 441 || (a5 >>> 8) != 1) {
                                    break;
                                }
                                uVar.H(4);
                                if (uVar.a() < 2) {
                                    uVar.G(i12);
                                    break;
                                }
                                uVar.G(Math.min(uVar.f8094c, uVar.f8093b + uVar.A()));
                            }
                        }
                    }
                }
                i10 = uVar.f8093b;
            }
        }
        if (j10 != -9223372036854775807L) {
            return new l2.i(-2, j10, position + i10);
        }
        return l2.i.f7096d;
    }

    @Override // na.h0
    public void j() {
        switch (this.f5372q) {
            case 12:
                e0 e0Var = (e0) this.f5374s;
                e0Var.J0.a((EPGChannel) this.f5373r);
                e0Var.Q(false, false);
                return;
            default:
                ra.r rVar = (ra.r) this.f5374s;
                rVar.getClass();
                ra.r.V(rVar, (MovieModel) this.f5373r);
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:198:0x03a9, code lost:
    
        r0.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0116, code lost:
    
        if (")".equals(q3.a.b(r11, r6)) == false) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [q3.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34, types: [int] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r4v32, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // i3.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void k(byte[] r20, int r21, int r22, i3.l r23, n1.h r24) {
        /*
            Method dump skipped, instructions count: 1066
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iptv.smarters.player.base.l.k(byte[], int, int, i3.l, n1.h):void");
    }

    @Override // o6.h
    public o6.o l(Object obj) {
        FileWriter fileWriter;
        switch (this.f5372q) {
            case 2:
                Boolean bool = (Boolean) obj;
                k8.m mVar = (k8.m) this.f5374s;
                if (!bool.booleanValue()) {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
                    }
                    Iterator it = q8.c.e(((File) mVar.g.f9777s).listFiles(k8.m.f6525r)).iterator();
                    while (it.hasNext()) {
                        ((File) it.next()).delete();
                    }
                    q8.c cVar = ((q8.a) mVar.f6537m.f1956b).f9771b;
                    q8.a.a(q8.c.e(((File) cVar.f9779u).listFiles()));
                    q8.a.a(q8.c.e(((File) cVar.f9780v).listFiles()));
                    q8.a.a(q8.c.e(((File) cVar.f9781w).listFiles()));
                    mVar.f6541q.b(null);
                    return h6.e.k(null);
                }
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
                }
                boolean booleanValue = bool.booleanValue();
                h4.z zVar = mVar.f6528b;
                if (booleanValue) {
                    ((o6.i) zVar.f4757f).b(null);
                    return ((o6.o) this.f5373r).i(mVar.f6531e.f7303a, new ha.d(18, this));
                }
                zVar.getClass();
                throw new IllegalStateException("An invalid data collection token was used.");
            default:
                l5.s sVar = (l5.s) this.f5374s;
                JSONObject jSONObject = (JSONObject) ((l8.c) this.f5373r).f7305c.f7300q.submit(new k8.o(1, this)).get();
                FileWriter fileWriter2 = null;
                if (jSONObject != null) {
                    s8.a t3 = ((n4.k) sVar.f7262c).t(jSONObject);
                    org.chromium.net.b bVar = (org.chromium.net.b) sVar.f7264e;
                    long j8 = t3.f10605c;
                    bVar.getClass();
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
                    }
                    try {
                        jSONObject.put("expires_at", j8);
                        fileWriter = new FileWriter(bVar.f9297q);
                        try {
                            try {
                                fileWriter.write(jSONObject.toString());
                                fileWriter.flush();
                            } catch (Throwable th) {
                                th = th;
                                fileWriter2 = fileWriter;
                                k8.g.b(fileWriter2, "Failed to close settings writer.");
                                throw th;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                            k8.g.b(fileWriter, "Failed to close settings writer.");
                            l5.s.d(jSONObject, "Loaded settings: ");
                            String str = ((s8.c) sVar.f7261b).f10614f;
                            SharedPreferences.Editor edit = ((Context) sVar.f7260a).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                            edit.putString("existing_instance_identifier", str);
                            edit.apply();
                            ((AtomicReference) sVar.h).set(t3);
                            ((o6.i) ((AtomicReference) sVar.f7266i).get()).b(t3);
                            return h6.e.k(null);
                        }
                    } catch (Exception e11) {
                        e = e11;
                        fileWriter = null;
                    } catch (Throwable th2) {
                        th = th2;
                        k8.g.b(fileWriter2, "Failed to close settings writer.");
                        throw th;
                    }
                    k8.g.b(fileWriter, "Failed to close settings writer.");
                    l5.s.d(jSONObject, "Loaded settings: ");
                    String str2 = ((s8.c) sVar.f7261b).f10614f;
                    SharedPreferences.Editor edit2 = ((Context) sVar.f7260a).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    edit2.putString("existing_instance_identifier", str2);
                    edit2.apply();
                    ((AtomicReference) sVar.h).set(t3);
                    ((o6.i) ((AtomicReference) sVar.f7266i).get()).b(t3);
                }
                return h6.e.k(null);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void m(Object obj) {
        c0 c0Var = (c0) this.f5374s;
        r4.q qVar = (r4.q) this.f5373r;
        r4.q qVar2 = c0Var.f8182v;
        if (qVar2 != null && qVar2 == qVar) {
            c0 c0Var2 = (c0) this.f5374s;
            r4.q qVar3 = (r4.q) this.f5373r;
            n4.j jVar = c0Var2.f8177q.f8199p;
            if (obj != null && jVar.a(qVar3.f10280c.c())) {
                c0Var2.f8181u = obj;
                c0Var2.f8178r.l(2);
            } else {
                n4.h hVar = c0Var2.f8178r;
                l4.e eVar = qVar3.f10278a;
                com.bumptech.glide.load.data.e eVar2 = qVar3.f10280c;
                hVar.c(eVar, obj, eVar2, eVar2.c(), c0Var2.f8183w);
            }
        }
    }

    @Override // i3.m
    public int n() {
        return 1;
    }

    @Override // l2.j
    public void o() {
        u uVar = (u) this.f5374s;
        byte[] bArr = n1.c0.f8041f;
        uVar.getClass();
        uVar.E(bArr, bArr.length);
    }

    @Override // retrofit2.Callback
    public void onFailure(Call call, Throwable th) {
        switch (this.f5372q) {
            case 0:
                String str = (String) this.f5373r;
                m mVar = (m) this.f5374s;
                if (!mVar.X) {
                    int i10 = mVar.Y;
                    if (i10 < 2) {
                        mVar.Y = i10 + 1;
                        mVar.w(str);
                        return;
                    } else {
                        mVar.Q.r0(true);
                        mVar.V(str, mVar.P);
                        return;
                    }
                }
                return;
            default:
                ((iptv.smarters.player.pages.series.j) this.f5373r).invoke(null);
                return;
        }
    }

    @Override // retrofit2.Callback
    public void onResponse(Call call, Response response) {
        InfoSerie infoSerie;
        switch (this.f5372q) {
            case 0:
                m mVar = (m) this.f5374s;
                if (response.body() != null && ((LoginResponse) response.body()).getUser_info() != null && ((LoginResponse) response.body()).getUser_info().getStatus() != null) {
                    mVar.Y = 0;
                    if (!((LoginResponse) response.body()).getUser_info().getStatus().equalsIgnoreCase("Active")) {
                        Toast.makeText(mVar.getApplicationContext(), mVar.P.getAccount_expired(), 1).show();
                        mVar.A(false);
                        return;
                    }
                    iptv.smarters.player.base.helper.z zVar = mVar.Q;
                    LoginModel user_info = ((LoginResponse) response.body()).getUser_info();
                    SharedPreferences.Editor edit = ((SharedPreferences) zVar.f5361b).edit();
                    edit.putString("login_models", ((com.google.gson.j) zVar.f5360a).g(user_info));
                    edit.apply();
                    iptv.smarters.player.base.helper.z zVar2 = mVar.Q;
                    String str = mVar.T;
                    SharedPreferences.Editor edit2 = ((SharedPreferences) zVar2.f5361b).edit();
                    edit2.putString("user_name", str);
                    edit2.apply();
                    iptv.smarters.player.base.helper.z zVar3 = mVar.Q;
                    String str2 = mVar.U;
                    SharedPreferences.Editor edit3 = ((SharedPreferences) zVar3.f5361b).edit();
                    edit3.putString("password", str2);
                    edit3.apply();
                    try {
                        MyApp.f5307t = (((LoginResponse) response.body()).getServerModel().getTimestamp_now() * 1000) - r.f5406s.parse(((LoginResponse) response.body()).getServerModel().getTime_now()).getTime();
                    } catch (ParseException e10) {
                        e10.printStackTrace();
                    }
                    if (!mVar.X) {
                        CountDownLatch countDownLatch = new CountDownLatch(3);
                        mVar.f5381f0.execute(new c(mVar, countDownLatch, 3));
                        mVar.f5381f0.execute(new c(mVar, countDownLatch, 4));
                        mVar.f5381f0.execute(new c(mVar, countDownLatch, 5));
                        return;
                    }
                    return;
                }
                mVar.Q.r0(true);
                mVar.V((String) this.f5373r, mVar.P);
                return;
            default:
                if (((oa.h) this.f5374s).f9087v0 != null) {
                    iptv.smarters.player.pages.series.j jVar = (iptv.smarters.player.pages.series.j) this.f5373r;
                    if (response.isSuccessful() && response.body() != null) {
                        infoSerie = (InfoSerie) response.body();
                    } else {
                        infoSerie = null;
                    }
                    jVar.invoke(infoSerie);
                    return;
                }
                return;
        }
    }

    @Override // o6.d
    public void p(o6.o oVar) {
        s7.i iVar = (s7.i) this.f5373r;
        o6.i iVar2 = (o6.i) this.f5374s;
        synchronized (iVar.f10596f) {
            iVar.f10595e.remove(iVar2);
        }
    }

    public void q() {
        String str = (String) this.f5373r;
        try {
            q8.c cVar = (q8.c) this.f5374s;
            cVar.getClass();
            new File((File) cVar.f9777s, str).createNewFile();
        } catch (IOException e10) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e10);
        }
    }

    public void r(DecoderCounters decoderCounters) {
        decoderCounters.ensureUpdated();
        Handler handler = (Handler) this.f5373r;
        if (handler != null) {
            handler.post(new j2.g0(this, decoderCounters, 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.datatransport.cct.CctBackendFactory s(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iptv.smarters.player.base.l.s(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public Object t(o4.h hVar) {
        int i10;
        HashMap hashMap = (HashMap) this.f5374s;
        o4.c cVar = (o4.c) hashMap.get(hVar);
        if (cVar == null) {
            cVar = new o4.c(hVar);
            hashMap.put(hVar, cVar);
        } else {
            hVar.a();
        }
        o4.c cVar2 = cVar.f8856d;
        cVar2.f8855c = cVar.f8855c;
        cVar.f8855c.f8856d = cVar2;
        o4.c cVar3 = (o4.c) this.f5373r;
        cVar.f8856d = cVar3;
        o4.c cVar4 = cVar3.f8855c;
        cVar.f8855c = cVar4;
        cVar4.f8856d = cVar;
        cVar.f8856d.f8855c = cVar;
        ArrayList arrayList = cVar.f8854b;
        if (arrayList != null) {
            i10 = arrayList.size();
        } else {
            i10 = 0;
        }
        if (i10 > 0) {
            return cVar.f8854b.remove(i10 - 1);
        }
        return null;
    }

    public String toString() {
        int i10;
        switch (this.f5372q) {
            case 5:
                return "Bounds{lower=" + ((d0.c) this.f5373r) + " upper=" + ((d0.c) this.f5374s) + "}";
            case 14:
                StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
                o4.c cVar = (o4.c) this.f5373r;
                o4.c cVar2 = cVar.f8855c;
                boolean z9 = false;
                while (!cVar2.equals(cVar)) {
                    sb2.append('{');
                    sb2.append(cVar2.f8853a);
                    sb2.append(':');
                    ArrayList arrayList = cVar2.f8854b;
                    if (arrayList != null) {
                        i10 = arrayList.size();
                    } else {
                        i10 = 0;
                    }
                    sb2.append(i10);
                    sb2.append("}, ");
                    cVar2 = cVar2.f8855c;
                    z9 = true;
                }
                if (z9) {
                    sb2.delete(sb2.length() - 2, sb2.length());
                }
                sb2.append(" )");
                return sb2.toString();
            case 19:
                String str = "[ ";
                if (((r.f) this.f5373r) != null) {
                    for (int i11 = 0; i11 < 9; i11++) {
                        StringBuilder b4 = r.e.b(str);
                        b4.append(((r.f) this.f5373r).f9859x[i11]);
                        b4.append(" ");
                        str = b4.toString();
                    }
                }
                return str + "] " + ((r.f) this.f5373r);
            default:
                return super.toString();
        }
    }

    public l2.p u(Object... objArr) {
        Constructor c10;
        synchronized (((AtomicBoolean) this.f5374s)) {
            if (!((AtomicBoolean) this.f5374s).get()) {
                try {
                    c10 = ((e9.f) this.f5373r).c();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.f5374s).set(true);
                } catch (Exception e10) {
                    throw new RuntimeException("Error instantiating extension", e10);
                }
            }
            c10 = null;
        }
        if (c10 == null) {
            return null;
        }
        try {
            return (l2.p) c10.newInstance(objArr);
        } catch (Exception e11) {
            throw new IllegalStateException("Unexpected error creating extractor", e11);
        }
    }

    @Override // na.v
    public void v() {
        switch (this.f5372q) {
            case 23:
                MovieMobilePlayerActivity movieMobilePlayerActivity = (MovieMobilePlayerActivity) this.f5374s;
                String str = (String) this.f5373r;
                int i10 = MovieMobilePlayerActivity.O0;
                movieMobilePlayerActivity.B(0L, str);
                movieMobilePlayerActivity.S.setVisibility(0);
                movieMobilePlayerActivity.A();
                return;
            default:
                MoviePlayerActivity moviePlayerActivity = (MoviePlayerActivity) this.f5374s;
                String str2 = (String) this.f5373r;
                int i11 = MoviePlayerActivity.U0;
                moviePlayerActivity.B(0L, str2);
                moviePlayerActivity.S.setVisibility(0);
                moviePlayerActivity.A();
                return;
        }
    }

    public String w(l4.e eVar) {
        String str;
        synchronized (((g5.j) this.f5373r)) {
            str = (String) ((g5.j) this.f5373r).a(eVar);
        }
        if (str == null) {
            p4.g gVar = (p4.g) ((a6.b) this.f5374s).o();
            try {
                eVar.b(gVar.f9330q);
                byte[] digest = gVar.f9330q.digest();
                char[] cArr = g5.n.f4380b;
                synchronized (cArr) {
                    for (int i10 = 0; i10 < digest.length; i10++) {
                        byte b4 = digest[i10];
                        int i11 = i10 * 2;
                        char[] cArr2 = g5.n.f4379a;
                        cArr[i11] = cArr2[(b4 & 255) >>> 4];
                        cArr[i11 + 1] = cArr2[b4 & 15];
                    }
                    str = new String(cArr);
                }
            } finally {
                ((a6.b) this.f5374s).f(gVar);
            }
        }
        synchronized (((g5.j) this.f5373r)) {
            ((g5.j) this.f5373r).d(eVar, str);
        }
        return str;
    }

    public void x(o4.h hVar, Object obj) {
        HashMap hashMap = (HashMap) this.f5374s;
        o4.c cVar = (o4.c) hashMap.get(hVar);
        if (cVar == null) {
            cVar = new o4.c(hVar);
            cVar.f8856d = cVar;
            o4.c cVar2 = (o4.c) this.f5373r;
            cVar.f8856d = cVar2.f8856d;
            cVar.f8855c = cVar2;
            cVar2.f8856d = cVar;
            cVar.f8856d.f8855c = cVar;
            hashMap.put(hVar, cVar);
        } else {
            hVar.a();
        }
        if (cVar.f8854b == null) {
            cVar.f8854b = new ArrayList();
        }
        cVar.f8854b.add(obj);
    }

    public void y(String str) {
        p4.b bVar;
        synchronized (this) {
            try {
                Object obj = ((HashMap) this.f5373r).get(str);
                g5.f.c(obj, "Argument must not be null");
                bVar = (p4.b) obj;
                int i10 = bVar.f9317b;
                if (i10 >= 1) {
                    int i11 = i10 - 1;
                    bVar.f9317b = i11;
                    if (i11 == 0) {
                        p4.b bVar2 = (p4.b) ((HashMap) this.f5373r).remove(str);
                        if (bVar2.equals(bVar)) {
                            p4.c cVar = (p4.c) this.f5374s;
                            synchronized (cVar.f9318a) {
                                try {
                                    if (cVar.f9318a.size() < 10) {
                                        cVar.f9318a.offer(bVar2);
                                    }
                                } finally {
                                }
                            }
                        } else {
                            throw new IllegalStateException("Removed the wrong lock, expected to remove: " + bVar + ", but actually removed: " + bVar2 + ", safeKey: " + str);
                        }
                    }
                } else {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + bVar.f9317b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        bVar.f9316a.unlock();
    }

    public Object z() {
        int i10;
        o4.c cVar = (o4.c) this.f5373r;
        o4.c cVar2 = cVar.f8856d;
        while (true) {
            boolean equals = cVar2.equals(cVar);
            Object obj = cVar2.f8853a;
            Object obj2 = null;
            if (equals) {
                return null;
            }
            ArrayList arrayList = cVar2.f8854b;
            if (arrayList != null) {
                i10 = arrayList.size();
            } else {
                i10 = 0;
            }
            if (i10 > 0) {
                obj2 = cVar2.f8854b.remove(i10 - 1);
            }
            if (obj2 != null) {
                return obj2;
            }
            o4.c cVar3 = cVar2.f8856d;
            cVar3.f8855c = cVar2.f8855c;
            cVar2.f8855c.f8856d = cVar3;
            ((HashMap) this.f5374s).remove(obj);
            ((o4.h) obj).a();
            cVar2 = cVar2.f8856d;
        }
    }

    public /* synthetic */ l(Object obj, Object obj2, int i10, boolean z9) {
        this.f5372q = i10;
        this.f5373r = obj;
        this.f5374s = obj2;
    }

    public l(r7.g gVar) {
        this.f5372q = 22;
        this.f5374s = new Handler(Looper.getMainLooper());
        this.f5373r = gVar;
    }

    public l(int i10) {
        this.f5372q = i10;
        switch (i10) {
            case 14:
                this.f5373r = new o4.c(null);
                this.f5374s = new HashMap();
                return;
            case 15:
            default:
                this.f5373r = new AtomicInteger();
                this.f5374s = new AtomicInteger();
                return;
            case 16:
                this.f5373r = new HashMap();
                this.f5374s = new p4.c(0);
                return;
            case 17:
                this.f5373r = new g5.j(1000L);
                this.f5374s = h5.d.a(10, new c9.d(21));
                return;
            case 18:
                this.f5373r = new u();
                this.f5374s = new q3.a();
                return;
        }
    }

    public l(r.d dVar) {
        this.f5372q = 19;
        this.f5374s = dVar;
    }

    public l(File file) {
        this.f5372q = 8;
        this.f5373r = file;
        this.f5374s = new File(file.getPath() + ".bak");
    }

    public l(z zVar) {
        this.f5372q = 20;
        this.f5373r = zVar;
        this.f5374s = new u();
    }

    public l(Context context) {
        this.f5372q = 10;
        this.f5374s = null;
        this.f5373r = context;
    }

    public l(FlagSet flagSet, SparseArray sparseArray) {
        this.f5372q = 29;
        this.f5373r = flagSet;
        SparseArray sparseArray2 = new SparseArray(flagSet.size());
        for (int i10 = 0; i10 < flagSet.size(); i10++) {
            int i11 = flagSet.get(i10);
            t1.b bVar = (t1.b) sparseArray.get(i11);
            bVar.getClass();
            sparseArray2.append(i11, bVar);
        }
        this.f5374s = sparseArray2;
    }

    public l(Handler handler, j2.h0 h0Var) {
        this.f5372q = 1;
        if (h0Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.f5373r = handler;
        this.f5374s = h0Var;
    }

    public l(MediaCodec.CryptoInfo cryptoInfo) {
        this.f5372q = 26;
        this.f5373r = cryptoInfo;
        this.f5374s = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public l(e9.f fVar) {
        this.f5372q = 6;
        this.f5373r = fVar;
        this.f5374s = new AtomicBoolean(false);
    }

    public l(i0 i0Var) {
        this.f5372q = 21;
        this.f5374s = i0Var;
        this.f5373r = new j3.f(new byte[4], 4);
    }

    public l(ra.r rVar, int i10, MovieModel movieModel) {
        this.f5372q = 25;
        this.f5374s = rVar;
        this.f5373r = movieModel;
    }

    @Override // r3.f0
    public void b(z zVar, l2.r rVar, k0 k0Var) {
    }
}
