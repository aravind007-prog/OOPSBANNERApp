import java.util.HashMap;
import java.util.Map;

class CharacterPattern {
    private final String[] pattern;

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

        // 1️⃣ Map of reusable letter patterns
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

        // 2️⃣ Word to print (can change anytime)
        String word = "OOPS";

        // 3️⃣ Loop over each line of the banner
        int height = patterns.get('O').getHeight(); // all letters have same height
        for (int line = 0; line < height; line++) {
            StringBuilder sb = new StringBuilder();
            for (char c : word.toCharArray()) {
                CharacterPattern cp = patterns.get(c);
                sb.append(cp.getLine(line)).append("   "); // spacing between letters
            }
            System.out.println(sb.toString());
        }
    }
}