package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzff;
import com.google.android.gms.internal.measurement.zzfn;
import com.google.android.gms.internal.measurement.zznz;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class zzs extends zznb {
    private String zza;
    private Set<Integer> zzb;
    private Map<Integer, zzu> zzc;
    private Long zzd;
    private Long zze;

    private final zzu zza(Integer num) {
        if (this.zzc.containsKey(num)) {
            return this.zzc.get(num);
        }
        zzu zzuVar = new zzu(this, this.zza);
        this.zzc.put(num, zzuVar);
        return zzuVar;
    }

    @Override // com.google.android.gms.measurement.internal.zznb
    protected final boolean zzc() {
        return false;
    }

    final List<zzfn.zzc> zza(String str, List<zzfn.zze> list, List<zzfn.zzn> list2, Long l, Long l2) {
        return zza(str, list, list2, l, l2, false);
    }

    final List<zzfn.zzc> zza(String str, List<zzfn.zze> list, List<zzfn.zzn> list2, Long l, Long l2, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        HashSet hashSet;
        Map<Integer, zzfn.zzl> map;
        List<zzff.zzb> list3;
        Iterator it2;
        boolean z5;
        Iterator<zzfn.zzm> it3;
        Map<Integer, zzfn.zzl> map2;
        zzfn.zzl zzlVar;
        HashSet hashSet2;
        Map<Integer, List<Integer>> map3;
        Iterator<Integer> it4;
        boolean z6;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(list2);
        this.zza = str;
        this.zzb = new HashSet();
        this.zzc = new ArrayMap();
        this.zzd = l;
        this.zze = l2;
        Iterator<zzfn.zze> it5 = list.iterator();
        while (true) {
            z2 = true;
            if (!it5.hasNext()) {
                z3 = false;
                break;
            }
            if ("_s".equals(it5.next().zzg())) {
                z3 = true;
                break;
            }
        }
        boolean z7 = zznz.zza() && zze().zzf(this.zza, zzbh.zzbj);
        boolean z8 = zznz.zza() && zze().zzf(this.zza, zzbh.zzbi);
        if (z3) {
            zzan zzanVarZzh = zzh();
            String str2 = this.zza;
            zzanVarZzh.zzak();
            zzanVarZzh.zzt();
            Preconditions.checkNotEmpty(str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("current_session_count", (Integer) 0);
            try {
                zzanVarZzh.e_().update("events", contentValues, "app_id = ?", new String[]{str2});
            } catch (SQLiteException e) {
                zzanVarZzh.zzj().zzg().zza("Error resetting session-scoped event counts. appId", zzfw.zza(str2), e);
            }
        }
        Map<Integer, List<zzff.zzb>> mapEmptyMap = Collections.emptyMap();
        if (z8 && z7) {
            mapEmptyMap = zzh().zzm(this.zza);
        }
        Map<Integer, zzfn.zzl> mapZzl = zzh().zzl(this.zza);
        if (mapZzl.isEmpty()) {
            z4 = true;
        } else {
            HashSet hashSet3 = new HashSet(mapZzl.keySet());
            if (z3) {
                String str3 = this.zza;
                Map<Integer, List<Integer>> mapZzn = zzh().zzn(this.zza);
                Preconditions.checkNotEmpty(str3);
                Preconditions.checkNotNull(mapZzl);
                ArrayMap arrayMap = new ArrayMap();
                if (!mapZzl.isEmpty()) {
                    Iterator<Integer> it6 = mapZzl.keySet().iterator();
                    while (it6.hasNext()) {
                        int iIntValue = it6.next().intValue();
                        zzfn.zzl zzlVar2 = mapZzl.get(Integer.valueOf(iIntValue));
                        List<Integer> list4 = mapZzn.get(Integer.valueOf(iIntValue));
                        if (list4 == null || list4.isEmpty()) {
                            hashSet2 = hashSet3;
                            map3 = mapZzn;
                            it4 = it6;
                            z6 = z2;
                            arrayMap.put(Integer.valueOf(iIntValue), zzlVar2);
                        } else {
                            z6 = z2;
                            hashSet2 = hashSet3;
                            List<Long> listZza = g_().zza(zzlVar2.zzi(), list4);
                            if (listZza.isEmpty()) {
                                z2 = z6;
                                hashSet3 = hashSet2;
                            } else {
                                zzfn.zzl.zza zzaVarZzb = zzlVar2.zzca().zzb().zzb(listZza);
                                zzaVarZzb.zzd().zzd(g_().zza(zzlVar2.zzk(), list4));
                                ArrayList arrayList = new ArrayList();
                                for (zzfn.zzd zzdVar : zzlVar2.zzh()) {
                                    Map<Integer, List<Integer>> map4 = mapZzn;
                                    Iterator<Integer> it7 = it6;
                                    if (!list4.contains(Integer.valueOf(zzdVar.zza()))) {
                                        arrayList.add(zzdVar);
                                    }
                                    mapZzn = map4;
                                    it6 = it7;
                                }
                                map3 = mapZzn;
                                it4 = it6;
                                zzaVarZzb.zza().zza(arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                for (zzfn.zzm zzmVar : zzlVar2.zzj()) {
                                    if (!list4.contains(Integer.valueOf(zzmVar.zzb()))) {
                                        arrayList2.add(zzmVar);
                                    }
                                }
                                zzaVarZzb.zzc().zzc(arrayList2);
                                arrayMap.put(Integer.valueOf(iIntValue), (zzfn.zzl) ((com.google.android.gms.internal.measurement.zzjk) zzaVarZzb.zzag()));
                            }
                        }
                        z2 = z6;
                        hashSet3 = hashSet2;
                        mapZzn = map3;
                        it6 = it4;
                    }
                }
                hashSet = hashSet3;
                z4 = z2;
                map = arrayMap;
            } else {
                hashSet = hashSet3;
                z4 = true;
                map = mapZzl;
            }
            Iterator it8 = hashSet.iterator();
            while (it8.hasNext()) {
                int iIntValue2 = ((Integer) it8.next()).intValue();
                zzfn.zzl zzlVar3 = map.get(Integer.valueOf(iIntValue2));
                BitSet bitSet = new BitSet();
                BitSet bitSet2 = new BitSet();
                ArrayMap arrayMap2 = new ArrayMap();
                if (zzlVar3 != null && zzlVar3.zza() != 0) {
                    for (zzfn.zzd zzdVar2 : zzlVar3.zzh()) {
                        if (zzdVar2.zzf()) {
                            zzlVar = zzlVar3;
                            arrayMap2.put(Integer.valueOf(zzdVar2.zza()), zzdVar2.zze() ? Long.valueOf(zzdVar2.zzb()) : null);
                        } else {
                            zzlVar = zzlVar3;
                        }
                        zzlVar3 = zzlVar;
                    }
                }
                zzfn.zzl zzlVar4 = zzlVar3;
                ArrayMap arrayMap3 = new ArrayMap();
                if (zzlVar4 != null && zzlVar4.zzc() != 0) {
                    Iterator<zzfn.zzm> it9 = zzlVar4.zzj().iterator();
                    while (it9.hasNext()) {
                        zzfn.zzm next = it9.next();
                        if (!next.zzf() || next.zza() <= 0) {
                            it3 = it9;
                            map2 = map;
                        } else {
                            it3 = it9;
                            map2 = map;
                            arrayMap3.put(Integer.valueOf(next.zzb()), Long.valueOf(next.zza(next.zza() - 1)));
                        }
                        it9 = it3;
                        map = map2;
                    }
                }
                Map<Integer, zzfn.zzl> map5 = map;
                if (zzlVar4 != null) {
                    int i = 0;
                    while (i < (zzlVar4.zzd() << 6)) {
                        if (zznp.zza(zzlVar4.zzk(), i)) {
                            it2 = it8;
                            z5 = z7;
                            zzj().zzp().zza("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue2), Integer.valueOf(i));
                            bitSet2.set(i);
                            if (zznp.zza(zzlVar4.zzi(), i)) {
                                bitSet.set(i);
                            }
                            i++;
                            it8 = it2;
                            z7 = z5;
                        } else {
                            it2 = it8;
                            z5 = z7;
                        }
                        arrayMap2.remove(Integer.valueOf(i));
                        i++;
                        it8 = it2;
                        z7 = z5;
                    }
                }
                Iterator it10 = it8;
                boolean z9 = z7;
                zzfn.zzl zzlVar5 = mapZzl.get(Integer.valueOf(iIntValue2));
                if (z8 && z9 && (list3 = mapEmptyMap.get(Integer.valueOf(iIntValue2))) != null && this.zze != null && this.zzd != null) {
                    for (zzff.zzb zzbVar : list3) {
                        int iZzb = zzbVar.zzb();
                        long jLongValue = this.zze.longValue() / 1000;
                        if (zzbVar.zzi()) {
                            jLongValue = this.zzd.longValue() / 1000;
                        }
                        if (arrayMap2.containsKey(Integer.valueOf(iZzb))) {
                            arrayMap2.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                        if (arrayMap3.containsKey(Integer.valueOf(iZzb))) {
                            arrayMap3.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                    }
                }
                this.zzc.put(Integer.valueOf(iIntValue2), new zzu(this, this.zza, zzlVar5, bitSet, bitSet2, arrayMap2, arrayMap3));
                mapZzl = mapZzl;
                mapEmptyMap = mapEmptyMap;
                it8 = it10;
                z7 = z9;
                map = map5;
            }
        }
        if (com.google.android.gms.internal.measurement.zznh.zza() && zze().zzf(null, zzbh.zzdc)) {
            zza(list, z);
            if (z) {
                return new ArrayList();
            }
            zza(list2);
            return zzu();
        }
        zza(list, z4);
        zza(list2);
        return zzu();
    }

    private final List<zzfn.zzc> zzu() {
        ArrayList arrayList = new ArrayList();
        Set<Integer> setKeySet = this.zzc.keySet();
        setKeySet.removeAll(this.zzb);
        Iterator<Integer> it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            int iIntValue = it2.next().intValue();
            zzu zzuVar = this.zzc.get(Integer.valueOf(iIntValue));
            Preconditions.checkNotNull(zzuVar);
            zzfn.zzc zzcVarZza = zzuVar.zza(iIntValue);
            arrayList.add(zzcVarZza);
            zzan zzanVarZzh = zzh();
            String str = this.zza;
            zzfn.zzl zzlVarZzd = zzcVarZza.zzd();
            zzanVarZzh.zzak();
            zzanVarZzh.zzt();
            Preconditions.checkNotEmpty(str);
            Preconditions.checkNotNull(zzlVarZzd);
            byte[] bArrZzbx = zzlVarZzd.zzbx();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", Integer.valueOf(iIntValue));
            contentValues.put("current_results", bArrZzbx);
            try {
                if (zzanVarZzh.e_().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                    zzanVarZzh.zzj().zzg().zza("Failed to insert filter results (got -1). appId", zzfw.zza(str));
                }
            } catch (SQLiteException e) {
                zzanVarZzh.zzj().zzg().zza("Error storing filter results. appId", zzfw.zza(str), e);
            }
        }
        return arrayList;
    }

    zzs(zznc zzncVar) {
        super(zzncVar);
    }

    private final void zza(List<zzfn.zze> list, boolean z) {
        ArrayMap arrayMap;
        zzw zzwVar;
        zzbb zzbbVar;
        zzz zzzVar;
        if (list.isEmpty()) {
            return;
        }
        zzz zzzVar2 = null;
        zzw zzwVar2 = new zzw(this);
        ArrayMap arrayMap2 = new ArrayMap();
        for (zzfn.zze zzeVar : list) {
            zzfn.zze zzeVarZza = zzwVar2.zza(this.zza, zzeVar);
            if (zzeVarZza != null) {
                zzan zzanVarZzh = zzh();
                String str = this.zza;
                String strZzg = zzeVarZza.zzg();
                zzbb zzbbVarZzd = zzanVarZzh.zzd(str, zzeVar.zzg());
                if (zzbbVarZzd == null) {
                    zzanVarZzh.zzj().zzu().zza("Event aggregate wasn't created during raw event logging. appId, event", zzfw.zza(str), zzanVarZzh.zzi().zza(strZzg));
                    zzwVar = zzwVar2;
                    arrayMap = arrayMap2;
                    zzbbVar = new zzbb(str, zzeVar.zzg(), 1L, 1L, 1L, zzeVar.zzd(), 0L, null, null, null, null);
                } else {
                    arrayMap = arrayMap2;
                    zzwVar = zzwVar2;
                    zzbbVar = new zzbb(zzbbVarZzd.zza, zzbbVarZzd.zzb, zzbbVarZzd.zzc + 1, zzbbVarZzd.zzd + 1, zzbbVarZzd.zze + 1, zzbbVarZzd.zzf, zzbbVarZzd.zzg, zzbbVarZzd.zzh, zzbbVarZzd.zzi, zzbbVarZzd.zzj, zzbbVarZzd.zzk);
                }
                zzh().zza(zzbbVar);
                if (com.google.android.gms.internal.measurement.zznh.zza()) {
                    zzzVar = null;
                    if (zze().zzf(null, zzbh.zzdc) && z) {
                        zzzVar2 = null;
                        arrayMap2 = arrayMap;
                    }
                    zzwVar2 = zzwVar;
                } else {
                    zzzVar = null;
                }
                long j = zzbbVar.zzc;
                String strZzg2 = zzeVarZza.zzg();
                ArrayMap arrayMap3 = arrayMap;
                Map<Integer, List<zzff.zzb>> mapZzf = (Map) arrayMap3.get(strZzg2);
                if (mapZzf == null) {
                    mapZzf = zzh().zzf(this.zza, strZzg2);
                    arrayMap3.put(strZzg2, mapZzf);
                }
                Iterator<Integer> it2 = mapZzf.keySet().iterator();
                while (it2.hasNext()) {
                    int iIntValue = it2.next().intValue();
                    if (this.zzb.contains(Integer.valueOf(iIntValue))) {
                        zzj().zzp().zza("Skipping failed audience ID", Integer.valueOf(iIntValue));
                    } else {
                        Iterator<zzff.zzb> it3 = mapZzf.get(Integer.valueOf(iIntValue)).iterator();
                        boolean z2 = true;
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            zzff.zzb next = it3.next();
                            zzy zzyVar = new zzy(this, this.zza, iIntValue, next);
                            boolean zZza = zzyVar.zza(this.zzd, this.zze, zzeVarZza, j, zzbbVar, zza(iIntValue, next.zzb()));
                            if (zZza) {
                                zza(Integer.valueOf(iIntValue)).zza(zzyVar);
                                z2 = zZza;
                            } else {
                                this.zzb.add(Integer.valueOf(iIntValue));
                                z2 = zZza;
                                break;
                            }
                        }
                        if (!z2) {
                            this.zzb.add(Integer.valueOf(iIntValue));
                        }
                    }
                }
                zzz zzzVar3 = zzzVar;
                arrayMap2 = arrayMap3;
                zzzVar2 = zzzVar3;
                zzwVar2 = zzwVar;
            } else {
                arrayMap2 = arrayMap2;
                zzzVar2 = zzzVar2;
            }
        }
    }

    private final void zza(List<zzfn.zzn> list) {
        zzff.zze next;
        if (list.isEmpty()) {
            return;
        }
        ArrayMap arrayMap = new ArrayMap();
        for (zzfn.zzn zznVar : list) {
            String strZzg = zznVar.zzg();
            Map<Integer, List<zzff.zze>> mapZzg = (Map) arrayMap.get(strZzg);
            if (mapZzg == null) {
                mapZzg = zzh().zzg(this.zza, strZzg);
                arrayMap.put(strZzg, mapZzg);
            }
            Iterator<Integer> it2 = mapZzg.keySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    int iIntValue = it2.next().intValue();
                    if (this.zzb.contains(Integer.valueOf(iIntValue))) {
                        zzj().zzp().zza("Skipping failed audience ID", Integer.valueOf(iIntValue));
                        break;
                    }
                    Iterator<zzff.zze> it3 = mapZzg.get(Integer.valueOf(iIntValue)).iterator();
                    boolean zZza = true;
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        next = it3.next();
                        if (zzj().zza(2)) {
                            zzj().zzp().zza("Evaluating filter. audience, filter, property", Integer.valueOf(iIntValue), next.zzi() ? Integer.valueOf(next.zza()) : null, zzi().zzc(next.zze()));
                            zzj().zzp().zza("Filter definition", g_().zza(next));
                        }
                        if (!next.zzi() || next.zza() > 256) {
                            break;
                        }
                        zzaa zzaaVar = new zzaa(this, this.zza, iIntValue, next);
                        zZza = zzaaVar.zza(this.zzd, this.zze, zznVar, zza(iIntValue, next.zza()));
                        if (zZza) {
                            zza(Integer.valueOf(iIntValue)).zza(zzaaVar);
                        } else {
                            this.zzb.add(Integer.valueOf(iIntValue));
                            break;
                        }
                    }
                    zzj().zzu().zza("Invalid property filter ID. appId, id", zzfw.zza(this.zza), String.valueOf(next.zzi() ? Integer.valueOf(next.zza()) : null));
                    zZza = false;
                    if (!zZza) {
                        this.zzb.add(Integer.valueOf(iIntValue));
                    }
                }
            }
        }
    }

    private final boolean zza(int i, int i2) {
        zzu zzuVar = this.zzc.get(Integer.valueOf(i));
        if (zzuVar == null) {
            return false;
        }
        return zzuVar.zzd.get(i2);
    }
}
