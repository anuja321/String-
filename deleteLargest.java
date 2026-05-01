/*51.WAP in C to delete largest word from string.
 i/p: char s[20]=”c vector ds coder”
 o/p: char s[20]=”c ds coder”
 */

 public class deleteLargest {
    public static void main(String[] args) {

        String str = "vector india privatedd limited";
        String[] words = str.split(" ");

        int maxLen = 0;
        int index = -1;

        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > maxLen) {
                maxLen = words[i].length();
                index = i;
            }
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            if (i != index) {
                result.append(words[i]).append(" ");
            }
        }

        System.out.println(result.toString().trim());
    }
}
