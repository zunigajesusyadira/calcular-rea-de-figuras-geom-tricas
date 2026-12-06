cat << 'EOF' > CalculadoraAreasLimpias.java
public class CalculadoraAreasLimpias {

    public static double calcularAreaCirculo(double radio) {
        validarPositivo(radio, "El radio debe ser mayor que cero.");
        return Math.PI * radio * radio;
    }

    public static double calcularAreaRectangulo(double base, double altura) {
        validarPositivo(base, "La base debe ser mayor que cero.");
        validarPositivo(altura, "La altura debe ser mayor que cero.");
        return base * altura;
    }

    public static double calcularAreaTriangulo(double base, double altura) {
        return calcularAreaRectangulo(base, altura) / 2.0;
    }

    private static void validarPositivo(double valor, String mensajeError) {
        if (valor <= 0) {
            throw new IllegalArgumentException(mensajeError);
        }
    }
}
EOF
