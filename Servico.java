package clinica;

public abstract class Servico implements Precificavel {
    private String descricao;
    private double precoBase;

    public Servico(String descricao, double precoBase) {
        this.descricao = descricao;
        this.precoBase = precoBase;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public double getPrecoBase() {
        return this.precoBase;
    }

    @Override
    public abstract double calcularPreco();
}