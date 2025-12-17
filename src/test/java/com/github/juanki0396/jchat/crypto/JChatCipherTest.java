package com.github.juanki0396.jchat.crypto;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.security.SecureRandom;
import java.util.Arrays;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

import org.junit.jupiter.api.Test;

public class JChatCipherTest {

    private static SecretKey generateAESKey() throws Exception {
        KeyGenerator keyPairGenerator = KeyGenerator.getInstance("AES");
        keyPairGenerator.init(256);
        return keyPairGenerator.generateKey();
    }

    private static IvParameterSpec generateIvForAES() {
        SecureRandom randomSecureRandom = new SecureRandom();
        byte[] iv = new byte[16];
        randomSecureRandom.nextBytes(iv);
        return new IvParameterSpec(iv);
    }

    @Test
    public void AESCriptoWorks() throws Exception {
        SecretKey k = generateAESKey();
        IvParameterSpec iv = generateIvForAES();

        byte[] plainTxt = "El cifrado AES (Advanced Encryption Standard) es uno de los algoritmos de cifrado simétrico más utilizados y reconocidos en el mundo de la seguridad informática. Fue establecido como estándar por el Instituto Nacional de Estándares y Tecnología de los Estados Unidos (NIST) en el año 2001, con el objetivo de reemplazar al antiguo algoritmo DES, que ya no ofrecía un nivel de seguridad suficiente frente al avance de la capacidad computacional. AES es un algoritmo de cifrado por bloques, lo que significa que procesa la información en bloques de tamaño fijo. En el caso de AES, cada bloque tiene un tamaño de 128 bits, independientemente del tamaño de la clave utilizada. Las claves pueden ser de 128, 192 o 256 bits, y a mayor longitud de clave, mayor es el nivel de seguridad ofrecido. Estas variantes suelen denominarse AES-128, AES-192 y AES-256, siendo esta última la más robusta y utilizada en entornos donde la seguridad es crítica. El funcionamiento interno de AES se basa en una serie de rondas de transformación que se aplican al bloque de datos original. El número de rondas depende del tamaño de la clave: 10 rondas para claves de 128 bits, 12 para 192 bits y 14 para 256 bits. Cada ronda incluye varias operaciones matemáticas y lógicas, como la sustitución de bytes (SubBytes), el desplazamiento de filas (ShiftRows), la mezcla de columnas (MixColumns) y la adición de una subclave derivada de la clave principal (AddRoundKey). Estas operaciones están diseñadas para garantizar la confusión y difusión de la información, principios fundamentales en criptografía."
                .getBytes();

        byte[] cipherText = JChatCipher.AESencrypt(plainTxt, k, iv);

        assertFalse(Arrays.equals(plainTxt, cipherText));

        byte[] decryptTxt = JChatCipher.AESdecrypt(cipherText, k, iv);

        assertArrayEquals(plainTxt, decryptTxt);

    }
}
