package Exercicios;

public class testeConverterTemperatura extends ConversorTemperaturaPadrao{

    public static void main(String[] args) {

        testeConverterTemperatura testeConverterTemperatura = new testeConverterTemperatura();
        testeConverterTemperatura.setTemperatura(36);
        testeConverterTemperatura.converterCelsiusParaFahrenheit();
        System.out.println("A temperatura de " + testeConverterTemperatura.getTemperatura() + " °C convertida em °F e de " + testeConverterTemperatura.getConversao());
        testeConverterTemperatura.setTemperatura(96.8);
        testeConverterTemperatura.converterFahrenheitParaCelsius();
        System.out.println("A temperatura de " + testeConverterTemperatura.getTemperatura() + " °F convertida em °C e de " + testeConverterTemperatura.getConversao());

    }
}
