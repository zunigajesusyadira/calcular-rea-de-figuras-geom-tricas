cat << 'EOF' > ValidadorPrimo.java
public class ValidadorPrimo {

    public boolean esPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }
        if (numero == 2) {
            return true;
        }
        if (numero % 2 == 0) {
            return false;
        }
        for (int divisor = 3; divisor * divisor <= numero; divisor += 2) {
            if (numero % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
EOF

cat << 'EOF' > ValidadorPrimoTest.java
public class ValidadorPrimoTest {

    public static void main(String[] args) {
        ValidadorPrimo validador = new ValidadorPrimo();

        assert validador.esPrimo(2) : "2 debe ser primo";
        assert validador.esPrimo(7) : "7 debe ser primo";
        assert validador.esPrimo(13) : "13 debe ser primo";
        assert !validador.esPrimo(1) : "1 no es primo";
        assert !validador.esPrimo(4) : "4 no es primo";
        assert !validador.esPrimo(-3) : "-3 no es primo";

        System.out.println("Todos los tests de TDD pasaron correctamente.");
    }
}
EOF
