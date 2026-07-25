package cracker;

/**
 * Stratégie de cassage par force brute.
 * Génère toutes les combinaisons possibles de lettres minuscules (a-z),
 * de longueur 1 à 4, jusqu'à trouver une correspondance avec le hash recherché.
 */
public class BruteForceHashCracker implements HashCracker {

    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";
    private static final int MAX_LENGTH = 4;

    // Compteur de tentatives, utile pour les mesures de performance
    private long attempts = 0;

    @Override
    public String crack(String hash) {
        attempts = 0;
        long start = System.currentTimeMillis();

        for (int length = 1; length <= MAX_LENGTH; length++) {
            String result = tryLength(hash, length);
            if (result != null) {
                long elapsed = System.currentTimeMillis() - start;
                System.out.println("Tentatives effectuées : " + attempts);
                System.out.println("Temps d'exécution : " + elapsed + " ms");
                return result;
            }
        }

        long elapsed = System.currentTimeMillis() - start;
        System.out.println("Tentatives effectuées : " + attempts);
        System.out.println("Temps d'exécution : " + elapsed + " ms");
        return null;
    }

    /**
     * Essaie toutes les combinaisons possibles pour une longueur donnée.
     */
    private String tryLength(String hash, int length) {
        char[] combination = new char[length];
        return generate(hash, combination, 0);
    }

    /**
     * Génère récursivement toutes les combinaisons de caractères
     * et teste leur hash MD5 par rapport au hash recherché.
     */
    private String generate(String hash, char[] combination, int index) {
        if (index == combination.length) {
            String candidate = new String(combination);
            attempts++;
            if (MD5Util.hash(candidate).equals(hash)) {
                return candidate;
            }
            return null;
        }

        for (char c : ALPHABET.toCharArray()) {
            combination[index] = c;
            String result = generate(hash, combination, index + 1);
            if (result != null) {
                return result;
            }
        }
        return null;
    }

    public long getAttempts() {
        return attempts;
    }
}
