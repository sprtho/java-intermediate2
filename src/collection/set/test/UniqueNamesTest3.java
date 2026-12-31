package collection.set.test;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class UniqueNamesTest3 {

    public static void main(String[] args) {

        Set<Integer> set = new TreeSet<>(List.of(5, 30, 20, 20, 10, 10)); //Set에서는 Collection(List)을 생성자로 넣을수있음

        for (Integer s : set) {
            System.out.println(s);
        }

    }


}
