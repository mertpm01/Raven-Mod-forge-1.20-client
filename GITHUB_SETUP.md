# GitHub'a Yükleme Rehberi

## 1. Git Kurulumu Kontrolü

```bash
git --version
```

Eğer yüklü değilse: https://git-scm.com/downloads

## 2. Git Yapılandırması

```bash
git config --global user.name "Kullanıcı Adın"
git config --global user.email "email@example.com"
```

## 3. GitHub'da Repo Oluştur

1. GitHub'a git: https://github.com/new
2. Repository name: `Raven-Mod-forge-1.20-client`
3. Description: "Minecraft 1.20.1 Forge Client Mod"
4. Public veya Private seç
5. **README, .gitignore, LICENSE ekleme** (zaten var)
6. "Create repository" tıkla

## 4. Projeyi Git'e Ekle

Proje klasöründe (PowerShell veya CMD):

```bash
# Git repository başlat
git init

# Tüm dosyaları ekle
git add .

# İlk commit
git commit -m "Initial commit - Raven Client v1.0"

# Ana branch'i main yap (opsiyonel)
git branch -M main

# GitHub repo'yu ekle
git remote add origin https://github.com/mertpm01/Raven-Mod-forge-1.20-client.git

# Push et
git push -u origin main
```

## 5. Alternatif: GitHub Desktop Kullan

1. GitHub Desktop indir: https://desktop.github.com/
2. Uygulamayı aç
3. File > Add Local Repository
4. Proje klasörünü seç
5. "Publish repository" tıkla

## 6. Sonraki Değişiklikler İçin

```bash
# Değişiklikleri kontrol et
git status

# Tüm değişiklikleri ekle
git add .

# Commit yap
git commit -m "Açıklayıcı mesaj"

# Push et
git push
```

## 7. .gitignore Kontrolü

Şu dosyalar/klasörler ignore edilmeli (zaten .gitignore'da var):
- ✅ .gradle/
- ✅ build/
- ✅ .idea/
- ✅ run/
- ✅ *.class

## 8. README.md'yi Güncelle

LICENSE badge'indeki linki güncelle:
```markdown
[![Build](https://github.com/KULLANICI_ADIN/raven-client/actions/workflows/build.yml/badge.svg)]
```

## 9. İlk Release Oluştur (Opsiyonel)

1. GitHub repo'da "Releases" > "Create a new release"
2. Tag: `v1.0`
3. Title: `Raven Client v1.0`
4. Description: Özellikler listesi
5. `build/libs/*.jar` dosyasını ekle
6. "Publish release"

## 10. Sorun Giderme

### "Permission denied" hatası
```bash
# SSH key oluştur
ssh-keygen -t ed25519 -C "email@example.com"

# Public key'i GitHub'a ekle
# Settings > SSH and GPG keys > New SSH key
```

### "Remote already exists" hatası
```bash
git remote remove origin
git remote add origin https://github.com/mertpm01/Raven-Mod-forge-1.20-client.git
```

### Büyük dosya hatası
```bash
# Git LFS kullan (100MB+ dosyalar için)
git lfs install
git lfs track "*.jar"
```

## Hazır Komutlar (Kopyala-Yapıştır)

```bash
# Hızlı başlangıç
git init
git add .
git commit -m "Initial commit - Raven Mod v1.0"
git branch -M main
git remote add origin https://github.com/mertpm01/Raven-Mod-forge-1.20-client.git
git push -u origin main
```

## Notlar

- ✅ LICENSE dosyası hazır (MIT)
- ✅ .gitignore hazır
- ✅ README.md hazır
- ✅ CONTRIBUTING.md hazır
- ✅ GitHub Actions CI/CD hazır
- ⚠️ FORGE_LICENSE.txt Forge'un lisansı (silme!)

Başarılar! 🚀
