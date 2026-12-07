/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.testapp;

/**
 *
 * @author Pranav
 */
public interface ReviewClassifier {
     /** Classify one review. Must never throw; return UNKNOWN on failure. */
    ModerationResult classify(int lineNo, String review);

    /** Human-readable name, printed at startup, e.g. "LLM" or "Keyword fallback" */
    String name();
}
