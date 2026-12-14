package dev.java10x.itauJava10x.Docs;

import dev.java10x.itauJava10x.transacao.TransacaoRequest;
import dev.java10x.itauJava10x.transacao.TransacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Tag(
        name = "Transações",
        description = "Endpoints de criação e deleção de transações"
)
public interface TransacaoControllerDoc {

    @Operation(summary = "Lista as transações")
    @ApiResponse(responseCode = "200", description = "Todas as transações da lista foram retornadas")
    @GetMapping
    ResponseEntity<List<TransacaoRequest>> list();

    @Operation(summary = "Cria transação", description = "Recebe uma transação valida e salva em uma lista")
    @ApiResponse(responseCode = "201", description = "Transação criada com sucesso.")
    @ApiResponse(responseCode = "422", description = "Erro de validação capturado.")
    @ApiResponse(responseCode = "400", description = "Erro inesperado no servidor.")
    @PostMapping
    ResponseEntity add(@RequestBody TransacaoRequest req);

    @Operation(summary = "Deleta transações", description = "Deleta todas as transações da lista")
    @ApiResponse(responseCode = "200", description = "Todas as transaçõs foram deletadas")
    @DeleteMapping
    void clear();

}
