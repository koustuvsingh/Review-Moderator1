/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testapp;

/**
 *
 * @author Pranav
 */

import java.util.List;

public class KeywordClassifier implements ReviewClassifier {

    private static final List<String> TOXIC_WORDS = List.of("idiot", "stupid", "hate you");
    private static final List<String> SPAM_WORDS  = List.of("buy now", "click here", "promo code");

    @Override
    public String name() {
        return "Keyword fallback (offline)";
    }

    @Override
    public ModerationResult classify(int lineNo, String review) {
        // TODO Phase 3: check TOXIC_WORDS, then URLs, then SPAM_WORDS
        return new ModerationResult(lineNo, review, Label.SAFE, 0.5, "Not implemented yet");
    }
}