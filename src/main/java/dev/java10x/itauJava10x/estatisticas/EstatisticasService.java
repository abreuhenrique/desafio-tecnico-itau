package dev.java10x.itauJava10x.estatisticas;

import dev.java10x.itauJava10x.transacoes.TransacaoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Slf4j
@Service
public class EstatisticasService {

    @Autowired
    private TransacaoRepository transacaoRepository;

    @Autowired
    private EstatisticaProperties estatisticaProperties;

    public EstatisticaDTO estatistica() {
        //log gerado via lombok
        log.info("Gerando estatisticas em {} segundos", estatisticaProperties.segundos());

        final var horaInicial = OffsetDateTime.now().minusSeconds(estatisticaProperties.segundos());

        return transacaoRepository.estatistica(horaInicial);
    }

}
