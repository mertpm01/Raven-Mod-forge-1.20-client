# Contributing to Raven Client

Katkıda bulunmak istediğiniz için teşekkürler! 🎉

## Nasıl Katkıda Bulunabilirsiniz?

### 1. Issue Açma
- Bug bulduysanız detaylı açıklama ile issue açın
- Yeni özellik önerilerinizi paylaşın
- Mevcut issue'lara yorum yapın

### 2. Pull Request Gönderme

#### Adımlar:
1. Repo'yu fork edin
2. Yeni bir branch oluşturun (`git checkout -b feature/amazing-feature`)
3. Değişikliklerinizi commit edin (`git commit -m 'Add amazing feature'`)
4. Branch'inizi push edin (`git push origin feature/amazing-feature`)
5. Pull Request açın

#### PR Kuralları:
- Açıklayıcı commit mesajları yazın
- Kod stiline uyun (mevcut kodu örnek alın)
- Yeni özellikler için dokümantasyon ekleyin
- Mümkünse test edin

### 3. Kod Stili

```java
// İyi örnek
public class MyModule extends Module {
    private static final Minecraft mc = Minecraft.getInstance();
    
    public MyModule() {
        super("MyModule", "Açıklama", 0, Category.MOVEMENT);
    }
    
    @Override
    public void onEnable() {
        // Temiz ve açıklayıcı kod
    }
}
```

#### Kurallar:
- 4 space indentation
- Camel case isimlendirme
- Açıklayıcı değişken isimleri
- Javadoc yorumları (public metodlar için)
- Null check'leri unutmayın

### 4. Yeni Modül Ekleme

```java
// 1. Module sınıfından türetin
public class MyModule extends Module {
    public MyModule() {
        super("ModuleName", "Description", keyCode, Category.CATEGORY);
    }
    
    @Override
    public void onEnable() { }
    
    @Override
    public void onDisable() { }
    
    @Override
    public void onUpdate() { }
}

// 2. RavenMod.java'da kaydedin
ModuleManager.registerModule(new MyModule());

// 3. Event gerekiyorsa
MinecraftForge.EVENT_BUS.register(myModule);
```

### 5. BypassUtil Kullanımı

Bypass modülleri için BypassUtil kullanın:

```java
// İnsan benzeri davranış
double value = BypassUtil.humanize(1.0, 0.1);

// Rastgele timing
if (BypassUtil.shouldExecuteRandom(ticks, 1, 3)) {
    // ...
}

// Olasılık kontrolü
if (BypassUtil.chance(0.95)) {
    // %95 olasılıkla çalışır
}
```

### 6. Test Etme

- Değişikliklerinizi test edin
- Single player'da test edin
- Farklı senaryoları deneyin
- Crash olmadığından emin olun

### 7. Dokümantasyon

Yeni özellik ekliyorsanız:
- README.md'yi güncelleyin
- Javadoc ekleyin
- Kullanım örnekleri verin

## Kabul Edilmeyecek PR'lar

❌ Anti-cheat bypass odaklı özellikler
❌ Malicious kod
❌ Kod stili kurallarına uymayan değişiklikler
❌ Test edilmemiş kod
❌ Dokümantasyonsuz büyük değişiklikler

## Sorularınız mı var?

Issue açın veya discussion başlatın!

## Teşekkürler!

Her katkı değerlidir. Küçük düzeltmelerden büyük özelliklere kadar her şey hoş karşılanır! 🚀
