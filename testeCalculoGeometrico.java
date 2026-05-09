package Exercicios;

public class testeCalculoGeometrico extends CalcularSalaRetangular {
    static void main(String[] args) {
        testeCalculoGeometrico teste = new testeCalculoGeometrico();
        teste.setAltura(1.90);
        teste.setLargura(60);


        teste.calcularArea();
        teste.calcularPerimetro();
    }
}
