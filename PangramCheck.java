import java.util.*;

class PangramCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String s=sc.nextLine().toLowerCase();
        
        Set<Character> ss= new HashSet<>();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch>='a' && ch<='z'){
                ss.add(ch);
            }
        }
        if(ss.size()==26){
            System.out.println("Pangram");
        }
        else{
            System.out.println("Not a Pangram");
        }
        sc.close();
    }
}