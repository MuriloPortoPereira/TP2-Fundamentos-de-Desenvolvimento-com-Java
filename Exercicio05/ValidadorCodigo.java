import java.util.Scanner;

// Os dois métodos têm o mesmo nome, codigoValido, mas recebem informações diferentes. Um recebe uma String e o outro
// um String[] (array). Assim, o Java sabe qual usar. O que recebe o array verifica cada código e retorna os resultados
// na mesma ordem.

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

    public static boolean[] codigoValido(String[] codigos) {
        boolean[] resultados = new boolean[codigos.length];

        for (int i = 0; i < codigos.length; i++) {
            String normalizado = normalizarCodigo(codigos[i]);
            resultados[i] = codigoValido(normalizado);
        }

        return resultados;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] codigos = new String[4];

        for (int i = 0; i < codigos.length; i++) {
            System.out.print("Digite o código " + (i + 1) + ": ");
            codigos[i] = scanner.nextLine();
        }

        boolean[] resultados = codigoValido(codigos);

        for (int i = 0; i < codigos.length; i++) {
            System.out.println(
                    normalizarCodigo(codigos[i]) + " : " + resultados[i]
            );
        }
    }
}