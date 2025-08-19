package GeometriaAtividade;

public class Triangulo {
    private double base;
    private double altura;


    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }


    public double calcularArea() {
        return (base * altura) / 2;
    }


    public void desenhar() {
        int linhas = (int) altura;
        for (int i = 1; i <= linhas; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
