package hw0A;

public class hw0_2 {
    public void printIndexedString(String s){
        for(int i=0;i<s.length();i++){
            System.out.print(s.charAt(i));
            System.out.print(i);
        }
    }
}
