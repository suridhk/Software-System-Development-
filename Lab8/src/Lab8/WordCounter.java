package Lab8;

import java.util.HashMap;
import java.util.Map;

/**
 * Counts how many times each unique word occurs in the sentences it is given.
 */
public class WordCounter {

    /**
     * Maps words to their occurrence count.
     */
    private final Map<String, Integer> wordMap = new HashMap<String, Integer>();

    /**
     * Records one occurrence of a word. If the word is new it is inserted
     * with a count of 1, otherwise its existing count is increased by 1.
     *
     * @param word the word to record
     */
    public void addWord(String word) {
        if (wordMap.containsKey(word)) {
            // Already seen: increase the existing count
            wordMap.put(word, wordMap.get(word) + 1);
        } else {
            // First time seen: start the count at 1
            wordMap.put(word, 1);
        }
    }

    /**
     * Splits a sentence into words (separated by spaces) and records
     * each one using {@link #addWord(String)}.
     *
     * @param sentence the sentence to process
     */
    public void addSentence(String sentence) {
        // "\\s+" copes with multiple spaces between words
        String[] words = sentence.trim().split("\\s+");
        for (String word : words) {
            if (!word.isEmpty()) {
                addWord(word);
            }
        }
    }

    /**
     * Displays each word held in the map along with its occurrence count,
     * in the format "word : count".
     */
    public void outputResults() {
        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}