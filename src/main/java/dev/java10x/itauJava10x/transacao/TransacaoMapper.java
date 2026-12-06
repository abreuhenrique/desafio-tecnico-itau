package dev.java10x.itauJava10x.transacao;

import org.springframework.stereotype.Component;

@Component
public class TransacaoMapper {

    public Transacao toEntity(TransacaoRequest request) {

        Transacao t = new Transacao();
        t.setValor(request.getValor());
        t.setDataHora(request.getDataHora());

        return t;

    }

    public TransacaoRequest toResponse(Transacao t) {

        TransacaoRequest request = new TransacaoRequest();
        request.setValor(t.getValor());
        request.setDataHora(t.getDataHora());

        return request;

    }

}
