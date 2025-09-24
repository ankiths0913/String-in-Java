class ReverseEachWord
{
    public static void main(String[] args)
    {
        String str="Ankit Solanki";
        String reversed="";

        int start=0;
        for(int i=0;i<=str.length();i++)
        {
            if(i==str.length() || str.charAt(i)==' ')
          {
            for(int j=i-1; j>=start; j--)
            {
                reversed=reversed+str.charAt(j);
            }
            if(i != str.length())
            {
                reversed=reversed+" ";
            }
            start=i+1;
           }
        }
     System.out.println("Original String: "+str);
     System.out.println("Reversed String: "+reversed);
    }
}