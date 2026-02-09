package iptv.smarters.player.base.helper;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.android.billingclient.api.Purchase;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* compiled from: r8-map-id-fc69fc599a1986e2cdff3bae8efcf31a533ba92aa421cb063b69008bd5d2e32f */
/* loaded from: classes.dex */
public final class c implements q1.n {

    /* renamed from: a, reason: collision with root package name */
    public boolean f5346a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5347b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f5348c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f5349d;

    /* renamed from: e, reason: collision with root package name */
    public Object f5350e;

    public c(f.j jVar, b bVar) {
        h4.a aVar;
        this.f5346a = false;
        this.f5347b = jVar;
        this.f5348c = bVar;
        androidx.emoji2.text.g gVar = new androidx.emoji2.text.g(jVar);
        gVar.f764b = this;
        gVar.f763a = new Object();
        if (jVar != null) {
            if (((c) gVar.f764b) != null) {
                if (((x5.i) gVar.f763a) != null) {
                    ((x5.i) gVar.f763a).getClass();
                    if (((c) gVar.f764b) != null) {
                        x5.i iVar = (x5.i) gVar.f763a;
                        c cVar = (c) gVar.f764b;
                        if (gVar.a()) {
                            aVar = new h4.t(iVar, jVar, cVar, gVar);
                        } else {
                            aVar = new h4.a(iVar, jVar, cVar, gVar);
                        }
                    } else {
                        x5.i iVar2 = (x5.i) gVar.f763a;
                        if (gVar.a()) {
                            aVar = new h4.t(iVar2, jVar, gVar);
                        } else {
                            aVar = new h4.a(iVar2, jVar, gVar);
                        }
                    }
                    this.f5349d = aVar;
                    aVar.e(new ha.d(6, this));
                    return;
                }
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
        }
        throw new IllegalArgumentException("Please provide a valid Context.");
    }

    public static int j(q1.l lVar, int i10) {
        int hashCode = lVar.f9656b.hashCode() + (lVar.f9655a * 31);
        if (i10 < 2) {
            long a5 = q1.o.a(lVar.f9659e);
            return (hashCode * 31) + ((int) (a5 ^ (a5 >>> 32)));
        }
        return lVar.f9659e.hashCode() + (hashCode * 31);
    }

    public static q1.l m(int i10, DataInputStream dataInputStream) {
        q1.p h;
        int readInt = dataInputStream.readInt();
        String readUTF = dataInputStream.readUTF();
        if (i10 < 2) {
            long readLong = dataInputStream.readLong();
            q1.h hVar = new q1.h();
            hVar.a(Long.valueOf(readLong), "exo_len");
            h = q1.p.f9665c.b(hVar);
        } else {
            h = b2.l.h(dataInputStream);
        }
        return new q1.l(readInt, readUTF, h);
    }

    @Override // q1.n
    public void a(HashMap hashMap) {
        DataOutputStream dataOutputStream;
        iptv.smarters.player.base.l lVar = (iptv.smarters.player.base.l) this.f5349d;
        DataOutputStream dataOutputStream2 = null;
        try {
            n1.a A = lVar.A();
            q1.r rVar = (q1.r) this.f5350e;
            if (rVar == null) {
                this.f5350e = new BufferedOutputStream(A);
            } else {
                rVar.a(A);
            }
            dataOutputStream = new DataOutputStream((q1.r) this.f5350e);
        } catch (Throwable th) {
            th = th;
        }
        try {
            dataOutputStream.writeInt(2);
            dataOutputStream.writeInt(0);
            dataOutputStream.writeInt(hashMap.size());
            int i10 = 0;
            for (q1.l lVar2 : hashMap.values()) {
                dataOutputStream.writeInt(lVar2.f9655a);
                dataOutputStream.writeUTF(lVar2.f9656b);
                b2.l.i(lVar2.f9659e, dataOutputStream);
                i10 += j(lVar2, 2);
            }
            dataOutputStream.writeInt(i10);
            dataOutputStream.close();
            ((File) lVar.f5374s).delete();
            int i11 = n1.c0.f8036a;
            this.f5346a = false;
        } catch (Throwable th2) {
            th = th2;
            dataOutputStream2 = dataOutputStream;
            n1.c0.g(dataOutputStream2);
            throw th;
        }
    }

    @Override // q1.n
    public boolean b() {
        iptv.smarters.player.base.l lVar = (iptv.smarters.player.base.l) this.f5349d;
        if (!((File) lVar.f5373r).exists() && !((File) lVar.f5374s).exists()) {
            return false;
        }
        return true;
    }

    @Override // q1.n
    public void c(q1.l lVar) {
        this.f5346a = true;
    }

    @Override // q1.n
    public void d(HashMap hashMap) {
        if (!this.f5346a) {
            return;
        }
        a(hashMap);
    }

    @Override // q1.n
    public void f(q1.l lVar, boolean z9) {
        this.f5346a = true;
    }

    @Override // q1.n
    public void g(HashMap hashMap, SparseArray sparseArray) {
        BufferedInputStream bufferedInputStream;
        DataInputStream dataInputStream;
        boolean z9 = true;
        n1.c.j(!this.f5346a);
        Cipher cipher = (Cipher) this.f5347b;
        iptv.smarters.player.base.l lVar = (iptv.smarters.player.base.l) this.f5349d;
        File file = (File) lVar.f5373r;
        File file2 = (File) lVar.f5373r;
        File file3 = (File) lVar.f5374s;
        if (!file.exists() && !file3.exists()) {
            return;
        }
        DataInputStream dataInputStream2 = null;
        try {
            if (file3.exists()) {
                file2.delete();
                file3.renameTo(file2);
            }
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
            dataInputStream = new DataInputStream(bufferedInputStream);
        } catch (IOException unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            int readInt = dataInputStream.readInt();
            if (readInt >= 0 && readInt <= 2) {
                if ((dataInputStream.readInt() & 1) != 0) {
                    if (cipher != null) {
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                        try {
                            SecretKeySpec secretKeySpec = (SecretKeySpec) this.f5348c;
                            int i10 = n1.c0.f8036a;
                            cipher.init(2, secretKeySpec, ivParameterSpec);
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, cipher));
                        } catch (InvalidAlgorithmParameterException e10) {
                            e = e10;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e11) {
                            e = e11;
                            throw new IllegalStateException(e);
                        }
                    }
                }
                int readInt2 = dataInputStream.readInt();
                int i11 = 0;
                for (int i12 = 0; i12 < readInt2; i12++) {
                    q1.l m10 = m(readInt, dataInputStream);
                    String str = m10.f9656b;
                    hashMap.put(str, m10);
                    sparseArray.put(m10.f9655a, str);
                    i11 += j(m10, readInt);
                }
                int readInt3 = dataInputStream.readInt();
                if (dataInputStream.read() != -1) {
                    z9 = false;
                }
                if (readInt3 == i11 && z9) {
                    n1.c0.g(dataInputStream);
                    return;
                }
            }
            n1.c0.g(dataInputStream);
        } catch (IOException unused2) {
            dataInputStream2 = dataInputStream;
            if (dataInputStream2 != null) {
                n1.c0.g(dataInputStream2);
            }
            hashMap.clear();
            sparseArray.clear();
            file2.delete();
            file3.delete();
        } catch (Throwable th2) {
            th = th2;
            dataInputStream2 = dataInputStream;
            if (dataInputStream2 != null) {
                n1.c0.g(dataInputStream2);
            }
            throw th;
        }
        hashMap.clear();
        sparseArray.clear();
        file2.delete();
        file3.delete();
    }

    @Override // q1.n
    public void h() {
        iptv.smarters.player.base.l lVar = (iptv.smarters.player.base.l) this.f5349d;
        ((File) lVar.f5373r).delete();
        ((File) lVar.f5374s).delete();
    }

    public void i(Purchase purchase) {
        JSONObject jSONObject = purchase.f2428c;
        JSONObject jSONObject2 = purchase.f2428c;
        if (jSONObject.optInt("purchaseState", 1) != 4) {
            if (!jSONObject2.optBoolean("acknowledged", true)) {
                String optString = jSONObject2.optString("token", jSONObject2.optString("purchaseToken"));
                if (optString != null) {
                    androidx.emoji2.text.t tVar = new androidx.emoji2.text.t(1);
                    tVar.f790r = optString;
                    ((h4.a) this.f5349d).a(tVar, new a(this));
                    return;
                }
                throw new IllegalArgumentException("Purchase token must be set");
            }
            Log.d("BillingManager", "Purchase already acknowledged");
        }
    }

    public void k(h4.d dVar, List list) {
        b bVar = (b) this.f5348c;
        int i10 = dVar.f4684a;
        if (i10 == 0 && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                i((Purchase) it.next());
            }
        } else if (i10 == 7) {
            l();
        } else {
            if (i10 == 1) {
                bVar.q("Purchase canceled by user");
                return;
            }
            bVar.q("Purchase failed: " + dVar.f4686c);
        }
    }

    public void l() {
        h4.a aVar = (h4.a) this.f5349d;
        a aVar2 = new a(this);
        aVar.getClass();
        if (h4.a.g(new h4.l(aVar, aVar2), 30000L, new a0.d(aVar, 9, aVar2), aVar.r(), aVar.f()) == null) {
            h4.d u10 = aVar.u();
            aVar.y(25, 9, u10);
            com.google.android.gms.internal.play_billing.r rVar = com.google.android.gms.internal.play_billing.t.f2772r;
            aVar2.b(u10, com.google.android.gms.internal.play_billing.x.f2802u);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, com.bumptech.glide.manager.r] */
    public void n() {
        boolean z9;
        if (!this.f5346a) {
            Log.e("BillingManager", "Billing service not connected yet");
            return;
        }
        h4.f fVar = (h4.f) this.f5350e;
        if (fVar == null) {
            Log.e("BillingManager", "No product details available yet");
            return;
        }
        a0.m mVar = new a0.m(22, false);
        mVar.f28r = fVar;
        if (fVar.a() != null) {
            fVar.a().getClass();
            String str = fVar.a().f4687a;
            if (str != null) {
                mVar.f29s = str;
            }
        }
        if (((h4.f) mVar.f28r) != null) {
            ArrayList arrayList = new ArrayList(Collections.singletonList(new h4.b(mVar)));
            boolean isEmpty = arrayList.isEmpty();
            if (!isEmpty) {
                int size = arrayList.size();
                boolean z10 = false;
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    if (((h4.b) obj) == null) {
                        throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                    }
                }
                ?? obj2 = new Object();
                if (!isEmpty && !((h4.b) arrayList.get(0)).f4679a.f4692b.optString("packageName").isEmpty()) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                obj2.f2532a = z9;
                if (!TextUtils.isEmpty(null) || !TextUtils.isEmpty(null)) {
                    z10 = true;
                }
                boolean isEmpty2 = TextUtils.isEmpty(null);
                if (z10 && !isEmpty2) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                }
                obj2.f2533b = new Object();
                obj2.f2535d = new ArrayList();
                obj2.f2534c = com.google.android.gms.internal.play_billing.t.j(arrayList);
                h4.d c10 = ((h4.a) this.f5349d).c((Activity) this.f5347b, obj2);
                Log.d("BillingManager", "Launch billing result: " + c10.f4684a);
                if (c10.f4684a == 7) {
                    Log.w("BillingManager", "Item already owned! Querying existing purchases...");
                    l();
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("Details of the products must be provided.");
        }
        throw new NullPointerException("ProductDetails is required for constructing ProductDetailsParams.");
    }

    public c(File file) {
        this.f5347b = null;
        this.f5348c = null;
        this.f5349d = new iptv.smarters.player.base.l(file);
    }

    @Override // q1.n
    public void e(long j8) {
    }
}
