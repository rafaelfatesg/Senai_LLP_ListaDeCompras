package com.compras;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static List<ListaCompras> listas = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        // Forçar Scanner a aceitar ponto como separador decimal
        scanner.useLocale(Locale.US);
        int opcao;

        do {
            exibirMenu();
            System.out.print(">> Opção: ");
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            switch (opcao) {
                case 1 -> novaLista();
                case 2 -> fazerCompras();
                case 3 -> gerarRelatorio();
                case 0 -> System.out.println("Saindo do programa...");
                default -> System.out.println("Opção inválida! Tente novamente.\n");
            }
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println(".-------------------.");
        System.out.println("| Gestão de compras |");
        System.out.println("'-------------------'");
        System.out.println("Selecione a opção:");
        System.out.println("1. Nova lista");
        System.out.println("2. Fazer compras");
        System.out.println("3. Relatório");
        System.out.println("0. Sair");
        System.out.println();
    }

    private static void novaLista() {
        String dataAtual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String nomePadrao = "lista_" + dataAtual;

        System.out.print(">> Nova lista, informe o nome [" + nomePadrao + "]: ");
        String nomeInput = scanner.nextLine().trim();
        String nomeLista = nomeInput.isEmpty() ? nomePadrao : nomeInput;

        ListaCompras novaLista = new ListaCompras(nomeLista);

        while (true) {
            System.out.println(">> ---Informe o item---------");
            System.out.print(">> Descrição (ou aperte Enter para salvar): ");
            String descricao = scanner.nextLine().trim();

            if (descricao.isEmpty()) {
                System.out.println(">> ---Lista salva!---------");
                break;
            }

            System.out.print(">> Unidade (UN, KG, LT, CX): ");
            String unidade = scanner.nextLine().trim().toUpperCase();

            System.out.print(">> Quantidade: ");
            int quantidade = 0;
            try {
                quantidade = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Quantidade inválida! Definido como 1.");
                quantidade = 1;
            }

            novaLista.adicionarItem(new Item(descricao, unidade, quantidade));
        }

        listas.add(novaLista);
        System.out.println();
    }

    private static void fazerCompras() {
        ListaCompras listaSelecionada = selecionarLista();
        if (listaSelecionada == null) return;

        System.out.println(">> ---Fazer compras [" + listaSelecionada.getNome() + "]---");
        List<Item> itens = listaSelecionada.getItens();
        int totalItens = itens.size();

        for (int i = 0; i < totalItens; i++) {
            Item item = itens.get(i);
            System.out.printf(">> (%d/%d) Produto %s %d %s\n", (i + 1), totalItens, item.getDescricao(), item.getQuantidadePlanejada(), item.getUnidade());
            
            System.out.print(">> Quantidade [" + item.getQuantidadePlanejada() + " " + item.getUnidade() + "]: ");
            String qtdInput = scanner.nextLine().trim();
            int quantidadeFinal = qtdInput.isEmpty() ? item.getQuantidadePlanejada() : Integer.parseInt(qtdInput);

            System.out.print(">> Preço: ");
            double preco = Double.parseDouble(scanner.nextLine());

            if (preco == 0) {
                System.out.println(">> Item em falta! Pulando para o próximo...");
                continue;
            }

            item.setQuantidadeComprada(quantidadeFinal);
            item.setPrecoUnitario(preco);
            item.setComprado(true);
            
            System.out.printf(">> Total do item: R$: %.2f\n", item.getTotalItem());
        }

        listaSelecionada.setFinalizada(true);
        System.out.println(">> ---Total------------------");
        System.out.printf(">> R$: %.2f\n\n", listaSelecionada.getTotalLista());
    }

    private static void gerarRelatorio() {
        ListaCompras listaSelecionada = selecionarLista();
        if (listaSelecionada == null) return;

        System.out.println(">> ---Relatório [" + listaSelecionada.getNome() + "]---");
        System.out.println(">> Item, Descrição, Qtd, UN, Preço");
        
        List<Item> itens = listaSelecionada.getItens();
        int contador = 1;
        
        for (Item item : itens) {
            if (item.isComprado()) {
                System.out.printf(">> %d, %s, %d, %s, %.2f\n", 
                        contador++, 
                        item.getDescricao(), 
                        item.getQuantidadeComprada(), 
                        item.getUnidade(), 
                        item.getPrecoUnitario());
            }
        }
        System.out.printf(">> 0, TOTAL, %d, UN, %.2f\n\n", 
                listaSelecionada.getQuantidadeTotalItensComprados(), 
                listaSelecionada.getTotalLista());
    }

    private static ListaCompras selecionarLista() {
        if (listas.isEmpty()) {
            System.out.println("Nenhuma lista cadastrada no sistema.\n");
            return null;
        }

        System.out.println("Listas disponíveis:");
        for (int i = 0; i < listas.size(); i++) {
            System.out.println((i + 1) + ". " + listas.get(i).getNome());
        }
        System.out.print("Selecione o número da lista: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;

        if (index >= 0 && index < listas.size()) {
            return listas.get(index);
        } else {
            System.out.println("Seleção inválida!\n");
            return null;
        }
    }
}