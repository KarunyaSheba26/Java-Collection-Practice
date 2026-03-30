package CollectionPackage;

import java.util.HashSet;

public class HashSetExp {
    public static void main(String[] args) {
        HashSet obj = new HashSet();
        obj.add("Chennai");
        obj.add("Bangalore");
        obj.add("Kerala");
        obj.add("Chennai");
        obj.add(null);
        obj.add(1);

        System.out.println(obj);
    }
}
