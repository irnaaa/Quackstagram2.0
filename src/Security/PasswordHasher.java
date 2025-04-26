package Security;

public class PasswordHasher {
    private static final int SHIFT = 2;

    public static String encodePassword(String password) {
        if (password == null || password.isEmpty()) {
            return "";
        }

        StringBuilder encoded = new StringBuilder();
        for (char c : password.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                char shifted = (char) (((c - base + SHIFT) % 26) + base);
                encoded.append(shifted);
            } else {
                encoded.append(c);
            }
        }
        return encoded.toString();
    }

    public static boolean verifyPassword(String inputPassword, String storedEncodedPassword) {
        return encodePassword(inputPassword).equals(storedEncodedPassword);
    }
}

