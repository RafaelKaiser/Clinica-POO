package clinica;

public abstract class Animal {
    private String nome;
    private int idade;
    private String raca;

    public Animal(String nome, int idade, String raca) {
        this.nome = nome;
        this.idade = idade;
        this.raca = raca;
    }

    public String getNome() {
        return this.nome;
    }

    // Aqui utilizamos um método abstrato porque o tipo de animal é específico (Cachorro, Gato)
    public abstract String getTipo();
}