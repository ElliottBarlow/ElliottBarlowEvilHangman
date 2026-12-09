import java.util.*;

public class HangmanManager {
	
	private Set<String> words;
	private int length;
	private int guessesLeft;
	private Set<Character> guesses;
	
	public HangmanManager(Collection<String> dictionary, int length, int max) {
		if (length < 1 || max < 0) {
			throw new IllegalArgumentException();
		}
		words = new TreeSet<>();
		for (String word: dictionary) {
			if (word.length() == length) {
				words.add(word);
			}
		}
		this.length = length;
		this.guessesLeft = max;
		this.guesses = new TreeSet<Character>();
	}
	
	public Set<String> words() {
		return words;
	}
	
	public int guessesLeft() {
		return guessesLeft;
	}
	
	public Set<Character> guesses() {
		return guesses;
	}
	
	public String pattern() {
		return "";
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
			String pattern = makePattern(word);
			
			// Add it to the map or add to an existing one if there is one it already fits
			
		}
			
		
		// Find out which pattern leaves the most words by iterating
		
		// 
		// Take one guess away if no char in word
		// Return amount of chars in that pattern
		
		return 0;
		
	}
	
	public static String makePattern(String word) {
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
	
}
