package dev.java10x.itauJava10x.transacoes;

import dev.java10x.itauJava10x.Docs.TransacaoControllerDoc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transacao")
public class TransacoesController implements TransacaoControllerDoc {

    @Autowired
    private TransacoesService transacaoService;

    @PostMapping
    public ResponseEntity adicionar(@RequestBody TransacaoRequest request) {

        try {
            transacaoService.adicionar(request);
            return ResponseEntity.status(HttpStatus.CREATED).build();

        } catch (IllegalArgumentException exception) {
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

    }

    @DeleteMapping
    public ResponseEntity deletar() {
        transacaoService.deletar();
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
