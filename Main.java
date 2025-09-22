package clinica;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Cadastrando o Cliente e Endereco
        System.out.println("--- Dados do Cliente ---");
        System.out.print("Nome: ");
        String nomeCliente = scanner.nextLine();

        System.out.print("Documento (CPF/RG): ");
        String documentoCliente = scanner.nextLine();

        System.out.print("Rua: ");
        String rua = scanner.nextLine();

        System.out.print("Cidade: ");
        String cidade = scanner.nextLine();

        System.out.print("UF: ");
        String uf = scanner.nextLine();

        System.out.print("CEP: ");
        String cep = scanner.nextLine();

        Endereco enderecoCliente = new Endereco(rua, cidade, uf, cep);
        Cliente cliente = new Cliente(nomeCliente, documentoCliente, enderecoCliente);

        // Cadastrando um único Pet
        System.out.println("\n--- Dados do Pet ---");
        System.out.print("Tipo do pet (Cachorro/Gato): ");
        String tipoPet = scanner.nextLine();

        System.out.print("Nome do pet: ");
        String nomePet = scanner.nextLine();

        System.out.print("Idade do pet: ");
        int idadePet = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Raça do pet: ");
        String racaPet = scanner.nextLine();

        Animal petAtendimento;
        if (tipoPet.equalsIgnoreCase("cachorro")) {
            petAtendimento = new Cachorro(nomePet, idadePet, racaPet);
        } else {
            petAtendimento = new Gato(nomePet, idadePet, racaPet);
        }
        cliente.adicionarPet(petAtendimento);

        // Criando o Atendimento e adicionando serviços
        Atendimento atendimento = new Atendimento(petAtendimento);

        System.out.println("\n--- Adicionando Serviços ---");

        // Adiciona um serviço de Consulta
        System.out.print("Preço base da Consulta: ");
        double precoConsulta = scanner.nextDouble();
        System.out.print("A consulta é emergencial? (true/false): ");
        boolean emergencial = scanner.nextBoolean();
        atendimento.adicionarItem(new ItemAtendimento(new Consulta("Consulta Geral", precoConsulta, emergencial), 1));

        // Adiciona um serviço de Banho
        System.out.print("Preço base do Banho: ");
        double precoBanho = scanner.nextDouble();
        System.out.print("Porte do pet (1=pequeno, 2=medio, 3=grande): ");
        int porte = scanner.nextInt();
        atendimento.adicionarItem(new ItemAtendimento(new Banho("Banho Simples", precoBanho, porte), 1));

        // Adiciona um serviço de Vacina
        System.out.print("Preço base da Vacina: ");
        double precoVacina = scanner.nextDouble();
        scanner.nextLine(); // Consome a quebra de linha
        System.out.print("Tipo da vacina: ");
        String tipoVacina = scanner.nextLine();
        atendimento.adicionarItem(new ItemAtendimento(new Vacina("Vacina Anti-rábica", precoVacina, tipoVacina), 1));

        // Imprimindo o resumo
        System.out.println("\n===== RESUMO DO ATENDIMENTO =====");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Endereco: " + cliente.getEndereco().resumo());
        System.out.println("Pet: " + petAtendimento.getTipo() + " - " + petAtendimento.getNome());
        System.out.println("---------------------------------");

        for (ItemAtendimento item : atendimento.getItens()) {
            double precoFinalItem = item.getServico().calcularPreco();
            System.out.println(item.getServico().getDescricao() + " - R$ " + precoFinalItem);
        }

        System.out.println("---------------------------------");
        System.out.println("TOTAL GERAL: R$ " + atendimento.calcularTotal());
        System.out.println("=================================");

        scanner.close();
    }
}