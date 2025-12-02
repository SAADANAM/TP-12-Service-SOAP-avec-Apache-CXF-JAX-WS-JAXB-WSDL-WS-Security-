package com.acme.cxf;

import com.acme.cxf.impl.HelloServiceImpl;
import com.acme.cxf.security.UTPasswordCallback;
import org.apache.cxf.endpoint.Server;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;
import java.util.HashMap;
import java.util.Map;

public class SecureServer {
    public static void main(String[] args) {

        // 1. Configuration de l'intercepteur WSS4J (IN)
        Map<String,Object> inboundProperties = new HashMap<>();

        // Action : Attendre un UsernameToken
        inboundProperties.put("action", "UsernameToken");

        // Type de mot de passe : Texte en clair
        inboundProperties.put("passwordType", "PasswordText");

        // Callback pour vérifier le couple utilisateur/mot de passe
        // Utilisateur 'student' avec mot de passe 'secret123' codé en dur
        inboundProperties.put("passwordCallbackRef", new UTPasswordCallback(Map.of("student","secret123")));

        WSS4JInInterceptor securityInterceptor = new WSS4JInInterceptor(inboundProperties);

        // 2. Publication du service
        JaxWsServerFactoryBean serverFactory = new JaxWsServerFactoryBean();
        serverFactory.setServiceClass(HelloServiceImpl.class);
        serverFactory.setAddress("http://localhost:8080/services/hello-secure");

        Server serverInstance = serverFactory.create();

        // 3. Ajout de l'intercepteur de sécurité au point d'accès (endpoint)
        serverInstance.getEndpoint().getInInterceptors().add(securityInterceptor);

        System.out.println("Serveur (SÉCURISÉ) démarré.");
        System.out.println("Secure WSDL: http://localhost:8080/services/hello-secure?wsdl");
    }
}