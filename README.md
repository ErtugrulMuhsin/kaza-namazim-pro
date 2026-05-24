# Kaza Namazım Pro

Kaza Namazım Pro, kaza namazlarını daha düzenli takip etmek isteyenler için hazırlanmış sade bir Android uygulamasıdır.

Uygulamayı bir lise öğrencisi olarak, hem kendimi geliştirmek hem de ihtiyaç duyan kişilere faydalı olabilecek açık kaynaklı bir proje ortaya koymak amacıyla geliştirdim. Proje herkese açıktır; isteyen kullanabilir, inceleyebilir ve katkıda bulunabilir.

## Uygulama Ne İşe Yarar?

Kaza Namazım Pro ile hangi vakitten ne kadar kaza namazınız olduğunu kaydedebilir, kıldıkça sayıları azaltabilir ve toplam durumunuzu kolayca takip edebilirsiniz.

Uygulama özellikle şu amaçla hazırlanmıştır:

- Kaza namazı takibini defter yerine telefondan yapmak
- Sabah, Öğle, İkindi, Akşam, Yatsı ve Vitir için ayrı ayrı takip tutmak
- Borcu kıldıkça pratik şekilde düşmek
- Ara sıra hatırlatma almak
- Basit, reklamsız ve karışık olmayan bir arayüz kullanmak

## Öne Çıkan Özellikler

- Reklam yok
- İnternet gerekmez
- Veriler sadece telefonda tutulur
- Kaza namazı ekleme ve azaltma
- İlk kurulumda yaklaşık kaza borcu hesaplama
- Toplam borcu ve dağılımı görme
- Hatırlatıcı bildirim seçme
- Açık ve koyu tema desteği
- Sade ve anlaşılır kullanım

## Gizlilik

Bu uygulama kullanıcı verilerini herhangi bir sunucuya göndermez.

Kayıtlarınız yalnızca kendi telefonunuzda saklanır. Uygulamada reklam ağı, analiz sistemi veya kullanıcı takibi yapan bir servis bulunmaz.

## APK Nasıl İndirilir?

Uygulamayı kullanmak için GitHub sayfasındaki **Releases** bölümünden APK dosyasını indirebilirsiniz.

Genel adımlar:

1. Bu projenin GitHub sayfasını açın.
2. Sağ taraftaki veya üstteki **Releases** bölümüne girin.
3. En son sürümü seçin.
4. APK dosyasını indirin.
5. Android cihazınıza kurun.

Not: APK dosyasını dışarıdan kurarken Android, güvenlik nedeniyle izin isteyebilir. Yalnızca güvendiğiniz kaynaklardan APK kurmanız önerilir.

## Neden Açık Kaynak?

Bu projenin açık kaynak olmasının birkaç nedeni var:

- Uygulamanın içinde ne olduğunu herkes görebilsin.
- Reklam veya takip sistemi olmadığını isteyen herkes kontrol edebilsin.
- Hatalar daha kolay fark edilip düzeltilebilsin.
- Yeni özellikler için isteyen herkes katkı sunabilsin.
- Benim gibi yazılım öğrenen kişiler için örnek bir Android projesi olsun.

## Yol Haritası

İleride eklenebilecek bazı fikirler:

- Daha gelişmiş istatistik ekranları
- Yedekleme ve geri yükleme seçeneği
- Daha iyi erişilebilirlik desteği
- Çoklu dil desteği
- Daha kararlı release APK yayınları
- Kullanıcı deneyimi iyileştirmeleri

## Sorumluluk Reddi

Bu uygulama kişisel takip ve hatırlatma amacıyla geliştirilmiştir. Dini konularda kesin hüküm veya fetva kaynağı değildir. Gerekli durumlarda yetkin kişi veya kurumlardan bilgi almanız önerilir.

## Lisans

Bu proje [MIT lisansı](LICENSE) ile açık kaynak olarak yayınlanmıştır.

---

## Geliştiriciler İçin

Bu bölüm uygulamanın koduna katkıda bulunmak isteyen geliştiriciler içindir.

### Kullanılan Teknolojiler

- Kotlin
- Android SDK
- Jetpack Compose
- Material 3
- Room Database
- WorkManager
- MVVM yaklaşımı

### Projeyi Çalıştırma

Projeyi bilgisayarınıza alın:

```bash
git clone https://github.com/ErtugrulMuhsin/kaza-namazim-pro.git
cd kaza-namazim-pro
```

Android Studio ile açıp çalıştırabilirsiniz.

Komut satırından debug APK oluşturmak için:

```bash
./gradlew assembleDebug
```

Windows için:

```bat
gradlew.bat assembleDebug
```

Gereksinimler:

- JDK 17
- Android Studio
- Minimum SDK: 26
- Compile SDK: 34

### Proje Yapısı

```text
app/
  src/main/
    java/com/kazanamazim/pro/
      data/       Veritabanı ve ayarlar
      ui/         Ekranlar, tema ve ViewModel
      worker/     Bildirim işlemleri
      MainActivity.kt
    res/          Uygulama kaynakları
```

### Katkıda Bulunma

Katkıda bulunmak isterseniz issue açabilir veya pull request gönderebilirsiniz.

Basit katkı adımları:

1. Depoyu fork edin.
2. Yeni bir branch oluşturun.
3. Değişikliklerinizi yapın.
4. Projeyi mümkünse derleyip kontrol edin.
5. Pull request açın.

Örnek:

```bash
git checkout -b feature/yeni-ozellik
./gradlew assembleDebug
```

Daha ayrıntılı bilgi için [CONTRIBUTING.md](CONTRIBUTING.md) dosyasına bakabilirsiniz.

### Katkılarda Dikkat Edilmesi Gerekenler

- Uygulama reklamsız kalmalıdır.
- Kullanıcı takibi yapan SDK'lar eklenmemelidir.
- Kullanıcı verileri mümkün olduğunca cihaz içinde kalmalıdır.
- Kod okunabilir ve sade tutulmalıdır.
- Veritabanı değişikliklerinde migration ihtiyacı kontrol edilmelidir.
- UI değişikliklerinde mümkünse ekran görüntüsü eklenmelidir.
