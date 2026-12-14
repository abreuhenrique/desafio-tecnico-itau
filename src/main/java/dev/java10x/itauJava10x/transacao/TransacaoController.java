package dev.java10x.itauJava10x.transacao;

import dev.java10x.itauJava10x.Docs.TransacaoControllerDoc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("transacao")
public class TransacaoController implements TransacaoControllerDoc {

    @Autowired
    private TransacaoService transacaoService;

    @GetMapping
    public ResponseEntity<List<TransacaoRequest>> list() {
        return ResponseEntity.status(HttpStatus.OK).body(transacaoService.list());
    }

    @PostMapping
    public ResponseEntity add(@RequestBody TransacaoRequest req) {
        transacaoService.add(req);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping
    public void clear() {
        transacaoService.clear();
    }

}
