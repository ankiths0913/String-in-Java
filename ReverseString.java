// Reverse String in Java using length() method
class ReverseString{
    public static void main(String[] args){
        String str1="Ankit Solanki";
        String str2="";

        for(int i=str1.length()-1;i>=0;i--)
        {
            str2=str2+str1.charAt(i);
        }
        System.out.println("Original String: "+str1);
        System.out.println("Reversed String: "+str2);
    }
}