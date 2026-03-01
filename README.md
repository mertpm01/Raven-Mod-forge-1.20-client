# Raven Mod | Forge 1.20.1 | Client

[![Build](https://github.com/mertpm01/Raven-Mod-forge-1.20-client/actions/workflows/build.yml/badge.svg)](https://github.com/mertpm01/Raven-Mod-forge-1.20-client/actions/workflows/build.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-green.svg)](https://www.minecraft.net/)
[![Forge](https://img.shields.io/badge/Forge-47.4.10-orange.svg)](https://files.minecraftforge.net/)

Açık kaynak Minecraft Forge client modu.

> ⚠️ **Uyarı**: Bu proje sadece eğitim amaçlıdır. Kendi sunucularınızda veya single player'da kullanın.

## 📋 İçindekiler

- [Özellikler](#özellikler)
- [Kurulum](#kurulum)
- [Geliştirme](#geliştirme)
- [Kullanım](#kullanım)
- [API](#api)
- [Katkıda Bulunma](#katkıda-bulunma)
- [Lisans](#lisans)

## Özellikler

### Combat Modülleri
- KillAura - Otomatik saldırı
- SuperKillAura - Gelişmiş saldırı
- AntiKnockback - Geri tepme engelleme
- Criticals - Kritik vuruşlar
- Reach - Uzun menzil
- AutoClicker - Otomatik tıklama

### Movement Modülleri
- Sprint - Otomatik koşma (insan benzeri) ⚡ AUTO
- Speed - Hız artırma
- Fly - Uçma
- SpiderMan - Duvarlara tırmanma

### Visual Modülleri
- MobESP - Mob görünürlüğü

### Player Modülleri
- NoFall - Düşme hasarı yok
- GodMode - Hasar almama

### Bypass Modülleri
- NoSlowdown - Yavaşlama engelleme ⚡ AUTO
- AntiAFK - AFK engelleme
- Blink - Paket manipülasyonu
- Phase - Duvarlardan geçme

⚡ = Otomatik aktif

## Kurulum

Bu proje kaynak kod olarak paylaşılmaktadır. Kullanmak için IntelliJ IDEA ile açmanız gerekir.

### Gereksinimler
- IntelliJ IDEA (Community veya Ultimate)
- Java 17 (JDK)
- Git

### Adım Adım Kurulum

1. **Projeyi İndirin**
   ```bash
   git clone https://github.com/mertpm01/Raven-Mod-forge-1.20-client.git
   cd Raven-Mod-forge-1.20-client
   ```
   
   veya ZIP olarak indirip çıkartın.

2. **IntelliJ IDEA ile Açın**
   - IntelliJ IDEA'yı açın
   - `File` > `Open`
   - İndirdiğiniz klasördeki `build.gradle` dosyasını seçin
   - "Open as Project" tıklayın
   - Gradle sync tamamlanana kadar bekleyin (ilk seferde uzun sürebilir)

3. **Gradle Tasks Çalıştırın**
   - IntelliJ'de sağ tarafta `Gradle` sekmesini açın
   - `Tasks` > `forgegradle runs` > `genIntellijRuns` çift tıklayın
   - Tamamlanmasını bekleyin

4. **Oyunu Başlatın**
   - Üst menüden Run Configuration'da `runClient` seçin
   - Yeşil Play butonuna basın
   - Minecraft açılacak ve mod yüklenmiş olacak

5. **Kullanım**
   - Oyunda `V` tuşuna basarak GUI'yi açın
   - Sprint ve NoSlowdown otomatik aktif

### Sorun Giderme

**"Gradle sync failed"**
- İnternet bağlantınızı kontrol edin
- `File` > `Invalidate Caches` > `Invalidate and Restart`

**"Java version mismatch"**
- `File` > `Project Structure` > `Project SDK` > Java 17 seçin

**"runClient bulunamıyor"**
- `genIntellijRuns` task'ını tekrar çalıştırın
- IntelliJ'i yeniden başlatın

## Kullanım

### Tuşlar
- `V` - GUI aç/kapat

### Komutlar
Modüller programatik olarak kontrol edilebilir:
```java
ModuleManager.enableModule("Sprint");
ModuleManager.disableModule("Fly");
ModuleManager.getModulesByCategory(Category.COMBAT);
```

## Build (Opsiyonel)

Eğer jar dosyası oluşturmak istiyorsanız:

```bash
# Terminal'de proje klasöründe
./gradlew build

# Oluşan jar: build/libs/raven-1.0.jar
```

Bu jar dosyasını normal Minecraft'a mod olarak yükleyebilirsiniz.

## Optimizasyonlar

### Performans
- HashMap tabanlı modül yönetimi (O(1) arama)
- Stream API ile optimize edilmiş döngüler
- ConcurrentHashMap ile thread-safe işlemler
- Kategori bazlı modül gruplama

### Özellikler
- Otomatik config kaydetme (5 dakikada bir)
- World unload'da config kaydetme
- Performance monitoring sistemi
- BypassUtil ile insan benzeri davranış
- Module description desteği

### Config Sistemi
Config dosyası: `config/raven/modules.json`
- Modül durumları otomatik kaydedilir
- Tuş atamaları saklanır
- Oyun başında otomatik yüklenir

## Kullanım

### Tuşlar
- `Right Shift` - GUI aç
- Modül tuşları - İlgili modülü aç/kapat

### Komutlar
Modüller programatik olarak kontrol edilebilir:
```java
ModuleManager.enableModule("Sprint");
ModuleManager.disableModule("Fly");
ModuleManager.getModulesByCategory(Category.COMBAT);
```

## BypassUtil API

```java
// Rastgele gecikme
BypassUtil.randomDelay(50, 150);

// İnsan benzeri değer
double value = BypassUtil.humanize(1.0, 0.1);

// Olasılık kontrolü
if (BypassUtil.chance(0.95)) { ... }

// Timing
if (BypassUtil.shouldExecute(ticks, 20)) { ... }

// Gaussian dağılım
double delay = BypassUtil.gaussian(100, 15);

// CPS hesaplama
long delay = BypassUtil.getClickDelay(12.5);
```

## Lisans

Bu proje açık kaynak olarak geliştirilmiştir.
Sadece eğitim amaçlı kullanın.

## Uyarı

Bu client sadece kendi sunucularınızda veya single player'da test edilmelidir.
Diğer sunucularda kullanımı kendi sorumluluğunuzdadır.



iletişim için   discord; mertpm.1