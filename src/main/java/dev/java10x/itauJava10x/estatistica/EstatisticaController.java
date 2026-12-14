package dev.java10x.itauJava10x.estatistica;

import dev.java10x.itauJava10x.Docs.EstatisticaControllerDoc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("estatistica")
public class EstatisticaController implements EstatisticaControllerDoc {

    @Autowired
    private EstatisticaService estatisticaService;

    @GetMapping
    public ResponseEntity getStatistic() {
        return ResponseEntity.status(HttpStatus.OK).body(estatisticaService.getStatistic());
    }

}
