import java.util.Base64;

interface EncryptionStrategy {
    String encrypt(String text);
}

class CaesarCipherEncryption implements EncryptionStrategy {
    private final int shift;

    public CaesarCipherEncryption(int shift) {
        this.shift = shift;
    }

    @Override
    public String encrypt(String text) {
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (Character.isLetter(ch)) {
                char base = Character.isLowerCase(ch) ? 'a' : 'A';
                ch = (char) ((ch - base + shift) % 26 + base);
            }
            result.append(ch);
        }
        return result.toString();
    }
}

class Base64Encryption implements EncryptionStrategy {

    public Base64Encryption() {
    }

    @Override
    public String encrypt(String text) {
        return Base64.getEncoder().encodeToString(text.getBytes());
    }
}

class XOREncryption implements EncryptionStrategy {
    private char key;
    public XOREncryption(char key) {
        this.key = key;
    }

    @Override
    public String encrypt(String text) {
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            result.append((char) (ch ^ this.key));
        }
        return result.toString();
    }
}

class ReverseStringEncryption implements EncryptionStrategy {
    public ReverseStringEncryption() {
    }

    public String encrypt(String text) {
        return new StringBuilder(text).reverse().toString();
    }
}

class DuplicateCharacterEncryption implements EncryptionStrategy {
    public DuplicateCharacterEncryption() {
    }

    public String encrypt(String text) {
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            result.append(ch);
            result.append(ch);
        }
        return result.toString();
    }
}

public class EncryptionService {
    private EncryptionStrategy strategy;

    public EncryptionService() {

    }

    public void setEncryptionStrategy(EncryptionStrategy strategy) {
        this.strategy = strategy;
    }

    public String encrypt(String text) {
        return this.strategy.encrypt(text);
    }
}
