# Öğrenci Kayıt ve Not Takip Sistemi

**Herkese açık GitHub deposu:** https://github.com/melih0909/NesneProgramlama2_SpringBoot_OgrenciTakip

**Ders:** Nesne Programlama II  
**Öğrenci:** Melih BABUR  
**Öğrenci No:** 20222425005  
**IDE:** IntelliJ IDEA Community  
**Teknolojiler:** Java 21, Spring Boot 3.5.16, Maven, Spring Web, Spring Data JPA, Validation, H2, HTML/CSS/JavaScript

## Projenin amacı
Bu uygulama öğrenci bilgilerini H2 veritabanına kaydetmek, kayıtları listelemek, güncellemek ve silmek için geliştirilmiştir. Arayüz üzerinden ad soyad, öğrenci numarası, bölüm ve 0-100 aralığında not bilgisi yönetilebilir.

## Gereksinimler
- JDK 21
- IntelliJ IDEA Community
- İnternet bağlantısı (Maven bağımlılıklarının ilk kez indirilmesi için)

## IntelliJ IDEA ile çalıştırma
1. Bu depoyu bilgisayarınıza indirin veya **Code > Download ZIP** seçeneğini kullanın.
2. ZIP dosyasını çıkartın.
3. IntelliJ IDEA'da **File > Open** seçeneğiyle içinde `pom.xml` bulunan proje klasörünü açın.
4. Maven projesi olarak içe aktarılmasını onaylayın ve bağımlılıkların indirilmesini bekleyin.
5. **File > Project Structure > Project** bölümünde Project SDK olarak JDK 21 seçin.
6. `src/main/java/tr/edu/ogrencitakip/OgrenciTakipApplication.java` dosyasını açın.
7. `main` metodunun yanındaki yeşil Run simgesine basın.
8. Konsolda Spring Boot uygulamasının başladığını doğrulayın.
9. Tarayıcıda http://localhost:8080 adresini açın.

## Özellikler
- Öğrenci ekleme, listeleme, güncelleme ve silme (CRUD)
- Not alanı için 0-100 aralığında doğrulama
- Boş alan ve yinelenen öğrenci numarası kontrolü
- H2 veritabanında dosya tabanlı kayıt
- Öğrenci sayısı ve genel not ortalaması özeti
- REST API üzerinden veri işlemleri

## REST uç noktaları
| Metot | Adres | Açıklama |
|---|---|---|
| GET | `/api/ogrenciler` | Tüm öğrencileri listeler |
| GET | `/api/ogrenciler/{id}` | ID ile öğrenci getirir |
| POST | `/api/ogrenciler` | Yeni öğrenci ekler |
| PUT | `/api/ogrenciler/{id}` | Öğrenciyi günceller |
| DELETE | `/api/ogrenciler/{id}` | Öğrenciyi siler |

POST örneği:
```json
{
  "adSoyad": "Ayşe Yılmaz",
  "ogrenciNo": "2026001",
  "bolum": "Bilgisayar Programcılığı",
  "notOrtalamasi": 85.5
}
```

## H2 veritabanı
- JDBC URL: `jdbc:h2:file:./data/ogrencitakipdb`
- Kullanıcı adı: `sa`
- Şifre: boş
- H2 konsolu: http://localhost:8080/h2-console

## Katmanlı proje yapısı
- `model`: Ogrenci varlığı ve alan doğrulamaları
- `repository`: Spring Data JPA veri erişimi
- `service`: İş kuralları ve CRUD işlemleri
- `controller`: REST istekleri
- `exception`: Merkezi hata yanıtları
- `resources/static`: HTML/CSS/JavaScript arayüzü

## Lisans ve kullanım
Bu proje Nesne Programlama II dersi kapsamında eğitim amacıyla hazırlanmıştır.
