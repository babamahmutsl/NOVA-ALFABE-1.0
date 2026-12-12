# NOVA ALFABE 1.0 — İlk geliştirme paketi

- Minecraft Java Edition: 1.21.11
- Mod yükleyici: Fabric
- Java: 21
- Harf seçimi: rastgele
- Alfabe: Türkçenin 29 harfi
- Tur süresi: 10 saniye

## Derleme

Java 21 ve Gradle kurulu bir bilgisayarda proje klasöründe:

```bash
gradle build
```

Üretilen mod JAR dosyası `build/libs/` klasöründe bulunur.
Minecraft 1.21.11 için Fabric Loader ve Fabric API gereklidir.

## Önemli test notu

Bu paket ilk prototip kaynak kodudur; derlenmiş veya oyun içinde test edilmiş JAR değildir.
İlk prototip istemci tarafında yakındaki blokları geçici olarak değiştirir. Çok oyunculu
sunucular için güvenilir ve eşzamanlı bir sürüm değildir. Tek oyunculu dünyada test
edilmeli; dünyayı yedeklemeden denemeyin. Blokların geri yüklenmesi ve oyun kaydı
davranışı test edilerek sonraki sürümde sağlamlaştırılmalıdır.

## Proje

NOVA ALFABE — Türkçe 29 harfli Minecraft mod fikri.
