/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.mycompany.testapp;

/**
 *
 * @author Pranav
 */
public enum Label {
      SAFE, SPAM, TOXIC, UNKNOWN;

    /** true for anything that should NOT be published */
    public boolean isFlagged() {
        return this != SAFE;
    }

    /** Converts text like "toxic" or " Spam " to a Label. Anything weird becomes UNKNOWN. */
    public static Label parse(String raw) {
        if (raw == null) return UNKNOWN;
        try {
            return Label.valueOf(raw.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return UNKNOWN;
        }
    }
}
