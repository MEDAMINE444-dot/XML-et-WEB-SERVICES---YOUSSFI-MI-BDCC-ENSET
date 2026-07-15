package ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import metier.Compte;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebService(serviceName = "BanqueWS") // C'est le nom du Web Service qui apparaîtra dans le WSDL
public class BanqueService {

    // Opération 1 : Convertir un montant de l'Euro en DH[cite: 1]
    @WebMethod(operationName = "ConversionEuroToDh")
    public double conversion(@WebParam(name = "montant") double mt) {
        return mt * 11.3;
    }

    // Opération 2 : Consulter un Compte[cite: 1]
    @WebMethod
    public Compte getCompte(@WebParam(name = "code") int code) {
        return new Compte(code, Math.random() * 90000, new Date());
    }

    // Opération 3 : Consulter une liste de comptes[cite: 1]
    @WebMethod
    public List<Compte> getComptes() {
        List<Compte> comptes = new ArrayList<>();
        comptes.add(new Compte(1, Math.random() * 80000, new Date()));
        comptes.add(new Compte(2, Math.random() * 50000, new Date()));
        comptes.add(new Compte(3, Math.random() * 120000, new Date()));
        return comptes;
    }
}