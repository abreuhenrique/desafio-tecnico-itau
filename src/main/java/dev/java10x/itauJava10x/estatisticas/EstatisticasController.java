package dev.java10x.itauJava10x.estatisticas;

import dev.java10x.itauJava10x.Docs.EstatisticaControllerDoc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EstatisticasController implements EstatisticaControllerDoc {

    @Autowired
    private EstatisticasService estatisticasService;

    @GetMapping
    public ResponseEntity estatistica() {
        return ResponseEntity.status(HttpStatus.OK).body(estatisticasService.estatistica());
    }
}
