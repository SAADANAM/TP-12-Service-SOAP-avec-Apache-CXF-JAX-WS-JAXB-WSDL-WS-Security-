package com.acme.cxf;

import com.acme.cxf.impl.HelloServiceImpl;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;

public class Server {
    public static void main(String[] args) {
        String serviceAddress = "http://localhost:8080/services/hello";

        JaxWsServerFactoryBean serverFactory = new JaxWsServerFactoryBean();
        serverFactory.setServiceClass(HelloServiceImpl.class);
        serverFactory.setAddress(serviceAddress);

        serverFactory.create();

        System.out.println("Serveur (non sécurisé) démarré.");
        System.out.println("WSDL disponible à : " + serviceAddress + "?wsdl");
    }
}