public class occurence{
    public static void main (String[]args){
        String word="programming";
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            int count=0;
            for(int j=0;j<word.length();j++){
                if(ch==word.charAt(j)){
                    count++;
                }
            }
            System.out.println("The character "+ch+" occurs "+count+" times.");
        }


    }
}
