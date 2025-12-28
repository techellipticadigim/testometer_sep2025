package colletionsdemo;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class MapDemo {
    public static void main(String[] args) {
        // Map => key value pairs
        // HashMap
        // LinkedHashMap - ordered
        // TreeMap - sorted
        // Dictionary
        // Keys = unique
        TreeMap<String,String> infoMap = new TreeMap<>();
        infoMap.put("name","Vaibhav");
        infoMap.put("city", "pune");
        infoMap.put("country", "India");
        infoMap.put("city", "mumbai");
        System.out.println(infoMap.get("city"));
        System.out.println(infoMap);
    }
}