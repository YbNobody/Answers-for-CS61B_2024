package hw0B;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;

public class MapExercises {
    public Map<Character, Integer> letterToNum() {
        Map<Character, Integer> map = new HashMap<>();
        int index=1;
        for(char c = 'a'; c <= 'z'; c++){
            map.put(c,index++);
        }
        return map;
    }

    public Map<Integer, Integer> squares(List<Integer> nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.size(); i++) {
            map.put(nums.get(i), nums.get(i) * nums.get(i));
        }
        return map;
    }

    public Map<String, Integer> countWords(List<String> words) {
        Map<String, Integer> map = new TreeMap<>();
        for(String word:words){
            if(!map.containsKey(word)){
                map.put(word,1);
            }
            else{
                map.put(word,map.get(word)+1);
            }
        }
        return map;
    }

}
