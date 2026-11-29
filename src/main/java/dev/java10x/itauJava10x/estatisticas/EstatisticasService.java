package dev.java10x.itauJava10x.estatisticas;

import dev.java10x.itauJava10x.transacoes.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
public class EstatisticasService {

    @Autowired
    private TransacaoRepository transacaoRepository;

    public EstatisticaDTO estatistica() {
        System.out.println("Gerando Estátistica...");

        final var horaInicial = OffsetDateTime.now().minusSeconds(60);

        return transacaoRepository.estatistica(horaInicial);
    }

}
