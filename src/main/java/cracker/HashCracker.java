package cracker;

/**
 * Interface commune à toutes les stratégies de cassage de mot de passe.
 * Chaque implémentation doit être capable, à partir d'un hash MD5,
 * de retrouver (ou non) le mot de passe en clair correspondant.
 */
public interface HashCracker {

    /**
     * Tente de retrouver le mot de passe correspondant au hash donné.
     *
     * @param hash le hash MD5 à casser (en hexadécimal, minuscules)
     * @return le mot de passe trouvé, ou null si aucun résultat.
     */
    String crack(String hash);
}
