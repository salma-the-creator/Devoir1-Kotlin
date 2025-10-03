package devoir1.ex2

fun main() {
    println("parc")
    val parc = ParcAutomobile()

    val v1 = Voiture("AA-123-BB", "Toyota", "Corolla", 50000, 4, "Essence")
    val v2 = Moto("MC-987-ZX", "Yamaha", "MT-07", 12000, 689)
    val v3 = Voiture("CC-456-DD", "Renault", "Clio", 30000, 5, "Diesel")

    parc.ajouterVehicule(v1)
    parc.ajouterVehicule(v2)
    parc.ajouterVehicule(v3)

    val c1 = Conducteur("Amine", "Khalid", "P1234567")
    val c2 = Conducteur("Sara", "Lahcen", "P7654321")

    parc.afficherVehiculesDisponibles()

    try {
        val res1 = parc.reserverVehicule("AA-123-BB", c1, "2025-10-05", "2025-10-07")
        parc.afficherReservations()

        res1.cloturerReservation(50200)
    } catch (e: Exception) {
        println("Erreur: ${e.message}")
    }

    try {
        parc.reserverVehicule("AA-123-BB", c2, "2025-10-08", "2025-10-09")
    } catch (e: Exception) {
        println("Erreur lors réservation: ${e.message}")
    }

    try {
        parc.reserverVehicule("ZZ-000-XX", c2, "2025-10-10", "2025-10-11")
    } catch (e: Exception) {
        println("Erreur lors réservation: ${e.message}")
    }

    parc.afficherVehiculesDisponibles()
    parc.afficherReservations()
}
