package Exercicios;

public class CalcularSalaRetangular implements CalculoGeometrico{
    private double altura;
    private double largura;


    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        this.largura = largura;
    }



    @Override
    public void calcularArea() {
        double area = this.altura * this.largura;
        System.out.println("A area e de " + area);

    }

    @Override
    public void calcularPerimetro() {
    double perimetro = 2 * (this.altura + this.largura);
        System.out.println("O perimetro e de " + perimetro);

    }
}