package com.sqa.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

public class ShiftCipherTest {

    private final ShiftCipher cipher = new ShiftCipher();

    // =========================
    // Encryption - Valid
    // =========================
    @ParameterizedTest
    @CsvSource({
            "ABC,0,ABC",
            "ABC,3,DEF",
            "ABC,-3,XYZ",
            "abc,3,DEF"
    })
    void testEncryptValid(String plainText, int key, String expected) {
        assertEquals(expected, cipher.encrypt(plainText, key));
    }

    // Encryption - Null / Empty
    @ParameterizedTest
    @NullSource
    @EmptySource
    void testEncryptNullAndEmpty(String plainText) {
        assertThrows(IllegalArgumentException.class,
                () -> cipher.encrypt(plainText, 3));
    }

    // Encryption - Invalid Characters
    @ParameterizedTest
    @ValueSource(strings = {
            "AB1",
            "AB@",
            "AB C"
    })
    void testEncryptInvalidCharacters(String plainText) {
        assertThrows(IllegalArgumentException.class,
                () -> cipher.encrypt(plainText, 3));
    }

    // =========================
    // Decryption - Valid
    // =========================
    @ParameterizedTest
    @CsvSource({
            "ABC,0,ABC",
            "DEF,3,ABC",
            "XYZ,-3,ABC",
            "def,3,ABC"
    })
    void testDecryptValid(String cipherText, int key, String expected) {
        assertEquals(expected, cipher.decrypt(cipherText, key));
    }

    // Decryption - Null / Empty
    @ParameterizedTest
    @NullSource
    @EmptySource
    void testDecryptNullAndEmpty(String cipherText) {
        assertThrows(IllegalArgumentException.class,
                () -> cipher.decrypt(cipherText, 3));
    }

    // Decryption - Invalid Characters
    @ParameterizedTest
    @ValueSource(strings = {
            "AB1",
            "AB@",
            "AB C"
    })
    void testDecryptInvalidCharacters(String cipherText) {
        assertThrows(IllegalArgumentException.class,
                () -> cipher.decrypt(cipherText, 3));
    }
}