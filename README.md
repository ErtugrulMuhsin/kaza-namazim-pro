# Kaza Namazım Pro

Kaza Namazım Pro, kaza namazlarını düzenli şekilde takip etmek isteyen kullanıcılar için geliştirilmiş açık kaynaklı bir Android uygulamasıdır. Uygulama sade bir arayüz, yerel veri saklama, hatırlatıcı bildirimler ve açık/koyu tema desteği sunar.

Bu proje reklamsızdır, takip/analitik SDK'sı içermez ve kullanıcı verilerini harici bir sunucuya göndermez.

## Özellikler

- Sabah, Öğle, İkindi, Akşam, Yatsı ve Vitir kaza namazı takibi
- Tek dokunuşla borç ekleme ve kılınan namazları düşme
- İlk kurulumda geçmiş kaza borcunu pratik şekilde hesaplama
- Toplam borç ve vakitlere göre dağılımı gösteren istatistik görünümü
- Tamamen çevrimdışı çalışma
- Cihaz içinde Room veritabanı ile yerel veri saklama
- İsteğe bağlı hatırlatıcı bildirimler
- Açık ve koyu tema desteği
- Reklamsız ve sade kullanıcı deneyimi

## Teknoloji

- Kotlin
- Android SDK
- Jetpack Compose
- Material 3
- Room Database
- WorkManager
- MVVM yaklaşımı

## Proje Yapısı

```text
app/
  src/main/
    java/com/kazanamazim/pro/
      data/       Yerel veritabanı ve tercih yönetimi
      ui/         Compose ekranları, tema ve ViewModel
      worker/     Bildirim zamanlama ve arka plan işleri
      MainActivity.kt
    res/          Uygulama kaynakları
```

## Kurulum

1. Depoyu klonlayın:

```bash
git clone https://github.com/kullanici-adi/kaza-namazim-pro.git
cd kaza-namazim-pro
```

2. Projeyi Android Studio ile açın.

3. Gerekli Android SDK bileşenlerinin kurulu olduğundan emin olun:

- Compile SDK: 34
- Minimum SDK: 26
- JDK: 17

4. Uygulamayı Android Studio üzerinden çalıştırın veya Gradle Wrapper ile debug APK oluşturun:

```bash
./gradlew assembleDebug
```

Windows için:

```bat
gradlew.bat assembleDebug
```

## Gizlilik

Kaza Namazım Pro, kullanıcı verilerini yalnızca cihaz üzerinde saklar. Uygulama herhangi bir reklam ağı, analitik servisi veya uzak sunucu entegrasyonu içermez. Bildirimler cihaz üzerindeki yerel veriye göre oluşturulur.

## Katkıda Bulunma

Katkılar memnuniyetle karşılanır. Hata düzeltmeleri, iyileştirmeler, tasarım düzenlemeleri, dokümantasyon katkıları ve yeni özellik önerileri için issue veya pull request açabilirsiniz.

Ayrıntılı bilgi için [CONTRIBUTING.md](CONTRIBUTING.md) dosyasını inceleyin.

Katkı süreci:

1. Bu depoyu fork edin.
2. Değişikliğiniz için yeni bir branch oluşturun:

```bash
git checkout -b feature/kisa-aciklama
```

3. Değişikliklerinizi yapın.
4. Mümkünse projeyi derleyerek kontrol edin:

```bash
./gradlew assembleDebug
```

5. Pull request açın ve yaptığınız değişikliği kısa, anlaşılır şekilde açıklayın.

## Geliştirme Notları

- Kod stilinde Kotlin resmi stiline uyulması önerilir.
- Kullanıcı verisini etkileyen değişikliklerde Room migration senaryoları dikkate alınmalıdır.
- Bildirim davranışları değiştirilirken Android sürüm farkları ve izin gereksinimleri kontrol edilmelidir.
- Uygulama reklamsız kalacak şekilde tasarlanmıştır; reklam veya takip SDK'ları eklenmemelidir.

## Yol Haritası

- Daha ayrıntılı istatistik ekranları
- Yedekleme ve geri yükleme seçenekleri
- Erişilebilirlik iyileştirmeleri
- Daha kapsamlı test altyapısı
- Çoklu dil desteği

## Lisans

Bu proje [MIT lisansı](LICENSE) ile lisanslanmıştır.

## Sorumluluk Reddi

Bu uygulama kişisel takip ve hatırlatma amacıyla geliştirilmiştir. Dini konularda kesin hüküm veya fetva kaynağı değildir; kullanıcıların ihtiyaç halinde yetkin kişi ve kurumlardan bilgi alması önerilir.
