package tr.edu.ogrencitakip.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> gecersizIslem(IllegalArgumentException ex) {
        return yanit(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> dogrulamaHatasi(MethodArgumentNotValidException ex) {
        String mesaj = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .findFirst().orElse("Gecersiz veri.");
        return yanit(HttpStatus.BAD_REQUEST, mesaj);
    }

    @ExceptionHandler(KayitBulunamadiException.class)
    public ResponseEntity<Map<String, String>> kayitBulunamadi(KayitBulunamadiException ex) {
        return yanit(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    private ResponseEntity<Map<String, String>> yanit(HttpStatus durum, String mesaj) {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("hata", mesaj);
        return ResponseEntity.status(durum).body(body);
    }
}
