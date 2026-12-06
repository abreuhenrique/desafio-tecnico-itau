package dev.java10x.itauJava10x.estatistica;

import dev.java10x.itauJava10x.transacao.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
public class EstatisticaService {

    @Autowired
    private TransacaoRepository transacaoRepository;

    @Autowired EstatisticaProperties estatisticaProperties;

    public Estatistica getStatistic() {

        final var horaInicial = OffsetDateTime.now().minusSeconds(estatisticaProperties.segundos());

        return transacaoRepository.estatistica(horaInicial);

    }
}
