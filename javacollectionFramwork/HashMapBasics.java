package javacollectionFramwork;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapBasics {
    static void main() {
        Map<String,String> mapping= new HashMap<>(); // TreeMap // LinkdHashMap bhi use kar skte ho



        // insertion
        mapping.put("in","India");
        //mapping.put("in","India2"); bas ye store kar dega india ki jagah india2
        mapping.put("en","England");
        mapping.put("us","united states ");

        System.out.println(mapping);

        Map<String,String> table=new HashMap<>();
        table.put("br","brazil");
        System.out.println("before :"+table);

        table.putAll(mapping);
        System.out.println("after"+table);

        // remove

        table.remove("en");
        System.out.println(table);


        System.out.println(table.get("br"));
        System.out.println(table.getOrDefault("usa","NONE"));
        System.out.println(table.containsKey("im"));

        System.out.println(table.containsValue("united states of Amreica"));
        System.out.println(table);
        table.replace("in","indonesia");
        System.out.println(table);

        Set<String> keyset=table.keySet();
        System.out.println(keyset);
        Collection<String> valueset =table.values();
        System.out.println(valueset);


        // get all the entries from map .

        Set<Map.Entry<String,String>> entrySet=table.entrySet();
        System.out.println("printing entris "+entrySet);













//        table.putIfAbsent("in","India3"); // update nhi hoga qki india already present hai en key me
//        System.out.println(table);
//        table.putIfAbsent("is","India3");
//        System.out.println(table);

        //System.out.println(table.size());
        //table.clear();
        //System.out.println(table.size());

    }

}
