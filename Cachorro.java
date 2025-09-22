package clinica;

public class Cachorro extends Animal {
    public Cachorro(String nome, int idade, String raca) {
        super(nome, idade, raca);
    }

    @Override
    public String getTipo() {
        return "Cachorro";
    }
}