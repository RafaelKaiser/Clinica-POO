package clinica;

public class Banho extends Servico {
    private int porte; // 1 = pequeno, 2 = médio, 3 = grande

    public Banho(String descricao, double precoBase, int porte) {
        super(descricao, precoBase);
        this.porte = porte;
    }

    @Override
    public double calcularPreco() {
        double preco = this.getPrecoBase();
        if (this.porte == 2) {
            preco += 10.00;
        } else if (this.porte == 3) {
            preco += 20.00;
        }
        return preco;
    }
}