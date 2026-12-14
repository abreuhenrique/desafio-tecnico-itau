package dev.java10x.itauJava10x.Docs;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

public interface EstatisticaControllerDoc {

    @Operation(summary = "Cria estatisticas de transações", description = "Gera contagem, soma, média, valor mínimo e valor máximo de todas as transações realizadas nos últimos 60 segundos")
    @ApiResponse(responseCode = "200", description = "Estatistica criada com sucesso")
    @GetMapping
    ResponseEntity getStatistic();
}
