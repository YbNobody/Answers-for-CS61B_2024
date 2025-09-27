package hw0B;

import java.util.ArrayList;
import java.util.List;

public class ListExercises {

    public int sum(List<Integer> L) {
        int sum = 0;
        for (int i : L) {
            sum = sum + i;
        }
        return sum;
    }

    public List<Integer> evens(List<Integer> L) {
        List<Integer> evens = new ArrayList<>();
        for (int i : L) {
            if (i % 2 == 0)
                evens.add(i);
        }
        return evens;
    }

    public List<Integer> common(List<Integer> L1, List<Integer> L2) {
        List<Integer> common = new ArrayList<>();
        for (int i : L1) {
            for (int j : L2) {
                if (i == j) {
                    common.add(i);
                }
            }
        }
        return common;
    }

    public int countOccurrencesOfC(List<String> words, char c) {
        int count = 0;
        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == c) {
                    count = count + 1;
                }
            }
        }
        return count;
    }
}
