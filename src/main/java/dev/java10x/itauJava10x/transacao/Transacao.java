package dev.java10x.itauJava10x.transacao;

import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Transacao {

    private BigDecimal valor;
    private OffsetDateTime dataHora;

}
