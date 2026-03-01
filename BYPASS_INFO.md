# Raven Client - Bypass Sistemi

## Otomatik Aktif Modüller

Oyun başladığında otomatik olarak aktif olan modüller:

- **Sprint**: Otomatik koşma (insan benzeri davranış)
- **NoSlowdown**: Eşya kullanırken yavaşlamayı engeller

## BypassUtil Özellikleri

### Temel Fonksiyonlar

- `randomDelay(min, max)` - Rastgele gecikme ekler
- `humanize(base, variance)` - İnsan benzeri rastgele değerler
- `chance(probability)` - Olasılık bazlı kontrol
- `shouldExecute(ticks, interval)` - Tick bazlı zamanlama
- `shouldExecuteRandom(ticks, min, max)` - Rastgele interval
- `clamp(value, min, max)` - Değer sınırlama
- `lerp(start, end, progress)` - Yumuşak geçişler
- `gaussian(mean, stdDev)` - Normal dağılım
- `getClickDelay(targetCPS)` - İnsan benzeri tıklama gecikmesi

## Mevcut Bypass Modülleri

### AntiAFK
- Rastgele interval ile hareket (15-25 saniye)
- İnsan benzeri hareket miktarı
- Her harekette farklı interval

### NoSlowdown
- İnsan benzeri hız çarpanı (%4 varyans)
- Eşya kullanırken tam hız

### Sprint
- Rastgele timing (1-3 tick)
- %95 olasılıkla sprint
- Açlık kontrolü

### Blink
- Paket saklama ve gönderme
- Teleport efekti

### Phase
- Duvarlardan geçme

## Kullanım

Tüm modüller `Module` sınıfından türetilmiştir ve şu metodları içerir:

```java
@Override
public void onEnable() {
    // Modül aktif olduğunda
}

@Override
public void onDisable() {
    // Modül devre dışı olduğunda
}

@Override
public void onUpdate() {
    // Her tick'te çalışır (modül aktifse)
}
```

## Geliştirme

Yeni bypass modülü eklemek için:

1. `bypass` klasöründe yeni sınıf oluştur
2. `Module` sınıfından türet
3. `Category.BYPASS` kullan
4. `BypassUtil` fonksiyonlarını kullan
5. `RavenMod.java`'da kaydet

## Notlar

- Bu sistem açık kaynak projeler için tasarlanmıştır
- Sadece kendi sunucularında veya single player'da test edin
- İnsan benzeri davranış için BypassUtil kullanın
