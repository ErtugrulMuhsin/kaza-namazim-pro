# Katkıda Bulunma Rehberi

Kaza Namazım Pro'ya katkıda bulunmak istediğiniz için teşekkürler. Bu proje, sade, güvenli, reklamsız ve kullanıcı verisine saygılı bir Android deneyimi sunmayı amaçlar.

## Katkı Türleri

- Hata düzeltmeleri
- Kullanıcı deneyimi iyileştirmeleri
- Erişilebilirlik düzenlemeleri
- Dokümantasyon katkıları
- Test ve kalite iyileştirmeleri
- Yeni özellik önerileri

## Başlamadan Önce

1. Açık issue'ları kontrol edin.
2. Büyük bir değişiklik planlıyorsanız önce issue açarak fikri tartışın.
3. Değişikliğin uygulamanın reklamsız ve gizlilik odaklı yapısını koruduğundan emin olun.

## Yerel Geliştirme

Projeyi klonlayın:

```bash
git clone https://github.com/kullanici-adi/kaza-namazim-pro.git
cd kaza-namazim-pro
```

Android Studio ile açın veya Gradle üzerinden derleyin:

```bash
./gradlew assembleDebug
```

Windows için:

```bat
gradlew.bat assembleDebug
```

## Pull Request Süreci

1. Yeni bir branch oluşturun:

```bash
git checkout -b feature/kisa-aciklama
```

2. Değişikliklerinizi küçük ve anlaşılır tutun.
3. Uygulamayı derleyerek temel kontrol yapın.
4. Pull request açıklamasında neyi, neden değiştirdiğinizi yazın.
5. UI değişiklikleri için mümkünse ekran görüntüsü ekleyin.

## Kod Standartları

- Kotlin resmi stilini takip edin.
- Compose bileşenlerini sade ve okunabilir tutun.
- Kullanıcı verisini etkileyen değişikliklerde Room migration ihtiyacını kontrol edin.
- Bildirim davranışlarında Android sürüm ve izin farklarını dikkate alın.
- Reklam, takip, analitik veya kullanıcı verisini üçüncü taraflara aktaran SDK'lar eklemeyin.

## Hata Bildirme

Hata bildirirken şunları eklemek faydalıdır:

- Beklenen davranış
- Gerçekleşen davranış
- Sorunu tekrar üretme adımları
- Android sürümü ve cihaz/emülatör bilgisi
- Varsa ekran görüntüsü veya log çıktısı

## Lisans

Katkı göndererek katkınızın bu projenin MIT lisansı altında yayınlanmasını kabul etmiş olursunuz.
