package com.example;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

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

    @Test
    public void testFindByNameExisting() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Alice", "123-456-789");
        String result = phoneBook.findByName("Alice");
        assertEquals("123-456-789", result);
    }

    @Test
    public void testFindByNameNonExisting() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Alice", "123-456-789");
        String result = phoneBook.findByName("Bob");
        assertNull(result);
    }

    @Test
    public void testFindByNameEmptyBook() {
        PhoneBook phoneBook = new PhoneBook();
        String result = phoneBook.findByName("Alice");
        assertNull(result);
    }

    @Test
    public void testPrintAllNamesEmpty() {
        PhoneBook phoneBook = new PhoneBook();
        List<String> result = phoneBook.printAllNames();
        assertTrue(result.isEmpty());
    }

    @Test
    public void testPrintAllNamesSingle() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Alice", "123-456-789");
        List<String> result = phoneBook.printAllNames();
        assertEquals(Arrays.asList("Alice"), result);
    }

    @Test
    public void testPrintAllNamesMultipleSorted() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Charlie", "111-111-111");
        phoneBook.add("Alice", "222-222-222");
        phoneBook.add("Bob", "333-333-333");

        List<String> result = phoneBook.printAllNames();
        assertEquals(Arrays.asList("Alice", "Bob", "Charlie"), result);
    }

    @Test
    public void testPrintAllNamesWithDuplicates() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Charlie", "111-111-111");
        phoneBook.add("Alice", "222-222-222");
        phoneBook.add("Bob", "333-333-333");
        phoneBook.add("Alice", "444-444-444");

        List<String> result = phoneBook.printAllNames();
        assertEquals(Arrays.asList("Alice", "Bob", "Charlie"), result);
        assertEquals(3, result.size());
    }
}