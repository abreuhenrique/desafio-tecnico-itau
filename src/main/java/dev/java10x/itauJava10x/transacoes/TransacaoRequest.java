package dev.java10x.itauJava10x.transacoes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class TransacaoRequest {

    private BigDecimal valor;
    private OffsetDateTime dataHora;

}
