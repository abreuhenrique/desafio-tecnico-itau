package dev.java10x.itauJava10x.transacoes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Service
public class TransacoesService {

    @Autowired
    private TransacaoRepository transacaoRepository;

    public TransacaoRequest adicionar(TransacaoRequest request) {
        validarTransacao(request);
        transacaoRepository.salvarDados(request);
        return request;
    }

    public void deletar() {
        transacaoRepository.deletarDados();
    }

    public void validarTransacao(TransacaoRequest request) {

        if (request.getValor() == null) {
            throw new RuntimeException("Erro: Valor não informado.");
        }

        if (request.getDataHora() == null) {
            throw new RuntimeException("Erro: Data e Hora não informados");
        }

        if (request.getValor().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Erro: Valor da Transação inválido.");
        }

        if (request.getDataHora().isAfter(OffsetDateTime.now())) {
            throw new IllegalArgumentException("Erro: Data e Hora inválidos.");
        }
    }

}
