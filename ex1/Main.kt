package devoir1.ex1

fun main() {
    println("Bibliotheque ")
    val bibli = Bibliotheque()

    val livre1 = Livre("Clean Code", "Robert C. Martin", "978", 2)
    val livre2 = Livre("Kotlin in Action", "Dmitry Jemerov", "978", 1)
    bibli.ajouterLivre(livre1)
    bibli.ajouterLivre(livre2)

    val user1 = Utilisateur("Amda", "Salma", "salma@example.com", 1)
    val user2 = Utilisateur("Ettaheri", "Nizar", "nizar@example.com", 2)
    bibli.ajouterUtilisateur(user1)
    bibli.ajouterUtilisateur(user2)

    bibli.afficherTousLesLivres()
    user1.emprunterLivre(livre1, "2025-10-01")
    user2.emprunterLivre(livre1, "2025-10-02")
    user2.emprunterLivre(livre2, "2025-10-02")
    user1.afficherEmprunts()
    user2.afficherEmprunts()

    val empruntARetourner = user1.emprunts.firstOrNull()
    empruntARetourner?.retournerLivre("2025-10-10")
    user1.afficherEmprunts()
    bibli.afficherTousLesLivres()

    val recherche = bibli.rechercherLivreParTitre("Clean Code")
    if (recherche != null) println("Livre trouvé : ${recherche.titre}") else println("Livre non trouvé")}