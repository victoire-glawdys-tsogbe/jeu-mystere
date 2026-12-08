import java.util.Scanner;

/**
 * Jeu du nombre mystère : l'ordinateur choisit un nombre au hasard
 * et le joueur doit le deviner grâce aux indices « trop petit » / « trop grand ».
 */
public class NombreMystere {

    // Constantes : on les définit une seule fois pour pouvoir changer facilement les règles
    private static final int MIN = 1;
    private static final int MAX = 100;

    public static void main(String[] args) {
        // Scanner lit ce que l'utilisateur tape au clavier (System.in)
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenue dans le jeu du nombre mystère !");

        boolean rejouer = true;
        while (rejouer) {
            jouerUnePartie(scanner);

            System.out.print("Voulez-vous rejouer ? (o/n) : ");
            String reponse = scanner.next();
            rejouer = reponse.equalsIgnoreCase("o");
        }

        System.out.println("Merci d'avoir joué, à bientôt !");
        scanner.close();
    }

    /**
     * Joue une partie complète et affiche le nombre d'essais à la fin.
     */
    private static void jouerUnePartie(Scanner scanner) {
        // Math.random() donne un nombre à virgule entre 0 (inclus) et 1 (exclu).
        // On le multiplie par la taille de l'intervalle, on garde la partie entière avec (int),
        // puis on ajoute MIN pour obtenir un nombre entre MIN et MAX.
        int nombreMystere = (int) (Math.random() * (MAX - MIN + 1)) + MIN;

        int proposition = 0;
        int essais = 0;

        System.out.println("J'ai choisi un nombre entre " + MIN + " et " + MAX + ". À vous de le trouver !");

        while (proposition != nombreMystere) {
            proposition = lireNombre(scanner);
            essais++;

            if (proposition < nombreMystere) {
                System.out.println("Trop petit !");
            } else if (proposition > nombreMystere) {
                System.out.println("Trop grand !");
            } else {
                System.out.println("Bravo ! Vous avez trouvé en " + essais + " essai(s).");
            }
        }
    }

    /**
     * Demande un nombre à l'utilisateur jusqu'à obtenir un entier valide entre MIN et MAX.
     * Sans cette vérification, taper une lettre ferait planter le programme.
     */
    private static int lireNombre(Scanner scanner) {
        while (true) {
            System.out.print("Entrez un nombre : ");
            if (scanner.hasNextInt()) {
                int nombre = scanner.nextInt();
                if (nombre >= MIN && nombre <= MAX) {
                    return nombre;
                }
                System.out.println("Le nombre doit être entre " + MIN + " et " + MAX + ".");
            } else {
                System.out.println("Ce n'est pas un nombre valide.");
                scanner.next(); // on jette la saisie incorrecte
            }
        }
    }
}
