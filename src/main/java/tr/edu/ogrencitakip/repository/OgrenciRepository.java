package tr.edu.ogrencitakip.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tr.edu.ogrencitakip.model.Ogrenci;

public interface OgrenciRepository extends JpaRepository<Ogrenci, Long> {
    boolean existsByOgrenciNo(String ogrenciNo);
}
