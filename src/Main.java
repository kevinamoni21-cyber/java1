import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== MODULE DE VENTE - PHARMACIE ===");
        System.out.println();

        System.out.print("Entrez le nom du produit : ");
        String nomProduit = scanner.nextLine();

        System.out.print("Entrez le prix unitaire du produit : ");
        double prixUnitaire = scanner.nextDouble();

        System.out.print("Entrez la quantité à vendre : ");
        int quantite = scanner.nextInt();

        System.out.print("Entrez le taux de la TVA (en %) : ");
        double tauxTVA = scanner.nextDouble();

        System.out.print("Entrez d'éventuels autres taux en % (0 si aucun) : ");
        double autresTaux = scanner.nextDouble();

        System.out.print("\nConfirmez-vous la vente ? (O/N) : ");
        char confirmation = scanner.next().toUpperCase().charAt(0);

        if (confirmation == 'O') {
            double montantBrut = prixUnitaire * quantite;
            double montantTVA = montantBrut * (tauxTVA / 100);
            double montantAutresTaxes = montantBrut * (autresTaux / 100);
            double montantTotal = montantBrut + montantTVA + montantAutresTaxes;

            System.out.println("\n=======================================================");
            System.out.println("                   FACTURE DE VENTE                    ");
            System.out.println("=======================================================");
            System.out.printf("%-25s : %s%n", "Produit", nomProduit);
            System.out.printf("%-25s : %d%n", "Quantité", quantite);
            System.out.printf("%-25s : %.2f FCFA%n", "Prix Unitaire", prixUnitaire);
            System.out.println("-------------------------------------------------------");
            System.out.printf("%-25s : %.2f FCFA%n", "Montant Brut", montantBrut);
            System.out.printf("%-25s : %.2f%% (%.2f FCFA)%n", "TVA", tauxTVA, montantTVA);
            if (autresTaux > 0) {
                System.out.printf("%-25s : %.2f%% (%.2f FCFA)%n", "Autres Taxes", autresTaux, montantAutresTaxes);
            }
            System.out.println("-------------------------------------------------------");
            System.out.printf("%-25s : %.2f FCFA%n", "MONTANT TOTAL NET", montantTotal);
            System.out.println("=======================================================");
            System.out.println("           Merci pour votre confiance !                ");

        } else {
            System.out.println("\nVente annulée.");
        }

        scanner.close();
    }
}