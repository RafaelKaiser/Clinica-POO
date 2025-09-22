package clinica;

public class Endereco {
    private String rua;
    private String cidade;
    private String uf;
    private String cep;

    public Endereco(String rua, String cidade, String uf, String cep) {
        this.rua = rua;
        this.cidade = cidade;
        this.uf = uf;
        this.cep = cep;
    }

    // Mostra o endereço completo de forma simples.
    public String resumo() {
        return this.rua + ", " + this.cidade + " - " + this.uf + ", CEP: " + this.cep;
    }
}