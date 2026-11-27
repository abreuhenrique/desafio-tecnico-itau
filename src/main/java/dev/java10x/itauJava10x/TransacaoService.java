package dev.java10x.itauJava10x;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Service
public class TransacaoService {



    public void validarTransacao(TransacaoRequest request) {

        if (request.getValor() == null) {
            throw new IllegalArgumentException("Erro: Valor não informado.");
        }

        if (request.getDataHora() == null) {
            throw new IllegalArgumentException("Erro: Data e Hora não informados");
        }

        if (request.getValor().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Erro: Valor da Transação inválido.");
        }

        if (request.getDataHora().isAfter(OffsetDateTime.now())) {
            throw new IllegalArgumentException("Erro: Data e Hora inválidos.");
        }
    }

}
