/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.utils;

import java.util.HashMap;
import java.util.Map;

public class GlobalVariable {

    private static final Map<String, Object> globalVariable = new HashMap<>();

    public static void setGlobalvariables(String key, Object value) {
        globalVariable.put(key, value);
    }

    public static Object getGlobalvariables(String key) {
        return globalVariable.get(key);
    }

    public static Map<String, Object> getGlobalvariables() {
        return globalVariable;
    }
}
