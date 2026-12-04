package dev.java10x.itauJava10x.Docs;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(
        name = "Estatisticas",
        description = "Endpoint para a criação de estatisicas das ultimas transações realizadas no tempo determinado"
)
public interface EstatisticaControllerDoc {

    @Operation(summary = "Gera estatisticas", description = "Retorna contagem, soma, media, valor máximo e mínimo das últimas transações")
    @ApiResponse(responseCode = "201", description = "Estatisticas geradas com sucesso")
    ResponseEntity estatistica();

}
