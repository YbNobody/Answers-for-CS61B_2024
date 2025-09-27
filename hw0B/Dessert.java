package hw0B;

public class Dessert {
    int flavor;
    int price;
    static int numDessert=0;

    public Dessert(int flavor, int price) {
        this.flavor = flavor;
        this.price = price;
        numDessert =numDessert + 1;
    }

    public void printDessert() {
        System.out.println(flavor + " " + price + " " + numDessert);
    }

    public static void main(String[] args){
        System.out.println("I love dessert!");
    }


}
