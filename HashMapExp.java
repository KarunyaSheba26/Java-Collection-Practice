package CollectionPackage;

import java.util.HashMap;

public class HashMapExp {
    public static void main(String[] args) {
        HashMap map = new HashMap();
        map.put(1,"Apple");
        map.put(2,"Orange");
        map.put(null,1);
        map.put(null,2);
        map.put("Karunya",2);
        map.put(3,"Watermelon");
        map.put(3,1);

        System.out.println(map);

    }
}
