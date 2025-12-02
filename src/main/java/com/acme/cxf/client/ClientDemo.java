package com.acme.cxf.client;

import com.acme.cxf.api.HelloService;
import javax.xml.namespace.QName;
import jakarta.xml.ws.Service;
import java.net.URL;

public class ClientDemo {
    public static void main(String[] args) throws Exception {

        URL wsdlUrl = new URL("http://localhost:8080/services/hello?wsdl");

        // (Namespace, ServiceName) - Doit correspondre au WSDL généré
        QName serviceQName = new QName("http://api.cxf.acme.com/", "HelloService");

        Service serviceInstance = Service.create(wsdlUrl, serviceQName);
        HelloService servicePort = serviceInstance.getPort(HelloService.class);

        // Premier appel de méthode
        System.out.println("Appel SayHello...");
        System.out.println(servicePort.sayHello("ClientJava"));

        // Deuxième appel de méthode
        System.out.println("\nAppel FindPerson...");
        System.out.println("Nom trouvé : " + servicePort.findPersonById("P-777").getName());
    }
}