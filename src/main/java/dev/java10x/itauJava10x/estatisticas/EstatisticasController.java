package dev.java10x.itauJava10x.estatisticas;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/estatistica")
public class EstatisticasController {

    @Autowired
    private EstatisticasService estatisticasService;

    //criar rota de estatistica e uma logica para trabalhar com os dados
    @GetMapping
    public ResponseEntity estatistica() {
        return ResponseEntity.status(HttpStatus.OK).body(estatisticasService.estatistica());
    }
}
