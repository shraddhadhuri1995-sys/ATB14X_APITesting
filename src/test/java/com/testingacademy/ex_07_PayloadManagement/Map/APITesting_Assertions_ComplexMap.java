package com.testingacademy.ex_07_PayloadManagement.Map;

import java.util.*;

public class APITesting_Assertions_ComplexMap {

    public static void main(String[] args) {

        Map<String,Object> payload=new HashMap<>();

        List<LinkedHashMap<String,Object>> fruits=new ArrayList<>();

        LinkedHashMap<String,Object> apple=new LinkedHashMap<>();
        apple.put("name","Apple");
        apple.put("color","#FF0000");

        LinkedHashMap<String,Object> details=new LinkedHashMap<>();
        details.put("type","Pome");
        details.put("season","Fall");
        apple.put("details",details);

        LinkedHashMap<String,Object> nutrients=new LinkedHashMap<>();
        nutrients.put("calories",52);
        nutrients.put("fiber","2.4g");
        nutrients.put("VitamminC","4.6mg");
        apple.put("nutrients",nutrients);

        fruits.add(apple);

        payload.put("Fruits",fruits);

        System.out.println(payload);


    }
}
