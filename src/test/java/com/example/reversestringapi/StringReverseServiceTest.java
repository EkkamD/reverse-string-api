package com.example.reversestringapi;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class StringReverseServiceTest {

    private final StringReverseService service = new StringReverseService();

    @Test
    void reversesSimpleWord() {
        assertEquals("olleh", service.reverse("hello"));
    }

    @Test
    void reversesSentenceWithSpaces() {
        assertEquals("dlrow olleh", service.reverse("hello world"));
    }

    @Test
    void reversesEmptyStringToItself() {
        assertEquals("", service.reverse(""));
    }

    @Test
    void nullInputReturnsNull() {
        assertNull(service.reverse(null));
    }

    @Test
    void isPalindromeSafe() {
        assertEquals("racecar", service.reverse("racecar"));
    }
}
