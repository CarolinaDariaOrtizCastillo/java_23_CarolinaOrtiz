package vallegrande.edu.pe.model;

public class CalculadoraModel {
    private double resultado;

    public void sumar(double a, double b) {
        resultado = a + b;
    }

    public void restar(double a, double b) {
        resultado = a - b;
    }

    public void multiplicar(double a, double b) {
        resultado = a * b;
    }

    public void dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre 0");
        }
        resultado = a / b;
    }

    public double getResultado() {
        return resultado;
    }
}



