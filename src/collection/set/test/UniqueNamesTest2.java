package collection.set.test;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class UniqueNamesTest2 {

    public static void main(String[] args) {

        Integer[] inputArr = {5, 30, 20, 20, 10, 10};
        Set<Integer> set = new LinkedHashSet<>(List.of(inputArr)); //Set에서는 Collection(List)을 생성자로 넣을수있음

        for (Integer s : set) {
            System.out.println(s);
        }

    }


}
