package dev.java10x.itauJava10x.transacoes;

import org.springframework.stereotype.Repository;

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

}
