package tr.edu.ogrencitakip.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "ogrenciler")
public class Ogrenci {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Ad soyad bos birakilamaz.")
    @Size(max = 100, message = "Ad soyad en fazla 100 karakter olabilir.")
    @Column(nullable = false, length = 100)
    private String adSoyad;

    @NotBlank(message = "Ogrenci numarasi bos birakilamaz.")
    @Size(max = 20)
    @Column(nullable = false, unique = true, length = 20)
    private String ogrenciNo;

    @NotBlank(message = "Bolum bos birakilamaz.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String bolum;

    @NotNull(message = "Not alani bos birakilamaz.")
    @DecimalMin(value = "0.0", message = "Not 0'dan kucuk olamaz.")
    @DecimalMax(value = "100.0", message = "Not 100'den buyuk olamaz.")
    private Double notOrtalamasi;

    public Ogrenci() {}

    public Ogrenci(String adSoyad, String ogrenciNo, String bolum, Double notOrtalamasi) {
        this.adSoyad = adSoyad;
        this.ogrenciNo = ogrenciNo;
        this.bolum = bolum;
        this.notOrtalamasi = notOrtalamasi;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAdSoyad() { return adSoyad; }
    public void setAdSoyad(String adSoyad) { this.adSoyad = adSoyad; }
    public String getOgrenciNo() { return ogrenciNo; }
    public void setOgrenciNo(String ogrenciNo) { this.ogrenciNo = ogrenciNo; }
    public String getBolum() { return bolum; }
    public void setBolum(String bolum) { this.bolum = bolum; }
    public Double getNotOrtalamasi() { return notOrtalamasi; }
    public void setNotOrtalamasi(Double notOrtalamasi) { this.notOrtalamasi = notOrtalamasi; }
}
