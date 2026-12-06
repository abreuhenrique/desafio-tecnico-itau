package dev.java10x.itauJava10x.transacao;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Slf4j
@Service
public class TransacaoService {

    @Autowired
    private TransacaoRepository transacaoRepository;

    @Autowired
    private TransacaoMapper transacaoMapper;

    public List<TransacaoRequest> list() {

        List<TransacaoRequest> list = transacaoRepository.list.stream()
                .map(transacaoMapper::toResponse)
                .toList();

        return list;
    }

    public TransacaoRequest add(TransacaoRequest req) {
        validateTransacao(req);
        Transacao t = transacaoMapper.toEntity(req);

        transacaoRepository.save(t);

        return transacaoMapper.toResponse(t);
    }

    public void clear() {
        transacaoRepository.clear();
    }

    private void validateTransacao(TransacaoRequest req) {
        if (req.getValor() == null) {
            log.error("Erro de validação: valor não informado.");
            throw new IllegalArgumentException("Valor não informado.");
        }
        if (req.getDataHora() == null) {
            log.error("Erro de validação: data e hora não informados.");
            throw new IllegalArgumentException("Data e hora não informados.");
        }
        if (req.getValor().doubleValue() < 0) {
            log.error("Erro de validação: valor deve ser maior do que zero.");
            throw  new IllegalArgumentException("valor menor do que zero.");
        }
        if (req.getDataHora().isAfter(OffsetDateTime.now())) {
            log.error("Erro de validação: data e hora não podem ser no futuro.");
            throw new IllegalArgumentException("Data e hora inválidos.");
        }
    }

}
