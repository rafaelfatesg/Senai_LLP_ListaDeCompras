package com.compras;

public class Item {
    private String descricao;
    private String unidade;
    private int quantidadePlanejada;
    
    private double precoUnitario = 0.0;
    private int quantidadeComprada = 0;
    private boolean comprado = false;

    public Item(String descricao, String unidade, int quantidadePlanejada) {
        this.descricao = descricao;
        this.unidade = unidade;
        this.quantidadePlanejada = quantidadePlanejada;
    }

    // Getters e Setters
    public String getDescricao() { return descricao; }
    public String getUnidade() { return unidade; }
    public int getQuantidadePlanejada() { return quantidadePlanejada; }
    public double getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(double precoUnitario) { this.precoUnitario = precoUnitario; }
    public int getQuantidadeComprada() { return quantidadeComprada; }
    public void setQuantidadeComprada(int quantidadeComprada) { this.quantidadeComprada = quantidadeComprada; }
    public boolean isComprado() { return comprado; }
    public void setComprado(boolean comprado) { this.comprado = comprado; }

    public double getTotalItem() {
        return precoUnitario * quantidadeComprada;
    }
}