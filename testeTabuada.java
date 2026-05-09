package Exercicios;

public class testeTabuada extends TabuadaMultiplicacao {

    static void main(String[] args) {
         testeTabuada testeTabuada = new testeTabuada();
        System.out.println("========== Tabuada da multiplicacao =========");
        testeTabuada.setNumero(8);
        testeTabuada.exibirTabuada(testeTabuada.getNumero());
    }
}
