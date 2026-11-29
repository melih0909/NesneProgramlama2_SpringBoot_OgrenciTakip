package tr.edu.ogrencitakip;

import com.fasterxml.jackson.databind.JsonNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import tr.edu.ogrencitakip.repository.OgrenciRepository;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class OgrenciTakipApplicationTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private OgrenciRepository repository;

    @BeforeEach
    void temizVeriyleBasla() {
        repository.deleteAll();
    }

    @Test
    void uygulamaBaglamiBaslatilabilir() {
        assertThat(restTemplate.getForEntity("/api/ogrenciler", JsonNode.class).getStatusCode())
                .isEqualTo(HttpStatus.OK);
    }

    @Test
    void ogrenciEklenebilirVeListelenebilir() {
        ResponseEntity<JsonNode> ekleme = restTemplate.postForEntity(
                "/api/ogrenciler", ogrenci("Ayşe Yılmaz", "2026001", 85.5), JsonNode.class);
        assertThat(ekleme.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(ekleme.getBody().path("ogrenciNo").asText()).isEqualTo("2026001");

        ResponseEntity<JsonNode> liste = restTemplate.getForEntity("/api/ogrenciler", JsonNode.class);
        assertThat(liste.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(liste.getBody()).hasSize(1);
        assertThat(liste.getBody().get(0).path("adSoyad").asText()).isEqualTo("Ayşe Yılmaz");
    }

    @Test
    void ogrenciBilgileriGuncellenebilir() {
        JsonNode kayit = restTemplate.postForObject(
                "/api/ogrenciler", ogrenci("Ayşe Yılmaz", "2026001", 85.5), JsonNode.class);
        long id = kayit.path("id").asLong();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, Object>> request = new HttpEntity<>(
                ogrenci("Ayşe Yılmaz", "2026001", 92.0), headers);
        ResponseEntity<JsonNode> sonuc = restTemplate.exchange(
                "/api/ogrenciler/" + id, HttpMethod.PUT, request, JsonNode.class);
        assertThat(sonuc.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(sonuc.getBody().path("notOrtalamasi").asDouble()).isEqualTo(92.0);
    }

    @Test
    void ogrenciSilinebilir() {
        JsonNode kayit = restTemplate.postForObject(
                "/api/ogrenciler", ogrenci("Ayşe Yılmaz", "2026001", 85.5), JsonNode.class);
        long id = kayit.path("id").asLong();
        ResponseEntity<Void> silme = restTemplate.exchange(
                "/api/ogrenciler/" + id, HttpMethod.DELETE, HttpEntity.EMPTY, Void.class);
        assertThat(silme.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        assertThat(restTemplate.getForObject("/api/ogrenciler", JsonNode.class)).isEmpty();
    }

    @Test
    void yinelenenOgrenciNumarasiReddedilir() {
        restTemplate.postForEntity("/api/ogrenciler",
                ogrenci("Ayşe Yılmaz", "2026001", 85.5), JsonNode.class);
        ResponseEntity<JsonNode> ikinci = restTemplate.postForEntity(
                "/api/ogrenciler", ogrenci("Mehmet Demir", "2026001", 70.0), JsonNode.class);
        assertThat(ikinci.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(ikinci.getBody().path("hata").asText()).contains("zaten kayitli");
    }

    @Test
    void yuzunUzerindekiNotDegeriReddedilir() {
        ResponseEntity<JsonNode> sonuc = restTemplate.postForEntity(
                "/api/ogrenciler", ogrenci("Ayşe Yılmaz", "2026002", 101.0), JsonNode.class);
        assertThat(sonuc.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(sonuc.getBody().has("hata")).isTrue();
    }

    @Test
    void bulunamayanOgrenciIcinNotFoundDoner() {
        ResponseEntity<JsonNode> sonuc = restTemplate.getForEntity(
                "/api/ogrenciler/999999", JsonNode.class);
        assertThat(sonuc.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(sonuc.getBody().path("hata").asText()).contains("bulunamadi");
    }

    private Map<String, Object> ogrenci(String adSoyad, String ogrenciNo, double notOrtalamasi) {
        return Map.of(
                "adSoyad", adSoyad,
                "ogrenciNo", ogrenciNo,
                "bolum", "Bilgisayar Programcılığı",
                "notOrtalamasi", notOrtalamasi
        );
    }
}
