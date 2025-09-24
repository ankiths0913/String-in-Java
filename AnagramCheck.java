class AnagramCheck{
    public static void main(String[] args){
        String str1="silent";
        String str2="ankit";

        boolean isAnagram=areAnagrams(str1,str2);
        System.out.println("Are Anagrams: "+isAnagram);
    }

    public static boolean areAnagrams(String str1,String str2)
    {
        if(str1==null || str2==null){
            return false;
        }

        str1=str1.toLowerCase().replaceAll("\\s+", "");
        str2=str2.toLowerCase().replaceAll("\\s+", "");

        if(str1.length() != str2.length())
        return false;

        int[] count = new int [26];

        for(int i=0;i<str1.length();i++){
            count[str1.charAt(i) - 'a']++;
            count[str2.charAt(i) - 'a']--;
        }

        for(int c:count){
            if(c!=0)
            return false;
        }
        return true;
    }
}