package Exercicios;

public class ConversorTemperaturaPadrao implements ConversorTemperatura{
    private double temperatura;
    private double conversao;

    public double getConversao() {
        return conversao;
    }

    public void setConversao(double conversao) {
        this.conversao = conversao;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    @Override
    public double converterCelsiusParaFahrenheit() {
        conversao = (this.temperatura * 1.8) + 32;
        return conversao;
    }

    @Override
    public double converterFahrenheitParaCelsius() {
        conversao =  (this.temperatura - 32) / 1.8;
        return  conversao;

    }


}
