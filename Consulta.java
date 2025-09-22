package clinica;

public class Consulta extends Servico {
    private boolean emergencial;

    public Consulta(String descricao, double precoBase, boolean emergencial) {
        super(descricao, precoBase);
        this.emergencial = emergencial;
    }

    @Override
    public double calcularPreco() {
        double preco = this.getPrecoBase();
        if (this.emergencial) {
            preco += 50.00; // Taxa extra para emergência
        }
        return preco;
    }
}