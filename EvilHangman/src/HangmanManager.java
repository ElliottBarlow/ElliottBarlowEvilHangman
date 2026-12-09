import java.util.*;

public class HangmanManager {
	
	private Set<String> words;
	private int length;
	private int guessesLeft;
	private Set<Character> guesses;
	private String fullPattern = "";
	
	public HangmanManager(Collection<String> dictionary, int length, int max) {
		
		// Throw exceptions
		if (length < 1 || max < 0) {
			throw new IllegalArgumentException();
		}
		
		// Adding the dictionary to the set of words
		words = new TreeSet<>();
		
		for (String word: dictionary) {
			if (word.length() == length) {
				words.add(word);
			}
		}
		
		// Initialize the pattern with dashes
		for (int i = 0; i < length; i += 1) {
			fullPattern = fullPattern + "-";
		}
		
		// Add other instance variables
		this.length = length;
		this.guessesLeft = max;
		this.guesses = new TreeSet<Character>();
	}
	
	// Getter for words set
	public Set<String> words() {
		return words;
	}
	
	// Getter for guessesLeft
	public int guessesLeft() {
		return guessesLeft;
	}
	
	// Getter for guesses
	public Set<Character> guesses() {
		return guesses;
	}
	
	// Returns the pattern and throws an exception if the words set is empty
	public String pattern() {
	    if (words.size() == 0) {
	        throw new IllegalStateException();
	    }
	    
	    // Adding spacing between characters
	    String spaced = "";
	    for (int i = 0; i < fullPattern.length(); i++) {
	        spaced = spaced + fullPattern.charAt(i) + " ";
	    }
	    return spaced.trim();
	}
	
	public int record(char guess) {
		
		// Throw exceptions
		if (!(guessesLeft > 0) || words.size() == 0) {
			throw new IllegalStateException();
		}
		
		if (!guesses.add(guess)) {
			throw new IllegalArgumentException();
		}
		
		// Initialize a map<String, ArrayList<String>> fpr patterns
		Map<String, ArrayList<String>> patterns = new TreeMap<>();
		
		// For each word:
		for (String word: words) {
			
			// Create a pattern string for the word
			String pattern = makePattern(word, guess);
			
			// Add it to the map or add to an existing one if there is one it already fits
			addToMap(patterns, pattern, word);
			
		}
			
		// Find out which pattern leaves the most words using iteration
		int largest = 0;
		String bestPattern = "";
		
		for (Map.Entry<String, ArrayList<String>> entry: patterns.entrySet()) {
			
			if (entry.getValue().size() > largest) {
				
				bestPattern = entry.getKey();
				largest = entry.getValue().size();
				
			}
		}
		
		// Update remaining words set
		words = new TreeSet<String>();
		ArrayList<String> validWords = patterns.get(bestPattern);
		for (String word: validWords) { words.add(word); }
		
		// Find amount of chars in pattern,
		// return and update guesses and pattern
		int chars = findChars(bestPattern, guess);
		
		if (chars == 0) { guessesLeft -= 1; }
		
		// Update the pattern for the game
		fullPattern = updatePattern(fullPattern, bestPattern);
		
		return chars;
		
	}
	
	// Creates a pattern given a string word and character guess
	public static String makePattern(String word, char guess) {
		String pattern = "";
		for (int i = 0; i < word.length(); i += 1) {
			if (word.charAt(i) == guess) {
				pattern = pattern + guess;
			} else {
				pattern = pattern + "-";
			}
		}
		return pattern;
	}
	
	// Finds the amount of a given char in a pattern
	public static int findChars(String pattern, char c) {
		int count = 0;
		for (int i = 0; i < pattern.length(); i += 1) {
			if (pattern.charAt(i) == c) {
				count += 1;
			}
		}
		return count;
	}
	
	// Adds the correct words to correct pattern lists
	public static void addToMap(Map<String, ArrayList<String>> patterns, String pattern, String word) {
		if (patterns.containsKey(pattern)) {
			
			// Get ArrayList
			ArrayList<String> valid = patterns.get(pattern);
			// Add the word to the ArrayList
			valid.add(word);
			// Reinsert the ArrayList
			patterns.put(pattern, valid);
			
		} else {
			
			// Create ArrayList
			ArrayList<String> group = new ArrayList<>();
			group.add(word);
			patterns.put(pattern, group);
			
		}
	}
	
	// Merges old pattern with the new one found in record().
	public static String updatePattern(String oldPattern, String pattern) {
		
		String newPattern = "";
		
		for (int i = 0; i < pattern.length(); i += 1) {
			if (pattern.charAt(i) == '-') {
				newPattern = newPattern + oldPattern.charAt(i);
			} else {
				newPattern = newPattern + pattern.charAt(i);
			}
		}
		
		return newPattern;
		
	}
	
}
