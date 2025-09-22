package clinica;

public class ItemAtendimento {
    // Um ItemAtendimento "tem" um Servico
    private Servico servico;
    private int quantidade;

    public ItemAtendimento(Servico servico, int quantidade) {
        this.servico = servico;
        this.quantidade = quantidade;
    }

    // Calcula o preço deste item (preço do serviço * quantidade).
    public double getSubtotal() {
        return this.servico.calcularPreco() * this.quantidade;
    }

    public Servico getServico() {
        return this.servico;
    }

    public int getQuantidade() {
        return this.quantidade;
    }
}