package clinica;

import java.util.ArrayList;
import java.util.List;

public class Atendimento {
    private Animal pet;
    // O Atendimento "tem" uma lista de ItemAtendimento
    private List<ItemAtendimento> itens;

    public Atendimento(Animal pet) {
        this.pet = pet;
        this.itens = new ArrayList<>();
    }

    // Adiciona um item (serviço + quantidade) ao atendimento.
    public void adicionarItem(ItemAtendimento item) {
        this.itens.add(item);
    }

    // Calcula o valor total do atendimento somando todos os itens.
    public double calcularTotal() {
        double total = 0;
        for (ItemAtendimento item : this.itens) {
            total = total + item.getSubtotal();
        }
        return total;
    }

    public Animal getPet() {
        return this.pet;
    }

    public List<ItemAtendimento> getItens() {
        return this.itens;
    }
}