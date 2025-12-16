package com.github.juanki0396.jchat;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.security.KeyPair;
import java.security.KeyPairGenerator;

import javax.crypto.Cipher;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class MessageTest {

    private static KeyPair generateSHA256KeyPair() throws Exception {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("SHA-256");
        keyPairGenerator.initialize(3072);
        return keyPairGenerator.generateKeyPair();
    }

    private static Message getNewMessage() {
        return new Message(123, 124, "Hello World");
    }

    /**
     * Rigorous Test :-)
     */
    @Test
    public void checkMessageEncryption() throws Exception {
        KeyPair keyPair = generateSHA256KeyPair();
        Cipher cipher = Cipher.getInstance("SHA-256");
        cipher.init(Cipher.ENCRYPT_MODE, keyPair.getPublic());

        Message m = getNewMessage();
        String content = m.getContent();

        String ciphContent = new String(cipher.doFinal(content.getBytes()));
        Message ciphMsg = m.encrypt(keyPair.getPublic());
        assertTrue(ciphContent.equals(ciphMsg.getContent()));

    }
}
