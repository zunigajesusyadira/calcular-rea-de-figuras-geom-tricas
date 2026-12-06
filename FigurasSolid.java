cat << 'EOF' > FigurasSolid.java
interface FiguraGeometrica {
    String nombre();
    double calcularArea();
}

class Circulo implements FiguraGeometrica {
    private final double radio;

    public Circulo(double radio) {
        if (radio <= 0) {
            throw new IllegalArgumentException("El radio debe ser positivo.");
        }
        this.radio = radio;
    }

    @Override
    public String nombre() {
        return "Círculo";
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}

class Rectangulo implements FiguraGeometrica {
    private final double base;
    private final double altura;

    public Rectangulo(double base, double altura) {
        if (base <= 0 || altura <= 0) {
            throw new IllegalArgumentException("Base y altura deben ser positivas.");
        }
        this.base = base;
        this.altura = altura;
    }

    @Override
    public String nombre() {
        return "Rectángulo";
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }
}

class Triangulo implements FiguraGeometrica {
    private final double base;
    private final double altura;

    public Triangulo(double base, double altura) {
        if (base <= 0 || altura <= 0) {
            throw new IllegalArgumentException("Base y altura deben ser positivas.");
        }
        this.base = base;
        this.altura = altura;
    }

    @Override
    public String nombre() {
        return "Triángulo";
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2.0;
    }
}

class ReportadorAreas {
    public void imprimirArea(FiguraGeometrica figura) {
        System.out.printf("Área de %s: %.2f%n", figura.nombre(), figura.calcularArea());
    }
}

public class FigurasSolid {
    public static void main(String[] args) {
        ReportadorAreas reportador = new ReportadorAreas();
        reportador.imprimirArea(new Circulo(5));
        reportador.imprimirArea(new Rectangulo(4, 6));
        reportador.imprimirArea(new Triangulo(3, 8));
    }
}
EOF
