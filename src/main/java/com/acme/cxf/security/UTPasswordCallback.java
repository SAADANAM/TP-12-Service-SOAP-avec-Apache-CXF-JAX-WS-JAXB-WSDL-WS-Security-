package com.acme.cxf.security;

import org.apache.wss4j.common.ext.WSPasswordCallback;
import javax.security.auth.callback.*;
import java.io.IOException;
import java.util.Map;

public class UTPasswordCallback implements CallbackHandler {

    private final Map<String,String> userCredentials;

    public UTPasswordCallback(Map<String,String> userCredentials) {
        this.userCredentials = userCredentials;
    }

    @Override
    public void handle(Callback[] callbacks) throws IOException, UnsupportedCallbackException {
        for (Callback callbackItem : callbacks) {
            if (callbackItem instanceof WSPasswordCallback passwordCallback) {

                // Récupération du mot de passe pour l'identifiant (username) fourni
                String userPassword = userCredentials.get(passwordCallback.getIdentifier());

                if (userPassword != null) {
                    passwordCallback.setPassword(userPassword);
                    return; // Mot de passe correctement défini
                }
            }
        }
    }
}