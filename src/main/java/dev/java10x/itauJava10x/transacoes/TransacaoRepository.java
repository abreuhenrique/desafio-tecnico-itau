package dev.java10x.itauJava10x.transacoes;

import dev.java10x.itauJava10x.estatisticas.EstatisticaDTO;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TransacaoRepository {

    List<TransacaoRequest> listaDeTransacoes = new ArrayList<>();

    //salvar os dados em uma lista
    public void salvarDados(TransacaoRequest transacaoRequest) {
        listaDeTransacoes.add(transacaoRequest);
    }

    public List<TransacaoRequest> listarTransacoes() {
        return listaDeTransacoes;
    }

    //APAGAR ESSA LISTA DEPOIS DE 60s
    public void limparDados() {

    }

    //APAGAR TODAS AS TRANSAÇÕES DA LISTA
    public void deletarDados() {
        listaDeTransacoes.clear();
    }

    public EstatisticaDTO estatistica(OffsetDateTime horaInicial) {
        if (listaDeTransacoes.isEmpty()) {
            return new EstatisticaDTO(0, 0.0, 0.0, 0.0, 0.0);
        }

        final var summary = listaDeTransacoes.stream()
                .filter(t -> t.getDataHora().isAfter(horaInicial) || t.getDataHora().equals(horaInicial))
                .mapToDouble(t -> t.getValor().doubleValue())
                .summaryStatistics();

        return new EstatisticaDTO(
                summary.getCount(),
                summary.getAverage(),
                summary.getMax(),
                summary.getMin(),
                summary.getSum()
        );
    }

}
