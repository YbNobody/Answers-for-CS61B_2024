package hw0B;

import java.util.ArrayList;
import java.util.List;

public class JavaExercises {

    public int[] makeDice() {
        return new int[]{1, 2, 3, 4, 5, 6};
    }

    public String[] takeOrder(String name) {
        if (name.equals("Ergun")) {
            return new String[]{"beyti", "pizza", "hamburger", "tea"};
        } else if (name.equals("Erik")) {
            return new String[]{"sushi", "pasta", "avocado", "coffee"};
        } else {
            return new String[3];
        }
    }

    public int findMinMax(int[] array) {
        int min = array[0];
        int max = array[0];

        for (int j : array) {
            if (j < min) {
                min = j;
            } else if (j > max) {
                max = j;
            }
        }
        return max - min;
    }

    public List<Integer> hailStone(int n) {
        List<Integer> list = new ArrayList<>();
        list.add(n);
        return hailStoneHelper(n, list);
    }

    private List<Integer> hailStoneHelper(int n,List<Integer> list){
        if(n==1)
            return list;
        else if(n%2==0){
            n=n/2;
        }
        else{
            n=3*n+1;
        }
        list.add(n);
        return hailStoneHelper(n,list);
    }

}
