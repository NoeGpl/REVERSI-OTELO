/**
 * Programme d'un jeu Reversi pour 1 ou 2 joueurs.
 *
 * Ce programme propose une version console du jeu Reversi (Othello),
 * permettant de jouer :
 *
 * en solo (contre un bot aléatoire),
 * ou en duo (deux joueurs humains).
 *
 * L'affichage du plateau est coloré et numéroté pour faciliter la lecture.
 *
 * Les fonctionnalités incluent :
 *
 * Choix du mode de jeu et du joueur qui commence,
 * Choix des couleurs du plateau et des pions,
 * Détection des coups valides,
 * Retour automatique des pions adverses,
 * Affichage clair et coloré du plateau.
 *
 * @author G.Noé
 * @author R.Baptiste
 * @version 09/10/2025
 */
class Reversi {

	char pionJoueur1 = ' ';		//Pion du joueur 1 ('x' ou 'o')
    char pionJoueur2 = ' ';		//Pion du joueur 2 ('x' ou 'o')
    int mode = 0;		// Mode de jeu : 1 = solo, 2 = duo
    int commence = 0;		// Indique quel joueur commence (1 = joueur1, 2 = joueur2)

    String couleurP;	// Couleur ANSI du plateau
    String couleurX;	// Couleur ANSI pour le pion 'x'
	String couleurO;	// Couleur ANSI pour le pion 'o'

	int quiJoue = 0; // Indique le joueur actuel (1 ou 2)

/**
 * Méthode principale : lance la fonction {@link #Jeu()}.
*/
	void principal () {
		Jeu ();
	}

/**
 * Affiche le plateau de jeu avec le numéro des colonnes et des lignes.
 *
 * Les pions sont colorés selon les couleurs choisies. Les indices de
 * colonnes et lignes permettent de repérer facilement les positions.
 *
 * @param plateau tableau 2D représentant le plateau du jeu.
 */
	void afficherPlateau(char[][] plateau) {

		final String RESET = "\u001B[0m";
		int n = plateau.length;
		int m = n / 2;

    	// --- Affichage des numéros de colonnes ---

		System.out.print("    "); 	// espace pour aligner avec les numéros de lignes

		for (int col = 0; col < n; col++) {
			if (col < 10) {
				System.out.print(couleurP + " " + col + "  "); 		// ex: " 0  "
			} else {
				System.out.print(couleurP + " " + col + " ");       // ex: "10  "
			}
		}
		System.out.println();

    	// --- Affichage du plateau ---
		for (int lig = 0; lig < n; lig++) {

			// numéro de ligne aligné

			if (lig < 10) {
				System.out.print(couleurP + " " + lig + " ");
			} else {
				System.out.print(couleurP + lig + " ");
			}

			for (int j = 0; j < n; j++) {

				char c = plateau[lig][j];
				String symbole;

				if (c == 'x') {
					symbole = couleurX + c + RESET;
				} else if (c == 'o') {
					symbole = couleurO + c + RESET;
				} else {
					symbole = couleurP + " " + RESET; 	// case vide
				}

				// Espacement fixe entre les colonnes

				System.out.print(couleurP + "| " + symbole + " ");
			}
			System.out.println(couleurP + "|" + RESET);
		}
	}

/**
 * Permet au joueur de choisir les couleurs du plateau et des pions.
 * Si le joueur refuse, les couleurs blanches par défaut sont appliquées.
 *
 * @return un tableau contenant les couleurs ANSI choisies :
 *
 * [couleurPlateau, couleurX, couleurO].
 */
	String[] choixCouleursJeu() {

		char reponse1;
		char reponse2;
		int choixP;
		int choixX;
		int choixO;

		String couleurP = "\u001B[37m";
		String couleurX = "\u001B[37m";
		String couleurO = "\u001B[37m";

			do {
				reponse1 = SimpleInput.getChar("Voulez-vous choisir la couleur du plateau ? | Si non, couleur blanche par defaut (o/n) : ");
				efface();
			} while (reponse1 != 'o' && reponse1 != 'O' && reponse1 != 'n' && reponse1 != 'N');


			if (reponse1 == 'o' || reponse1 == 'O') {
				do {
				System.out.println("\n(1) Rouge\n(2) Vert\n(3) Bleu\n(4) Jaune\n(5) Blanc");
				choixP = SimpleInput.getInt("\nChoisissez la couleur du plateau : ");
				efface();
				} while (choixP != 1 && choixP != 2 && choixP != 3 && choixP != 4 && choixP != 5);

				couleurP = choisirCouleur(choixP);
				efface();
			}

			do {
				reponse2 = SimpleInput.getChar("Voulez-vous choisir la couleur des pions ? | Si non, couleur blanche par defaut (o/n) : ");
				efface();
			} while (reponse2 != 'o' && reponse2 != 'O' && reponse2 != 'n' && reponse2 != 'N');


			if (reponse2 == 'o' || reponse2 == 'O') {
				do {
					System.out.println("\n(1) Rouge\n(2) Vert\n(3) Bleu\n(4) Jaune\n(5) Blanc");
					choixX = SimpleInput.getInt("\nCouleur des pions 'x' : ");
					efface();
				} while (choixX != 1 && choixX != 2 && choixX != 3 && choixX != 4 && choixX != 5);

				do {
					System.out.println("\n(1) Rouge\n(2) Vert\n(3) Bleu\n(4) Jaune\n(5) Blanc");
					choixO = SimpleInput.getInt("\nCouleur des pions 'o' : ");
					efface();
				} while (choixO != 1 && choixO != 2 && choixO != 3 && choixO != 4 && choixO != 5);

				couleurX = choisirCouleur(choixX);
				couleurO = choisirCouleur(choixO);
				efface();
			}

		return new String[]{couleurP, couleurX, couleurO};
	}

/**
 * Retourne la séquence ANSI correspondant à une couleur choisie.
 *
 * @param choix numéro correspondant à la couleur (1 à 5).
 * @return le code couleur ANSI correspondant.
 */
	String choisirCouleur(int choix) {

		String couleur = "\u001B[37m";

		if (choix == 1) {
			couleur = "\u001B[31m";
		} else if (choix == 2) {
			couleur = "\u001B[32m";
		} else if (choix == 3) {
			couleur = "\u001B[34m";
		} else if (choix == 4) {
			couleur = "\u001B[33m";
		}
		return couleur;
	}

/**
 * Applique les couleurs choisies par le joueur aux pions et au plateau.
 */
	void couleur () {
		String[] couleurs = choixCouleursJeu();
		couleurP = couleurs[0];
		couleurX = couleurs[1];
		couleurO = couleurs[2];
	}

/**
 * Crée un plateau vide selon la taille choisie par l’utilisateur.
 *
 * La taille doit être paire et comprise entre 4 et 16.
 * Les quatre pions centraux sont placés automatiquement selon les règles du Reversi.
 *
 *
 * @return un tableau 2D représentant le plateau initial.
 */
	char [][] plateau () {

		int n = SimpleInput.getInt("\nChoisissez le nombre de colonnes du plateau : ");
		efface();

		while ((n < 4 || n > 16) || n % 2 == 1) {
			n = SimpleInput.getInt("Une valeur paire, entre 4 et 16 : ");
			efface();
		}

		char[][] plateau = new char[n][n];

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				plateau[i][j] = ' ';
			}
		}

		// Placement initial

		int m = n / 2;
		plateau[m][m - 1] = 'x';
		plateau[m][m] = 'o';
		plateau[m - 1][m] = 'x';
		plateau[m - 1][m - 1] = 'o';

		return plateau;
	}

/**
 * Permet de choisir le mode de jeu :
 *
 * Mode solo : joueur contre bot,
 * Mode duo : joueur contre joueur.
 *
 * @return 1 si mode solo, 2 si mode duo.
 */
	void choixMode() {

		int mode2 = 1;

		do {
			System.out.println("\n(1) Mode solo : 1 humain vs un bot");
			System.out.println("(2) Mode duo : 1 humain vs 1 humain");
			mode2 = SimpleInput.getInt("\nTapez 1 ou 2 pour choisir le mode de jeu : ");
			efface();
		} while (mode2 != 1 && mode2 != 2);

		if (mode2 == 1) {
			mode = 1;
		} else if (mode2 == 2) {
			mode = 2;
		}
		efface();
	}

/**
 * Permet de choisir quel joueur commence la partie.
 *
 * En mode solo : le joueur ou le bot peut commencer.
 * En mode duo : le joueur 1 ou le joueur 2 peut commencer.
 *
 * @return 1 si le joueur 1 commence, 2 sinon.
 */
	void choixCommence() {

		int commence2 = 1;

		if (mode == 1) {

			do {
			System.out.println("\n(1) Vous commencez");
			System.out.println("(2) Le bot commence");
			commence2 = SimpleInput.getInt("\nTapez 1 ou 2 pour choisir qui commence : ");
			efface();
			} while (commence2 != 1 && commence2 != 2);
		}

		if (mode == 2) {

			do {
			System.out.println("\n(1) Le joueur 1 commence");
			System.out.println("(2) Le joueur 2 commence");
			commence2 = SimpleInput.getInt("\nTapez 1 ou 2 pour choisir qui commence : ");
			efface();
			} while (commence2 != 1 && commence2 != 2);
		}

			if (commence2 == 1) {
				commence = 1;
			} else if (commence2 == 2) {
				commence = 2;
			}
		efface();
	}
/**
 * Permet de choisir le type de pion du joueur ('x' ou 'o')
 * et attribue automatiquement le pion opposé à l'adversaire.
 *
 * @return 1 si le joueur choisit 'x', 2 s'il choisit 'o'.
 */
	void choixPion() {

		int pion = 1;

		if (mode == 1) {
			if (commence == 1) {
				do {
					System.out.println("\n(1) Vous avez les pions 'x'");
					System.out.println("(2) Vous avez les pions 'o'");
					pion = SimpleInput.getInt("\nTapez 1 ou 2 pour choisir votre type de pions : ");
					efface();
				} while (pion != 1 && pion != 2) ;

				efface();

			} else {
				pion = (int) (Math.random() * 2) + 1;
			}
			if (pion == 1) {
				pionJoueur1 = 'x';
				pionJoueur2 = 'o';
				System.out.println("Le joueur 1 a les pions 'x'");
				System.out.println("Le joueur 2 (bot) a les pions 'o'");
			} else if (pion == 2) {
				pionJoueur1 = 'o';
				pionJoueur2 = 'x';
				System.out.println("Le joueur 1 a les pions 'o'");
				System.out.println("Le joueur 2 (bot) a les pions 'x'");
			}
		}

		if (mode == 2) {
			if (commence == 1) {

				do {
					System.out.println("\n(1) Vous avez les pions 'x'");
					System.out.println("(2) Vous avez les pions 'o'");
					pion = SimpleInput.getInt("\nTapez 1 ou 2 pour choisir le type de pion du joueur 1 : ");
					efface();
				} while (pion != 1 && pion != 2) ;

				efface();

				if (pion == 1) {
					pionJoueur1 = 'x';
					pionJoueur2 = 'o';
					System.out.println("Le joueur 1 a les pions 'x'");
					System.out.println("Le joueur 2 a les pions 'o'");
				} else if (pion == 2) {
					pionJoueur1 = 'o';
					pionJoueur2 = 'x';
					System.out.println("Le joueur 1 a les pions 'o'");
					System.out.println("Le joueur 2 a les pions 'x'");
				}
			}

			if (commence == 2) {

				do {
					System.out.println("\n(1) Vous avez les pions 'x'");
					System.out.println("(2) Vous avez les pions 'o'");
					pion = SimpleInput.getInt("\nTapez 1 ou 2 pour choisir le type de pion du joueur 2 : ");
					efface();
				} while (pion != 1 && pion != 2) ;

				efface();

				if (pion == 1) {
					pionJoueur1 = 'o';
					pionJoueur2 = 'x';
					System.out.println("Le joueur 1 a les pions 'o'");
					System.out.println("Le joueur 2 a les pions 'x'");
				} else if (pion == 2) {
					pionJoueur1 = 'x';
					pionJoueur2 = 'o';
					System.out.println("Le joueur 1 a les pions 'x'");
					System.out.println("Le joueur 2 a les pions 'o'");
				}
			}
		}
	}

/**
 * Affiche le logo ASCII "REVERSI" en couleur rouge.
 *
 * Sert d’écran d’accueil du jeu avant le lancement.
 */
	void accueil() {

		System.out.println("\u001B[31m");
		System.out.println(" RRRRRRRRRRRRRRRR        EEEEEEEEEEEEEEEEEEEEEE      VVVVVVVV           VVVVVVVV     EEEEEEEEEEEEEEEEEEEEEE     RRRRRRRRRRRRRRRRR           SSSSSSSSSSSSSSS      IIIIIIIIII");
        System.out.println(" R::::::::::::::::R       E::::::::::::::::::::E     V::::::V           V::::::V     E::::::::::::::::::::E     R::::::::::::::::R        SS:::::::::::::::S     I::::::::I");
        System.out.println(" R::::::RRRRRR:::::R      E::::::::::::::::::::E     V::::::V           V::::::V     E::::::::::::::::::::E     R::::::RRRRRR:::::R      S:::::SSSSSS::::::S     I::::::::I");
        System.out.println(" RR:::::R     R:::::R     EE::::::EEEEEEEEE::::E     V::::::V           V::::::V     EE::::::EEEEEEEEE::::E     RR:::::R     R:::::R     S:::::S     SSSSSSS     II::::::II");
        System.out.println("   R::::R     R:::::R       E:::::E       EEEEEE      V:::::V           V:::::V        E:::::E       EEEEEE       R::::R     R:::::R     S:::::S                   I::::I");
        System.out.println("   R::::R     R:::::R       E:::::E                    V:::::V         V:::::V         E:::::E                    R::::R     R:::::R     S:::::S                   I::::I");
        System.out.println("   R::::RRRRRR:::::R        E::::::EEEEEEEEEE           V:::::V       V:::::V          E::::::EEEEEEEEEE          R::::RRRRRR:::::R       S::::SSSS                I::::I ");
        System.out.println("   R:::::::::::::RR         E:::::::::::::::E            V:::::V     V:::::V           E:::::::::::::::E          R:::::::::::::RR         SS::::::SSSSS           I::::I  ");
        System.out.println("   R::::RRRRRR:::::R        E:::::::::::::::E             V:::::V   V:::::V            E:::::::::::::::E          R::::RRRRRR:::::R          SSS::::::::SS         I::::I   ");
        System.out.println("   R::::R     R:::::R       E::::::EEEEEEEEEE              V:::::V V:::::V             E::::::EEEEEEEEEE          R::::R     R:::::R            SSSSSS::::S        I::::I  ");
        System.out.println("   R::::R     R:::::R       E:::::E                         V:::::V:::::V              E:::::E                    R::::R     R:::::R                 S:::::S       I::::I ");
        System.out.println("   R::::R     R:::::R       E:::::E       EEEEEE             V:::::::::V               E:::::E       EEEEEE       R::::R     R:::::R                 S:::::S       I::::I  ");
        System.out.println("  RR:::::R     R:::::R     EE::::::EEEEEEEE:::::E             V:::::::V              EE::::::EEEEEEEE:::::E     RR:::::R     R:::::R     SSSSSSS     S:::::S     II::::::II ");
        System.out.println("  R::::::R     R:::::R     E::::::::::::::::::::E              V:::::V               E::::::::::::::::::::E     R::::::R     R:::::R     S::::::SSSSSS:::::S     I::::::::I  ");
        System.out.println("  R::::::R     R:::::R     E::::::::::::::::::::E               V:::V                E::::::::::::::::::::E     R::::::R     R:::::R     S:::::::::::::::SS      I::::::::I  ");
		System.out.println("  RRRRRRRR     RRRRRRR     EEEEEEEEEEEEEEEEEEEEEE                VVV                 EEEEEEEEEEEEEEEEEEEEEE     RRRRRRRR     RRRRRRR      SSSSSSSSSSSSSSS        IIIIIIIIII ");
		System.out.println("\u001B[0m");
	}

/**
 * Efface l’écran du terminal.
 *
 * Utilise les séquences ANSI pour replacer le curseur et vider l’affichage.
 */
	void efface () {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

/**
 * Vérifie si un coup est valide selon les règles du Reversi.
 *
 * Un coup est valide si :
 *
 * la case est vide,
 * et qu’il existe au moins une direction dans laquelle
 * un ou plusieurs pions adverses sont encadrés par un pion du joueur.
 *
 * @param plateau le plateau du jeu.
 * @param lig la ligne du coup joué.
 * @param col la colonne du coup joué.
 * @param joueur le pion du joueur actuel ('x' ou 'o').
 * @return {@code true} si le coup est valide, {@code false} sinon.
 */

	boolean coupValide(char[][] plateau, int lig, int col, char joueur) {

		int n = plateau.length;
		boolean valide = false;

		if (plateau[lig][col] != ' ') {		// Si la case n'est pas vide, le coup est invalide
			valide = false;
		} else {

			char adversaire;

			if (joueur == 'x') { 	// Déterminer le pion adverse
				adversaire = 'o';
			} else {
				adversaire = 'x';
			}

			for (int dL = -1; dL <= 1; dL++) {	// Vérifier dans les 8 directions
				for (int dC = -1; dC <= 1; dC++) {
					if (dL == 0 && dC == 0) {	// on saute la direction (0,0)
						continue;
					}

					int i = lig + dL;
					int j = col + dC;

					if (i >= 0 && i < n && j >= 0 && j < n && plateau[i][j] == adversaire) {	// La case voisine doit contenir un pion adverse

						i = i + dL; 	// Avancer dans cette direction
						j = j + dC;

						while (i >= 0 && i < n && j >= 0 && j < n && plateau[i][j] == adversaire) {  	// Tant qu'on trouve des pions adverses
							i = i + dL;
							j = j + dC;
						}

						if (i >= 0 && i < n && j >= 0 && j < n && plateau[i][j] == joueur) { 	// Si on tombe sur un pion du joueur après au moins un adverse
							valide = true;
						}
					}
				}
			}
		}
    return valide;
}

/**
 * Détermine à quel joueur c’est le tour de jouer.
 *
 * Utilise la variable  commence2 pour savoir qui a commencé la partie.
 * Met également à jour quiJoue.
 *
 * @return le pion du joueur dont c’est le tour ('x' ou 'o').
 */
	char tourJoueur() {

		char joueur = pionJoueur1;

		if (commence == 1) {
			joueur = pionJoueur1;
			quiJoue = 1;
		}else {
			joueur = pionJoueur2;
			quiJoue = 2;
		}
		return joueur;
	}
/**
 * Attend que le joueur confirme le lancement de la partie.
 *
 * @return {@code true} lorsque l’utilisateur tape 1 pour commencer.
 */
	boolean Start() {

		boolean start = false;
		int debut;

		 do {
			debut = SimpleInput.getInt("\nPour commencer la partie, tapez 1 : ");
			efface();
			if ( debut == 1 ) {
				start = true;
			}
		} while ( debut != 1);

		return start;
	}

/**
 * Affiche le plateau avec les coups valides signalés par des astérisques (*).
 *
 * Les cases où le joueur peut jouer sont indiquées pour faciliter le choix.
 *
 * @param plateau le plateau de jeu.
 * @param joueur le pion du joueur actuel ('x' ou 'o').
 */
	void afficherPlateauAvecCoups(char[][] plateau, char joueur) {

	    final String RESET = "\u001B[0m";
	    int n = plateau.length;

	    // --- Affichage des numéros de colonnes ---

	    System.out.print("    ");
	    for (int col = 0; col < n; col++) {
	        if (col < 10) {
	            System.out.print(couleurP + " " + col + "  ");
	        } else {
	            System.out.print(couleurP + " " + col + " ");
	        }
	    }
	    System.out.println();

	    // --- Affichage du plateau avec coups valides ---

	    for (int lig = 0; lig < n; lig++) {
	        if (lig < 10) {	 	// Numéro de ligne
	            System.out.print(couleurP + " " + lig + " ");
	        } else {
	            System.out.print(couleurP + lig + " ");
			}
	        for (int col = 0; col < n; col++) {
	            char c = plateau[lig][col];
	            String symbole;

	            if (c == 'x') {
	                symbole = couleurX + "x" + RESET;
	            } else if (c == 'o') {
	                symbole = couleurO + "o" + RESET;
	            } else {
	                if (coupValide(plateau, lig, col, joueur)) {	// case vide : on teste si le coup est valide
	                    symbole = couleurP + "*" + RESET;
	                } else {
	                    symbole = couleurP + " " + RESET;
	                }
	            }
	            System.out.print(couleurP + "| " + symbole + " ");
	        }
	        System.out.println(couleurP + "|" + RESET);
	    }
	    System.out.println("\nAu tour du joueur " + quiJoue);
	    System.out.print("\nLes symboles * sont les cases ou vous pouvez jouer");
	}

/**
 * Change le joueur courant.
 *
 * Alterne entre pionJoueur1 et pionJoueur2,
 * et met à jour la variable quiJoue.
 *
 * @param joueurInitial le pion du joueur actuel.
 * @return le pion du joueur suivant.
 */
	char changeJoueur(char joueurInitial) {

		char joueurSuivant;

		if (joueurInitial == pionJoueur1) {
			joueurSuivant = pionJoueur2;
			quiJoue = 1;
		} else {
			joueurSuivant = pionJoueur1;
			quiJoue = 2;
		}
		return joueurSuivant;
	}

/**
 * Permet au joueur d’ajouter un pion sur le plateau.
 *
 * Vérifie la validité du coup, demande à l’utilisateur les coordonnées
 * tant que le coup n’est pas correct, puis applique les retournements.
 *
 * @param plateau le plateau de jeu.
 * @param joueur le pion du joueur actuel.
 */
	void ajoutePionReversi(char[][] plateau, char joueur) {

		int lg = -1;
		int col = -1;
		boolean coupValide = false;

		while (!coupValide) {
			lg = SimpleInput.getInt("\n\nEntrez la ligne : ");
			col = SimpleInput.getInt("Entrez la colonne : ");

			if (lg >= 0 && lg < plateau.length && col >= 0 && col < plateau[0].length) {
				if (plateau[lg][col] == ' ') {
					if (coupRetournePions(plateau, lg, col, joueur)) {		// Vérifie si le coup retourne au moins un pion adverse
						coupValide = true;
					} else {
						System.out.println("Ce coup ne retourne aucun pion adverse. Choisissez une autre case.");
					}
				} else {
					System.out.println("Case deja occupee.");
				}
			} else {
				System.out.println("Coordonnees hors du plateau.");
			}
		}

		plateau[lg][col] = joueur; 	// Place le pion
		retournePions(plateau, lg, col, joueur);	// Retourne les pions adverses
		afficherPlateau(plateau);	// Affiche le plateau
	}

/**
 * Retourne les pions adverses selon les règles du Reversi.
 *
 * Recherche dans les 8 directions autour du coup joué
 * et retourne tous les pions adverses encadrés.
 *
 * @param plateau le plateau de jeu.
 * @param lg ligne du pion joué.
 * @param col colonne du pion joué.
 * @param joueur le pion du joueur qui vient de jouer.
 */
	void retournePions(char[][] plateau, int lg, int col, char joueur) {

		char adversaire;
		int[][] directions = { {-1, 0}, {1, 0}, {0, -1}, {0, 1}, {-1, -1}, {-1, 1}, {1, -1}, {1, 1} };

		if (joueur == pionJoueur1) {
			adversaire = pionJoueur2;
		} else {
			adversaire = pionJoueur1;
		}

		for (int d = 0; d < directions.length; d++) {

			int dLg = directions[d][0];
			int dCol = directions[d][1];
			int i = lg + dLg;
			int j = col + dCol;

			boolean trouveAdversaire = false;
			boolean finTrouvee = false;

			while (i >= 0 && i < plateau.length && j >= 0 && j < plateau[0].length && !finTrouvee) {
				if (plateau[i][j] == adversaire) {
					trouveAdversaire = true;
					i += dLg;
					j += dCol;
				} else if (plateau[i][j] == joueur) {
					if (trouveAdversaire) {
						finTrouvee = true;
					} else {
						i = -1;
					}
				} else {
					i = -1;
				}
			}

			if (finTrouvee) {
				int retourI = lg + dLg;
				int retourJ = col + dCol;
				while (retourI != i || retourJ != j) {
					plateau[retourI][retourJ] = joueur;
					retourI += dLg;
					retourJ += dCol;
				}
			}
		}
	}
/**
 * Vérifie si un coup à la position spécifiée retourne au moins un pion adverse.
 *
 * @param plateau Le plateau de jeu sous forme de tableau 2D de caractères.
 * @param lg La ligne sur laquelle le joueur souhaite jouer.
 * @param col La colonne sur laquelle le joueur souhaite jouer.
 * @param joueur Le caractère représentant le joueur actuel.
 * @return true si le coup est valide et retourne au moins un pion adverse, false sinon.
 */
	boolean coupRetournePions(char[][] plateau, int lg, int col, char joueur) {

		char adversaire;
		int[][] directions = { {-1, 0}, {1, 0}, {0, -1}, {0, 1}, {-1, -1}, {-1, 1}, {1, -1}, {1, 1} };
		boolean coupValide = false;

		if (joueur == pionJoueur1) {
			adversaire = pionJoueur2;
		} else {
			adversaire = pionJoueur1;
		}

		for (int d = 0; d < directions.length; d++) {

			int dLg = directions[d][0];
			int dCol = directions[d][1];
			int i = lg + dLg;
			int j = col + dCol;
			boolean trouveAdversaire = false;
			boolean finTrouvee = false;

			while (i >= 0 && i < plateau.length && j >= 0 && j < plateau[0].length && !finTrouvee) {
				if (plateau[i][j] == adversaire) {
					trouveAdversaire = true;
					i += dLg;
					j += dCol;
				} else if (plateau[i][j] == joueur) {
					if (trouveAdversaire) {
						finTrouvee = true;
						coupValide = true;
					} else {
						i = -1; 	// sortie forcée
					}
				} else {
					i = -1; 	// case vide → sortie forcée
				}
			}
		}

		return coupValide;
	}
/**
 * Démarre le jeu, gère les modes solo ou deux joueurs et alterne les tours.
 */
	void Jeu () {

		accueil();
        couleur();
        choixMode();
		choixCommence();
        choixPion();

	if (mode == 1) { // Mode solo contre bot
		char joueur = tourJoueur();
		char[][] plateau = plateau();
		afficherPlateau(plateau);
		Start();

		boolean finPartie = false;
		while (!estRempli(plateau) && !finPartie) {
			boolean joueurActuelPeutJouer = peutJouer(plateau, joueur);
			char joueurSuivant = changeJoueur(joueur);
			boolean joueurSuivantPeutJouer = peutJouer(plateau, joueurSuivant);

			if (!joueurActuelPeutJouer && !joueurSuivantPeutJouer) {
				finPartie = true;
			} else {
				if (joueurActuelPeutJouer) {
					if (quiJoue == 2) {
						jeuBot(plateau, joueur);
					} else {
						afficherPlateauAvecCoups(plateau, joueur);
						ajoutePionReversi(plateau, joueur);
					}
				} else {
					System.out.println("Le joueur " + quiJoue + " ne peut pas jouer, tour passé.");
				}
				joueur = joueurSuivant;
				efface();
			}
		}
		gagnant(plateau);
	} else { // Mode duo entre deux joueurs humains
		char joueur = tourJoueur();
		char[][] plateau = plateau();
		afficherPlateau(plateau);
		Start();

		boolean finPartie = false;
		while (!estRempli(plateau) && !finPartie) {
			boolean joueurActuelPeutJouer = peutJouer(plateau, joueur);
			char joueurSuivant = changeJoueur(joueur);
			boolean joueurSuivantPeutJouer = peutJouer(plateau, joueurSuivant);

			if (!joueurActuelPeutJouer && !joueurSuivantPeutJouer) {
				finPartie = true;
			} else {
				if (joueurActuelPeutJouer) {
					afficherPlateauAvecCoups(plateau, joueur);
					ajoutePionReversi(plateau, joueur);
				} else {
					System.out.println("Le joueur " + quiJoue + " ne peut pas jouer, tour passé.");
				}
				joueur = joueurSuivant;
				efface();
			}
		}
		gagnant(plateau);
	}
}


/**
 * Vérifie si le plateau est entièrement rempli.
 *
 * @param plateau Le plateau de jeu sous forme de tableau 2D de caractères.
 * @return true si toutes les cases sont occupées, false sinon.
 */

	boolean estRempli(char[][] plateau) {
		boolean rempli = true;

		for (int i = 0; i < plateau.length; i++) {
			for (int j = 0; j < plateau[i].length; j++) {
				if (plateau[i][j] == ' ') {
					rempli = false;
				}
			}
		}

		return rempli;
	}
/**
 * Fait jouer le bot en choisissant un coup valide aléatoire et en retournant les pions adverses.
 *
 * @param plateau Le plateau de jeu sous forme de tableau 2D de caractères.
 * @param joueur Le caractère représentant le joueur bot.
 */

	void jeuBot (char[][] plateau, char joueur) {
		int lg = (int) (Math.random() * plateau.length);
		int col = (int) (Math.random() * plateau.length);
		boolean coupValide = false;

		while (!coupValide) {

			lg = (int) (Math.random() * plateau.length);
			col = (int) (Math.random() * plateau.length);

			if (lg >= 0 && lg < plateau.length && col >= 0 && col < plateau[0].length) {
				if (plateau[lg][col] == ' ') {
					// Vérifie si le coup retourne au moins un pion adverse
					if (coupRetournePions(plateau, lg, col, joueur)) {
						coupValide = true;
					} else {
						lg = (int) (Math.random() * plateau.length);
						col = (int) (Math.random() * plateau.length);
					}
				} else {
					lg = (int) (Math.random() * plateau.length);
					col = (int) (Math.random() * plateau.length);
				}
			}
		}

		plateau[lg][col] = joueur;	// Place le pion
		retournePions(plateau, lg, col, joueur);	// Retourne les pions adverses
		afficherPlateau(plateau);	// Affiche le plateau
	}
/**
 * Affiche le gagnant du jeu en ASCII en couleur rouge.
 *
 * Sert d’écran de fin du jeux
 */
		void gagnant(char [][] plateau) {

		int x = 0;
		int o = 0;

			for (int i = 0; i < plateau.length; i++) {
				for (int j = 0; j < plateau[i].length; j++) {
					if(plateau[i][j] == 'x') {
						x ++;
					}
					if(plateau[i][j] == 'o') {
						o ++;
					}
				}
			}
		if (x > o) {
			System.out.println(couleurX);
			System.out.println("        GGGGGGGGGGGGG                                                                                                   tttt               XXXXXXX       XXXXXXX");
			System.out.println("     GGG::::::::::::G                                                                                                ttt:::t               X:::::X       X:::::X");
			System.out.println("   GG:::::::::::::::G                                                                                                t:::::t               X:::::X       X:::::X");
			System.out.println("  G:::::GGGGGGGG::::G                                                                                                t:::::t               X::::::X     X::::::X");
			System.out.println(" G:::::G       GGGGGG  aaaaaaaaaaaaa     ggggggggg   gggggnnnn  nnnnnnnn      aaaaaaaaaaaaa  nnnn  nnnnnnnn    ttttttt:::::ttttttt         XXX:::::X   X:::::XXX");
			System.out.println("G:::::G                a::::::::::::a   g:::::::::ggg::::gn:::nn::::::::nn    a::::::::::::a n:::nn::::::::nn  t:::::::::::::::::t            X:::::X X:::::X   ");
			System.out.println("G:::::G                aaaaaaaaa:::::a g:::::::::::::::::gn::::::::::::::nn   aaaaaaaaa:::::an::::::::::::::nn t:::::::::::::::::t             X:::::X:::::X    ");
			System.out.println("G:::::G    GGGGGGGGGG           a::::ag::::::ggggg::::::ggnn:::::::::::::::n           a::::ann:::::::::::::::ntttttt:::::::tttttt              X:::::::::X     ");
			System.out.println("G:::::G    G::::::::G    aaaaaaa:::::ag:::::g     g:::::g   n:::::nnnn:::::n    aaaaaaa:::::a  n:::::nnnn:::::n      t:::::t                    X:::::::::X     ");
			System.out.println("G:::::G    GGGGG::::G  aa::::::::::::ag:::::g     g:::::g   n::::n    n::::n  aa::::::::::::a  n::::n    n::::n      t:::::t                   X:::::X:::::X    ");
			System.out.println("G:::::G        G::::G a::::aaaa::::::ag:::::g     g:::::g   n::::n    n::::n a::::aaaa::::::a  n::::n    n::::n      t:::::t                  X:::::X X:::::X   ");
			System.out.println(" G:::::G       G::::Ga::::a    a:::::ag::::::g    g:::::g   n::::n    n::::na::::a    a:::::a  n::::n    n::::n      t:::::t    tttttt     XXX:::::X   X:::::XXX");
			System.out.println("  G:::::GGGGGGGG::::Ga::::a    a:::::ag:::::::ggggg:::::g   n::::n    n::::na::::a    a:::::a  n::::n    n::::n      t::::::tttt:::::t     X::::::X     X::::::X");
			System.out.println("   GG:::::::::::::::Ga:::::aaaa::::::a g::::::::::::::::g   n::::n    n::::na:::::aaaa::::::a  n::::n    n::::n      tt::::::::::::::t     X:::::X       X:::::X");
			System.out.println("     GGG::::::GGG:::G a::::::::::aa:::a gg::::::::::::::g   n::::n    n::::n a::::::::::aa:::a n::::n    n::::n        tt:::::::::::tt     X:::::X       X:::::X");
			System.out.println("        GGGGGG   GGGG  aaaaaaaaaa  aaaa   gggggggg::::::g   nnnnnn    nnnnnn  aaaaaaaaaa  aaaa nnnnnn    nnnnnn          ttttttttttt       XXXXXXX       XXXXXXX");
			System.out.println("                                                 g:::::g                                                                                                      ");
			System.out.println("                                     gggggg      g:::::g                                                                                                       ");
			System.out.println("                                     g:::::gg   gg:::::g                                                                                                       ");
			System.out.println("                                      g::::::ggg:::::::g                                                                                                       ");
			System.out.println("                                       gg:::::::::::::g                                                                                                        ");
			System.out.println("                                         ggg::::::ggg                                                                                                          ");
			System.out.println("                                           gggggg                                                                                                             ");
			System.out.println("\u001B[0m");
		}
		if (x < o) {
			System.out.println(couleurO);
			System.out.println("        GGGGGGGGGGGGG                                                                                                   tttt                    OOOOOOOOO");
			System.out.println("     GGG::::::::::::G                                                                                                ttt:::t                  OO:::::::::OO   ");
			System.out.println("   GG:::::::::::::::G                                                                                                t:::::t                OO:::::::::::::OO ");
			System.out.println("  G:::::GGGGGGGG::::G                                                                                                t:::::t               O:::::::OOO:::::::O");
			System.out.println(" G:::::G       GGGGGG  aaaaaaaaaaaaa     ggggggggg   gggggnnnn  nnnnnnnn      aaaaaaaaaaaaa  nnnn  nnnnnnnn    ttttttt:::::ttttttt         O::::::O   O::::::O");
			System.out.println("G:::::G                a::::::::::::a   g:::::::::ggg::::gn:::nn::::::::nn    a::::::::::::a n:::nn::::::::nn  t:::::::::::::::::t         O:::::O     O:::::O");
			System.out.println("G:::::G                aaaaaaaaa:::::a g:::::::::::::::::gn::::::::::::::nn   aaaaaaaaa:::::an::::::::::::::nn t:::::::::::::::::t         O:::::O     O:::::O");
			System.out.println("G:::::G    GGGGGGGGGG           a::::ag::::::ggggg::::::ggnn:::::::::::::::n           a::::ann:::::::::::::::ntttttt:::::::tttttt         O:::::O     O:::::O");
			System.out.println("G:::::G    G::::::::G    aaaaaaa:::::ag:::::g     g:::::g   n:::::nnnn:::::n    aaaaaaa:::::a  n:::::nnnn:::::n      t:::::t               O:::::O     O:::::O");
			System.out.println("G:::::G    GGGGG::::G  aa::::::::::::ag:::::g     g:::::g   n::::n    n::::n  aa::::::::::::a  n::::n    n::::n      t:::::t               O:::::O     O:::::O");
			System.out.println("G:::::G        G::::G a::::aaaa::::::ag:::::g     g:::::g   n::::n    n::::n a::::aaaa::::::a  n::::n    n::::n      t:::::t               O:::::O     O:::::O");
			System.out.println(" G:::::G       G::::Ga::::a    a:::::ag::::::g    g:::::g   n::::n    n::::na::::a    a:::::a  n::::n    n::::n      t:::::t    tttttt     O::::::O   O::::::O");
			System.out.println("  G:::::GGGGGGGG::::Ga::::a    a:::::ag:::::::ggggg:::::g   n::::n    n::::na::::a    a:::::a  n::::n    n::::n      t::::::tttt:::::t     O:::::::OOO:::::::O");
			System.out.println("   GG:::::::::::::::Ga:::::aaaa::::::a g::::::::::::::::g   n::::n    n::::na:::::aaaa::::::a  n::::n    n::::n      tt::::::::::::::t      OO:::::::::::::OO ");
			System.out.println("     GGG::::::GGG:::G a::::::::::aa:::a gg::::::::::::::g   n::::n    n::::n a::::::::::aa:::a n::::n    n::::n        tt:::::::::::tt        OO:::::::::OO   ");
			System.out.println("        GGGGGG   GGGG  aaaaaaaaaa  aaaa   gggggggg::::::g   nnnnnn    nnnnnn  aaaaaaaaaa  aaaa nnnnnn    nnnnnn          ttttttttttt            OOOOOOOOO     ");
			System.out.println("                                                 g:::::g                                                                                                      ");
			System.out.println("                                     gggggg      g:::::g                                                                                                       ");
			System.out.println("                                     g:::::gg   gg:::::g                                                                                                       ");
			System.out.println("                                      g::::::ggg:::::::g                                                                                                       ");
			System.out.println("                                       gg:::::::::::::g                                                                                                        ");
			System.out.println("                                         ggg::::::ggg                                                                                                          ");
			System.out.println("                                           gggggg                                                                                                             ");
			System.out.println("\u001B[0m");
		}
		System.out.println("Fin de partie !");
		System.out.println("Joueur x = "+ x +" pions | Joueur o = "+ o+ " pions");
	}
/**
 * Vérifie si un joueur peut effectuer un coup valide sur le plateau.
 *
 * Cette méthode parcourt le plateau de jeu et retourne true dès qu'un
 * coup valide pour le joueur spécifié est trouvé. Si aucun coup valide
 * n'est possible, elle retourne false.
 *
 * @param plateau Le plateau de jeu représenté par un tableau 2D de caractères.
 * @param joueur  Le caractère représentant le joueur dont on vérifie la possibilité de jouer.
 * @return true si le joueur peut effectuer au moins un coup valide, false sinon.
 */
	boolean peutJouer(char[][] plateau, char joueur) {
		boolean possible = false;
		for (int i = 0; i < plateau.length && !possible; i++) {
			for (int j = 0; j < plateau[i].length && !possible; j++) {
				possible = coupValide(plateau, i, j, joueur);
			}
		}
		return possible;
	}
}
