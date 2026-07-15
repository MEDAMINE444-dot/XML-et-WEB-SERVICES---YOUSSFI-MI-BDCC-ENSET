package ws;

import jakarta.xml.ws.Endpoint;

public class ServeurJAXWS {
    public static void main(String[] args) {
        // Nous publions le service sur le port 9191
        String url = "http://0.0.0.0:9191/";
        Endpoint.publish(url, new BanqueService()); // Déploiement avec le serveur JaxWS intégré[cite: 1]

        System.out.println("=================================================");
        System.out.println("Le Web Service est déployé avec succès !");
        System.out.println("Adresse du WSDL : " + url + "BanqueWS?wsdl");
        System.out.println("=================================================");
    }
}