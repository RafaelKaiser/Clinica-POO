package clinica;

public class Vacina extends Servico {
    private String tipo;
    private final double TAXA_APLICACAO = 15.00;

    public Vacina(String descricao, double precoBase, String tipo) {
        super(descricao, precoBase);
        this.tipo = tipo;
    }

    @Override
    public double calcularPreco() {
        return this.getPrecoBase() + this.TAXA_APLICACAO;
    }
}