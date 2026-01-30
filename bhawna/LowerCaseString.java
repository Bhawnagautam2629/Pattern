public class LowerCaseString {
    public static void main(String[] args) {
        String str = "HELLO WORLD";
        char ch;

        for (int i = 0; i < str.length(); i++) {
            ch = str.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                ch = (char)(ch + 32);
            }

            System.out.print(ch);
        } 
    }
}
