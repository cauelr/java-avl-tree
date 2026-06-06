package me.cauelr;

public class Node {
    private int valor;
    private int altura;
    private Node direita;
    private Node esquerda;

    public Node(int valor){
        this.valor = valor;
        this.altura = 0;
        this.direita = null;
        this.esquerda = null;
    }

    public int getValor() {
        return valor;
    }
    public void setValor(int valor) {
        this.valor = valor;
    }
    public int getAltura() {
        return altura;
    }
    public void setAltura(int altura) {
        this.altura = altura;
    }
    public Node getDireita() {
        return direita;
    }
    public void setDireita(Node direita) {
        this.direita = direita;
    }
    public Node getEsquerda() {
        return esquerda;
    }
    public void setEsquerda(Node esquerda) {
        this.esquerda = esquerda;
    }
}
