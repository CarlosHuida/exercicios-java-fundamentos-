package Exercicios;

public class ConversorMoeda implements ConversaoFinanceira{



    @Override
    public void converterDolarParaReal(double valorDolar) {
        double cotacao = 4.90;
        double valorReal = valorDolar * cotacao;

        System.out.println("O valor de " + valorDolar + " Dolares Convertido em reais e de :" + valorReal + " Reais");

    }
}
