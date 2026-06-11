package com.compras;

import java.util.ArrayList;
import java.util.List;

public class ListaCompras {
    private String nome;
    private List<Item> itens;
    private boolean finalizada = false;

    public ListaCompras(String nome) {
        this.nome = nome;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(Item item) {
        this.itens.add(item);
    }

    public String getNome() { return nome; }
    public List<Item> getItens() { return itens; }
    public boolean isFinalizada() { return finalizada; }
    public void setFinalizada(boolean finalizada) { this.finalizada = finalizada; }

    public double getTotalLista() {
        double total = 0;
        for (Item item : itens) {
            total += item.getTotalItem();
        }
        return total;
    }

    public int getQuantidadeTotalItensComprados() {
        int total = 0;
        for (Item item : itens) {
            if (item.isComprado()) {
                total += item.getQuantidadeComprada();
            }
        }
        return total;
    }
}