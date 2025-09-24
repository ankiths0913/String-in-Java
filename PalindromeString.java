// This Java program checks if a given string is a palindrome or not.
// class PalindromeString{
//     public static void main(String[] args){
//         String str="madam";
//         String rvsd=" ";
//         for(int i=str.length()-1;i>=0;i--){
//             rvsd=rvsd+str.charAt(i);
//         }
//         if(str.equals(rvsd)){
//             System.out.println("Palindrome String");
//         }
//         else{
//             System.out.println("Not Palindrome String");
//         }
//     }
// }
public class PalindromeString {
    public static void main(String[] args) {
        String str = "madam";
        boolean isPalindrome = true;
        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }
        System.out.println("Is Palindrome: " + isPalindrome);
    }
}
