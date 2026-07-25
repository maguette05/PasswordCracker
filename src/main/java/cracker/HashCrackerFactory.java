package cracker;

/**
 * Fabrique simple (Simple Factory) permettant de créer l'implémentation
 * de HashCracker adaptée à la méthode demandée, sans que le programme
 * principal n'instancie directement les classes concrètes.
 */
public class HashCrackerFactory {

    public static HashCracker create(String method) {
        if (method == null) {
            throw new IllegalArgumentException("La méthode ne peut pas être null.");
        }

        switch (method.toUpperCase()) {
            case "BRUTE":
                return new BruteForceHashCracker();
            case "DICO":
                return new DictionaryHashCracker();
            default:
                throw new IllegalArgumentException(
                        "Méthode inconnue : " + method + " (attendu : BRUTE ou DICO)");
        }
    }
}
