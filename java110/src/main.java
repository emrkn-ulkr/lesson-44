public class main {

    static boolean isPalindrome(String strng) {
        int i = 0;
        int j = strng.length() - 1;

        while (i < j) {
            if (strng.charAt(i) != strng.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    static boolean isPalindrome2(String strng) {
        String reverse = "";
        for (int i = strng.length() - 1; i >= 0; i--) {
            reverse += strng.charAt(i);
        }
        return (reverse.equals(strng));

    }

    public static void main(String[] args) {
//        System.out.println(isPalindrome("kavak"));
        System.out.println(isPalindrome2("kayak"));
    }
}
