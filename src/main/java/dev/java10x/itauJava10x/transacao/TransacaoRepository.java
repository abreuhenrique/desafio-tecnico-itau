package dev.java10x.itauJava10x.transacao;

import dev.java10x.itauJava10x.estatistica.Estatistica;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;

@Repository
public class TransacaoRepository{

    List<Transacao> list = new ArrayList<>();

    public void save(Transacao req) {
        list.add(req);
    }

    public void clear() {
        list.clear();
    }

    public Estatistica estatistica(OffsetDateTime horaAtual) {

        if (list.isEmpty()) {
            return new Estatistica(0, 0.0, 0.0, 0.0, 0.0);
        }

        DoubleSummaryStatistics estatistica = list.stream()
                .filter(t -> t.getDataHora().isAfter(horaAtual))
                .mapToDouble(t -> t.getValor().doubleValue())
                .summaryStatistics();

        return new Estatistica(
                estatistica.getCount(),
                estatistica.getSum(),
                estatistica.getAverage(),
                estatistica.getMin(),
                estatistica.getMax()
        );
    }


}
