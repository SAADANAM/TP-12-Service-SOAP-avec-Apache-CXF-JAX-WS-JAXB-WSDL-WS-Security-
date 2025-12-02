package com.acme.cxf.impl;

import com.acme.cxf.api.HelloService;
import com.acme.cxf.model.Person;
import jakarta.jws.WebService;

@WebService(
        serviceName = "HelloService",
        portName = "HelloServicePort",
        endpointInterface = "com.acme.cxf.api.HelloService",
        targetNamespace = "http://api.cxf.acme.com/"
)
public class HelloServiceImpl implements HelloService {

    @Override
    public String sayHello(String userName) {
        return "Bonjour, " + (userName == null ? "inconnu" : userName);
    }

    @Override
    public Person findPersonById(String personId) {
        // Simulation d'une recherche dans la base de données
        return new Person(personId, "Ada Lovelace", 36);
    }
}