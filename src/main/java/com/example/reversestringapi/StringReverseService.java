package com.example.reversestringapi;

import org.springframework.stereotype.Service;

/**
 * Small service layer that holds the actual reversal logic, separate from
 * the web/controller layer. Keeping it in its own class makes it easy to
 * unit test without spinning up the whole Spring MVC context.
 */
@Service
public class StringReverseService {

    public String reverse(String input) {
        if (input == null) {
            return null;
        }
        return new StringBuilder(input).reverse().toString();
    }
}
