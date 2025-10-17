package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class PhoneBookTest {
    @Test
    public void testAddFirstContact() {
        PhoneBook phoneBook = new PhoneBook();
        int result = phoneBook.add("Alice", "123-456-789");
        assertEquals(1, result);
    }

    @Test
    public void testFindByNumberExisting() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Alice", "123-456-789");
        String result = phoneBook.findByNumber("123-456-789");
        assertEquals("Alice", result);
    }
}