package util;

public class ValidadorUtil {

    public static boolean isCpfValido(String cpf) {
        if (cpf == null || cpf.length() != 11 || !cpf.matches("\\d+")) {
            return false;
        }
        // Validação básica de tamanho (uma implementação real teria o cálculo dos dígitos)
        return true;
    }

    public static boolean isEmailValido(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        return email.contains("@") && email.contains(".");
    }

    public static boolean isTelefoneValido(String telefone) {
        if (telefone == null || telefone.length() < 8) {
            return false;
        }
        return true;
    }
}
