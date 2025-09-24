//How do you find the first non-repeated character in a String
class NonRepeated{
    public static void main(String[] args){
        String str="aannkkiitdt";

        for(int i=0;i<str.length();i++){
            boolean unique=true;
            for(int j=0;j<str.length();j++){
                if(i != j && str.charAt(i) == str.charAt(j)){
                    unique=false;
                }
            }
            if(unique){
                System.out.println("First Non-Repeated Character: "+str.charAt(i));
                break;
            }
        }
    }
}