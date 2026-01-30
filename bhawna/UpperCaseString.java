public class UpperCaseString {
    public static void main(String[] args) {
        String str = "hello world";
        char ch;

        for (int i = 0; i < str.length(); i++) {
            ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                ch = (char)(ch - 32);
            }

            System.out.print(ch);
        }
    }
}
