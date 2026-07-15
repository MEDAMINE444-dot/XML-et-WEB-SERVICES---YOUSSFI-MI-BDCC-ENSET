package org.example;

import ws.BanqueService;
import ws.BanqueWS;
import ws.Compte;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. Initialisation du Stub (Proxy)
        BanqueWS service = new BanqueWS();
        BanqueService stub = service.getBanqueServicePort();

        System.out.println("=================================================");
        System.out.println("          DÉBUT DU TEST CLIENT SOAP              ");
        System.out.println("=================================================");

        // 2. Test de la conversion[cite: 1]
        double montantEuro = 100.0;
        double resultatDh = stub.conversionEuroToDh(montantEuro);
        System.out.println("[1] " + montantEuro + " € = " + resultatDh + " DH");

        // 3. Test de récupération d'un compte unique[cite: 1]
        Compte cp = stub.getCompte(1);
        System.out.println("[2] Compte Code : " + cp.getCode() + " | Solde : " + cp.getSolde() + " DH");

        // 4. Test de récupération de la liste des comptes[cite: 1]
        System.out.println("[3] Liste des comptes :");
        List<Compte> liste = stub.getComptes();
        for (Compte c : liste) {
            System.out.println("   - Compte N°" + c.getCode() + " | Solde : " + c.getSolde() + " DH");
        }

        System.out.println("=================================================");
    }
}