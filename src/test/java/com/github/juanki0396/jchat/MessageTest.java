package com.github.juanki0396.jchat;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class MessageTest {

    private static SecretKey generateAES() throws Exception {
        KeyGenerator keyPairGenerator = KeyGenerator.getInstance("AES");
        keyPairGenerator.init(256);
        return keyPairGenerator.generateKey();
    }

    private static Message getNewMessage() {
        return new Message(123, 124, "Hello World");
    }

    /**
     * Rigorous Test :-)
     */
    @Test
    public void checkMessageEncryption() throws Exception {

    }
}
