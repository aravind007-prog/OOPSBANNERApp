import java.util.HashMap;
import java.util.Map;

class CharacterPattern {
    private String[] pattern;

    public CharacterPattern(String[] pattern) {
        this.pattern = pattern;
    }

    public String getLine(int lineNumber) {
        return pattern[lineNumber];
    }

    public int getHeight() {
        return pattern.length;
    }
}

public class OOPSBannerApp {
    public static void main(String[] args) {

        // Step 1: Create character patterns
        Map<Character, CharacterPattern> patterns = new HashMap<>();
        patterns.put('O', new CharacterPattern(new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        }));

        patterns.put('P', new CharacterPattern(new String[]{
                "****** ",
                "*     *",
                "*     *",
                "****** ",
                "*      ",
                "*      "
        }));

        patterns.put('S', new CharacterPattern(new String[]{
                " ***** ",
                "*     *",
                "*      ",
                " ***** ",
                "      *",
                " ***** "
        }));

        // Step 2: The word to print
        String word = "OOPS";

        // Step 3: Loop through each line of the banner
        int height = patterns.get('O').getHeight(); // all letters have same height
        for (int line = 0; line < height; line++) {
            StringBuilder sb = new StringBuilder();
            for (char c : word.toCharArray()) {
                CharacterPattern cp = patterns.get(c);
                sb.append(cp.getLine(line)).append("   "); // space between letters
            }
            System.out.println(sb.toString());
        }
    }
}