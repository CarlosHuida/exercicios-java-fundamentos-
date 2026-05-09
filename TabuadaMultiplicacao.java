package Exercicios;

public class TabuadaMultiplicacao implements tabuada{
    private int numero;

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    @Override
    public void exibirTabuada(int numero) {
        for (int i = 0; i < 10; i++) {
           int tabuada = numero * i;
            System.out.println(numero + " X " + i + " = " + tabuada);

        }




    }
}
