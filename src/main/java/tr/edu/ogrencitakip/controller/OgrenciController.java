package tr.edu.ogrencitakip.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tr.edu.ogrencitakip.model.Ogrenci;
import tr.edu.ogrencitakip.service.OgrenciService;

import java.util.List;

@RestController
@RequestMapping("/api/ogrenciler")
@CrossOrigin
public class OgrenciController {
    private final OgrenciService service;

    public OgrenciController(OgrenciService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ogrenci> tumOgrenciler() {
        return service.tumOgrenciler();
    }

    @GetMapping("/{id}")
    public Ogrenci ogrenciBul(@PathVariable Long id) {
        return service.ogrenciBul(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ogrenci ogrenciEkle(@Valid @RequestBody Ogrenci ogrenci) {
        return service.ogrenciEkle(ogrenci);
    }

    @PutMapping("/{id}")
    public Ogrenci ogrenciGuncelle(@PathVariable Long id, @Valid @RequestBody Ogrenci ogrenci) {
        return service.ogrenciGuncelle(id, ogrenci);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void ogrenciSil(@PathVariable Long id) {
        service.ogrenciSil(id);
    }
}
