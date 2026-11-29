# Öğrenci Kayıt ve Not Takip Sistemi

**Ders:** Nesne Programlama II  
**Öğrenci:** Melih BABUR  
**Öğrenci No:** 20222425005  
**IDE:** IntelliJ IDEA Community  
**Teknolojiler:** Java 21, Spring Boot 3.5.16, Maven, Spring Web, Spring Data JPA, Validation, H2, HTML/CSS/JavaScript

**GitHub deposu:** https://github.com/melih0909/NesneProgramlama2_SpringBoot_OgrenciTakip

## Projenin amacı
Uygulama, öğrenci bilgilerini H2 veritabanında saklamak ve öğrenci kayıtları üzerinde CRUD (ekleme, listeleme, güncelleme, silme) işlemleri gerçekleştirmek için geliştirilmiştir. Arayüzden ad soyad, öğrenci numarası, bölüm ve 0-100 aralığında not bilgisi yönetilir.

## Özellikler
- Öğrenci ekleme, listeleme, güncelleme ve silme
- Öğrenci numarası benzersizlik kontrolü
- Boş alan ve 0-100 not aralığı doğrulaması
- H2 dosya tabanlı veritabanı ile kalıcı kayıt
- Öğrenci sayısı ve genel not ortalaması özeti
- REST API ve duyarlı web arayüzü
- Merkezi hata yanıtları
- GitHub Actions ile Java 21 derleme ve otomatik test iş akışı

## Gereksinimler
- JDK 21
- IntelliJ IDEA Community veya başka bir Java IDE
- Maven 3.9+ (IntelliJ Maven desteği de kullanılabilir)
- Maven bağımlılıklarının ilk kez indirilmesi için internet bağlantısı

## IntelliJ IDEA ile çalıştırma
1. GitHub deposunu ZIP olarak indirin veya `git clone` ile klonlayın.
2. ZIP dosyasını çıkartın.
3. IntelliJ IDEA'da **File > Open** seçeneğiyle `pom.xml` dosyasının bulunduğu klasörü açın.
4. Maven projesi olarak içe aktarılmasını onaylayın ve bağımlılıkların indirilmesini bekleyin.
5. **File > Project Structure > Project** bölümünde Project SDK olarak JDK 21 seçin.
6. `src/main/java/tr/edu/ogrencitakip/OgrenciTakipApplication.java` dosyasını açın.
7. `main` metodunun yanındaki yeşil Run simgesine basın.
8. Konsolda Spring Boot uygulamasının 8080 portunda başladığını doğrulayın.
9. Tarayıcıda http://localhost:8080 adresini açın.

## Maven komutları
```bash
mvn clean test
mvn clean verify
mvn spring-boot:run
```

## REST API
| Metot | Adres | Açıklama |
|---|---|---|
| GET | `/api/ogrenciler` | Tüm öğrencileri listeler |
| GET | `/api/ogrenciler/{id}` | ID ile öğrenci getirir |
| POST | `/api/ogrenciler` | Yeni öğrenci ekler |
| PUT | `/api/ogrenciler/{id}` | Öğrenciyi günceller |
| DELETE | `/api/ogrenciler/{id}` | Öğrenciyi siler |

POST/PUT örneği:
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
- `src/test`: Uygulama açılışı, CRUD, mükerrer numara ve doğrulama testleri

## Otomatik testler
GitHub Actions, `main` dalına yapılan push ve pull request işlemlerinde Java 21 ortamında `mvn clean verify` komutunu çalıştırır. Başarılı derlemede çalıştırılabilir JAR dosyası ve test raporları artifact olarak saklanır.

## H2 veritabanını sıfırlama
Uygulamayı durdurduktan sonra proje dizinindeki `data` klasörü silinirse H2 dosya veritabanı bir sonraki başlatmada yeniden oluşturulur. Bu işlem mevcut öğrenci kayıtlarını siler.

## Lisans ve kullanım
Bu proje Nesne Programlama II dersi kapsamında eğitim amacıyla hazırlanmıştır.
