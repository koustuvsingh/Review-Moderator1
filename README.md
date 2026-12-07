# E-Commerce Review Moderator

Java console app that reads a batch of product reviews, uses the Google Gemini API
to classify each one as SAFE, SPAM or TOXIC, and writes flagged reviews to `quarantine.log`.
Safe reviews go to `approved.txt`.

## Tech
Java 25 · Maven · Gson · Java HttpClient · Gemini API (gemini-3.5-flash-lite)

## How to run
1. Get a Gemini API key from https://aistudio.google.com
2. Set it as an environment variable named `LLM_API_KEY`
3. Open the project in NetBeans and press F6
4. Results: `quarantine.log` (flagged) and `approved.txt` (safe)



Guide: Prof. Santosh Ananda, Associate Professor
