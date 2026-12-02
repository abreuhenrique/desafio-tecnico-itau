package dev.java10x.itauJava10x.transacoes;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Slf4j
@Service
public class TransacoesService {

    @Autowired
    private TransacaoRepository transacaoRepository;

    public TransacaoRequest adicionar(TransacaoRequest request) {

        log.info("Validando a transação...");
        validarTransacao(request);
        log.info("Salvando transação no Banco de Dados em memória - Valor: {} Data: {}", request.getValor(), request.getDataHora());
        transacaoRepository.salvarDados(request);
        return request;
    }

    public void deletar() {
        transacaoRepository.deletarDados();
    }

    public void validarTransacao(TransacaoRequest request) {

        if (request.getValor() == null) {
            log.error("Erro de validação: valor não informado");
            throw new IllegalArgumentException("Erro: Valor não informado.");
        }

        if (request.getDataHora() == null) {
            log.error("Erro de validação: Data e hora não informados");
            throw new RuntimeException("Erro: Data e Hora não informados");
        }

        if (request.getValor().compareTo(BigDecimal.ZERO) < 0) {
            log.error("Erro de validação: valor deve ser maior do que 0");
            throw new IllegalArgumentException("Erro: Valor da Transação inválido.");
        }

        if (request.getDataHora().isAfter(OffsetDateTime.now())) {
            log.error("Erro de validação: data e hora inválidos");
            throw new IllegalArgumentException("Erro: Data e Hora inválidos.");
        }
    }

}
