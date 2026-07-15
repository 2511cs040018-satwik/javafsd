public class Palindrome {
    public static void main(String[] args) {

        String[] words = {"madam", "srinu"};

        for (int k = 0; k < words.length; k++) {

            String str = words[k];
            String rev = "";

            for (int i = str.length() - 1; i >= 0; i--) {
                rev = rev + str.charAt(i);
            }

            if (str.equals(rev)) {
                System.out.println(str + " is a Palindrome");
            } else {
                System.out.println(str + " is Not a Palindrome");
            }
        }
    }
}