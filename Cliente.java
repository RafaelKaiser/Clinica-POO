package clinica;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nome;
    private String documento;
    // O Cliente "tem" um Endereco
    private Endereco endereco;
    // O Cliente "tem" uma lista de Animais
    private List<Animal> pets;

    public Cliente(String nome, String documento, Endereco endereco) {
        this.nome = nome;
        this.documento = documento;
        this.endereco = endereco;
        this.pets = new ArrayList<>();
    }

    // Adiciona um pet na lista do cliente.
    public void adicionarPet(Animal pet) {
        this.pets.add(pet);
    }

    public List<Animal> getPets() {
        return this.pets;
    }

    public String getNome() {
        return this.nome;
    }

    public Endereco getEndereco() {
        return this.endereco;
    }
}