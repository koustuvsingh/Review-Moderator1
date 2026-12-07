/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package com.mycompany.testapp;

/**
 *
 * @author Pranav
 */
public record ModerationResult(int lineNo,          // which line in reviews.txt, so moderators can trace it
        String review,       // the original text
        Label label,         // SAFE / SPAM / TOXIC / UNKNOWN
        double confidence,   // 0.0 to 1.0, how sure the model is
        String reason        // short explanation, e.g. "personal insult"
        ){
}
