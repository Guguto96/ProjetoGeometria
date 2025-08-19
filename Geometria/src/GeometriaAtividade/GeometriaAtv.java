package GeometriaAtividade;
public class GeometriaAtv {
    public static void main(String[] args) {
        Quadrado q = new Quadrado(4);
        System.out.println("Área do quadrado: " + q.calcularArea());
        q.desenhar();

        System.out.println();

        Retangulo r = new Retangulo(5, 3);
        System.out.println("Área do retângulo: " + r.calcularArea());
        r.desenhar();

        System.out.println();

        Circulo c = new Circulo(5);
        System.out.println("Área do círculo: " + c.calcularArea());
        c.desenhar();

        System.out.println();

        Triangulo t = new Triangulo(5, 4);
        System.out.println("Área do triângulo: " + t.calcularArea());
        t.desenhar();
    }
}

