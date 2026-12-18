package br.com.cafeteria.excecoes;

public class EstoqueInsuficienteException extends Exception {

    public EstoqueInsuficienteException(String produto, int disponivel, int solicitado) {
        super(String.format("Estoque insuficiente de '%s': disponível %d, solicitado %d.",
                produto, disponivel, solicitado));
    }
}
