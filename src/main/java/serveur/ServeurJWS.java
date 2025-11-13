package serveur;

import jakarta.xml.ws.Endpoint;
import service.Calculatrice;

public class ServeurJWS {
    public static void main(String[] args) {
        // URL où le service sera accessible
        String url = "http://localhost:8080/calculatrice";

        // Publie le service
        Endpoint.publish(url, new Calculatrice());

        System.out.println("Service publié à : " + url + "?wsdl");
    }
}
