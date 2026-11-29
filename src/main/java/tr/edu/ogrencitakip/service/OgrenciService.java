package tr.edu.ogrencitakip.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tr.edu.ogrencitakip.model.Ogrenci;
import tr.edu.ogrencitakip.repository.OgrenciRepository;
import tr.edu.ogrencitakip.exception.KayitBulunamadiException;

import java.util.List;

@Service
@Transactional
public class OgrenciService {
    private final OgrenciRepository repository;

    public OgrenciService(OgrenciRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Ogrenci> tumOgrenciler() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Ogrenci ogrenciBul(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new KayitBulunamadiException("Ogrenci bulunamadi. ID: " + id));
    }

    public Ogrenci ogrenciEkle(Ogrenci ogrenci) {
        if (repository.existsByOgrenciNo(ogrenci.getOgrenciNo())) {
            throw new IllegalArgumentException("Bu ogrenci numarasi zaten kayitli.");
        }
        return repository.save(ogrenci);
    }

    public Ogrenci ogrenciGuncelle(Long id, Ogrenci yeniBilgiler) {
        Ogrenci mevcut = ogrenciBul(id);
        if (!mevcut.getOgrenciNo().equals(yeniBilgiler.getOgrenciNo())
                && repository.existsByOgrenciNo(yeniBilgiler.getOgrenciNo())) {
            throw new IllegalArgumentException("Bu ogrenci numarasi baska bir kayitta kullaniliyor.");
        }
        mevcut.setAdSoyad(yeniBilgiler.getAdSoyad());
        mevcut.setOgrenciNo(yeniBilgiler.getOgrenciNo());
        mevcut.setBolum(yeniBilgiler.getBolum());
        mevcut.setNotOrtalamasi(yeniBilgiler.getNotOrtalamasi());
        return repository.save(mevcut);
    }

    public void ogrenciSil(Long id) {
        Ogrenci mevcut = ogrenciBul(id);
        repository.delete(mevcut);
    }
}
