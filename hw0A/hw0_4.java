package hw0A;

public class hw0_4 {
    public void getQuadrant(int x,int y){
        if(x>0 && y>0){
            System.out.println("1");
        }
        else if(x<0 && y>0){
            System.out.println("2");
        }
        else if(x<0 && y<0){
            System.out.println("3");
        }
        else if(x>0 && y<0){
            System.out.println("4");
        }
        else{
            System.out.println("0");
        }
    }
}
