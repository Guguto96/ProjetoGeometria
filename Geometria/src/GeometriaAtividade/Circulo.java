package GeometriaAtividade;

public class Circulo {
    private double raio;



    public Circulo(double raio) {
        this.raio = raio;
    }


    public double calcularArea() {
        return Math.PI * raio * raio;
    }


    public void desenhar() {

        int r = (int) raio;
        for (int y = -r; y <= r; y++) {
            for (int x = -r; x <= r; x++) {
                if (x * x + y * y <= r * r) {
                    System.out.print("* ");

                } else {


                    System.out.print("  ");
                }


            }


            System.out.println();
        }
    }
}
