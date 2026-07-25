package cracker;

/**
 * Point d'entrée de l'application en ligne de commande.
 * Usage :
 *   passwordCracker -m BRUTE -h e7247759c1633c0f9f1485f3690294a9
 *   passwordCracker -m DICO  -h e7247759c1633c0f9f1485f3690294a9
 */
public class PasswordCracker {

    public static void main(String[] args) {
        String method = null;
        String hash = null;

        // --- Parsing simple des arguments -m et -h ---
        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-m":
                    if (i + 1 < args.length) {
                        method = args[++i];
                    }
                    break;
                case "-h":
                    if (i + 1 < args.length) {
                        hash = args[++i];
                    }
                    break;
                default:
                    // argument inconnu, ignoré
                    break;
            }
        }

        // --- Gestion des erreurs : arguments manquants ---
        if (method == null || hash == null) {
            System.err.println("Erreur : arguments manquants.");
            System.err.println("Usage : passwordCracker -m <BRUTE|DICO> -h <hashMD5>");
            System.exit(1);
        }

        try {
            // --- Création via la fabrique (pas d'instanciation directe) ---
            HashCracker cracker = HashCrackerFactory.create(method);

            String result = cracker.crack(hash);

            if (result != null) {
                System.out.println("Password found: " + result);
            } else {
                System.out.println("Password not found");
            }

        } catch (IllegalArgumentException e) {
            // --- Gestion des erreurs : méthode invalide ---
            System.err.println("Erreur : " + e.getMessage());
            System.exit(1);
        }
    }
}
