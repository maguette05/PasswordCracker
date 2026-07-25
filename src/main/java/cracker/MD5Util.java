package cracker;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Classe utilitaire pour le calcul de hash MD5.
 * NOTE : cette classe est partagée entre DictionaryHashCracker (Personne 2)
 * et BruteForceHashCracker (Personne 3). Vérifiez avec Personne 2 qu'elle
 * n'existe pas déjà avant de committer, pour éviter tout conflit/doublon.
 */
public final class MD5Util {

    private MD5Util() {
        // Classe utilitaire : pas d'instanciation
    }

    /**
     * Calcule le hash MD5 d'une chaîne de caractères et le retourne
     * sous forme hexadécimale (minuscules).
     *
     * @param input le texte à hacher
     * @return le hash MD5 en hexadécimal
     */
    public static String hash(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digestBytes = md.digest(input.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : digestBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            // MD5 est toujours disponible dans la JVM standard,
            // cette exception ne devrait jamais se produire.
            throw new RuntimeException("Algorithme MD5 non disponible", e);
        }
    }
}
