import java.util.Scanner;

public class ValidadorCodigo {

    public static String normalizarCodigo(String codigo) {
        return codigo.trim().toUpperCase();
    }

    public static boolean codigoValido(String codigo) {
        if (codigo.length() != 7) return false;

        if (!Character.isLetter(codigo.charAt(0))) return false;
        if (!Character.isLetter(codigo.charAt(1))) return false;
        if (!Character.isLetter(codigo.charAt(2))) return false;

        if (codigo.charAt(0) < 'A') return false;
        if (codigo.charAt(0) > 'Z') return false;
        if (codigo.charAt(1) < 'A') return false;
        if (codigo.charAt(1) > 'Z') return false;
        if (codigo.charAt(2) < 'A') return false;
        if (codigo.charAt(2) > 'Z') return false;

        if (!Character.isDigit(codigo.charAt(3))) return false;
        if (!Character.isDigit(codigo.charAt(4))) return false;
        if (!Character.isDigit(codigo.charAt(5))) return false;
        if (!Character.isDigit(codigo.charAt(6))) return false;

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Teste 1
        System.out.print("Digite um código válido: ");
        String codigo1 = normalizarCodigo(scanner.nextLine());
        System.out.println("Normalizado: " + codigo1);
        System.out.println("Válido: " + codigoValido(codigo1));

        // Teste 2
        System.out.print("Digite um código com espaços extras: ");
        String codigo2 = normalizarCodigo(scanner.nextLine());
        System.out.println("Normalizado: " + codigo2);
        System.out.println("Válido: " + codigoValido(codigo2));

        // Teste 3
        System.out.print("Digite um código em formato incorreto: ");
        String codigo3 = normalizarCodigo(scanner.nextLine());
        System.out.println("Normalizado: " + codigo3);
        System.out.println("Válido: " + codigoValido(codigo3));
    }
}