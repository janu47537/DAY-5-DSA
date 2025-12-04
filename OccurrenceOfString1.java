import java.util.*;

public class OccurrenceOfString1 {
    public static void main(String[] args) {
        String str = "mississippi";
        HashSet<Character> set = new HashSet<>();

        for (char ch : str.toCharArray()) {
            if (ch != ' ' && !set.contains(ch)) {
                set.add(ch);

                int count = 0;
                for (char c : str.toCharArray()) {
                    if (c == ch) count++;
                }

                if (count > 1) { 
                    System.out.println(ch);
                }
            }
        }
    }
}
